/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliados;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegPortabilidad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSedes;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.PortabilidadServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.utilidades.Util;
import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author Jaime Andres Olarte
 */
@ManagedBean
@ViewScoped
public class PortabilidadBean extends Url {

    private PortabilidadServicioIface portabilidadServicio;
    private AsegPortabilidad objeto;
    private List<AsegPortabilidad> registros;
    private LazyDataModel<AsegPortabilidad> lazyPortabilidad;
    private List<Maestro> listaTiposDocumento;
    private List<Maestro> listaTiposGenero;
    private HashMap<Integer, Maestro> hashTiposGenero;
    private HashMap<Integer, Maestro> hashTiposDocumento;
    private HashMap<Integer, String> hashEstadoPortabilidad;
    private HashMap<Integer, String> hashOrigenPortabilidad;
    private HashMap<Integer, String> hashTipoPortabilidad;
    private HashMap<Integer, Ubicacion> hashMapMunicipio;
    private Date fechaHastaHoy;
    private List<Ubicacion> ubicaciones;
    private List<CntPrestadorSedes> listCntPrestadorSedes;
    private List<Maestro> listaEstadosAfiliacion;
    private boolean funcionCrear;
    private boolean funcionCancelacion;
    private boolean funcionVer;
    private String tituloDialogo;
    private boolean estaHabilitadoCampo;
    private boolean inhabilitarEstado;
    private AsegPortabilidad portabilidadSeleccionada;
    private Map<String,String> estadosPortabilidad;
    public final static int IDENTIFICADOR_DEPARTAMENTO_POR_DEFECTO = 2;
    public final static String IDENTIFICADOR_DIVIPOLA_POR_DEFECTO = "05001";
    public final static int IDENTIFICADOR_ESTADO_ACTIVO_AFILIACION = 134;
    public final static String IDENTIFICADOR_REGIMEN_SUBSIDIADO = "1";

    public PortabilidadBean() {
        this.objeto = new AsegPortabilidad();
        objeto.setAsegAfiliadosId(new AsegAfiliados());
        estaHabilitadoCampo = false;
        Modulo mod = super.validarModulo(Modulo.ID_ASEGURAMIENTO_GESTION_PORTABILIDAD);
        fechaHastaHoy = new Date();
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyPortabilidad = new LazyDataModel<AsegPortabilidad>() {

                private List<AsegPortabilidad> portabilidades;

                @Override
                public List<AsegPortabilidad> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    portabilidades = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return portabilidades;
                }

                @Override
                public Object getRowKey(AsegPortabilidad portabilidad) {
                    return portabilidad.getId();
                }

                @Override
                public AsegPortabilidad getRowData(String portabilidadId) {
                    Integer id = Integer.valueOf(portabilidadId);
                    for (AsegPortabilidad portabilidad : portabilidades) {
                        if (id.equals(portabilidad.getId())) {
                            return portabilidad;
                        }
                    }
                    return null;
                }

            };
        }
    }

    public void actualizarDireccion() {

        if (this.getObjeto().getDireccionVia().equalsIgnoreCase("SD")) {
            if (getObjeto().getDireccionDescripcion().trim().isEmpty()) {
                addError("Descripción: Este campo es obligatorio.");
                generarMensajes();
                return;
            }
        }

        // concatenamos los campos en la dirección del objeto afiliado
        StringBuilder direccionCompleta = new StringBuilder();
        direccionCompleta.append(retornarCadena(this.objeto.getDireccionVia()));
        direccionCompleta.append(retornarCadena(this.objeto.getDireccionNro()));
        direccionCompleta.append(retornarCadena(this.objeto.getDireccionOrd1()));
        direccionCompleta.append(retornarCadena(this.objeto.getDireccionOrientacion()));
        direccionCompleta.append(retornarCadena(this.objeto.getDireccionPlaca1()));
        direccionCompleta.append(retornarCadena(this.objeto.getDireccionOrd2()));
        direccionCompleta.append(retornarCadena(this.objeto.getDireccionPlaca2()));
        direccionCompleta.append(retornarCadena(this.objeto.getDireccionDescripcion()));
        this.objeto.setDireccion(direccionCompleta.toString());
        // Se refresca unicamente el panel donde se encuentra el componente de la dirección
        RequestContext.getCurrentInstance().update("frmCrear:txtDireccion");
        RequestContext.getCurrentInstance().execute("PF('dialogoDireccion').hide()");
        //procesoFinal();
    }

    public void verDireccion() {
        if (funcionCrear) {
            getObjeto().setDireccionVia("");
            getObjeto().setDireccionNro("");
            getObjeto().setDireccionOrd1("");
            getObjeto().setDireccionOrientacion("");
            getObjeto().setDireccionPlaca1("");
            getObjeto().setDireccionOrd2("");
            getObjeto().setDireccionPlaca2("");
            getObjeto().setDireccionDescripcion("");
            RequestContext.getCurrentInstance().update("frmDireccion");
            RequestContext.getCurrentInstance().execute("PF('dialogoDireccion').show()");
        }
    }

    /**
     * Utilidad para validar que un campo en nulo entregue una cadena vacia.
     *
     * @param campo
     * @return cadena vacia si el campo es nulo, de lo contrario el valor del
     * campo
     */
    public String retornarCadena(String campo) {
        if (campo == null || campo.trim().equals("")) {
            return "";
        } else {
            campo = campo + " ";
            return campo;
        }
    }

    @PostConstruct
    public void postConstruct() {
        getPortabilidadServicio().cargaInial(this);
        setFuncionCrear(true);
        setFuncionVer(false);
        estadosPortabilidad = new HashMap<String, String>();
        procesoFinal();
    }

    public PortabilidadServicioIface getPortabilidadServicio() {
        return portabilidadServicio;
    }

    public void setPortabilidadServicio(PortabilidadServicioIface portabilidadServicio) {
        this.portabilidadServicio = portabilidadServicio;
    }

    public AsegPortabilidad getObjeto() {
        return objeto;
    }

    public void setObjeto(AsegPortabilidad objeto) {
        this.objeto = objeto;
    }

    public List<AsegPortabilidad> getRegistros() {
        return registros;
    }

    public void setRegistros(List<AsegPortabilidad> registros) {
        this.registros = registros;
    }

    public LazyDataModel<AsegPortabilidad> getLazyPortabilidad() {
        return lazyPortabilidad;
    }

    public void setLazyPortabilidad(LazyDataModel<AsegPortabilidad> lazyPortabilidad) {
        this.lazyPortabilidad = lazyPortabilidad;
    }

    public List<Maestro> getListaTiposDocumento() {
        return listaTiposDocumento;
    }

    public void setListaTiposDocumento(List<Maestro> listaTiposDocumento) {
        this.listaTiposDocumento = listaTiposDocumento;
    }

    public List<Maestro> getListaTiposGenero() {
        return listaTiposGenero;
    }

    public void setListaTiposGenero(List<Maestro> listaTiposGenero) {
        this.listaTiposGenero = listaTiposGenero;
    }

    public HashMap<Integer, Maestro> getHashTiposGenero() {
        return hashTiposGenero;
    }

    public void setHashTiposGenero(HashMap<Integer, Maestro> hashTiposGenero) {
        this.hashTiposGenero = hashTiposGenero;
    }

    public HashMap<Integer, Maestro> getHashTiposDocumento() {
        return hashTiposDocumento;
    }

    public void setHashTiposDocumento(HashMap<Integer, Maestro> hashTiposDocumento) {
        this.hashTiposDocumento = hashTiposDocumento;
    }

    public HashMap<Integer, String> getHashEstadoPortabilidad() {
        return hashEstadoPortabilidad;
    }

    public void setHashEstadoPortabilidad(HashMap<Integer, String> hashEstadoPortabilidad) {
        this.hashEstadoPortabilidad = hashEstadoPortabilidad;
    }

    public HashMap<Integer, String> getHashOrigenPortabilidad() {
        return hashOrigenPortabilidad;
    }

    public void setHashOrigenPortabilidad(HashMap<Integer, String> hashOrigenPortabilidad) {
        this.hashOrigenPortabilidad = hashOrigenPortabilidad;
    }

    public HashMap<Integer, String> getHashTipoPortabilidad() {
        return hashTipoPortabilidad;
    }

    public void setHashTipoPortabilidad(HashMap<Integer, String> hashTipoPortabilidad) {
        this.hashTipoPortabilidad = hashTipoPortabilidad;
    }

    public List<Maestro> getListaEstadosAfiliacion() {
        return listaEstadosAfiliacion;
    }

    public void setListaEstadosAfiliacion(List<Maestro> listaEstadosAfiliacion) {
        this.listaEstadosAfiliacion = listaEstadosAfiliacion;
    }

    public Date getFechaHastaHoy() {
        return fechaHastaHoy;
    }

    public void setFechaHastaHoy(Date fechaHastaHoy) {
        this.fechaHastaHoy = fechaHastaHoy;
    }

    public HashMap<Integer, Ubicacion> getHashMapMunicipio() {
        return hashMapMunicipio;
    }

    public void setHashMapMunicipio(HashMap<Integer, Ubicacion> hashMapMunicipio) {
        this.hashMapMunicipio = hashMapMunicipio;
    }

    public List<Ubicacion> getUbicaciones() {
        return ubicaciones;
    }

    public void setUbicaciones(List<Ubicacion> ubicaciones) {
        this.ubicaciones = ubicaciones;
    }

    public boolean isEstaHabilitadoCampo() {
        return estaHabilitadoCampo;
    }

    public void setEstaHabilitadoCampo(boolean estaHabilitadoCampo) {
        this.estaHabilitadoCampo = estaHabilitadoCampo;
    }

    public boolean isFuncionCancelacion() {
        return funcionCancelacion;
    }

    public void setFuncionCancelacion(boolean funcionCancelacion) {
        this.funcionCancelacion = funcionCancelacion;
    }

    public AsegPortabilidad getPortabilidadSeleccionada() {
        return portabilidadSeleccionada;
    }

    public void setPortabilidadSeleccionada(AsegPortabilidad portabilidadSeleccionada) {
        this.portabilidadSeleccionada = portabilidadSeleccionada;
    }

    public String getTituloDialogo() {
        return tituloDialogo;
    }

    public void setTituloDialogo(String tituloDialogo) {
        this.tituloDialogo = tituloDialogo;
    }

    public boolean isFuncionCrear() {
        return funcionCrear;
    }

    public void setFuncionCrear(boolean funcionCrear) {
        this.funcionCrear = funcionCrear;
    }

    public boolean isFuncionVer() {
        return funcionVer;
    }

    public void setFuncionVer(boolean funcionVer) {
        this.funcionVer = funcionVer;
    }

    public boolean isInhabilitarEstado() {
        return inhabilitarEstado;
    }

    public void setInhabilitarEstado(boolean inhabilitarEstado) {
        this.inhabilitarEstado = inhabilitarEstado;
    }

    public Map<String, String> getEstadosPortabilidad() {
        return estadosPortabilidad;
    }

    public void setEstadosPortabilidad(Map<String, String> estadosPortabilidad) {
        this.estadosPortabilidad = estadosPortabilidad;
    }

    public String getTipoGenero(String id) {
        try {
            return hashTiposGenero.get(Integer.parseInt(id)).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    public List<CntPrestadorSedes> getListCntPrestadorSedes() {
        return listCntPrestadorSedes;
    }

    public void setListCntPrestadorSedes(List<CntPrestadorSedes> listCntPrestadorSedes) {
        this.listCntPrestadorSedes = listCntPrestadorSedes;
    }

    public String getTipoDocumento(Integer id) {
        try {
            return hashTiposDocumento.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    public String getTipoPortabilidad(Integer id) {
        try {
            return hashTipoPortabilidad.get(id);
        } catch (Exception e) {
            return "";
        }
    }

    public String getEstadoPortabilidad(Integer id) {
        try {
            return hashEstadoPortabilidad.get(id);
        } catch (Exception e) {
            return "";
        }
    }

    public String getEstadoAfiliacion(int id) {
        try {
            String estado = "";

            for (Maestro item : listaEstadosAfiliacion) {
                if (item.getId().intValue() == id) {
                    estado = item.getDescripcion();
                    break;
                }
            }

            return estado;
        } catch (Exception e) {
            return "";
        }
    }

    public String getUbicacionMunicipio(int id) {
        String ubicacionStr = "";

        Ubicacion _municipio = null;
        if (getHashMapMunicipio() != null) {
            _municipio = getHashMapMunicipio().get(id);
        }
        if (_municipio != null && _municipio.getUbicacionPadre() != null) {
            Ubicacion _departamento = _municipio.getUbicacionPadre();
            if (_departamento.getUbicacionPadre() != null) {
                Ubicacion _pais = _departamento.getUbicacionPadre();
                // ubicacionStr = _pais.getNombre();
            }
            ubicacionStr = _departamento.getNombre();
            ubicacionStr = _municipio.getNombre() + " - " + ubicacionStr;
        }
        return ubicacionStr;
    }

    public List<Ubicacion> completarUbicacion(String query) {
        List<Ubicacion> ubicacionesFiltradas = new ArrayList<>();
        for (Ubicacion ubicacion : this.getUbicaciones()) {
            if (ubicacion.getNombre().toLowerCase().contains(query.toLowerCase())) {
                ubicacionesFiltradas.add(ubicacion);
            }
        }
        if (ubicacionesFiltradas.size() == 1) {
            getObjeto().getAsegAfiliadosId().setAfiliacionUbicacionesId(ubicacionesFiltradas.get(0));
        }
        return ubicacionesFiltradas;
    }

    public String getOrigenPortabilidad(Integer id) {
        try {
            return hashOrigenPortabilidad.get(id);
        } catch (Exception e) {
            return "";
        }
    }

    public String getFechaString(Date fecha) {
        try {
            return Util.fechaDateAString(fecha);
        } catch (Exception e) {
            return "";
        }
    }

    public void consultarSedesMunicipios() {
        if (objeto.getUbicacionesId() != null) {
            for (Ubicacion ubi : ubicaciones) {
                if (objeto.getUbicacionesId().getId().intValue() == ubi.getId().intValue()) {
                    objeto.getUbicacionesId().setUbicacionPadre(ubi.getUbicacionPadre());
                    break;
                }
            }
            getPortabilidadServicio().listarSedesMunicpio(this, objeto.getUbicacionesId().getUbicacionPadre().getPrefijo() + objeto.getUbicacionesId().getPrefijo());
        }
    }

    public void refrescar() {
        setObjeto(new AsegPortabilidad());
        getObjeto().setAsegAfiliadosId(new AsegAfiliados());
        super.setAccion(Url.ACCION_LISTAR);
        getPortabilidadServicio().Accion(this);
        procesoFinal();
    }

    public void crear() {
        setFuncionCrear(true);
        setFuncionVer(false);
        setTituloDialogo("Crear");
        setFuncionCancelacion(false);
        setObjeto(new AsegPortabilidad());
        getObjeto().setAsegAfiliadosId(new AsegAfiliados());
        estadosPortabilidad = new HashMap<String, String>();
        estadosPortabilidad.put("1", "En Trámite");
        estadosPortabilidad.put("2", "Aprobada");
        this.objeto.setAsegAfiliadosId(new AsegAfiliados());
        RequestContext.getCurrentInstance().update("frmCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show();");
    }

    public void guardar() {
        boolean validado = true;

        if (objeto.getAsegAfiliadosId() == null
                || objeto.getAsegAfiliadosId().getNumeroDocumento() == null
                || objeto.getAsegAfiliadosId().getNumeroDocumento().trim().isEmpty()) {
            addError("Número Documento: Este campo es obligatorio.");
            validado = false;
        }

        if (objeto.getAsegAfiliadosId().getMaeTipoDocumentoId() == 0) {
            addError("Tipo Documento: Este campo es obligatorio.");
            validado = false;
        }

        if (objeto.getPeriodoInicial() == null) {
            addError("Periodo Inicial: Este campo es obligatorio.");
            validado = false;
        }

        if (objeto.getPeriodoFinal() == null) {
            addError("Periodo Final: Este campo es obligatorio.");
            validado = false;
        }

        if (objeto.getPeriodoInicial() != null
                && objeto.getPeriodoFinal() != null
                && objeto.getPeriodoInicial().after(objeto.getPeriodoFinal())) {
            addError("El periodo inicial debe ser menor al periodo final.");
            validado = false;
        }

        if (objeto.getOrigenSolicitud() == null || objeto.getOrigenSolicitud().trim().isEmpty()) {
            addError("Origen: Este campo es obligatorio.");
            validado = false;
        }

        if (objeto.getUbicacionesId() == null
                || objeto.getUbicacionesId().getId() == null
                || objeto.getUbicacionesId().getId() == 0) {
            addError("Municipio Portabilidad: Este campo es obligatorio.");
            validado = false;
        }

        if (objeto.getOrigenSolicitud() == null || objeto.getOrigenSolicitud().trim().isEmpty()) {
            addError("Origen: Este campo es obligatorio.");
            validado = false;
        }

        if (objeto.getTipoPortabilidad() == null || objeto.getTipoPortabilidad().trim().isEmpty()) {
            addError("Tipo Portabilidad: Este campo es obligatorio.");
            validado = false;
        }

        if (objeto.getDireccion() == null || objeto.getDireccion().trim().isEmpty()) {
            addError("Dirección: Este campo es obligatorio.");
            validado = false;
        }
        
        if (objeto.getAsegAfiliadosId() != null && objeto.getAsegAfiliadosId().getEmail().trim().isEmpty()) {
            addError("Correo Electrónico: Este campo es obligatorio.");
            validado = false;
        }

        if (objeto.getCntPrestadorSedesId() == null
                || objeto.getCntPrestadorSedesId().getId() == null
                || objeto.getCntPrestadorSedesId().getId() == 0) {
            addError("Sede IPS Asignada: Este campo es obligatorio.");
            validado = false;
        }

        if (objeto.getEstadoPortabilidad() == null || objeto.getEstadoPortabilidad().trim().isEmpty()) {
            addError("Estado Portabilidad: Este campo es obligatorio.");
            validado = false;
        }

        if ((objeto.getTelefonoContacto() == null || objeto.getTelefonoContacto().trim().isEmpty())
                && (objeto.getTelefonoContacto2() == null || objeto.getTelefonoContacto2().trim().isEmpty())) {
            addError("Debe diligenciar el teléfono o celular.");
            validado = false;
        }

        if (validado) {
            super.setAccion(ACCION_GUARDAR);
            getPortabilidadServicio().Accion(this);
            procesoFinal();
        } else {
            generarMensajes();
        }
    }

    public void consultarAfiliado() {
        boolean validado = true;

        if (objeto.getAsegAfiliadosId().getNumeroDocumento().trim().isEmpty()) {
            addError("Número Documento: Este campo es obligatorio.");
            validado = false;
        }

        if (objeto.getAsegAfiliadosId().getMaeTipoDocumentoId() == 0) {
            addError("Tipo Documento: Este campo es obligatorio.");
            validado = false;
        }

        if (validado) {
            super.setAccion(ACCION_ADICIONAL_2);
            getPortabilidadServicio().Accion(this);

            if (super.isError()) {
                RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide()");
            }

            procesoFinal();
        } else {
            generarMensajes();
        }
    }

    public void calcularTipoPortabilidad() {

        if (objeto.getPeriodoInicial() != null
                && objeto.getPeriodoFinal() != null) {
            LocalDate periodoInicio = objeto.getPeriodoInicial().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate periodoFinal = objeto.getPeriodoFinal().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            Long diasDuracion = Duration.between(periodoInicio.atStartOfDay(), periodoFinal.atStartOfDay()).toDays();

            if (diasDuracion >= 0 && diasDuracion <= 30) {
                getObjeto().setTipoPortabilidad(AsegPortabilidad.TIPO_OCASIONAL);
            } else if (diasDuracion > 30 && diasDuracion <= 365) {
                getObjeto().setTipoPortabilidad(AsegPortabilidad.TIPO_TEMPORTAL);
            } else if (diasDuracion > 365) {
                getObjeto().setTipoPortabilidad(AsegPortabilidad.TIPO_PERMANENTE);
            }
        }
    }

    public void editar() {
        setFuncionCrear(false);
        setFuncionVer(false);
        setInhabilitarEstado(true);
        setTituloDialogo("Gestionar");
        super.setAccion(Url.ACCION_EDITAR);
        setFuncionCancelacion(false);
        getPortabilidadServicio().Accion(this);
        getObjeto().setFechaCancelacion(new Date());
        if (getObjeto().getUbicacionesId() != null) {
            consultarSedesMunicipios();
        }
        if (objeto.getEstadoPortabilidad().equals("" + AsegPortabilidad.ESTADO_EN_TRAMITE)
                || objeto.getEstadoPortabilidad().equals("" + AsegPortabilidad.ESTADO_APROBADA)) {
            setInhabilitarEstado(false);
        }
        estadosPortabilidad = new HashMap<String, String>();
        switch (getObjeto().getEstadoPortabilidad()) {
            case "" + AsegPortabilidad.ESTADO_EN_TRAMITE:
                estadosPortabilidad.put("2", "Aprobada");
                estadosPortabilidad.put("3", "Rechazada");
                estadosPortabilidad.put("4", "Cancelada x Usuario");
                break;
            case "" + AsegPortabilidad.ESTADO_APROBADA:
                estadosPortabilidad.put("4", "Cancelada x Usuario");
                break;

        }
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show();");
        RequestContext.getCurrentInstance().update("frmCrear");
        RequestContext.getCurrentInstance().update("dialogo");
    }

    public void modificar() {
        boolean validado = true;

        if (objeto.getEstadoPortabilidad().equals("" + AsegPortabilidad.ESTADO_CANCELADA_USUARIO)
                && objeto.getFechaSolicitudCancelacion().after(objeto.getFechaCancelacion())) {
            addError("La fecha de solicitud de cancelación debe ser menor a la fecha de cancelación");
            validado = false;
        }

        if (objeto.getCntPrestadorSedesId() == null
                || objeto.getCntPrestadorSedesId().getId() == null
                || objeto.getCntPrestadorSedesId().getId() == 0) {
            addError("Sede IPS Asignada: Este campo es obligatorio.");
            validado = false;
        }

        if (objeto.getEstadoPortabilidad() == null || objeto.getEstadoPortabilidad().trim().isEmpty()) {
            addError("Estado Portabilidad: Este campo es obligatorio.");
            validado = false;
        }

        if (validado) {
            super.setAccion(Url.ACCION_MODIFICAR);
            getPortabilidadServicio().Accion(this);
            procesoFinal();
        } else {
            generarMensajes();
        }
    }

    public void funcionCancelar() {
        if (!funcionCrear && getObjeto().getEstadoPortabilidad().equals("" + AsegPortabilidad.ESTADO_CANCELADA_USUARIO)) {
            setFuncionCancelacion(true);
            RequestContext.getCurrentInstance().update("frmCrear");
        }
    }

    public void cambiarExigenciaDatosSegunVia() {
        String tipoVia = this.getObjeto().getDireccionVia();
        if (!"".equals(tipoVia)) {
            if (tipoVia.equalsIgnoreCase("SD")) {
                setEstaHabilitadoCampo(true);
            } else {
                setEstaHabilitadoCampo(false);
            }

        } else {
            setEstaHabilitadoCampo(false);
        }
        RequestContext.getCurrentInstance().update("frmDireccion");// validar
    }

    public void borrar() {
        super.setAccion(ACCION_BORRAR);
        getPortabilidadServicio().Accion(this);
        procesoFinal();
    }

    public void ver() {
        setFuncionCrear(false);
        setFuncionVer(true);
        setFuncionCancelacion(false);
        setTituloDialogo("Ver");
        super.setAccion(Url.ACCION_VER);
        getPortabilidadServicio().Accion(this);
        if (getObjeto().getUbicacionesId() != null) {
            consultarSedesMunicipios();
        }
        
        if (getObjeto().getEstadoPortabilidad().equals("" + AsegPortabilidad.ESTADO_CANCELADA_USUARIO)) {
            setFuncionCancelacion(true);
        }
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show();");
        RequestContext.getCurrentInstance().update("frmCrear");
        RequestContext.getCurrentInstance().update("dialogo");
    }

    public void generar(int _id) {

    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                    refrescar();
                    RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide()");
                    RequestContext.getCurrentInstance().update("frmPortabilidad");
                    break;
                case Url.ACCION_MODIFICAR:
                    refrescar();
                    RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide()");
                    RequestContext.getCurrentInstance().update("frmPortabilidad");
                case Url.ACCION_BORRAR:
                    refrescar();
                    RequestContext.getCurrentInstance().update("frmPortabilidad");
                    break;
                case Url.ACCION_LISTAR:
                    break;
                case Url.ACCION_ADICIONAL_2:
                    RequestContext.getCurrentInstance().update("frmCrear");
                    break;
            }
        }
        generarMensajes();
    }

}
