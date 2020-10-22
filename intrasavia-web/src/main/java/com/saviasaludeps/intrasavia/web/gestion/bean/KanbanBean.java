package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.gestion.Actividad;
import com.saviasaludeps.intrasavia.dominio.gestion.Adjunto;
import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.gestion.servicio.KanbanServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.PropApl;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.el.MethodExpression;
import javax.faces.application.Application;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.component.UIOutput;
import javax.faces.component.html.HtmlOutputText;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.event.MethodExpressionActionListener;
import org.apache.commons.lang3.time.DateUtils;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.dashboard.Dashboard;
import org.primefaces.component.graphicimage.GraphicImage;
import org.primefaces.component.panel.Panel;
import org.primefaces.context.RequestContext;
import org.primefaces.event.CloseEvent;
import org.primefaces.event.DashboardReorderEvent;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.ToggleEvent;
import org.primefaces.model.DashboardColumn;
import org.primefaces.model.DashboardModel;
import org.primefaces.model.DefaultDashboardColumn;
import org.primefaces.model.DefaultDashboardModel;
import org.primefaces.model.UploadedFile;

@ManagedBean
@ViewScoped
public class KanbanBean extends Url {

    private static final int COLUMNAS = 5;
    private static final int MAX_CHAR_TITULO = 36;
    private static final int MAX_CHAR_DESCRIPCION = 54;
    private static final int MAX_CHAR_RESPONSABLE = 23;
    private static final int MAX_CHAR_PROYECTO = 36;

    private KanbanServicioIface vendedorServicio;
    private Tarea objeto;
    private List<Tarea> registros;
    private DashboardModel model;
    private Dashboard dashboard;
    private List<Agrupador> listaAgrupadores;
    private List<Agrupador> listaAgrupadoresFiltro;
    private HashMap<Integer, Agrupador> hashAgrupadores;
    private HashMap<Integer, Area> hashAreas;
    private List<Proyecto> listaProyectos;
    private HashMap<Integer, Proyecto> hashProyectos;
    private List<Persona> listaPersonas;
    private List<Persona> listaPersonaActividades;
    private List<Persona> listaPersonasFiltro;
    private HashMap<Integer, Persona> hashPersonas;
    private Actividad actividad;
    private List<Actividad> listaActividades;
    private Adjunto adjunto;
    private List<Adjunto> listaAdjuntos;
    private Persona personaFiltro;
    private Proyecto proyectoFiltro;
    private Agrupador agrupadorFiltro;
    private Integer estadoAnterior;
    private Date fechaActual;
    private Integer[] areasSeleccionadas;
    private Integer[] personasSeleccionadas;
    private Boolean tareaSwitch;
    private List<Area> listaAreas;
    private List<Area> listaAreasFiltro;
    private Boolean collapseAll;

    public KanbanBean() {
        this.objeto = new Tarea();
        Modulo mod = super.validarModulo(Modulo.ID_KANBAN);
        if (mod == null || getConexion().getUsuario().getPersona() == null || getConexion().getUsuario().getPersona() == null || (getConexion().getUsuario().getPersona().getModProyectos() == false)) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            if (super.isAccionAdicional1()) {
                super.getParamConsulta().setUsuarioId(null);
            } else {
                super.getParamConsulta().setUsuarioId(super.getConexion().getUsuario().getId());
            }
        }
    }

    @PostConstruct
    public void postConstruct() {
        collapseAll = false;
        getKanbanServicio().cargaInicial(this);
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        this.fechaActual = cal.getTime();
        listar();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                    construirKanban();
                    break;
                case Url.ACCION_MODIFICAR:
                    construirKanban();
                    break;
                case Url.ACCION_BORRAR:
                    break;
                case Url.ACCION_LISTAR:
                    break;
                case Url.ACCION_ADICIONAL_1:
                    break;
                case Url.ACCION_ADICIONAL_2:
                    break;
                default:
                    break;
            }
        }
    }

    private void procesoFinalMover() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_ADICIONAL_2:
                    construirKanban();
                    break;
                default:
                    break;
            }
        }
    }

    //Acción cambio de columna estado en tarea
    public void handleReorder(DashboardReorderEvent event) {
        int id = Integer.parseInt(event.getWidgetId().replace("id", ""));
        //Cuando es null es la misma columna
        if (event.getSenderColumnIndex() == null) {
            return;
        }
        getObjeto().setId(id);
        switch (event.getColumnIndex()) {
            case Tarea.ESTADO_PENDIENTE:
                getObjeto().setEstado(Tarea.ESTADO_PENDIENTE);
                break;
            case Tarea.ESTADO_EN_PROCESO:
                getObjeto().setEstado(Tarea.ESTADO_EN_PROCESO);
                break;
            case Tarea.ESTADO_SUSPENDIDO:
                getObjeto().setEstado(Tarea.ESTADO_SUSPENDIDO);
                break;
            case Tarea.ESTADO_FINALIZADO:
                getObjeto().setEstado(Tarea.ESTADO_FINALIZADO);
                break;
            case Tarea.ESTADO_CANCELADO:
                getObjeto().setEstado(Tarea.ESTADO_CANCELADO);
                break;
        }
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_ADICIONAL_1);
        getKanbanServicio().Accion(this);
        procesoFinalMover();
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        getKanbanServicio().Accion(this);
        construirKanban();
        procesoFinal();
    }

    public void construirKanban() {
        FacesContext fc = FacesContext.getCurrentInstance();
        Application application = fc.getApplication();
        dashboard = (Dashboard) application.createComponent(fc,
                "org.primefaces.component.Dashboard",
                "org.primefaces.component.DashboardRenderer");
        dashboard.setId("dashboard");
        model = new DefaultDashboardModel();
        for (int i = 0; i < COLUMNAS; i++) {
            DefaultDashboardColumn column = new DefaultDashboardColumn();
            column.setStyleClass("col" + i);
            model.addColumn(column);
        }
        dashboard.setModel(model);
        if (!isAccionAdicional2()) {
            dashboard.setDisabled(false);
        }

        if (this.getRegistros() != null) {
            for (Tarea tarea : this.getRegistros()) {
                if (tarea.getRecurrencia() != Tarea.RECURRENCIA_NO_RECURRENTE) {
                    continue;
                }
                Panel panel = (Panel) application.createComponent(fc, "org.primefaces.component.Panel", "org.primefaces.component.PanelRenderer");
                GraphicImage iconoAlerta = (GraphicImage) application.createComponent(fc, "org.primefaces.component.GraphicImage", "org.primefaces.component.GraphicImageRenderer");
                //Iconos vencimiento kanban
                if (tarea.getFechaFin() != null && (tarea.getEstado() == Tarea.ESTADO_EN_PROCESO || tarea.getEstado() == Tarea.ESTADO_PENDIENTE)) {
                    if (tarea.getFechaFin().before(this.fechaActual)) {
                        iconoAlerta.setValue("/resources/images/gp-vencida.png");
                    }
                    if (tarea.getFechaFin().after(this.fechaActual)) {
                        iconoAlerta.setValue("/resources/images/gp-ok.png");
                    }
                    if (tarea.getFechaFin().compareTo(this.fechaActual) == 0) {
                        iconoAlerta.setValue("/resources/images/gp-today.png");
                    }
                } else {
                    iconoAlerta.setValue("/resources/images/gp-nothing.png");
                }
                iconoAlerta.setStyleClass("kanban_icono_estado");
                panel.setId("id" + tarea.getId().toString());
                int longitudTitulo = (tarea.getNombre().length() < MAX_CHAR_TITULO) ? tarea.getNombre().length() : MAX_CHAR_TITULO;
                UIOutput tituloAlerta = (UIOutput) application.createComponent(UIOutput.COMPONENT_TYPE);
                HtmlOutputText tooltip = (HtmlOutputText) application.createComponent(HtmlOutputText.COMPONENT_TYPE);
                tooltip.setStyleClass("tooltiptext");
                tooltip.setValue(tarea.getNombre());
                tituloAlerta.setValue(tarea.getNombre().substring(0, longitudTitulo));
                //panel.setHeader(tarea.getNombre().substring(0, longitudTitulo));
                iconoAlerta.getChildren().add(tituloAlerta);
                iconoAlerta.getChildren().add(tooltip);
                panel.getFacets().put("header", iconoAlerta);
                panel.setToggleable(true);
                panel.setStyleClass("kanban_tarea tooltip");
                //Cambiar clase si tiene fecha fin y ya expiró
                if (tarea.getFechaFin() != null && (tarea.getEstado() == 0 || tarea.getEstado() == 1)) {
                    if (tarea.getFechaFin().before(new Date())) {
                        panel.setStyleClass("kanban_tarea kanban_rojo tooltip");
                    }
                    if (DateUtils.isSameDay(tarea.getFechaFin(), new Date())) {
                        panel.setStyleClass("kanban_tarea kanban_amarillo tooltip");
                    }
                }
                DashboardColumn columna;
                switch (tarea.getEstado()) {
                    case Tarea.ESTADO_PENDIENTE:
                        columna = model.getColumn(Tarea.ESTADO_PENDIENTE);
                        panel.setCollapsed(collapseAll);
                        break;
                    case Tarea.ESTADO_EN_PROCESO:
                        columna = model.getColumn(Tarea.ESTADO_EN_PROCESO);
                        panel.setCollapsed(collapseAll);
                        break;
                    case Tarea.ESTADO_SUSPENDIDO:
                        columna = model.getColumn(Tarea.ESTADO_SUSPENDIDO);
                        panel.setCollapsed(collapseAll);
                        break;
                    case Tarea.ESTADO_FINALIZADO:
                        columna = model.getColumn(Tarea.ESTADO_FINALIZADO);
                        panel.setCollapsed(collapseAll);
                        break;
                    case Tarea.ESTADO_CANCELADO:
                        columna = model.getColumn(Tarea.ESTADO_CANCELADO);
                        panel.setCollapsed(collapseAll);
                        break;
                    default:
                        columna = model.getColumn(Tarea.ESTADO_PENDIENTE);
                        panel.setCollapsed(collapseAll);
                        break;
                }
                //Agregar panel del dashboard
                dashboard.getChildren().add(panel);
                //Descripción tarea
                columna.addWidget(panel.getId());
                HtmlOutputText descripcion = new HtmlOutputText();
                int longitudDescripcion = (tarea.getDescripcion().length() < MAX_CHAR_DESCRIPCION) ? tarea.getDescripcion().length() : MAX_CHAR_DESCRIPCION;
                descripcion.setValue(tarea.getDescripcion().substring(0, longitudDescripcion) + "...");
                //Responsable
                HtmlOutputText responsable = new HtmlOutputText();
                if (tarea.getPersona() != null) {
                    int longitudResponsable = (tarea.getPersona().getNombreCompleto().length() < MAX_CHAR_RESPONSABLE) ? tarea.getPersona().getNombreCompleto().length() : MAX_CHAR_RESPONSABLE;
                    responsable.setValue(tarea.getPersona().getNombreCompleto().substring(0, longitudResponsable) + "...");
                } else {
                    responsable.setValue("Tarea de área");
                }
                responsable.setStyleClass("kanban_responsable");
                //Proyecto
                HtmlOutputText proyecto = new HtmlOutputText();
                int longitudProyecto = (tarea.getProyecto().getNombre().length() < MAX_CHAR_PROYECTO) ? tarea.getProyecto().getNombre().length() : MAX_CHAR_PROYECTO;
                proyecto.setValue(tarea.getProyecto().getNombre().substring(0, longitudProyecto));
                proyecto.setStyleClass("kanban_proyecto");
                //Carpeta
                HtmlOutputText carpeta = new HtmlOutputText();
                int longitudCarpeta = (tarea.getAgrupador().getNombre().length() < MAX_CHAR_PROYECTO) ? tarea.getAgrupador().getNombre().length() : MAX_CHAR_PROYECTO;
                carpeta.setValue(tarea.getAgrupador().getNombre().substring(0, longitudCarpeta));
                carpeta.setStyleClass("kanban_carpeta");
                //Avance
                HtmlOutputText avance = new HtmlOutputText();
                avance.setValue(tarea.getAvance() + "%");
                avance.setStyleClass("kanban_avance");
                //Icono avance
                HtmlOutputText iconoAvance = new HtmlOutputText();
                iconoAvance.setValue("");
                iconoAvance.setStyleClass("ui-button-icon-left ui-icon ui-c ui-icon-clock fl");
                //Fecha de vencimiento
                HtmlOutputText fechaVencimiento = new HtmlOutputText();
                if (tarea.getFechaFin() != null) {
                    fechaVencimiento.setValue("Vence:" + tarea.getFechaFin());
                } else {
                    fechaVencimiento.setValue("Vence sin definir");
                }
                fechaVencimiento.setStyleClass("kanban_fecha_vencimiento");
                //Botón ver
                CommandButton btnVer = new CommandButton();
                btnVer.setIcon("ui-icon-search");
                btnVer.setTitle("Ver");
                btnVer.setRendered(isAccionVer());
                btnVer.setStyleClass("kanban_boton_ver");
                MethodExpression methodExpressionVer = fc
                        .getApplication()
                        .getExpressionFactory()
                        .createMethodExpression(fc.getELContext(),
                                "#{kanbanBean.ver(" + tarea.getId() + ")}", null,
                                new Class[]{KanbanServicioIface.class});
                btnVer.addActionListener(new MethodExpressionActionListener(methodExpressionVer));
                //Botón editar (gestionar)
                CommandButton btnEditar = new CommandButton();
                btnEditar.setIcon("ui-icon-document");
                btnEditar.setTitle("Gestionar");
                btnEditar.setRendered(isAccionAdicional2());
                btnEditar.setStyleClass("kanban_boton_ver");
                MethodExpression methodExpressionEditar = fc
                        .getApplication()
                        .getExpressionFactory()
                        .createMethodExpression(fc.getELContext(),
                                "#{kanbanBean.gestionar(" + tarea.getId() + ")}", null,
                                new Class[]{KanbanServicioIface.class});
                btnEditar.setOncomplete("remoteActualizarKanban");
                btnEditar.addActionListener(new MethodExpressionActionListener(methodExpressionEditar));
                panel.getChildren().add(descripcion);
                panel.getChildren().add(responsable);
                panel.getChildren().add(proyecto);
                panel.getChildren().add(carpeta);
                panel.getChildren().add(avance);
                panel.getChildren().add(iconoAvance);
                panel.getChildren().add(fechaVencimiento);
                panel.getChildren().add(btnVer);
                if (tarea.getEstado() != Tarea.ESTADO_FINALIZADO) {
                    panel.getChildren().add(btnEditar);
                }
            }
        }
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getKanbanServicio().Accion(this);
        if (getObjeto().getProyecto() != null) {
            getObjeto().setProyecto(getHashProyectos().get(getObjeto().getProyecto().getId()));
        }
        if (getObjeto().getPersona() != null) {
            getObjeto().setPersona(getObjeto().getPersona());
        }
        RequestContext.getCurrentInstance().update("frmVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getKanbanServicio().Accion(this);
        getObjeto().setRecurrencia(Tarea.RECURRENCIA_NO_RECURRENTE);
        this.setTareaSwitch(true);
        getObjeto().setRecurrencia(Tarea.RECURRENCIA_NO_RECURRENTE);
        RequestContext.getCurrentInstance().reset("frmCrear");
        RequestContext.getCurrentInstance().update("frmCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void gestionar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_EDITAR);
        getKanbanServicio().Accion(this);
        if (getObjeto().getProyecto() != null) {
            getObjeto().setProyecto(getHashProyectos().get(getObjeto().getProyecto().getId()));
        }
        if (getObjeto().getPersona() != null) {
            getObjeto().setPersona(getObjeto().getPersona());
        }
        RequestContext.getCurrentInstance().reset("frmGestionar");
        RequestContext.getCurrentInstance().update("frmGestionar");
        RequestContext.getCurrentInstance().execute("PF('dialogoGestionar').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getKanbanServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    //Acción cambio de columna estado en tarea
    public void modificar() {
        super.setAccion(Url.ACCION_MODIFICAR);
        getKanbanServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void modificarGestion() {
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_MODIFICAR);
        getKanbanServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoGestionar').hide();");
        }
        refrescar();
        procesoFinal();
    }

    /*----------------------
    --------FILTROS--------
    ------------------------*/
    public void cargarAgrupacionesFiltro() {
        try {
            if (proyectoFiltro != null) {
                Proyecto proyecto = new Proyecto(proyectoFiltro.getId());
                listaAgrupadoresFiltro = getKanbanServicio().consultarAgrupadoresPorProyecto((proyecto == null) ? null : proyecto.getId());
            } else {
                listaAgrupadoresFiltro = new ArrayList<Agrupador>();
            }
            refrescar();
        } catch (Exception ex) {
            addError("Error cargando las carpetas: " + ex.toString());
        }
    }

    public void cargarPersonas() {
        try {
            if (areasSeleccionadas.length > 0) {
                getKanbanServicio().consultarAsignadosPorArea(this);
            }
            personasSeleccionadas = null;
        } catch (Exception ex) {
            addError("Error cargando los asignados: " + ex.toString());
        }
    }

    public void cargarPersonasFiltro(int id) {
        try {
            Integer[] areaId = {id};
            areasSeleccionadas = areaId;
            getKanbanServicio().consultarAsignadosPorArea(this);
        } catch (Exception ex) {
            addError("Error cargando los asignados: " + ex.toString());
        }
    }

    public void cargarAgrupaciones() {
        listaAgrupadores = getKanbanServicio().consultarAgrupadoresPorProyecto((objeto.getProyecto() == null) ? null : objeto.getProyecto().getId());
        hashAgrupadores = new HashMap();
        for (Agrupador agru : listaAgrupadores) {
            hashAgrupadores.put(agru.getId(), agru);
        }
    }

    public void cargarAgrupadores() throws InterruptedException {
        if (this.getProyectoFiltro() == null) {
            listaAgrupadores = new ArrayList();
            agrupadorFiltro = null;
        } else {
            listaAgrupadores = getKanbanServicio().consultarAgrupadoresPorProyecto(this.getProyectoFiltro().getId());
            refrescar();
        }
    }

    public void cargarAgrupadoresCrear() {
        listaAgrupadores = getKanbanServicio().consultarAgrupadoresPorProyecto((objeto.getProyecto() == null) ? null : objeto.getProyecto().getId());
        hashAgrupadores = new HashMap();
        for (Agrupador agru : listaAgrupadores) {
            hashAgrupadores.put(agru.getId(), agru);
        }
    }

    /*----------------------
    --------ASIGNACIONES---
    ------------------------*/
    public void editarAsignado() {
        listaPersonas = new ArrayList<Persona>();
        areasSeleccionadas = null;
        personasSeleccionadas = null;
        RequestContext.getCurrentInstance().reset("frmAsignar");
        RequestContext.getCurrentInstance().update("frmAsignar");
        RequestContext.getCurrentInstance().execute("PF('dialogoAsignar').show()");
    }

    public void modificarAsignado() {
        RequestContext.getCurrentInstance().reset("frmCrear:textoAsignado");
        RequestContext.getCurrentInstance().update("frmCrear:textoAsignado");
        RequestContext.getCurrentInstance().reset("frmCrear:confirmarAsignado");
        RequestContext.getCurrentInstance().update("frmCrear:confirmarAsignado");
        RequestContext.getCurrentInstance().execute("PF('dialogoAsignar').hide()");
    }

    public void editarAsignadoLista(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_ADICIONAL_3);
        super.setDoAccion(ACCION_EDITAR);
        getKanbanServicio().Accion(this);
        listaPersonas = new ArrayList<Persona>();
        areasSeleccionadas = null;
        personasSeleccionadas = null;
        RequestContext.getCurrentInstance().reset("frmReasignar");
        RequestContext.getCurrentInstance().update("frmReasignar");
        RequestContext.getCurrentInstance().execute("PF('dialogoReasignar').show()");
    }

    public void modificarAsignadoLista() {
        super.setAccion(ACCION_ADICIONAL_3);
        super.setDoAccion(ACCION_MODIFICAR);
        getKanbanServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoReasignar').hide();");
        }
        procesoFinal();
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
        for (Adjunto adj : listaAdjuntos) {
            if (adj.getIdInsertar() != null && adj.getIdInsertar() >= idInsertar) {
                idInsertar = adj.getIdInsertar() + 1;
            }
        }
        Adjunto adj = new Adjunto(Adjunto.TIPO_CREACION, nombre, ruta, inputStream);
        auditoriaGuardar(adj);
        adj.setIdInsertar(idInsertar);
        listaAdjuntos.add(adj);
    }

    public void retirarAdjunto(int id) {
        if (id != 0) {
            for (int i = 0; i < listaAdjuntos.size(); i++) {
                Adjunto adj = listaAdjuntos.get(i);
                if (adj.getIdInsertar() != null && adj.getIdInsertar() == id) {
                    listaAdjuntos.remove(i);
                    break;
                }
            }
        }
        RequestContext.getCurrentInstance().update("frmCrear:tablaAdjuntos");
        RequestContext.getCurrentInstance().update("frmGestionar:tablaAdjuntos");
    }

    public void borrarAdjunto(int id) {
        for (int i = 0; i < listaAdjuntos.size(); i++) {
            Adjunto adj = listaAdjuntos.get(i);
            if (adj.getId() != null && adj.getId() == id) {
                listaAdjuntos.remove(i);
                break;
            }
        }
        RequestContext.getCurrentInstance().update("frmGestionar:tablaAdjuntos");
    }

    public void descargarAdjunto(Adjunto adj) {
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

    /*----------------------
    ------ACTIVIDADES-------
    ------------------------*/
    public void adicionarActividad(int tipo) {
        actividad = new Actividad();
        actividad.setTipo(tipo);
        RequestContext.getCurrentInstance().reset("frmCrearActividad");
        RequestContext.getCurrentInstance().update("frmCrearActividad");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrearActividad').show()");
    }

    public void guardarActividad() {
        int idInsertar = 1;
        for (Actividad activ : listaActividades) {
            if (activ.getIdInsertar() != null && idInsertar <= activ.getIdInsertar()) {
                idInsertar = activ.getIdInsertar() + 1;
            }
        }
        actividad.setIdInsertar(idInsertar);
        actividad.setPersona(getConexion().getUsuario().getPersona());
        auditoriaGuardar(actividad);
        listaActividades.add(actividad);
        RequestContext.getCurrentInstance().update("frmGestionar:tablaActividades");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrearActividad').hide()");
    }

    public void retirarActividad(int id) {
        for (int i = 0; i < listaActividades.size(); i++) {
            Actividad activ = listaActividades.get(i);
            if (activ.getIdInsertar() != null && activ.getIdInsertar() == id) {
                listaActividades.remove(i);
                break;
            }
        }
        RequestContext.getCurrentInstance().update("frmCrear:tablaActividades");
        RequestContext.getCurrentInstance().update("frmGestionar:tablaActividades");
    }

    public void borrarActividad(int id) {
        for (int i = 0; i < listaAgrupadores.size(); i++) {
            Actividad activ = listaActividades.get(i);
            if (activ.getId() == id) {
                listaActividades.remove(i);
                break;
            }
        }
        RequestContext.getCurrentInstance().update("frmGestionar:tablaActividades");
    }

    /*----------------------
    ------GETTERS SETTERS---
    ------------------------*/
    public void listarPorProyecto() {

    }

    public DashboardModel getModel() {
        return model;
    }

    public KanbanServicioIface getKanbanServicio() {
        return vendedorServicio;
    }

    public Dashboard getDashboard() {
        return dashboard;
    }

    public void setDashboard(Dashboard dashboard) {
        this.dashboard = dashboard;
    }

    public KanbanServicioIface getVendedorServicio() {
        return vendedorServicio;
    }

    public void setVendedorServicio(KanbanServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public List<Tarea> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Tarea> registros) {
        this.registros = registros;
    }

    public Tarea getObjeto() {
        return objeto;
    }

    public void setObjeto(Tarea objeto) {
        this.objeto = objeto;
    }

    public List<Proyecto> getListaProyectos() {
        return listaProyectos;
    }

    public void setListaProyectos(List<Proyecto> listaProyectos) {
        this.listaProyectos = listaProyectos;
    }

    public HashMap<Integer, Proyecto> getHashProyectos() {
        return hashProyectos;
    }

    public void setHashProyectos(HashMap<Integer, Proyecto> hashProyectos) {
        this.hashProyectos = hashProyectos;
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

    public List<Agrupador> getListaAgrupadores() {
        return listaAgrupadores;
    }

    public void setListaAgrupadores(List<Agrupador> listaAgrupadores) {
        this.listaAgrupadores = listaAgrupadores;
    }

    public HashMap<Integer, Agrupador> getHashAgrupadores() {
        return hashAgrupadores;
    }

    public void setHashAgrupadores(HashMap<Integer, Agrupador> hashAgrupadores) {
        this.hashAgrupadores = hashAgrupadores;
    }

    public Actividad getActividad() {
        return actividad;
    }

    public void setActividad(Actividad actividad) {
        this.actividad = actividad;
    }

    public List<Actividad> getListaActividades() {
        return listaActividades;
    }

    public void setListaActividades(List<Actividad> listaActividades) {
        this.listaActividades = listaActividades;
    }

    public Adjunto getAdjunto() {
        return adjunto;
    }

    public void setAdjunto(Adjunto adjunto) {
        this.adjunto = adjunto;
    }

    public List<Adjunto> getListaAdjuntos() {
        return listaAdjuntos;
    }

    public void setListaAdjuntos(List<Adjunto> listaAdjuntos) {
        this.listaAdjuntos = listaAdjuntos;
    }

    public void refrescar() {
        try {
            super.setAccion(Url.ACCION_LISTAR);
            getKanbanServicio().Accion(this);
            construirKanban();
        } catch (Exception ex) {
            return;
        }
    }

    public void refrescarKanban() {
        if (!super.isError()) {
            RequestContext.getCurrentInstance().update("frmKanban:kanban:kanbanTareas");
        }
        generarMensajes();
    }

    public String crearEnlaces(String content) {
        String[] linksPosibles = content.split(" ");
        for (int i = 0; i < linksPosibles.length; i++) {
            if (linksPosibles[i].startsWith("www")) {
                linksPosibles[i] = "https://" + linksPosibles[i];
            }
            if (linksPosibles[i].startsWith("https://") || linksPosibles[i].startsWith("http://")) {
                linksPosibles[i] = "<a href='" + linksPosibles[i] + "' target='_blank'>" + linksPosibles[i] + "</a>";
            }
        }
        StringBuilder sbStr = new StringBuilder();
        for (int i = 0; i <= (linksPosibles.length - 1); i++) {
            if (i > 0) {
                sbStr.append(" ");
            }
            sbStr.append(linksPosibles[i]);
        }
        return sbStr.toString();
    }

    public Persona getPersonaFiltro() {
        return personaFiltro;
    }

    public void setPersonaFiltro(Persona personaFiltro) {
        this.personaFiltro = personaFiltro;
    }

    public Agrupador getAgrupadorFiltro() {
        return agrupadorFiltro;
    }

    public void setAgrupadorFiltro(Agrupador agrupadorFiltro) {
        this.agrupadorFiltro = agrupadorFiltro;
    }

    public Proyecto getProyectoFiltro() {
        return proyectoFiltro;
    }

    public void setProyectoFiltro(Proyecto proyectoFiltro) {
        this.proyectoFiltro = proyectoFiltro;
    }

    public Integer getEstadoAnterior() {
        return estadoAnterior;
    }

    public void setEstadoAnterior(Integer estadoAnterior) {
        this.estadoAnterior = estadoAnterior;
    }

    public Date getFechaActual() {
        return fechaActual;
    }

    public void setFechaActual(Date fechaActual) {
        this.fechaActual = fechaActual;
    }

    public Integer[] getAreasSeleccionadas() {
        return areasSeleccionadas;
    }

    public void setAreasSeleccionadas(Integer[] areasSeleccionadas) {
        this.areasSeleccionadas = areasSeleccionadas;
    }

    public Integer[] getPersonasSeleccionadas() {
        return personasSeleccionadas;
    }

    public void setPersonasSeleccionadas(Integer[] personasSeleccionadas) {
        this.personasSeleccionadas = personasSeleccionadas;
    }

    public Boolean getTareaSwitch() {
        return tareaSwitch;
    }

    public void setTareaSwitch(Boolean tareaSwitch) {
        this.tareaSwitch = tareaSwitch;
    }

    public void handleClose(CloseEvent event) {

    }

    public void handleToggle(ToggleEvent event) {

    }

    public void setKanbanServicio(KanbanServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public int getPersonasSeleccionadasLength() {
        if (this.personasSeleccionadas == null) {
            return 0;
        } else {
            return this.personasSeleccionadas.length;
        }
    }

    public List<Area> getListaAreas() {
        return listaAreas;
    }

    public void setListaAreas(List<Area> listaAreas) {
        this.listaAreas = listaAreas;
    }

    public List<Area> getListaAreasFiltro() {
        return listaAreasFiltro;
    }

    public void setListaAreasFiltro(List<Area> listaAreasFiltro) {
        this.listaAreasFiltro = listaAreasFiltro;
    }

    public HashMap<Integer, Area> getHashAreas() {
        return hashAreas;
    }

    public void setHashAreas(HashMap<Integer, Area> hashAreas) {
        this.hashAreas = hashAreas;
    }

    public List<Persona> getListaPersonasFiltro() {
        return listaPersonasFiltro;
    }

    public void setListaPersonasFiltro(List<Persona> listaPersonasFiltro) {
        this.listaPersonasFiltro = listaPersonasFiltro;
    }

    public List<Agrupador> getListaAgrupadoresFiltro() {
        return listaAgrupadoresFiltro;
    }

    public void setListaAgrupadoresFiltro(List<Agrupador> listaAgrupadoresFiltro) {
        this.listaAgrupadoresFiltro = listaAgrupadoresFiltro;
    }

    public boolean getRecurrencia() {
        if (getObjeto().getRecurrencia() > Tarea.RECURRENCIA_UNICO || getObjeto().getRecurrencia() == Tarea.RECURRENCIA_NO_RECURRENTE) {
            return true;
        }
        return false;
    }

    public void minimizar() {
        this.collapseAll = !collapseAll;
        refrescar();
    }

    public Boolean getCollapseAll() {
        return collapseAll;
    }

    public void setCollapseAll(Boolean collapseAll) {
        this.collapseAll = collapseAll;
    }

    public List<Persona> getListaPersonaActividades() {
        return listaPersonaActividades;
    }

    public void setListaPersonaActividades(List<Persona> listaPersonaActividades) {
        this.listaPersonaActividades = listaPersonaActividades;
    }

    public Boolean getConfirmarPersona() {
        if (personasSeleccionadas != null) {
            if (personasSeleccionadas.length > 0) {
                return false;
            }
        }
        return true;
    }

}
