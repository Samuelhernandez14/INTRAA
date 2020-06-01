/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegCarga;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.CargaMasivaServicioIface;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.CargaMasivaServicioImpl;
import com.saviasaludeps.intrasavia.web.utilidades.Direccion;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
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
public class CargaMasivaBean extends Url {

    private CargaMasivaServicioIface cargaMasivaServicio;
    private AsegCarga objeto;
    private List<AsegCarga> registros;
    private LazyDataModel<AsegCarga> lazyCargaMasiva;
    private Direccion direccion;

    private HashMap<Integer, Maestro> hashTiposDocumento;
    private List<Maestro> listaTiposDocumento;
    private List<Maestro> listaTiposGenero;
    private HashMap<Integer, Maestro> hashTiposGenero;

    private List<Maestro> listaEstadosAfiliacion;
    private HashMap<Integer, Maestro> hashEstadosAfiliacion;

    private HashMap<Integer, Ubicacion> hashUbicaciones;
    private List<Ubicacion> listaUbicaciones;

    private LinkedHashMap<Integer, String> hashEstadoPortabilidad;
    private LinkedHashMap<Integer, String> hashEstadoPortabilidadInterno;
    private LinkedHashMap<Integer, String> hashOrigenPortabilidad;
    private LinkedHashMap<Integer, String> hashTipoPortabilidad;

    private List<CntPrestadorSede> listaCntPrestadorSedes;

    public final static int IDENTIFICADOR_DEPARTAMENTO_POR_DEFECTO = 2;
    public final static String IDENTIFICADOR_DIVIPOLA_POR_DEFECTO = "05001";
    public final static int IDENTIFICADOR_ESTADO_ACTIVO_AFILIACION = 134;
    public final static String IDENTIFICADOR_REGIMEN_SUBSIDIADO = "1";

    public CargaMasivaBean() {
        this.objeto = new AsegCarga();
        Modulo mod = super.validarModulo(Modulo.ID_ASEGURAMIENTO_CARGA_MASIVA);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            //super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyCargaMasiva = new LazyDataModel<AsegCarga>() {
                private List<AsegCarga> listaCargas;

                @Override
                public List<AsegCarga> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    listaCargas = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return listaCargas;
                }

                @Override
                public Object getRowKey(AsegCarga portabilidad) {
                    return portabilidad.getId();
                }

                @Override
                public AsegCarga getRowData(String portabilidadId) {
                    Integer id = Integer.valueOf(portabilidadId);
                    for (AsegCarga portabilidad : listaCargas) {
                        if (id.equals(portabilidad.getId())) {
                            return portabilidad;
                        }
                    }
                    return null;
                }

            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getCargaMasivaServicio().cargaInicial(this);
        listar();
    }

    public CargaMasivaServicioIface getCargaMasivaServicio() {
        if (cargaMasivaServicio == null) {
            cargaMasivaServicio = new CargaMasivaServicioImpl();
        }
        return cargaMasivaServicio;
    }

    public void setCargaMasivaServicio(CargaMasivaServicioIface cargaMasivaServicio) {
        this.cargaMasivaServicio = cargaMasivaServicio;
    }

    public AsegCarga getObjeto() {
        return objeto;
    }

    public void setObjeto(AsegCarga objeto) {
        this.objeto = objeto;
    }

    public List<AsegCarga> getRegistros() {
        return registros;
    }

    public void setRegistros(List<AsegCarga> registros) {
        this.registros = registros;
    }

    public LazyDataModel<AsegCarga> getLazyCargaMasiva() {
        return lazyCargaMasiva;
    }

    public void setLazyCargaMasiva(LazyDataModel<AsegCarga> lazyCargaMasiva) {
        this.lazyCargaMasiva = lazyCargaMasiva;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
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

    public HashMap<Integer, Maestro> getHashEstadosAfiliacion() {
        return hashEstadosAfiliacion;
    }

    public void setHashEstadosAfiliacion(HashMap<Integer, Maestro> hashEstadosAfiliacion) {
        this.hashEstadosAfiliacion = hashEstadosAfiliacion;
    }

    public HashMap<Integer, Ubicacion> getHashUbicaciones() {
        return hashUbicaciones;
    }

    public void setHashUbicaciones(HashMap<Integer, Ubicacion> hashUbicaciones) {
        this.hashUbicaciones = hashUbicaciones;
    }

    public List<Ubicacion> getListaUbicaciones() {
        return listaUbicaciones;
    }

    public void setListaUbicaciones(List<Ubicacion> listaUbicaciones) {
        this.listaUbicaciones = listaUbicaciones;
    }

    public List<CntPrestadorSede> getListaCntPrestadorSedes() {
        return listaCntPrestadorSedes;
    }

    public void setListaCntPrestadorSedes(List<CntPrestadorSede> listaCntPrestadorSedes) {
        this.listaCntPrestadorSedes = listaCntPrestadorSedes;
    }

    public String getTipoGenero(String id) {
        try {
            return hashTiposGenero.get(Integer.parseInt(id)).getNombre();
        } catch (Exception e) {
            return "";
        }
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
            return hashEstadosAfiliacion.get(id).getNombre();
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
        getCargaMasivaServicio().Accion(this);
    }

    public void ver(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_VER);
        getCargaMasivaServicio().Accion(this);
        /*RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        */
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getCargaMasivaServicio().Accion(this);
        /*
        RequestContext.getCurrentInstance().reset("frmAfiliado:panelAfiliado");
        RequestContext.getCurrentInstance().reset("frmAfiliado:panelAfiliado");
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        */
        procesoFinal();
    }

    public void guardar() {
       
        procesoFinal();
    }

    public void editar(int id) {
        
        procesoFinal();
    }

    public void modificar() {
        procesoFinal();
    }

    public void borrar(int id) {

        procesoFinal();
    }

    public void generarCertificado(int id) {
        procesoFinal();
    }

    public void crearDireccion() {
        direccion = new Direccion();
        RequestContext.getCurrentInstance().update("frmDireccion");
        RequestContext.getCurrentInstance().execute("PF('dialogoDireccion').show()");
    }

    public void retornarDireccion() {
        if (this.getDireccion().getVia().equalsIgnoreCase("SD")) {
            if (getDireccion().getDescripcion().trim().isEmpty()) {
                addError("Descripción: Este campo es obligatorio.");
                generarMensajes();
                return;
            }
        }
        //this.objeto.setDireccion(direccion.getDireccion());
        RequestContext.getCurrentInstance().update("frmCrear:txtDireccion");
        RequestContext.getCurrentInstance().execute("PF('dialogoDireccion').hide()");
    }

    /**
     * Método que retorna el nombre del maestro ORIGEN DE PORTABILIDAD a partir
     * del ID
     *
     * @param id
     * @return
     */
    public String getOrigenPortabilidad(Integer id) {
        try {
            return hashOrigenPortabilidad.get(id);
        } catch (Exception e) {
            return "";
        }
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
                RequestContext.getCurrentInstance().update("frmCargaMasiva");
                break;
            case Url.ACCION_LISTAR:
                crearLog(getObjeto().toString());
                break;
        }
        generarMensajes();
    }
    
    public String getTipoArchivo(int tipo) {
        String descripcion;
        switch(tipo) {
            case 1:
                descripcion = "Afiliados";
            break;
            case 2:
                descripcion = "Novedades de afiliados";
            break;
            default:
                descripcion = "";
            break;
        }
        
        return descripcion;
    }
    
    public String getEstado(int tipo) {
        String descripcion;
        switch(tipo) {
            case 1:
                descripcion = "Pendiente";
            break;
            case 2:
                descripcion = "En proceso";
            break;
            case 3:
                descripcion = "Procesado";
            break;
            case 4:
                descripcion = "Rechazado";
            break;
            default:
                descripcion = "";
            break;
        }
        return descripcion;
    }

}
