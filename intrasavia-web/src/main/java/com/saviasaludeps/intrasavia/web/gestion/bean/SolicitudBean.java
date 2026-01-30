/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.GpSprint;
import com.saviasaludeps.intrasavia.dominio.gestion.SolicitudAdjunto;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.dominio.gestion.SolicitudHistorico;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import com.saviasaludeps.intrasavia.web.gestion.servicio.SolicitudServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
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
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.validator.ValidatorException;
import org.primefaces.PrimeFaces;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.ReorderEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;
import org.primefaces.model.file.UploadedFile;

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
    private List<GnMaestro> listaTipoEstadoSolicitud;
    private HashMap<Integer, GnMaestro> hashTipoEstadoSolicitud;
    private List<GnMaestro> listaTipoEstadoSolicitudEdicion;
    private List<Persona> listaPersonas;
    private List<Persona> listaPersonasJefes;
    private List<Persona> listaPersonasSistema;
    private HashMap<Integer, Persona> hashPersonas;
    private HashMap<Integer, Persona> hashPersonasJefes;
    private HashMap<Integer, Persona> hashPersonasSistema;
    private SolicitudAdjunto adjunto;
    private List<SolicitudAdjunto> listaAdjuntos;
    public final static int ESTADO_MAE_AUTORIZADO = 128;
    public final static int ESTADO_MAE_CANCELADO = 485;

    //Variables para sprint
    private ParamConsulta paramConsulta2;
    private List<GpSprint> listaSprints;
    private LazyDataModel<GpSprint> lazySprints;
    private List<GpSprint> sprints;
    private SolicitudHistorico objetoHistorico;

    private final static int LONGITUD_QUE = 2048;

    private final static int LONGITUD_COMO = 4096;

    private final static int LONGITUD_PROCESOS = 1024;

    static {
        listaTiposSolicitud = Solicitud.getTipos();
        listaPrioridades = Solicitud.getPrioridades();
    }

    public SolicitudBean() {
        this.objeto = new Solicitud();
        getObjeto().setPersonaAsignada(new Persona());
        Modulo mod = super.validarModulo(Modulo.ID_SOLICITUDES);
        setParamConsulta2(new ParamConsulta());
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            Integer idPersona = null;
            lazySolicitud = new LazyDataModel<Solicitud>() {

                private List<Solicitud> solicitudes;

                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<Solicitud> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    solicitudes = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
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
            //Sprints
            lazySprints = new LazyDataModel<GpSprint>() {

                private List<GpSprint> sprints;

                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta2().getCantidadRegistros();
                }

                @Override
                public List<GpSprint> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    setParamConsulta2(new ParamConsulta());
                    getParamConsulta2().setPrimerRegistro(primerRegistro);
                    getParamConsulta2().setRegistrosPagina(registrosPagina);
                    getParamConsulta2().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsulta2().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescarSprints();
                    sprints = getListaSprints();
                    setRowCount(getParamConsulta2().getCantidadRegistros());
                    return sprints;
                }

                @Override
                public String getRowKey(GpSprint sprint) {
                    return sprint.getId().toString();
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
        PrimeFaces.current().ajax().update("frmVer");
        PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        super.setDoAccion(ACCION_CREAR);
        getSolicitudServicio().Accion(this);
        setListaAdjuntos(new ArrayList());
        if (!isError()) {
            PrimeFaces.current().ajax().update("frmCrear");
            PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
        }
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getSolicitudServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        setListaAdjuntos(new ArrayList());
        getSolicitudServicio().Accion(this);
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getSolicitudServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void gestionar(int _id) {
        getObjeto().setId(_id);
        setListaAdjuntos(new ArrayList());
        super.setAccion(ACCION_ADICIONAL_3);
        super.setDoAccion(ACCION_CREAR);
        getSolicitudServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmGestionar");
        PrimeFaces.current().executeScript("PF('dialogoGestionar').show()");
        procesoFinal();
    }

    public void guardarGestion() {
        super.setAccion(ACCION_ADICIONAL_3);
        super.setDoAccion(ACCION_GUARDAR);
        getSolicitudServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoGestionar').hide();");
            PrimeFaces.current().ajax().update("frmSolicitudes");
        }
        procesoFinal();
    }

    public void autorizar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_CREAR);
        setListaAdjuntos(new ArrayList());
        getSolicitudServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmAutorizar");
        PrimeFaces.current().executeScript("PF('dialogoAutorizar').show()");
        procesoFinal();
    }

    public void guardarAutorizacion(int estado) {
        if (estado == 1) {
            if (objeto.getMaeEstado() != ESTADO_MAE_CANCELADO) {
                this.objeto.setMaeEstado(ESTADO_MAE_AUTORIZADO);
                this.objeto.setPersonaAsignada(this.objeto.getPersonaSistema());
            } else {
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_WARN,
                                "No se puede autorizar una solicitud rechazada", ""));
                return;
            }
        } else {
            if (objeto.getMaeEstado() != 128) {
                this.objeto.setMaeEstado(ESTADO_MAE_CANCELADO);
                this.objeto.setPersonaAsignada(this.objeto.getPersonaSolicitante());
            } else {
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_WARN,
                                "No se puede rechazar una solicitud autorizada", ""));
                return;
            }
        }

        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_GUARDAR);
        getSolicitudServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoAutorizar').hide();");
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
            switch (getAccion()) {
                case Url.ACCION_LISTAR:
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                case Url.ACCION_ADICIONAL_2:
                    PrimeFaces.current().ajax().update("frmSolicitudes");
                    break;
                case Url.ACCION_EDITAR:
                    PrimeFaces.current().ajax().update("frmEditar");
                    PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
                    break;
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
            PrimeFaces.current().ajax().update("frmSolicitudes");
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
        PrimeFaces.current().ajax().update("frmSolicitudes");
    }

    public void ajaxResponsableSistema() {
        Persona personaResponsable = getObjeto().getSistemas().getPersona();
        getObjeto().setPersonaSistema(personaResponsable);
    }

    public void autoCompletarResponsableSistema() {
        getSolicitudServicio().autoCompletarPersonaSistema(this);
        objeto.setPersonaSistema(getHashPersonas().get(objeto.getPersonaSistema().getId()));
    }

    public void autoCompletarAsignadoSistema() {
        getSolicitudServicio().autoCompletarPersonaSistema(this);
        objeto.setPersonaAsignada(getHashPersonas().get(objeto.getPersonaAsignada().getId()));
    }

    public boolean isAccionAutorizar(int idPersonaDirectivo, int estado) {
        return estado == Solicitud.ESTADO_MAE_CREADO && ((isAccionAdicional2() && idPersonaDirectivo == getConexion().getUsuario().getPersona().getId())
                || (isAccionAdicional1()));

    }

    public boolean isAccionGestionar(int idPersonaAsignada, int idPersonaSistema, int estado) {
        return (isAccionAdicional3()
                && (idPersonaAsignada == getConexion().getUsuario().getPersona().getId() || idPersonaSistema == getConexion().getUsuario().getPersona().getId())
                && (estado == Solicitud.ESTADO_MAE_AUTORIZADO)) //|| estado == Solicitud.ESTADO_MAE_PRIORIZADO || estado == Solicitud.ESTADO_MAE_TERMINADO))
                || (isAccionAdicional1() && estado == Solicitud.ESTADO_MAE_CREADO);
    }

    public void validarQue(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        String texto = (String) value;
        if (texto != null && texto.length() > LONGITUD_QUE) {
            throw new ValidatorException(
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "El texto excede la longitud máxima de " + LONGITUD_QUE + " caracteres.",
                            null));
        }
    }

    public void validarComo(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        String texto = (String) value;
        if (texto != null && texto.length() > LONGITUD_COMO) {
            throw new ValidatorException(
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "El texto excede la longitud máxima de " + LONGITUD_COMO + " caracteres.",
                            null));
        }
    }

    public void validarProcesos(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        String texto = (String) value;
        if (texto != null && texto.length() > LONGITUD_COMO) {

        }
    }

    // Mensajes de validacion 
    private void mostrarMensaje(String resumen, String detalle, FacesMessage.Severity severidad) {
        FacesMessage mensaje = new FacesMessage(severidad, resumen, detalle);
        FacesContext.getCurrentInstance().addMessage(null, mensaje);
    }


    /*----------------------
    --------ADJUNTOS--------
    ------------------------*/
    public void adicionarAdjunto(FileUploadEvent event) throws IOException {
        UploadedFile archivoCarga = event.getFile();

        if (archivoCarga == null) {
            mostrarMensaje("Error", "No se recibió ningún archivo.", FacesMessage.SEVERITY_ERROR);
            return;
        }

        String nombre = archivoCarga.getFileName();
        String tipo = archivoCarga.getContentType();
        long tamanio = archivoCarga.getSize();

        // Validar tamaño (5MB)
        if (tamanio > 5 * 1024 * 1024) {
            mostrarMensaje("Error", "El archivo excede el tamaño máximo permitido (5MB).", FacesMessage.SEVERITY_ERROR);
            return;
        }

        // Validar tipo de archivo (MIME type)
        if (!tipo.matches("image/(jpeg|png|gif)|application/(pdf|msword|vnd\\.openxmlformats-officedocument\\.wordprocessingml\\.document|vnd\\.ms-excel|vnd\\.openxmlformats-officedocument\\.spreadsheetml\\.sheet)")) {
            mostrarMensaje("Error", "Tipo de archivo no permitido: " + tipo, FacesMessage.SEVERITY_ERROR);
            return;
        }

        // Validar número máximo de archivos (5 en este ejemplo)
        if (listaAdjuntos.size() >= 5) {
            mostrarMensaje("Error", "Se ha alcanzado el número máximo de archivos permitidos (5).", FacesMessage.SEVERITY_ERROR);
            return;
        }

        // Guardar el archivo en memoria (ajusta según tu lógica)
        String ruta = PropApl.getInstance().get(PropApl.RUTA_ADJUNTOS_GESTION);
        InputStream inputStream = archivoCarga.getInputStream();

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

        mostrarMensaje("Éxito", "Archivo agregado correctamente: " + nombre, FacesMessage.SEVERITY_INFO);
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
        PrimeFaces.current().ajax().update("frmCrear:tablaAdjuntos");
        PrimeFaces.current().ajax().update("frmEditar:tablaAdjuntos");
        PrimeFaces.current().ajax().update("frmGestionar:tablaAdjuntos");
    }

    public void borrarAdjunto(int id) {
        for (int i = 0; i < listaAdjuntos.size(); i++) {
            SolicitudAdjunto adj = listaAdjuntos.get(i);
            if (adj.getId() != null && adj.getId() == id) {
                listaAdjuntos.remove(i);
                break;
            }
        }
        PrimeFaces.current().ajax().update("frmCrear:tablaAdjuntos");
        PrimeFaces.current().ajax().update("frmEditar:tablaAdjuntos");
        PrimeFaces.current().ajax().update("frmGestionar:tablaAdjuntos");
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
            this.addError("Ocurrio un error al intentar descargar el archivo" + e);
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
        PrimeFaces.current().ajax().update("frmSprintLista");
        PrimeFaces.current().executeScript("PF('dialogoSprintLista').show()");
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
            PrimeFaces.current().ajax().update("frmSolicitudes");
            PrimeFaces.current().executeScript("PF('dialogoSprintLista').hide()");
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
        PrimeFaces.current().ajax().update("frmComentario");
        PrimeFaces.current().executeScript("PF('dialogoComentario').show()");
    }

    public void agregarComentario() {
        getObjeto().getListaSolicitudHistoricos().add(getObjetoHistorico());
        PrimeFaces.current().ajax().update("frmGestionar:pHistorico");
        PrimeFaces.current().ajax().update("frmEditar:pHistorico");

        PrimeFaces.current().executeScript("PF('dialogoComentario').hide()");
    }

    /*--------------------
     GETTERS AND SETTERS--
    ----------------------
     */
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

    public LazyDataModel<Solicitud> getLazySolicitud() {
        return lazySolicitud;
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

    public List<GnMaestro> getListaTipoEstadoSolicitud() {
        return listaTipoEstadoSolicitud;
    }

    public void setListaTipoEstadoSolicitud(List<GnMaestro> listaTipoEstadoSolicitud) {
        this.listaTipoEstadoSolicitud = listaTipoEstadoSolicitud;
    }

    public List<GnMaestro> getListaTipoEstadoSolicitudEdicion() {
        return listaTipoEstadoSolicitudEdicion;
    }

    public void setListaTipoEstadoSolicitudEdicion(List<GnMaestro> listaTipoEstadoSolicitudEdicion) {
        this.listaTipoEstadoSolicitudEdicion = listaTipoEstadoSolicitudEdicion;
    }

    public HashMap<Integer, GnMaestro> getHashTipoEstadoSolicitud() {
        return hashTipoEstadoSolicitud;
    }

    public void setHashTipoEstadoSolicitud(HashMap<Integer, GnMaestro> hashTipoEstadoSolicitud) {
        this.hashTipoEstadoSolicitud = hashTipoEstadoSolicitud;
    }
}
