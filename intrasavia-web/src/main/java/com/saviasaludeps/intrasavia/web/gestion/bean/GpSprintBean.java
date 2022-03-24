/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.GpSprint;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.web.gestion.servicio.GpSprintServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author sgiraldov
 */
@ManagedBean
@ViewScoped
public class GpSprintBean extends Url {
    
    private GpSprintServicioIface gpSprintServicio;
    private GpSprint objeto;
    private List<GpSprint> registros;
    private LazyDataModel<GpSprint> lazyGpSprint;
    
    //Variables para solicitudes
    private ParamConsulta paramConsulta2;
    private List<Solicitud> listaSolicitudes;
    private LazyDataModel<Solicitud> lazySolicitudes;
    private Solicitud solicitud;
    
    public GpSprintBean() {
        this.objeto = new GpSprint();
        Modulo mod = super.validarModulo(Modulo.ID_SPRINT);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyGpSprint = new LazyDataModel<GpSprint>() {
                private List<GpSprint> sprints;

                @Override
                public List<GpSprint> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    sprints = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return sprints;
                }

                @Override
                public Object getRowKey(GpSprint sprint) {
                    return sprint.getId();
                }

                @Override
                public GpSprint getRowData(String springId) {
                    Integer id = Integer.valueOf(springId);
                    for (GpSprint sprint : sprints) {
                        if (id.equals(sprint.getId())) {
                            return sprint;
                        }
                    }
                    return null;
                }
            };
            //Solicitudes
            lazySolicitudes = new LazyDataModel<Solicitud>() {
                private List<Solicitud> solicitudes;

                @Override
                public List<Solicitud> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    setParamConsulta2(new ParamConsulta());
                    getParamConsulta2().setPrimerRegistro(primerRegistro);
                    getParamConsulta2().setRegistrosPagina(registrosPagina);
                    getParamConsulta2().setOrden(orden);
                    getParamConsulta2().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta2().setFiltros(filtros);
                    refrescarSolicitudes();
                    solicitudes = getListaSolicitudes();
                    setRowCount(getParamConsulta2().getCantidadRegistros());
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
        this.gpSprintServicio.cargaInial(this);
    }

    public GpSprintServicioIface getGpSprintServicio() {
        return gpSprintServicio;
    }

    public void setGpSprintServicio(GpSprintServicioIface gpSprintServicio) {
        this.gpSprintServicio = gpSprintServicio;
    }

    public GpSprint getObjeto() {
        return objeto;
    }

    public void setObjeto(GpSprint objeto) {
        this.objeto = objeto;
    }

    public List<GpSprint> getRegistros() {
        return registros;
    }

    public void setRegistros(List<GpSprint> registros) {
        this.registros = registros;
    }

    public LazyDataModel<GpSprint> getLazyGpSprint() {
        return lazyGpSprint;
    }

    public void setLazyGpSprint(LazyDataModel<GpSprint> lazyGpSprint) {
        this.lazyGpSprint = lazyGpSprint;
    }

    public ParamConsulta getParamConsulta2() {
        return paramConsulta2;
    }

    public void setParamConsulta2(ParamConsulta paramConsulta2) {
        this.paramConsulta2 = paramConsulta2;
    }

    public List<Solicitud> getListaSolicitudes() {
        return listaSolicitudes;
    }

    public void setListaSolicitudes(List<Solicitud> listaSolicitudes) {
        this.listaSolicitudes = listaSolicitudes;
    }

    public LazyDataModel<Solicitud> getLazySolicitudes() {
        return lazySolicitudes;
    }

    public void setLazySolicitudes(LazyDataModel<Solicitud> lazySolicitudes) {
        this.lazySolicitudes = lazySolicitudes;
    }

    public Solicitud getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(Solicitud solicitud) {
        this.solicitud = solicitud;
    }
    
    
    
    
    public void refrescar() {
        super.setAccion(ACCION_LISTAR);
        getGpSprintServicio().Accion(this);
        procesoFinal();
    }
    
    public void crear() {
        super.setAccion(ACCION_CREAR);
        getGpSprintServicio().Accion(this);
        procesoFinal();
    }
    
    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getGpSprintServicio().Accion(this);
        procesoFinal();        
    }
    
    public void ver(int id) {
        setObjeto(new GpSprint(id));
        super.setAccion(ACCION_VER);
        getGpSprintServicio().Accion(this);
        procesoFinal();
    }
    
    public void editar(int id) {
        setObjeto(new GpSprint(id));
        super.setAccion(ACCION_EDITAR);
        getGpSprintServicio().Accion(this);
        procesoFinal();
    }
    
    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getGpSprintServicio().Accion(this);
        procesoFinal();        
    }
    
    public void borrar(int id) {
        setObjeto(new GpSprint(id));
        super.setAccion(ACCION_BORRAR);
        getGpSprintServicio().Accion(this);
        procesoFinal();
    }
    
    public void consultarSolicitudes() {
        //RequestContext.getCurrentInstance().update("frmSolicitudLista");
        RequestContext.getCurrentInstance().execute("PF('dialogoSolicitudLista').show()");
    }
    
    public void refrescarSolicitudes() {
        getGpSprintServicio().listarSolicitudes(this);
    }
    
    public void onRowSelectSolicitud(SelectEvent event) {
        Solicitud soliciud = (Solicitud) event.getObject();
        if (solicitud.getGpSprintId() == null) {
            if (getObjeto().getGpSolicitudesList() == null) {
                getObjeto().setGpSolicitudesList(new ArrayList());
            }
            getObjeto().getGpSolicitudesList().add(soliciud);
            RequestContext.getCurrentInstance().update("frmCrear:pCrearSprintSolicitudes");
            RequestContext.getCurrentInstance().update("frmEditar:pEditarSprintSolicitudes");
            RequestContext.getCurrentInstance().execute("PF('dialogoSolicitudLista').hide()");
        } else {
            addError("Esa solicitud ya tiene un sprint asignado");
            generarMensajes();
        } 
    }
    
    public void borrarSolicitud(int idSolicitud) {
        List<Solicitud> newList = new ArrayList<>();
        getObjeto().getGpSolicitudesList().forEach((sol) -> {
            if (sol.getId().equals(idSolicitud)) {
                if (sol.getGpSprintId() != null) {
                    setSolicitud(sol);
                    getGpSprintServicio().eliminarSolicitud(this);
                }
            } else {
                newList.add(sol);
            }
        });
        if(!isError()) {
            getObjeto().setGpSolicitudesList(newList);
            RequestContext.getCurrentInstance().update("frmCrear:pCrearSprintSolicitudes");
            RequestContext.getCurrentInstance().update("frmEditar:pEditarSprintSolicitudes");
        } else {
            generarMensajes();
        }
        
    }
    
    private void procesoFinal() {
        if (!super.isError()) {
            //crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_CREAR:
                    RequestContext.getCurrentInstance().update("frmCrear");
                    RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
                    break;
                case Url.ACCION_GUARDAR:
                    RequestContext.getCurrentInstance().update("frmSprints");
                    RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide()");
                    break;
                case Url.ACCION_EDITAR:
                    RequestContext.getCurrentInstance().update("frmEditar");
                    RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
                    break;
                case Url.ACCION_MODIFICAR:
                    RequestContext.getCurrentInstance().update("frmSprints");
                    RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide()");
                    break;
                case Url.ACCION_VER:
                    RequestContext.getCurrentInstance().update("frmVer");
                    RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
                    break;
                case Url.ACCION_BORRAR:
                    RequestContext.getCurrentInstance().update("frmSprints");
                    break;
                case Url.ACCION_LISTAR:
                    RequestContext.getCurrentInstance().update("frmSprints");
                    break;
                case Url.ACCION_ADICIONAL_2:
                    RequestContext.getCurrentInstance().update("frmSprints");
                    break;
            }
        } else {
            if (getAccion() == Url.ACCION_LISTAR) {
                RequestContext.getCurrentInstance().update("frmSprints");
            }
        }
        generarMensajes();
    }
    
    
    
}
