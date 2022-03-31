/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.GpSprint;
import com.saviasaludeps.intrasavia.dominio.gestion.SolicitudAdjunto;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.dominio.gestion.SolicitudHistorico;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import com.saviasaludeps.intrasavia.web.gestion.servicio.SolicitudServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.PropApl;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import org.primefaces.context.RequestContext;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.ReorderEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.primefaces.model.UploadedFile;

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
    private List<Persona> listaPersonasJefes;
    private List<Persona> listaPersonasSistema;
    private HashMap<Integer, Persona> hashPersonas;
    private HashMap<Integer, Persona> hashPersonasJefes;
    private HashMap<Integer, Persona> hashPersonasSistema;
    private SolicitudAdjunto adjunto;
    private List<SolicitudAdjunto> listaAdjuntos;
    public final static int ESTADO_MAE_AUTORIZADO = 128;
    public final static int ESTADO_MAE_CANCELADO = 418;

    //Variables para sprint
    private ParamConsulta paramConsulta2;
    private List<GpSprint> listaSprints;
    private LazyDataModel<GpSprint> lazySprints;
    private List<GpSprint> sprints;
    private SolicitudHistorico objetoHistorico;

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
            //Sprints
            lazySprints = new LazyDataModel<GpSprint>() {
                private List<GpSprint> sprints;

                @Override
                public List<GpSprint> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    setParamConsulta2(new ParamConsulta());
                    getParamConsulta2().setPrimerRegistro(primerRegistro);
                    getParamConsulta2().setRegistrosPagina(registrosPagina);
                    getParamConsulta2().setOrden(orden);
                    getParamConsulta2().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta2().setFiltros(filtros);
                    refrescarSprints();
                    sprints = getListaSprints();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return sprints;
                }

                @Override
                public Object getRowKey(GpSprint sprint) {
                    return sprint.getId();
                }

                @Override
                public GpSprint getRowData(String sprintId) {
                    Integer id = Integer.valueOf(sprintId);
                    for (GpSprint sprint : sprints) {
                        if (id.equals(sprint.getId())) {
                            return sprint;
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

    public Map<String, Integer> getListaTiposSolicitud() {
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
        RequestContext.getCurrentInstance().update("frmVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        super.setDoAccion(ACCION_CREAR);
        getSolicitudServicio().Accion(this);
        setListaAdjuntos(new ArrayList());
        if (!isError()) {
            RequestContext.getCurrentInstance().reset("frmCrear");
            RequestContext.getCurrentInstance().update("frmCrear");
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        }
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
        setListaAdjuntos(new ArrayList());
        getSolicitudServicio().Accion(this);
        if (!isError()) {
            RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
            RequestContext.getCurrentInstance().update("frmEditar");
            //RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
            //RequestContext.getCurrentInstance().update("frmEditar:pAdjuntos");
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        }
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

    public void gestionar(int _id) {
        getObjeto().setId(_id);
        setListaAdjuntos(new ArrayList());
        super.setAccion(ACCION_ADICIONAL_3);
        super.setDoAccion(ACCION_CREAR);
        getSolicitudServicio().Accion(this);
        /*if (getObjeto().getPersonaSolicitante() != null) {
            getObjeto().setPersonaSolicitante(getHashPersonas().get(getObjeto().getPersonaSolicitante().getId()));
        }
        if (getObjeto().getPersonaDirectivo() != null) {
            getObjeto().setPersonaDirectivo(getHashPersonasJefes().get(getObjeto().getPersonaDirectivo().getId()));
        }
        if (getObjeto().getSistemas() != null) {
            getObjeto().setSistemas(getHashSistemas().get(getObjeto().getSistemas().getId()));
        }*/
        RequestContext.getCurrentInstance().reset("frmGestionar");
        RequestContext.getCurrentInstance().update("frmGestionar");
        RequestContext.getCurrentInstance().execute("PF('dialogoGestionar').show()");
        procesoFinal();
    }

    public void guardarGestion() {
        super.setAccion(ACCION_ADICIONAL_3);
        super.setDoAccion(ACCION_GUARDAR);
        getSolicitudServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoGestionar').hide();");
            RequestContext.getCurrentInstance().update("frmSolicitudes");
        }
        procesoFinal();
    }

    public void autorizar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_CREAR);
        setListaAdjuntos(new ArrayList());
        getSolicitudServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmAutorizar");
        RequestContext.getCurrentInstance().reset("frmAutorizar:panelAutorizar");
        RequestContext.getCurrentInstance().execute("PF('dialogoAutorizar').show()");
        procesoFinal();
    }

    public void guardarAutorizacion(int estado) {
        if (estado == 1) {
            this.objeto.setMaeEstado(ESTADO_MAE_AUTORIZADO);
            this.objeto.setPersonaAsignada(this.objeto.getPersonaSistema());
        } else {
            this.objeto.setMaeEstado(ESTADO_MAE_CANCELADO);
            this.objeto.setPersonaAsignada(this.objeto.getPersonaSolicitante());
        }
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_GUARDAR);
        getSolicitudServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoAutorizar').hide();");
        }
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
                    RequestContext.getCurrentInstance().update("frmSolicitudes");
                case Url.ACCION_MODIFICAR:
                    break;
                case Url.ACCION_BORRAR:
                    RequestContext.getCurrentInstance().update("frmSolicitudes");
                    break;
                case Url.ACCION_LISTAR:
                    break;
                case Url.ACCION_ADICIONAL_2:
                    RequestContext.getCurrentInstance().update("frmSolicitudes");
                    break;
            }
        } else {
            if (getAccion() == Url.ACCION_LISTAR) {
                RequestContext.getCurrentInstance().update("frmSolicitudes");
            }
        }
        generarMensajes();
    }

    public boolean habilitarEdicionPersona() {
        return !this.isAccionAdicional3();
    }

    public boolean habilitarEdicionEstado() {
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
//                    super.setAccion(ACCION_ADICIONAL_3);
//                    super.setDoAccion(ACCION_ADICIONAL_3);
//                    getSolicitudServicio().Accion(this);
                    getSolicitudServicio().modificarOrdenamiento(this);
                    solicitudCambiada.setOrden(ordeSolicitudMovida);
                    this.setObjeto(solicitudCambiada);
                    super.setAccion(ACCION_ADICIONAL_3);
                    getSolicitudServicio().Accion(this);
                }
            }
        }
        RequestContext.getCurrentInstance().update("frmSolicitudes");
    }

    public void ajaxResponsableSistema() {
        Persona personaResponsable = getObjeto().getSistemas().getPersona();
        getObjeto().setPersonaSistema(personaResponsable);
    }

    public void autoCompletarResponsableSistema() {
        try {
            //        super.setAccion(ACCION_CREAR);
//        super.setDoAccion(ACCION_ADICIONAL_1);
//        getSolicitudServicio().Accion(this);
//            getSolicitudServicio().autoCompletarPersonaAsignada(this);
        } catch (Exception ex) {

        }
    }

    public void autoCompletarAsignadoSistema() {
//        super.setAccion(ACCION_CREAR);
//        super.setDoAccion(ACCION_ADICIONAL_2);
//        getSolicitudServicio().Accion(this);
        getSolicitudServicio().autoCompletarPersonaSistema(this);
        objeto.setPersonaAsignada(getHashPersonas().get(objeto.getPersonaAsignada()));
    }

    public LazyDataModel<Solicitud> getLazySolicitud() {
        return lazySolicitud;
    }

    public boolean isAccionAutorizar(int idPersonaDirectivo, int estado) {
        //SI tengo permiso adicional 2, soy directivo y solicitud en estado creada
        //O tengo permiso adicional 1 (Vero todos) y soliciotud en estado creada        
//        return (isAccionAdicional2() && idPersonaDirectivo == getConexion().getUsuario().getPersona().getId() && estado == Solicitud.ESTADO_MAE_CREADO) 
//                || (isAccionAdicional1() && estado == Solicitud.ESTADO_MAE_CREADO);
        return estado == Solicitud.ESTADO_MAE_CREADO && ((isAccionAdicional2() && idPersonaDirectivo == getConexion().getUsuario().getPersona().getId())
                || (isAccionAdicional1()));

    }

    public boolean isAccionGestionar(int idPersonaAsignada, int idPersonaSistema, int estado) {
        return (isAccionAdicional3()
                && (idPersonaAsignada == getConexion().getUsuario().getPersona().getId() || idPersonaSistema == getConexion().getUsuario().getPersona().getId())
                && (estado == Solicitud.ESTADO_MAE_AUTORIZADO )) //|| estado == Solicitud.ESTADO_MAE_PRIORIZADO || estado == Solicitud.ESTADO_MAE_TERMINADO))
                || (isAccionAdicional1() && estado == Solicitud.ESTADO_MAE_CREADO);
    }

    public List<Persona> getListaPersonasJefes() {
        return listaPersonasJefes;
    }

    public void setListaPersonasJefes(List<Persona> listaPersonasJefes) {
        this.listaPersonasJefes = listaPersonasJefes;
    }

    public HashMap<Integer, Persona> getHashPersonasJefes() {
        return hashPersonasJefes;
    }

    public void setHashPersonasJefes(HashMap<Integer, Persona> hashPersonasJefes) {
        this.hashPersonasJefes = hashPersonasJefes;
    }

    public HashMap<Integer, Persona> getHashPersonasSistema() {
        return hashPersonasSistema;
    }

    public void setHashPersonasSistema(HashMap<Integer, Persona> hashPersonasSistema) {
        this.hashPersonasSistema = hashPersonasSistema;
    }

    public List<Persona> getListaPersonasSistema() {
        return listaPersonasSistema;
    }

    public void setListaPersonasSistema(List<Persona> listaPersonasSistema) {
        this.listaPersonasSistema = listaPersonasSistema;
    }

    public SolicitudAdjunto getAdjunto() {
        return adjunto;
    }

    public void setAdjunto(SolicitudAdjunto adjunto) {
        this.adjunto = adjunto;
    }

    public List<SolicitudAdjunto> getListaAdjuntos() {
        return listaAdjuntos;
    }

    public void setListaAdjuntos(List<SolicitudAdjunto> listaAdjuntos) {
        this.listaAdjuntos = listaAdjuntos;
    }

    public ParamConsulta getParamConsulta2() {
        return paramConsulta2;
    }

    public void setParamConsulta2(ParamConsulta paramConsulta2) {
        this.paramConsulta2 = paramConsulta2;
    }

    public List<GpSprint> getListaSprints() {
        return listaSprints;
    }

    public void setListaSprints(List<GpSprint> listaSprints) {
        this.listaSprints = listaSprints;
    }

    public LazyDataModel<GpSprint> getLazySprints() {
        return lazySprints;
    }

    public void setLazySprints(LazyDataModel<GpSprint> lazySprints) {
        this.lazySprints = lazySprints;
    }

    public List<GpSprint> getSprints() {
        return sprints;
    }

    public void setSprints(List<GpSprint> sprints) {
        this.sprints = sprints;
    }

    public SolicitudHistorico getObjetoHistorico() {
        return objetoHistorico;
    }

    public void setObjetoHistorico(SolicitudHistorico objetoHistorico) {
        this.objetoHistorico = objetoHistorico;
    }

    /*----------------------
    --------ADJUNTOS--------
    ------------------------*/
    public void adicionarAdjunto(FileUploadEvent event) throws IOException {
        String ruta = PropApl.getInstance().get(PropApl.RUTA_ADJUNTOS_GESTION);
        UploadedFile archivoCarga = event.getFile();
        String nombre = archivoCarga.getFileName();
        InputStream inputStream = archivoCarga.getInputstream();
        int idInsertar = 1;
        for (SolicitudAdjunto adj : listaAdjuntos) {
            if (adj.getIdInsertar() != null && adj.getIdInsertar() >= idInsertar) {
                idInsertar = adj.getIdInsertar() + 1;
            }
        }
        SolicitudAdjunto adj = new SolicitudAdjunto(nombre, ruta, inputStream);
        auditoriaGuardar(adj);
        adj.setIdInsertar(idInsertar);
        listaAdjuntos.add(adj);
    }

    public void retirarAdjunto(int id) {
        if (id != 0) {
            for (int i = 0; i < listaAdjuntos.size(); i++) {
                SolicitudAdjunto adj = listaAdjuntos.get(i);
                if (adj.getIdInsertar() != null && adj.getIdInsertar() == id) {
                    listaAdjuntos.remove(i);
                    break;
                }
            }
        }
        RequestContext.getCurrentInstance().update("frmCrear:tablaAdjuntos");
        RequestContext.getCurrentInstance().update("frmEditar:tablaAdjuntos");
        RequestContext.getCurrentInstance().update("frmGestionar:tablaAdjuntos");
    }

    public void borrarAdjunto(int id) {
        for (int i = 0; i < listaAdjuntos.size(); i++) {
            SolicitudAdjunto adj = listaAdjuntos.get(i);
            if (adj.getId() != null && adj.getId() == id) {
                listaAdjuntos.remove(i);
                break;
            }
        }
        RequestContext.getCurrentInstance().update("frmCrear:tablaAdjuntos");
        RequestContext.getCurrentInstance().update("frmEditar:tablaAdjuntos");
        RequestContext.getCurrentInstance().update("frmGestionar:tablaAdjuntos");
    }

    public void descargarAdjunto(SolicitudAdjunto adj) {
        String rutaCompleta = adj.getRuta() + adj.getArchivo();
        try {
            File file = new File(rutaCompleta);
            byte[] exportContent = new byte[(int) file.length()];
            FileInputStream fis = new FileInputStream(file);
            fis.read(exportContent);
            int i = rutaCompleta.lastIndexOf(".");
            String ext = rutaCompleta.substring(i, rutaCompleta.length());
            FacesContext fc = FacesContext.getCurrentInstance();
            ExternalContext ec = fc.getExternalContext();
            ec.responseReset();
            ec.setResponseContentLength(exportContent.length);
            String attachmentName = "attachment; filename=\"" + adj.getNombre() + "\"";
            ec.setResponseHeader("Content-Disposition", attachmentName);
            if (ext.equalsIgnoreCase(".doc")) {
                ec.setResponseContentType("application/doc");
            } else if (ext.equalsIgnoreCase(".docx")) {
                ec.setResponseContentType("application/docx");
            } else if (ext.equalsIgnoreCase(".xls")) {
                ec.setResponseContentType("application/xls");
            } else if (ext.equalsIgnoreCase(".xlsx")) {
                ec.setResponseContentType("application/xlsx");
            } else if (ext.equalsIgnoreCase(".pdf")) {
                ec.setResponseContentType("application/pdf");
            } else if (ext.equalsIgnoreCase(".jpg")) {
                ec.setResponseContentType("image/jpg");
            } else if (ext.equalsIgnoreCase(".jpeg")) {
                ec.setResponseContentType("image/jpeg");
            } else if (ext.equalsIgnoreCase(".png")) {
                ec.setResponseContentType("image/png");
            } else {
                throw new Exception();
            }
            try (OutputStream output = ec.getResponseOutputStream()) {
                output.write(exportContent);
            }
            fc.responseComplete();
        } catch (Exception e) {
            this.addError("Ocurrio un error al intentar descargar el archivo");
        }
        procesoFinal();
    }

    public String estiloTachado(int estado) {
        if (estado == Persona.ESTADO_MAE_ACTIVO) {
            return "";
        } else {
            return "text-decoration:line-through; color: red;";
        }
    }

    public void ventanaSprints(int id) {
        setObjeto(new Solicitud(id));
        RequestContext.getCurrentInstance().update("frmSprintLista");
        RequestContext.getCurrentInstance().execute("PF('dialogoSprintLista').show()");
    }

    public void refrescarSprints() {
        super.setAccion(ACCION_ADICIONAL_4);
        super.setDoAccion(ACCION_LISTAR);
        getSolicitudServicio().Accion(this);
        generarMensajes();
    }
    
    public void onRowSelectSprint(SelectEvent event) {
        GpSprint sprint = (GpSprint) event.getObject();
        getObjeto().setGpSprintId(sprint);
        super.setAccion(ACCION_ADICIONAL_4);
        super.setDoAccion(ACCION_MODIFICAR);
        getSolicitudServicio().Accion(this);
        if (!isError()) {
            RequestContext.getCurrentInstance().update("frmSolicitudes");
            RequestContext.getCurrentInstance().execute("PF('dialogoSprintLista').hide()");  
        }
        generarMensajes();
              
    }
    
    public String obtenerEstadoSolicitud(int estado) {
        try {
            return getHashTipoEstadoSolicitud().get(estado).getNombre();
        } catch (Exception e) {
            return "";
        }
    }
    
    public boolean validarEstadoSprint(int estado) {
        if (estado == Solicitud.ESTADO_MAE_AUTORIZADO || estado == Solicitud.ESTADO_MAE_PRIORIZADO) {
            return true;
        } else {
            return false;
        }
    }
    
    public void ventanaComentario() {
        SolicitudHistorico historico = new SolicitudHistorico();
        historico.setTipo(SolicitudHistorico.TIPO_HISTORICO_COMENTARIO);
        historico.setMaeEstado(getObjeto().getMaeEstado());
        historico.setPersona(getObjeto().getPersonaAsignada());
        historico.setSolicitud(getObjeto());
        setObjetoHistorico(historico);
        RequestContext.getCurrentInstance().update("frmComentario");
        RequestContext.getCurrentInstance().execute("PF('dialogoComentario').show()");
    }
    
    public void agregarComentario() {
        getObjeto().getListaSolicitudHistoricos().add(getObjetoHistorico());
        RequestContext.getCurrentInstance().update("frmGestionar:pHistorico");
        RequestContext.getCurrentInstance().execute("PF('dialogoComentario').hide()");
    }

}
