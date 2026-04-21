package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Actividad;
import com.saviasaludeps.intrasavia.dominio.gestion.Adjunto;
import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.gestion.servicio.TareaServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.PropApl;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.LazyDataModel;
import java.util.Calendar;
import java.util.LinkedHashMap;
import org.primefaces.PrimeFaces;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.UnselectEvent;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.SortMeta;
import org.primefaces.model.file.UploadedFile;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class TareaBean extends Url {

    private TareaServicioIface controlador;
    private Tarea objeto;
    private List<Tarea> registros;
    private LazyDataModel<Tarea> lazyTarea;
    private List<Proyecto> listaProyectos;
    private Proyecto proyecto;
    private Area area;
    private HashMap<Integer, Proyecto> hashProyectos;
    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;
    private List<Agrupador> listaAgrupadores;
    private List<Area> listaAreas;
    private List<Area> listaAreasFiltro;
    private HashMap<Integer, Area> hashAreas;
    private HashMap<Integer, Agrupador> hashAgrupadores;
    private List<Agrupador> listaAgrupadoresFiltro;
    private List<Persona> listaPersonasFiltro;
    private List<Persona> listaPersonaActividades;
    private Actividad actividad;
    private List<Actividad> listaActividades;
    private Adjunto adjunto;
    private List<Adjunto> listaAdjuntos;
    private Integer estadoAnterior;
    private Date fechaActual;
    private Integer[] areasSeleccionadas;
    private Integer[] personasSeleccionadas;
    private Boolean tareaSwitch;
    private String motivoReasignacion;
    private Boolean confirmarPersona;

    // Selección temporal de solicitud para confirmación cuando ya tiene tarea asociada
    private Solicitud solicitudSeleccionadaTmp;
    private boolean seleccionSolicitudDesdeEditar;

    //Solicitudes 
    private ParamConsulta paramConsultaSolicitudes;
    private List<Solicitud> listaSolicitudes;
    private HashMap<Integer, Solicitud> hashSolicitudes;
    private LazyDataModel<Solicitud> lazySolicitud;
    private Solicitud solicitud;

    public TareaBean() {
        this.objeto = new Tarea();
        Modulo mod = super.validarModulo(Modulo.ID_TAREAS);
        if (mod == null || getConexion().getUsuario().getPersona() == null || (getConexion().getUsuario().getPersona().isModProyectos() == false)) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            if (super.isAccionAdicional1()) {
                super.getParamConsulta().setUsuarioId(null);
            } else {
                super.getParamConsulta().setUsuarioId(super.getConexion().getUsuario().getId());
            }
            lazyTarea = new LazyDataModel<Tarea>() {

                private List<Tarea> tareas;

                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<Tarea> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    tareas = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return tareas;
                }

                @Override
                public String getRowKey(Tarea vendedor) {
                    return vendedor.getId().toString();
                }

                @Override
                public Tarea getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (Tarea vendedor : tareas) {
                        if (id.equals(vendedor.getId())) {
                            return vendedor;
                        }
                    }
                    return null;
                }

            };

            lazySolicitud = new LazyDataModel<Solicitud>() {
                private List<Solicitud> solicitudes;

                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsultaSolicitudes().getCantidadRegistros();
                }

                @Override
                public List<Solicitud> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsultaSolicitudes().setPrimerRegistro(primerRegistro);
                    getParamConsultaSolicitudes().setRegistrosPagina(registrosPagina);
                    getParamConsultaSolicitudes().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsultaSolicitudes().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescarSolicitud();
                    solicitudes = getListaSolicitudes();
                    setRowCount(getParamConsultaSolicitudes().getCantidadRegistros());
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
        getTareaServicio().cargaInial(this);
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        this.fechaActual = cal.getTime();
        listar();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getTareaServicio().Accion(this);
    }

    public void refrescarSolicitud() {
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_LISTAR);
        getTareaServicio().Accion(this);
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    public void listarSolicitudCrear() {
        super.setAccion(Url.ACCION_ADICIONAL_1);
        super.setDoAccion(Url.ACCION_LISTAR);
        consultarSolicitud();
        getTareaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmSolicitudCrear");
        PrimeFaces.current().executeScript("PF('dialogoSolicitudCrear').show()");
    }

    public void listarSolicitudEditar() {
        super.setAccion(Url.ACCION_ADICIONAL_1);
        super.setDoAccion(Url.ACCION_LISTAR);
        consultarSolicitud();
        getTareaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmSolicitudEditar");
        PrimeFaces.current().executeScript("PF('dialogoSolicitudEditar').show()");
    }

    public void consultarSolicitud() {
        this.setParamConsultaSolicitudes(new ParamConsulta());
        this.getParamConsultaSolicitudes().setEmpresaId(super.getConexion().getEmpresa().getId());
    }

    /**
     * Verifica si la solicitud indicada ya está asociada a alguna tarea.
     */
    private boolean existeTareaParaSolicitud(Integer solicitudId) {
        try {
            return getTareaServicio().existeTareaParaSolicitud(this, solicitudId);
        } catch (Exception e) {
            return false;
        }
    }

    public void onRowSelectCrear(SelectEvent event) {
        Solicitud solicitud = (Solicitud) event.getObject();

        // Si ya tiene tarea asociada, mostramos confirmación en vez de solo alerta fugaz
        if (existeTareaParaSolicitud(solicitud.getId())) {
            this.solicitudSeleccionadaTmp = solicitud;
            this.seleccionSolicitudDesdeEditar = false;
            addMensaje("La solicitud seleccionada ya se encuentra asignada a una tarea.");
            generarMensajes();
            PrimeFaces.current().executeScript("PF('confirmSolicitudAsignada').show()");
            return;
        }

        aplicarSeleccionSolicitud(solicitud, false);
    }

    public void onRowSelectEditar(SelectEvent event) {
        Solicitud solicitud = (Solicitud) event.getObject();

        // Si ya tiene tarea asociada, mostramos confirmación en vez de solo alerta fugaz
        if (existeTareaParaSolicitud(solicitud.getId())) {
            this.solicitudSeleccionadaTmp = solicitud;
            this.seleccionSolicitudDesdeEditar = true;
            addMensaje("La solicitud seleccionada ya se encuentra asignada a una tarea.");
            generarMensajes();
            PrimeFaces.current().executeScript("PF('confirmSolicitudAsignada').show()");
            return;
        }

        aplicarSeleccionSolicitud(solicitud, true);
    }

    /**
     * Aplica la selección de solicitud a la tarea actual (crear o editar).
     */
    private void aplicarSeleccionSolicitud(Solicitud solicitud, boolean desdeEditar) {
        this.getObjeto().setSolicitud(solicitud);
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_LISTAR);
        getTareaServicio().Accion(this);
        if (getErrores().size() >= 1) {
            generarMensajes();
            return;
        }
        setParamConsultaSolicitudes(new ParamConsulta());
        PrimeFaces.current().executeScript("PF('tablaWidget').clearFilters();");
        if (desdeEditar) {
            PrimeFaces.current().executeScript("PF('dialogoSolicitudEditar').hide();");
            PrimeFaces.current().ajax().update("frmEditar:pnlSolicitud");
        } else {
            PrimeFaces.current().executeScript("PF('dialogoSolicitudCrear').hide();");
            PrimeFaces.current().ajax().update("frmCrear:pnlSolicitud");
        }
        generarMensajes();
    }

    /**
     * Confirmación desde el diálogo cuando la solicitud ya está asociada a otra
     * tarea.
     */
    public void confirmarSeleccionSolicitud() throws InterruptedException {
        if (solicitudSeleccionadaTmp == null) {
            return;
        }
        aplicarSeleccionSolicitud(solicitudSeleccionadaTmp, seleccionSolicitudDesdeEditar);
        solicitudSeleccionadaTmp = null;
        Thread.sleep(10000);
    }

    public String getNombreEstadoSolicitud(Integer maeEstado) {
        if (maeEstado == null) {
            return "";
        }
        switch (maeEstado) {
            case 128:
                return "Autorizado";
            case 129:
                return "Creado";
            case 130:
                return "En Desarrollo";
            case 131:
                return "Priorizado";
            case 133:
                return "Terminado";
            case 485:
                return "Rechazado";
            default:
                return "Desconocido";
        }
    }

    public String getNombrePrioridad(int prioridad) {

        switch (prioridad) {
            case 1:
                return "Baja";
            case 2:
                return "Media";
            case 3:
                return "Alta";
            default:
                return "Desconocido";
        }
    }

    public void ver(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_VER);
        getTareaServicio().Accion(this);

        if (!super.isError()) {
            // Validar nulls encadenados con cuidado
            if (getObjeto() != null && getObjeto().getProyecto() != null
                    && getObjeto().getProyecto().getId() != null && getHashProyectos() != null) {

                Proyecto proyecto = getHashProyectos().get(getObjeto().getProyecto().getId());
                if (proyecto != null) {
                    getObjeto().setProyecto(proyecto);
                }
            }

            if (getObjeto() != null && getObjeto().getPersona() != null
                    && getObjeto().getPersona().getId() != null && getHashPersonas() != null) {

                Persona persona = getHashPersonas().get(getObjeto().getPersona().getId());
                if (persona != null) {
                    getObjeto().setPersona(persona);
                }
            }

            PrimeFaces.current().ajax().update("frmVer");
            PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        }

        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        confirmarPersona = false;
        getTareaServicio().Accion(this);
        this.setTareaSwitch(true);
        getObjeto().setRecurrencia(Tarea.RECURRENCIA_NO_RECURRENTE);
        PrimeFaces.current().ajax().update("frmCrear");
        PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getTareaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_EDITAR);
        getTareaServicio().Accion(this);
        if (getObjeto().getProyecto() != null) {
            getObjeto().setProyecto(getHashProyectos().get(getObjeto().getProyecto().getId()));
        }
        if (!super.isError()) {
            PrimeFaces.current().ajax().update("frmEditar");
            PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
        }
        procesoFinal();
    }

    public void editarPlantilla(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_EDITAR);
        getTareaServicio().Accion(this);
        if (getObjeto().getProyecto() != null) {
            getObjeto().setProyecto(getHashProyectos().get(getObjeto().getProyecto().getId()));
        }
        if (getObjeto().getPersona() != null) {
            getObjeto().setPersona(getObjeto().getPersona());
        }
        PrimeFaces.current().ajax().update("frmEditarPlantilla");
        PrimeFaces.current().executeScript("PF('dialogoEditarPlantilla').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getTareaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void gestionar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_EDITAR);
        getTareaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmGestionar");
        PrimeFaces.current().executeScript("PF('dialogoGestionar').show()");
        procesoFinal();
    }

    public void modificarGestion() {
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_MODIFICAR);
        getTareaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoGestionar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_BORRAR);
        getTareaServicio().Accion(this);
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                    break;
                case Url.ACCION_GUARDAR:
                    PrimeFaces.current().ajax().update("frmTareas");
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                case Url.ACCION_LISTAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmTareas");
                    break;
                case Url.ACCION_ADICIONAL_1:
                    break;
                case Url.ACCION_ADICIONAL_2:
                    switch (getDoAccion()) {
                        case Url.ACCION_EDITAR:
                            crearLog("Crear Gestión", getObjeto().toString());
                            break;
                        case Url.ACCION_MODIFICAR:
                            crearLog("Guardar Gestión", getObjeto().toString());
                            PrimeFaces.current().ajax().update("frmTareas");
                            break;
                    }
                    break;
                case Url.ACCION_ADICIONAL_3:
                    crearLog("Reasignar Gestión", getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmTareas");
                    break;
            }
        }
        generarMensajes();
    }

    /*----------------------
    --------FILTROS--------
    ------------------------*/
    public void cargarAgrupacionesFiltro() {
        listaAgrupadoresFiltro = new ArrayList<>(); // Inicializa vacía por defecto

        try {

            Object idObj = getParamConsulta().getFiltros().get("proyecto.id");

            if (idObj != null) {
                String idStr = idObj.toString().trim();

                if (!idStr.isEmpty()) {
                    Integer proyectoId = Integer.valueOf(idStr);
                    List<Agrupador> agrupadores = getTareaServicio().consultarAgrupadoresPorProyecto(proyectoId);

                    if (agrupadores != null && !agrupadores.isEmpty()) {
                        listaAgrupadoresFiltro = agrupadores;
                    }
                }
            }

        } catch (NumberFormatException ex) {
            addError("Error cargando las carpetas: ID de proyecto inválido. " + ex.getMessage());
        } catch (Exception ex) {
            addError("Error inesperado al cargar las carpetas: " + ex.getMessage());
        }
    }

    public void cargarPersonasFiltro() {
        try {
            Area area = (Area) getParamConsulta().getFiltros().get("persona.area.id");
            //listaPersonasFiltro = getTareaServicio().consultarAsignadosPorAreaFiltro((area == null) ? null : area.getId());
        } catch (Exception ex) {
            addError("Error cargando los asignados: " + ex.toString());
        }
    }

    public void cargarAgrupaciones() {
        listaAgrupadores = getTareaServicio().consultarAgrupadoresPorProyecto((objeto.getProyecto() == null) ? null : objeto.getProyecto().getId());
        hashAgrupadores = new HashMap();
        for (Agrupador agru : listaAgrupadores) {
            hashAgrupadores.put(agru.getId(), agru);
        }
    }

    public void cargarPersonas() {
        try {
            if (areasSeleccionadas.length > 0) {
                getTareaServicio().consultarAsignadosPorArea(this, Persona.MODULO_PROYECTOS);
            }
            if (areasSeleccionadas != null) {
                if (areasSeleccionadas.length == 0) {
                    this.listaPersonas = null;
                }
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
            getTareaServicio().consultarAsignadosPorArea(this);
        } catch (Exception ex) {
            addError("Error cargando los asignados: " + ex.toString());
        }
    }

    /*----------------------
    --------ASIGNACIONES---
    ------------------------*/
    public void editarAsignado() {
        listaPersonas = new ArrayList<>();
        areasSeleccionadas = null;
        personasSeleccionadas = null;
        PrimeFaces.current().ajax().update("frmAsignar");
        PrimeFaces.current().executeScript("PF('dialogoAsignar').show()");
    }

    public void modificarAsignado() {
        PrimeFaces.current().ajax().update("frmCrear:textoAsignado");
        PrimeFaces.current().ajax().update("frmCrear:confirmarAsignado");
        PrimeFaces.current().executeScript("PF('dialogoAsignar').hide()");
    }

    public void editarAsignadoLista(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_ADICIONAL_3);
        super.setDoAccion(ACCION_EDITAR);
        getTareaServicio().Accion(this);
        listaPersonas = new ArrayList<>();
        areasSeleccionadas = null;
        personasSeleccionadas = null;
        PrimeFaces.current().ajax().update("frmReasignar");
        PrimeFaces.current().executeScript("PF('dialogoReasignar').show()");
    }

    public void modificarAsignadoLista() {
        super.setAccion(ACCION_ADICIONAL_3);
        super.setDoAccion(ACCION_MODIFICAR);
        getTareaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoReasignar').hide();");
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
        InputStream inputStream = archivoCarga.getInputStream();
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
        PrimeFaces.current().ajax().update("frmCrear:tablaAdjuntos");
        PrimeFaces.current().ajax().update("frmEditar:tablaAdjuntos");
    }

    public void borrarAdjunto(int id) {
        for (int i = 0; i < listaAdjuntos.size(); i++) {
            Adjunto adj = listaAdjuntos.get(i);
            if (adj.getId() != null && adj.getId() == id) {
                listaAdjuntos.remove(i);
                break;
            }
        }
        PrimeFaces.current().ajax().update("frmEditar:tablaAdjuntos");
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
        PrimeFaces.current().ajax().update("frmCrearActividad");
        PrimeFaces.current().executeScript("PF('dialogoCrearActividad').show()");
    }

    public void guardarActividad() {
        // Validación de tiempo mínimo
        if (actividad.getTipo() == 0) {
            if (actividad.getTiempo() < Actividad.TIEMPO_MINIMO) {
                addError("El tiempo mínimo para una actividad es de 30 minutos");
                generarMensajes();
                return;
            }
        }

        // Calcular idInsertar
        int idInsertar = 1;
        for (Actividad activ : listaActividades) {
            if (activ.getIdInsertar() != null && idInsertar <= activ.getIdInsertar()) {
                idInsertar = activ.getIdInsertar() + 1;
            }
        }
        actividad.setIdInsertar(idInsertar);

        // Validar si el día es hábil
        if (!getTareaServicio().isDiaHabil(actividad.getFechaHora())) {
            // Mostrar confirmación en lugar de guardar directamente
            PrimeFaces.current().executeScript("PF('dlgNoHabil').show()");
            return;
        }

        // Si es día hábil, guardar directamente
        actividad.setPersona(getConexion().getUsuario().getPersona());
        auditoriaGuardar(actividad);
        listaActividades.add(actividad);

        // Actualizar tablas y cerrar diálogo
        PrimeFaces.current().ajax().update("frmEditar:tablaActividades");
        PrimeFaces.current().ajax().update("frmGestionar:tablaActividades");
        PrimeFaces.current().executeScript("PF('dialogoCrearActividad').hide()");
    }

    public void confirmarGuardarActividad() {
        // Recalcular idInsertar por seguridad
        int idInsertar = listaActividades.stream()
                .filter(a -> a.getIdInsertar() != null)
                .mapToInt(Actividad::getIdInsertar)
                .max()
                .orElse(0) + 1;

        actividad.setIdInsertar(idInsertar);
        actividad.setPersona(getConexion().getUsuario().getPersona());
        auditoriaGuardar(actividad);
        listaActividades.add(actividad);

        // Actualizar tablas
        PrimeFaces.current().ajax().update("frmEditar:tablaActividades");
        PrimeFaces.current().ajax().update("frmGestionar:tablaActividades");
        PrimeFaces.current().executeScript("PF('dlgNoHabil').hide();");
        PrimeFaces.current().executeScript("PF('dialogoCrearActividad').hide();");
    }

    public void retirarActividad(int id) {
        for (int i = 0; i < listaActividades.size(); i++) {
            Actividad activ = listaActividades.get(i);
            if (activ.getIdInsertar() != null && activ.getIdInsertar() == id) {
                listaActividades.remove(i);
                break;
            }
        }
        PrimeFaces.current().ajax().update("frmCrear:tablaActividades");
        PrimeFaces.current().ajax().update("frmEditar:tablaActividades");
    }

    public void borrarActividad(int id) {
        for (int i = 0; i < listaAgrupadores.size(); i++) {
            Actividad activ = listaActividades.get(i);
            if (activ.getId() == id) {
                listaActividades.remove(i);
                break;
            }
        }
        PrimeFaces.current().ajax().update("frmEditar:tablaActividades");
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

    public Integer getEstadoAnterior() {
        return estadoAnterior;
    }

    public void setEstadoAnterior(Integer estadoAnterior) {
        this.estadoAnterior = estadoAnterior;
    }

    public Proyecto getProyecto() {
        return proyecto;
    }

    public void setProyecto(Proyecto proyecto) {
        this.proyecto = proyecto;
    }

    public List<Area> getListaAreas() {
        return listaAreas;
    }

    public void setListaAreas(List<Area> listaAreas) {
        this.listaAreas = listaAreas;
    }

    public HashMap<Integer, Area> getHashAreas() {
        return hashAreas;
    }

    public void setHashAreas(HashMap<Integer, Area> hashAreas) {
        this.hashAreas = hashAreas;
    }

    public Date getFechaActual() {
        return fechaActual;
    }

    public void setFechaActual(Date fechaActual) {
        this.fechaActual = fechaActual;
    }

    public Area getArea() {
        return area;
    }

    public void setArea(Area area) {
        this.area = area;
    }

    public List<Persona> getListaPersonasFiltro() {
        return listaPersonasFiltro;
    }

    public void setListaPersonasFiltro(List<Persona> listaPersonasFiltro) {
        this.listaPersonasFiltro = listaPersonasFiltro;
    }

    public List<Area> getListaAreasFiltro() {
        return listaAreasFiltro;
    }

    public void setListaAreasFiltro(List<Area> listaAreasFiltro) {
        this.listaAreasFiltro = listaAreasFiltro;
    }

    public void onItemUnselect(UnselectEvent event) {
        //msg.setSummary("Item unselected: " + event.getObject().toString());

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

    public int getPersonasSeleccionadasLength() {
        if (this.personasSeleccionadas == null) {
            return 0;
        } else {
            return this.personasSeleccionadas.length;
        }
    }

    public Boolean getTareaSwitch() {
        return tareaSwitch;
    }

    public void setTareaSwitch(Boolean tarea) {
        this.tareaSwitch = tarea;
    }

    public void switchTarea() {
        if (tareaSwitch) {
            getObjeto().setRecurrencia(0);
        }
        PrimeFaces.current().ajax().update("frmCrear:panelTarea");
    }

    /*----------------------
    -------GETTERS SETTERS--
    ------------------------*/
    public Tarea getObjeto() {
        return objeto;
    }

    public void setObjeto(Tarea objeto) {
        this.objeto = objeto;
    }

    public List<Tarea> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Tarea> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Tarea> getLazyTarea() {
        return lazyTarea;
    }

    public void setLazyTarea(LazyDataModel<Tarea> lazyTarea) {
        this.lazyTarea = lazyTarea;
    }

    public TareaServicioIface getControlador() {
        return controlador;
    }

    public void setControlador(TareaServicioIface controlador) {
        this.controlador = controlador;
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

    public TareaServicioIface getTareaServicio() {
        return controlador;
    }

    public void setTareaServicio(TareaServicioIface controlador) {
        this.controlador = controlador;
    }

    public List<Agrupador> getListaAgrupadores() {
        if (listaAgrupadores == null) {
            listaAgrupadores = new ArrayList<>();
        }
        return listaAgrupadores;
    }

    public void setListaAgrupadores(List<Agrupador> listaAgrupadores) {
        this.listaAgrupadores = listaAgrupadores;
    }

    public List<Agrupador> getListaAgrupadoresFiltro() {
        return listaAgrupadoresFiltro;
    }

    public void setListaAgrupadoresFiltro(List<Agrupador> listaAgrupadoresFiltro) {
        this.listaAgrupadoresFiltro = listaAgrupadoresFiltro;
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

    public HashMap<Integer, Agrupador> getHashAgrupadores() {

        return hashAgrupadores;
    }

    public void setHashAgrupadores(HashMap<Integer, Agrupador> hashAgrupadores) {
        this.hashAgrupadores = hashAgrupadores;
    }

    public String getMotivoReasignacion() {
        return motivoReasignacion;
    }

    public void setMotivoReasignacion(String motivoReasignacion) {
        this.motivoReasignacion = motivoReasignacion;
    }

    public boolean getRecurrencia() {
        if (getObjeto().getRecurrencia() > Tarea.RECURRENCIA_UNICO || getObjeto().getRecurrencia() == Tarea.RECURRENCIA_NO_RECURRENTE) {
            return true;
        }
        return false;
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

    public ParamConsulta getParamConsultaSolicitudes() {
        return paramConsultaSolicitudes;
    }

    public void setParamConsultaSolicitudes(ParamConsulta paramConsultaSolicitudes) {
        this.paramConsultaSolicitudes = paramConsultaSolicitudes;
    }

    public List<Solicitud> getListaSolicitudes() {
        return listaSolicitudes;
    }

    public void setListaSolicitudes(List<Solicitud> listaSolicitudes) {
        this.listaSolicitudes = listaSolicitudes;
    }

    public HashMap<Integer, Solicitud> getHashSolicitudes() {
        return hashSolicitudes;
    }

    public void setHashSolicitudes(HashMap<Integer, Solicitud> hashSolicitudes) {
        this.hashSolicitudes = hashSolicitudes;
    }

    public LazyDataModel<Solicitud> getLazySolicitud() {
        return lazySolicitud;
    }

    public void setLazySolicitud(LazyDataModel<Solicitud> lazySolicitud) {
        this.lazySolicitud = lazySolicitud;
    }

    public Solicitud getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(Solicitud solicitud) {
        this.solicitud = solicitud;
    }

}
