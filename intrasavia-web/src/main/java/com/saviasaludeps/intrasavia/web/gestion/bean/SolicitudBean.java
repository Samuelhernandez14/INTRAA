/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import com.saviasaludeps.intrasavia.web.gestion.servicio.SolicitudServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import org.primefaces.event.ReorderEvent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class SolicitudBean extends Url {

    private SolicitudServicioIface solicitudServicio;
    private Solicitud objeto;
    private List<Solicitud> registros;
    private LazyDataModel<Solicitud> lazySolicitud;
    
    private List<Sistema> listaSistemas;
    private HashMap<Integer, Sistema> hashSistemas;
    private final static Map<String, Integer> listaTiposSolicitud;
    private final static Map<String, Integer> listaPrioridades;

    private List<Maestro> listaTipoEstadoSolicitud;
    private HashMap<Integer, Maestro> hashTipoEstadoSolicitud;
    
    private List<Maestro> listaTipoEstadoSolicitudEdicion;

    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;
    
    static {
        listaTiposSolicitud = Solicitud.getTipos();
        listaPrioridades = Solicitud.getPrioridades();
    }
 
    public SolicitudBean() {
        this.objeto = new Solicitud();
        Modulo mod = super.validarModulo(Modulo.ID_SOLICITUDES);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            Integer idPersona = null;
            if (super.getConexion().getUsuario().getPersona() != null) {
                idPersona = super.getConexion().getUsuario().getPersona().getId();
            }
            if (super.isAccionAdicional1()) {
                super.getParamConsulta().setParametroConsulta1(null);
            } else {
                super.getParamConsulta().setParametroConsulta1(idPersona);
            }
            super.getParamConsulta().setParametroConsulta2(idPersona);
            
            lazySolicitud = new LazyDataModel<Solicitud>() {

                private List<Solicitud> solicitudes;

                @Override
                public List<Solicitud> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    solicitudes = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return solicitudes;
                }

                @Override
                public Object getRowKey(Solicitud solicitud) {
                    return solicitud.getId();
                }

                @Override
                public Solicitud getRowData(String solicitudId) {
                    Integer id = Integer.valueOf(solicitudId);
                    for (Solicitud solicitud : solicitudes) {
                        if (id.equals(solicitud.getId())) {
                            return solicitud;
                        }
                    }
                    return null;
                }

            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getSolicitudServicio().cargaInial(this);
    }

    public Solicitud getObjeto() {
        return objeto;
    }

    public void setObjeto(Solicitud objeto) {
        this.objeto = objeto;
    }

    public List<Solicitud> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Solicitud> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Solicitud> getLazyProyecto() {
        return lazySolicitud;
    }

    public void setLazySolicitud(LazyDataModel<Solicitud> lazySolicitud) {
        this.lazySolicitud = lazySolicitud;
    }

    public List<Sistema> getListaSistemas() {
        return listaSistemas;
    }

    public void setListaSistemas(List<Sistema> listaSistemas) {
        this.listaSistemas = listaSistemas;
    }

    public HashMap<Integer, Sistema> getHashSistemas() {
        return hashSistemas;
    }

    public void setHashSistemas(HashMap<Integer, Sistema> hashSistemas) {
        this.hashSistemas = hashSistemas;
    }
  
    public List<Persona> getListaPersonas() {
        return listaPersonas;
    }

    public void setListaPersonas(List<Persona> listaPersonas) {
        this.listaPersonas = listaPersonas;
    }

    public HashMap<Integer, Persona> getHashPersonas() {
        return hashPersonas;
    }

    public void setHashPersonas(HashMap<Integer, Persona> hashPersonas) {
        this.hashPersonas = hashPersonas;
    }

    public SolicitudServicioIface getSolicitudServicio() {
        return solicitudServicio;
    }

    public void setSolicitudServicio(SolicitudServicioIface solicitudServicio) {
        this.solicitudServicio = solicitudServicio;
    }

    
    public  Map<String, Integer> getListaTiposSolicitud() {
        return listaTiposSolicitud;
    }

    public List<Maestro> getListaTipoEstadoSolicitud() {
        return listaTipoEstadoSolicitud;
    }

    public void setListaTipoEstadoSolicitud(List<Maestro> listaTipoEstadoSolicitud) {
        this.listaTipoEstadoSolicitud = listaTipoEstadoSolicitud;
    }

    public List<Maestro> getListaTipoEstadoSolicitudEdicion() {
        return listaTipoEstadoSolicitudEdicion;
    }

    public void setListaTipoEstadoSolicitudEdicion(List<Maestro> listaTipoEstadoSolicitudEdicion) {
        this.listaTipoEstadoSolicitudEdicion = listaTipoEstadoSolicitudEdicion;
    }

    public HashMap<Integer, Maestro> getHashTipoEstadoSolicitud() {
        return hashTipoEstadoSolicitud;
    }

    public void setHashTipoEstadoSolicitud(HashMap<Integer, Maestro> hashTipoEstadoSolicitud) {
        this.hashTipoEstadoSolicitud = hashTipoEstadoSolicitud;
    }

    public String getTipoEstadoSolicitud(int id) {
        try {
            return hashTipoEstadoSolicitud.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }
    
    public String getNombreSistema(int id) {
        try {
            return hashSistemas.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }
    
    public Map<String, Integer> getListaPrioridades() {
        return listaPrioridades;
    }

    
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getSolicitudServicio().Accion(this);
        procesoFinal();
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getSolicitudServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getSolicitudServicio().Accion(this);

        Integer idPersona = this.getConexion().getUsuario().getPersona() != null
                ? this.getConexion().getUsuario().getPersona().getId() : 0;
        
        if (idPersona  > 0) {
            getObjeto().setPersonaSolicitante(getHashPersonas().get(idPersona));
        }
    
        if ( this.getConexion().getUsuario().getPersona() != null && 
             this.getConexion().getUsuario().getPersona().getArea() != null && 
             this.getConexion().getUsuario().getPersona().getArea().getPersona() != null
                ) {
            Integer idPersonaDirectivoArea =  this.getConexion().getUsuario().getPersona().getArea().getPersona().getId();
            getObjeto().setPersonaDirectivo(getHashPersonas().get(idPersonaDirectivoArea));
        }
        
         
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getSolicitudServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getSolicitudServicio().Accion(this);
      
        if (getObjeto().getPersonaSolicitante() != null) {
            getObjeto().setPersonaSolicitante(getHashPersonas().get(getObjeto().getPersonaSolicitante().getId()));
        }

        if (getObjeto().getPersonaDirectivo() != null) {
            getObjeto().setPersonaDirectivo(getHashPersonas().get(getObjeto().getPersonaDirectivo().getId()));
        }

        if (getObjeto().getPersonaSistema() != null) {
            getObjeto().setPersonaSistema(getHashPersonas().get(getObjeto().getPersonaSistema().getId()));
        }

        if (getObjeto().getPersonaAsignada() != null) {
            getObjeto().setPersonaAsignada(getHashPersonas().get(getObjeto().getPersonaAsignada().getId()));
        }
        
        if (getObjeto().getSistemas() != null) {
            getObjeto().setSistemas(getHashSistemas().get(getObjeto().getSistemas().getId()));
        }
        
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getSolicitudServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }
    
    public void modificarEstado() {
        super.setAccion(ACCION_MODIFICAR);
        getSolicitudServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoActualizarEstado').hide();");
        }
        procesoFinal();
    }

    
    public void verSolicitarAutorizar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getSolicitudServicio().Accion(this);
    
        RequestContext.getCurrentInstance().update("frmActualizarEstado:panelActualizarEstado");
        RequestContext.getCurrentInstance().reset("frmActualizarEstado:panelActualizarEstado");
        RequestContext.getCurrentInstance().execute("PF('dialogoActualizarEstado').show()");
        procesoFinal();
    }
     
     
    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getSolicitudServicio().Accion(this);
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    RequestContext.getCurrentInstance().update("frmSolicitudes");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }
        }
        generarMensajes();
    }
    
    public boolean habilitarEdicionPersona(){
       return !this.isAccionAdicional3();
    }
    
    public boolean habilitarEdicionEstado(){
       return !this.isAccionAdicional2();
    }
    
    public void onRowReorder(ReorderEvent event) {

        Solicitud solicitudMovida = registros.get(event.getFromIndex());
        Solicitud solicitudCambiada = registros.get(event.getToIndex());
        String sistemaId = (String) getParamConsulta().getFiltros().get("sistemas.id");
        
        if (sistemaId == null || sistemaId == "") {
            this.addError("Para cambiar el orden el filtro sistema debe ser utilizado.");
            generarMensajes();
            RequestContext.getCurrentInstance().update("frmSolicitudes");
        } else {
            if (solicitudMovida != null && solicitudCambiada != null) {
                int ordeSolicitudMovida = solicitudMovida.getOrden();
                int ordeSolicitudCambiada = solicitudCambiada.getOrden();

                if (Objects.equals(ordeSolicitudMovida, Solicitud.ORDENAMIENTO_FINAL)
                        || Objects.equals(ordeSolicitudCambiada, Solicitud.ORDENAMIENTO_FINAL)) {
                    this.addError("El reordenamiento no aplicará con solicitudes terminadas");
                    generarMensajes();
                } else {
                    solicitudMovida.setOrden(ordeSolicitudCambiada);
                    this.setObjeto(solicitudMovida);
                    super.setAccion(ACCION_ADICIONAL_3);
                    getSolicitudServicio().Accion(this);
                    solicitudCambiada.setOrden(ordeSolicitudMovida);
                    this.setObjeto(solicitudCambiada);
                    super.setAccion(ACCION_ADICIONAL_3);
                    getSolicitudServicio().Accion(this);
                }
             
            }
        }
        RequestContext.getCurrentInstance().update("frmSolicitudes");
    }
    
    public void autoCompletarResponsableSistema() {
        Integer idPersonaAsignada = this.getObjeto().getSistemas().getPersona() != null &&
                                    this.getObjeto().getSistemas().getPersona().getId() != null ?
                                    this.getObjeto().getSistemas().getPersona().getId() : null ;
        if (idPersonaAsignada != null) {
            getObjeto().setPersonaAsignada(getHashPersonas().get(idPersonaAsignada));
            getObjeto().setPersonaSistema(getHashPersonas().get(idPersonaAsignada));
        } else {
            getObjeto().setPersonaAsignada(new Persona());
            getObjeto().setPersonaSistema(new Persona());
        }
    }
    
    public void autoCompletarJefeSistema() {
        Integer idPersonaAsignada = (getObjeto().getPersonaSolicitante() != null &&
                                    getObjeto().getPersonaSolicitante().getArea() != null &&   
                                    getObjeto().getPersonaSolicitante().getArea().getPersona() != null)?
                                    getObjeto().getPersonaSolicitante().getArea().getPersona().getId() : null;
                getObjeto().getPersonaSolicitante().getArea().getPersona().getId();
        if (idPersonaAsignada != null) {
            getObjeto().setPersonaDirectivo(getHashPersonas().get(idPersonaAsignada));
        }else{
            getObjeto().setPersonaDirectivo(null);
        }
    }

}
