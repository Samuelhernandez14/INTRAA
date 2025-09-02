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
import static com.saviasaludeps.intrasavia.dominio.gestion.Solicitud.PRIORIDAD_ALTA;
import static com.saviasaludeps.intrasavia.dominio.gestion.Solicitud.PRIORIDAD_BAJA;
import static com.saviasaludeps.intrasavia.dominio.gestion.Solicitud.PRIORIDAD_MEDIA;
import com.saviasaludeps.intrasavia.web.gestion.servicio.GpSprintServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import org.primefaces.PrimeFaces;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;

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
            setParamConsulta2(new ParamConsulta());
            lazyGpSprint = new LazyDataModel<GpSprint>() {

                private List<GpSprint> sprints;

                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<GpSprint> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    sprints = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return sprints;
                }

                @Override
                public String getRowKey(GpSprint sprint) {
                    return sprint.getId().toString();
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
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta2().getCantidadRegistros();
                }

                @Override
                public List<Solicitud> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsulta2().setPrimerRegistro(primerRegistro);
                    getParamConsulta2().setRegistrosPagina(registrosPagina);
                    getParamConsulta2().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsulta2().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescarSolicitudes();
                    solicitudes = getListaSolicitudes();
                    setRowCount(getParamConsulta2().getCantidadRegistros());
                    return solicitudes;
                }

                @Override
                public String getRowKey(Solicitud solicitud) {
                    return solicitud.getId().toString();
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

    public String getPrioridadStr(Integer prioridad) {
        if (prioridad == null) {
            return "Sin definir";
        }

        switch (prioridad) {
            case 1:
                return "Baja";
            case 2:
                return "Media";
            case 3:
                return "Alta";
            default:
                return "Sin definir";
        }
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
        //PrimeFaces.current().ajax().update("frmSolicitudLista");
        PrimeFaces.current().executeScript("PF('dialogoSolicitudLista').show()");
    }

    public void refrescarSolicitudes() {
        getGpSprintServicio().listarSolicitudes(this);
    }

    public void onRowSelectSolicitud(SelectEvent event) {
        Solicitud soliciud = (Solicitud) event.getObject();
        if (getObjeto().getGpSolicitudesList() == null) {
            getObjeto().setGpSolicitudesList(new ArrayList());
        }
        if (getObjeto().getGpSolicitudesList().contains(soliciud)) {
            mostrarMensaje("INFO", "La solicitud ya se encuentra seleccionada.", FacesMessage.SEVERITY_ERROR);
        } else {
            getObjeto().getGpSolicitudesList().add(soliciud);
        }
        PrimeFaces.current().ajax().update("frmCrear:pCrearSprintSolicitudes");
        PrimeFaces.current().ajax().update("frmEditar:pEditarSprintSolicitudes");
        PrimeFaces.current().executeScript("PF('dialogoSolicitudLista').hide()");
    }

    private void mostrarMensaje(String resumen, String detalle, FacesMessage.Severity severidad) {
        FacesMessage mensaje = new FacesMessage(severidad, resumen, detalle);
        FacesContext.getCurrentInstance().addMessage(null, mensaje);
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
        if (!isError()) {
            getObjeto().setGpSolicitudesList(newList);
            PrimeFaces.current().ajax().update("frmCrear:pCrearSprintSolicitudes");
            PrimeFaces.current().ajax().update("frmEditar:pEditarSprintSolicitudes");
        } else {
            generarMensajes();
        }

    }

    private void procesoFinal() {
        if (!super.isError()) {
            //crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_CREAR:
                    PrimeFaces.current().ajax().update("frmCrear");
                    PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
                    break;
                case Url.ACCION_GUARDAR:
                    PrimeFaces.current().ajax().update("frmSprints");
                    PrimeFaces.current().executeScript("PF('dialogoCrear').hide()");
                    break;
                case Url.ACCION_EDITAR:
                    PrimeFaces.current().ajax().update("frmEditar");
                    PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
                    break;
                case Url.ACCION_MODIFICAR:
                    PrimeFaces.current().ajax().update("frmSprints");
                    PrimeFaces.current().executeScript("PF('dialogoEditar').hide()");
                    break;
                case Url.ACCION_VER:
                    PrimeFaces.current().ajax().update("frmVer");
                    PrimeFaces.current().executeScript("PF('dialogoVer').show()");
                    break;
                case Url.ACCION_BORRAR:
                    PrimeFaces.current().ajax().update("frmSprints");
                    break;
                case Url.ACCION_LISTAR:
                    PrimeFaces.current().ajax().update("frmSprints");
                    break;
                case Url.ACCION_ADICIONAL_2:
                    PrimeFaces.current().ajax().update("frmSprints");
                    break;
            }
        } else {
            if (getAccion() == Url.ACCION_LISTAR) {
                PrimeFaces.current().ajax().update("frmSprints");
            }
        }
        generarMensajes();
    }

}
