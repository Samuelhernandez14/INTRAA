package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.gestion.Actividad;
import com.saviasaludeps.intrasavia.dominio.gestion.Adjunto;
import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.gestion.servicio.TareaServicioIface;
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
import org.primefaces.context.RequestContext;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.primefaces.model.UploadedFile;
import java.util.Calendar;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.UnselectEvent;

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
    private String txtPersona;
    private String focusInput;

    public TareaBean() {
        this.objeto = new Tarea();
        Modulo mod = super.validarModulo(Modulo.ID_TAREAS);
        if (mod == null || getConexion().getUsuario().getPersona()==null || (getConexion().getUsuario().getPersona().getModProyectos()==false)) {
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
                public List<Tarea> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    tareas = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return tareas;
                }

                @Override
                public Object getRowKey(Tarea vendedor) {
                    return vendedor.getId();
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
        this.fechaActual= cal.getTime();
        listar();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getTareaServicio().Accion(this);
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    public void ver(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_VER);
        getTareaServicio().Accion(this);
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
        getTareaServicio().Accion(this);
        this.setTareaSwitch(true);
        getObjeto().setRecurrencia(Tarea.RECURRENCIA_NO_RECURRENTE);
        RequestContext.getCurrentInstance().reset("frmCrear");
        RequestContext.getCurrentInstance().update("frmCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getTareaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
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
            RequestContext.getCurrentInstance().reset("frmEditar");
            RequestContext.getCurrentInstance().update("frmEditar");
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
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
        RequestContext.getCurrentInstance().reset("frmEditarPlantilla");
        RequestContext.getCurrentInstance().update("frmEditarPlantilla");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditarPlantilla').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getTareaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void gestionar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_EDITAR);
        getTareaServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmGestionar");
        RequestContext.getCurrentInstance().update("frmGestionar");
        RequestContext.getCurrentInstance().execute("PF('dialogoGestionar').show()");
        procesoFinal();
    }

    public void modificarGestion() {
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_MODIFICAR);
        getTareaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoGestionar').hide();");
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
                    RequestContext.getCurrentInstance().update("frmTareas");
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                case Url.ACCION_LISTAR:
                    crearLog(getObjeto().toString());
                    RequestContext.getCurrentInstance().update("frmTareas");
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
                            RequestContext.getCurrentInstance().update("frmTareas");
                            break;
                    }
                    break;
                case Url.ACCION_ADICIONAL_3:
                    crearLog("Reasignar Gestión", getObjeto().toString());
                    RequestContext.getCurrentInstance().update("frmTareas");
                    break;
            }
        }
        generarMensajes();
    }
    /*----------------------
    --------FILTROS--------
    ------------------------*/
    public void cargarAgrupacionesFiltro() {
        try {
            Proyecto proyecto = (Proyecto) getParamConsulta().getFiltros().get("proyecto.id");
            listaAgrupadoresFiltro = getTareaServicio().consultarAgrupadoresPorProyecto((proyecto == null) ? null : proyecto.getId());
        } catch (Exception ex)
        {
            addError("Error cargando las carpetas: " + ex.toString());
        }
    }
    
    public void cargarPersonasFiltro() {
        try {
            Area area = (Area) getParamConsulta().getFiltros().get("persona.area.id");
            //listaPersonasFiltro = getTareaServicio().consultarAsignadosPorAreaFiltro((area == null) ? null : area.getId());
        } catch (Exception ex)
        {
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
            if (areasSeleccionadas.length>0) {
                getTareaServicio().consultarAsignadosPorArea(this);
            }
            if (areasSeleccionadas!=null) {
                if (areasSeleccionadas.length==0){
                    this.listaPersonas=null;
                }
            }
        } catch (Exception ex)
        {
            addError("Error cargando los asignados: " + ex.toString());
        }
    }
    
    public void cargarPersonasFiltro(int id) {
        try {
            Integer[] areaId={id};
            areasSeleccionadas=areaId;
            getTareaServicio().consultarAsignadosPorArea(this);
        } catch (Exception ex)
        {
            addError("Error cargando los asignados: " + ex.toString());
        }
    }
    /*----------------------
    --------ASIGNACIONES---
    ------------------------*/  
    public void editarAsignado() {
        listaPersonas = new ArrayList<Persona>();
        areasSeleccionadas= null;
        personasSeleccionadas=null;
        RequestContext.getCurrentInstance().reset("frmAsignar");
        RequestContext.getCurrentInstance().update("frmAsignar");
        RequestContext.getCurrentInstance().execute("PF('dialogoAsignar').show()");
    }
    
    public void modificarAsignado() {
        RequestContext.getCurrentInstance().update("frmCrear:colAsignado");
        RequestContext.getCurrentInstance().execute("PF('dialogoAsignar').hide()");
    }
    
    public void editarAsignadoLista(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_ADICIONAL_3);
        super.setDoAccion(ACCION_EDITAR);
        getTareaServicio().Accion(this);
        listaPersonas = new ArrayList<Persona>();
        areasSeleccionadas= null;
        personasSeleccionadas=null;
        RequestContext.getCurrentInstance().reset("frmReasignar");
        RequestContext.getCurrentInstance().update("frmReasignar");
        RequestContext.getCurrentInstance().execute("PF('dialogoReasignar').show()");
    }
    
    public void modificarAsignadoLista() {
        super.setAccion(ACCION_ADICIONAL_3);
        super.setDoAccion(ACCION_MODIFICAR);
        getTareaServicio().Accion(this);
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
        RequestContext.getCurrentInstance().update("frmEditar:tablaAdjuntos");
    }

    public void borrarAdjunto(int id) {
        for (int i = 0; i < listaAdjuntos.size(); i++) {
            Adjunto adj = listaAdjuntos.get(i);
            if (adj.getId() != null && adj.getId() == id) {
                listaAdjuntos.remove(i);
                break;
            }
        }
        RequestContext.getCurrentInstance().update("frmEditar:tablaAdjuntos");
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
//        if (this.tipoActividadTiempo == false) {
//            actividad.setTipo(2);
//        }
        actividad.setIdInsertar(idInsertar);
        actividad.setPersona(getConexion().getUsuario().getPersona());
        auditoriaGuardar(actividad);
        listaActividades.add(actividad);
        RequestContext.getCurrentInstance().update("frmEditar:tablaActividades");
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
        RequestContext.getCurrentInstance().update("frmEditar:tablaActividades");
    }

    public void borrarActividad(int id) {
        for (int i = 0; i < listaAgrupadores.size(); i++) {
            Actividad activ = listaActividades.get(i);
            if (activ.getId() == id) {
                listaActividades.remove(i);
                break;
            }
        }
        RequestContext.getCurrentInstance().update("frmEditar:tablaActividades");
    }
    
    public String crearEnlaces(String content){
        String[] linksPosibles = content.split(" ");
        for (int i = 0; i < linksPosibles.length; i++){
            if (linksPosibles[i].startsWith("www")) {
                 linksPosibles[i] = "https://" + linksPosibles[i];
            }
            if (linksPosibles[i].startsWith("https://")||linksPosibles[i].startsWith("http://")) {
                linksPosibles[i] = "<a href='"+linksPosibles[i]+"' target='_blank'>"+linksPosibles[i]+"</a>";
            }
        }
        StringBuilder sbStr = new StringBuilder();
        for (int i = 0; i <= (linksPosibles.length-1); i++) {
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
        if (this.personasSeleccionadas==null){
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
        RequestContext.getCurrentInstance().update("frmCrear:panelTarea");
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
        if (getObjeto().getRecurrencia()> Tarea.RECURRENCIA_UNICO || getObjeto().getRecurrencia() == Tarea.RECURRENCIA_NO_RECURRENTE) {
            return true;
        } 
        return false;
    }

    public String getTxtPersona() {
        return txtPersona;
    }

    public void setTxtPersona(String txtPersona) {
        this.txtPersona = txtPersona;
    }
    
    //Carga con sugerencia
    public List<Persona> completarPersona(String nombre) {
        if (nombre!=""){
           this.txtPersona =nombre;
           getControlador().consultarAsignadosPorNombre(this);
        }
        return this.listaPersonasFiltro;
    }
    
    public void handleSelect(SelectEvent event) {
    RequestContext rc = RequestContext.getCurrentInstance();
    rc.execute("$('#namingContainer\\\\:someForm\\\\:someAutoComplete_input').val('');");
    }
    
    public void limpiar(){
        if (getObjeto().getPersona()!=null) {
            getObjeto().setPersona(null);
            RequestContext.getCurrentInstance().update("frmTareas:tablaRegistros:txtPersona");
            RequestContext rc = RequestContext.getCurrentInstance();
            rc.execute("$('#frmTareas\\\\:tablaRegistros\\\\:txtPersona_input').val('')");
            RequestContext.getCurrentInstance().execute("'frmTareas:txtPersona.focus()'");
        }
    }

    public String getFocusInput() {
        return focusInput;
    }

    public void setFocusInput(String focusInput) {
        this.focusInput = focusInput;
    }
        
}
