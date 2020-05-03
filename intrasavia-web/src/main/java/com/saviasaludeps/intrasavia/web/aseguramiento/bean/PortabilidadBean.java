/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegPortabilidad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.PortabilidadServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

@ManagedBean
@ViewScoped
public class PortabilidadBean extends Url {

    private PortabilidadServicioIface portabilidadServicio;
    private AsegPortabilidad objeto;
    private List<AsegPortabilidad> registros;
    private LazyDataModel<AsegPortabilidad> lazyPortabilidad;

    private HashMap<Integer, Maestro> hashTiposDocumento;
    private List<Maestro> listaTiposDocumento;
    private List<Maestro> listaTiposGenero;
    private HashMap<Integer, Maestro> hashTiposGenero;

    private List<Maestro> listaEstadosAfiliacion;
    private HashMap<Integer, Ubicacion> hashMapMunicipio;

    private List<Ubicacion> ubicaciones;

    private LinkedHashMap<Integer, String> hashEstadoPortabilidad;
    private LinkedHashMap<Integer, String> hashEstadoPortabilidadInterno;
    private LinkedHashMap<Integer, String> hashOrigenPortabilidad;
    private LinkedHashMap<Integer, String> hashTipoPortabilidad;

    private List<CntPrestadorSede> listCntPrestadorSedes;

    private boolean estaHabilitadoCampo;
    private Map<String, String> estadosPortabilidad;

    public final static int IDENTIFICADOR_DEPARTAMENTO_POR_DEFECTO = 2;
    public final static String IDENTIFICADOR_DIVIPOLA_POR_DEFECTO = "05001";
    public final static int IDENTIFICADOR_ESTADO_ACTIVO_AFILIACION = 134;
    public final static String IDENTIFICADOR_REGIMEN_SUBSIDIADO = "1";

    public PortabilidadBean() {
        this.objeto = new AsegPortabilidad();
        objeto.setAsegAfiliado(new AsegAfiliado());
        estaHabilitadoCampo = false;
        Modulo mod = super.validarModulo(Modulo.ID_ASEGURAMIENTO_GESTION_PORTABILIDAD);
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
        listar();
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

    public LinkedHashMap<Integer, String> getHashEstadoPortabilidad() {
        return hashEstadoPortabilidad;
    }

    public void setHashEstadoPortabilidad(LinkedHashMap<Integer, String> hashEstadoPortabilidad) {
        this.hashEstadoPortabilidad = hashEstadoPortabilidad;
    }

    public LinkedHashMap<Integer, String> getHashEstadoPortabilidadInterno() {
        return hashEstadoPortabilidadInterno;
    }

    public void setHashEstadoPortabilidadInterno(LinkedHashMap<Integer, String> hashEstadoPortabilidadInterno) {
        this.hashEstadoPortabilidadInterno = hashEstadoPortabilidadInterno;
    }

    public LinkedHashMap<Integer, String> getHashOrigenPortabilidad() {
        return hashOrigenPortabilidad;
    }

    public void setHashOrigenPortabilidad(LinkedHashMap<Integer, String> hashOrigenPortabilidad) {
        this.hashOrigenPortabilidad = hashOrigenPortabilidad;
    }

    public LinkedHashMap<Integer, String> getHashTipoPortabilidad() {
        return hashTipoPortabilidad;
    }

    public void setHashTipoPortabilidad(LinkedHashMap<Integer, String> hashTipoPortabilidad) {
        this.hashTipoPortabilidad = hashTipoPortabilidad;
    }

    public List<Maestro> getListaEstadosAfiliacion() {
        return listaEstadosAfiliacion;
    }

    public void setListaEstadosAfiliacion(List<Maestro> listaEstadosAfiliacion) {
        this.listaEstadosAfiliacion = listaEstadosAfiliacion;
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

    public List<CntPrestadorSede> getListCntPrestadorSedes() {
        return listCntPrestadorSedes;
    }

    public void setListCntPrestadorSedes(List<CntPrestadorSede> listCntPrestadorSedes) {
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
                if (item.getId() == id) {
                    estado = item.getDescripcion();
                    break;
                }
            }

            return estado;
        } catch (Exception e) {
            return "";
        }
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getPortabilidadServicio().Accion(this);
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getPortabilidadServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getPortabilidadServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        if (objeto.getAsegAfiliado().getId() == null) {
            addError("Debe seleccionar un Afiliado previamente");
        }
        if (objeto.getPeriodoInicial() != null
                && objeto.getPeriodoFinal() != null
                && objeto.getPeriodoInicial().after(objeto.getPeriodoFinal())) {
            addError("El periodo inicial debe ser menor al periodo final");
        }
        if ((objeto.getTelefonoContacto() == null || objeto.getTelefonoContacto().trim().isEmpty())
                && (objeto.getTelefonoContacto2() == null || objeto.getTelefonoContacto2().trim().isEmpty())) {
            addError("Debe diligenciar el teléfono o celular");
        }
        if (!super.isError()) {
            super.setAccion(ACCION_GUARDAR);
            getPortabilidadServicio().Accion(this);
            if (!super.isError()) {
                RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
            }
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getPortabilidadServicio().Accion(this);
        getObjeto().setFechaCancelacion(new Date());
        if (getObjeto().getUbicacion() != null) {
            consultarSedesMunicipios();
        }
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        if (objeto.getPeriodoInicial() != null
                && objeto.getPeriodoFinal() != null
                && objeto.getPeriodoInicial().after(objeto.getPeriodoFinal())) {
            addError("El periodo inicial debe ser menor al periodo final.");
        }
        if ((objeto.getTelefonoContacto() == null || objeto.getTelefonoContacto().trim().isEmpty())
                && (objeto.getTelefonoContacto2() == null || objeto.getTelefonoContacto2().trim().isEmpty())) {
            addError("Debe diligenciar el teléfono o celular.");
        }
        if (objeto.getEstadoPortabilidad() == AsegPortabilidad.ESTADO_CANCELADA_USUARIO
                && objeto.getFechaSolicitudCancelacion().after(objeto.getFechaCancelacion())) {
            addError("La fecha de solicitud de cancelación debe ser menor a la fecha de cancelación");
        }
        if (!super.isError()) {
            super.setAccion(ACCION_MODIFICAR);
            getPortabilidadServicio().Accion(this);
            if (!super.isError()) {
                RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
            }
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getPortabilidadServicio().Accion(this);
        procesoFinal();
    }

    public void consultarAfiliado() {
        try {
//        if (objeto.getAsegAfiliado().getNumeroDocumento().trim().isEmpty()) {
//            addError("Número Documento: Este campo es obligatorio.");
//        }
//        if (objeto.getAsegAfiliado().getMaeTipoDocumento() == 0) {
//            addError("Tipo Documento: Este campo es obligatorio.");
//        }
            getObjeto().setAsegAfiliado(
                    getPortabilidadServicio().consultarAfiliado(getObjeto().getAsegAfiliado().getMaeTipoDocumento(), getObjeto().getAsegAfiliado().getNumeroDocumento())
            );
        } catch (Exception ex) {
            getObjeto().setAsegAfiliado(new AsegAfiliado());
            addError(ex.getMessage());
        }
        RequestContext.getCurrentInstance().update("frmAfiliado:panelAfiliado");
        generarMensajes();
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
            getObjeto().getAsegAfiliado().setAfiliacionUbicacion(ubicacionesFiltradas.get(0));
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

    public void consultarSedesMunicipios() {
        if (objeto.getUbicacion() != null) {
            for (Ubicacion ubi : ubicaciones) {
                if (objeto.getUbicacion().getId().intValue() == ubi.getId().intValue()) {
                    objeto.getUbicacion().setUbicacionPadre(ubi.getUbicacionPadre());
                    break;
                }
            }
            try {
                this.setListCntPrestadorSedes(getPortabilidadServicio().listarSedesPorMunicipio(objeto.getUbicacion().getUbicacionPadre().getPrefijo() + objeto.getUbicacion().getPrefijo()));
            } catch (Exception ex) {
                addError(ex.getMessage());
            }
        }
    }

    public void funcionCancelar() {
        if (getObjeto().getEstadoPortabilidad() == AsegPortabilidad.ESTADO_CANCELADA_USUARIO) {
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

    public void generarCertificado(int _id) {

    }

    private void procesoFinal() {
        switch (getAccion()) {
            case Url.ACCION_VER:
            case Url.ACCION_CREAR:
            case Url.ACCION_EDITAR:
                crearLog(getObjeto().toString());
                break;
            case Url.ACCION_GUARDAR:
            case Url.ACCION_MODIFICAR:
            case Url.ACCION_BORRAR:
                crearLog(getObjeto().toString());
                RequestContext.getCurrentInstance().update("frmPortabilidad");
                break;
            case Url.ACCION_LISTAR:
                crearLog(getObjeto().toString());
                break;
        }
        generarMensajes();
    }

//    private void carga() {
//        //Tipo
//        setHashTipoPortabilidad(new LinkedHashMap());
//        getHashTipoPortabilidad().put(1, "Ocasional");
//        getHashTipoPortabilidad().put(2, "Temporal");
//        getHashTipoPortabilidad().put(3, "Permanente");
//        //Origen
//        setHashOrigenPortabilidad(new LinkedHashMap());
//        getHashOrigenPortabilidad().put(1, "Correo Electrónico");
//        getHashOrigenPortabilidad().put(2, "Telefónica");
//        getHashOrigenPortabilidad().put(3, "Página Web");
//        getHashOrigenPortabilidad().put(4, "Solicitud Personal");
//        //Estado
//        getHashEstadoPortabilidad().put(1, "En Trámite");
//        getHashEstadoPortabilidad().put(2, "Aprobada");
//        getHashEstadoPortabilidad().put(3, "Rechazada");
//        getHashEstadoPortabilidad().put(4, "Cancelada x Usuario");
//        getHashEstadoPortabilidad().put(5, "Finalizada");
//    }
}
