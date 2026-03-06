/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.web.dailys.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyDailys;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyDia;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyRegistro;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyTarea;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.dailys.servicio.DailyRegistroServicioIface;
import com.saviasaludeps.intrasavia.web.dailys.servicio.DailyTareaServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import static com.saviasaludeps.intrasavia.web.utilidades.Url.ACCION_GUARDAR;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.validator.ValidatorException;
import org.primefaces.PrimeFaces;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;

/**
 *
 * @author AYPUERTA03-0347
 */
@ManagedBean
@ViewScoped
public class DailyRegistroBean extends Url {

    private DailyRegistroServicioIface controlador;
    private DailyRegistro objeto;
    private List<DailyRegistro> registros;
    private LazyDataModel<DailyRegistro> lazyRegistro;
    private List<DailyRegistro> registrosTemporal;
    private DailyTareaServicioIface dailyTareaServicio;

    private List<DailyTarea> listaTareas;
    private HashMap<Integer, DailyTarea> hashTareas;
    private DailyTarea dailyTarea;
    private List<DailyTarea> tareasSeleccionadas;
    private DailyTarea tareaRecienCreada;
    private Boolean tareaSwitch;
    private DailyTarea tareaFinalizar;

    // Finalización solicitada por el usuario en el diálogo: se aplicará al guardar
    private boolean finalizarSolicitado = false;
    private List<DailyTarea> tareasAFinalizar;

    private List<DailyDailys> listaDailys;
    private HashMap<Integer, DailyDailys> hashDailys;
    private DailyDailys dailyDailys;
    private int dailySeleccionado;

    private ParamConsulta paramConsultaDias;
    private List<DailyDia> listaDias;
    private HashMap<Integer, DailyDia> hashDias;
    private DailyDia dailyDias;
    private int diaSeleccionado;
    private List<DailyDia> dias;
    private Date fechaSeleccionada;

    // Indica si el panel está en modo edición de registro (vs. creación)
    private boolean editing = false;
    // Filtro por usuario (solo para quienes tienen privilegio adicional 2 / ver otros usuarios)
    private List<Persona> listaPersonasArea;
    private Integer usuarioFiltroId; // id de GnUsuarios asociado a la persona seleccionada

    private boolean agregarRegistro = false;
    private boolean isLider = false;
    private String tituloPanel = "Crear Registro";
    private boolean habilitarGuardado = true;
    private DailyTarea tareaAnterior;

    public DailyRegistroBean() {
        this.objeto = new DailyRegistro();
        this.tareasSeleccionadas = new ArrayList<>();
        Modulo mod = super.validarModulo(Modulo.ID_DAILY_REGISTROS);
        if (mod == null || getConexion().getUsuario().getPersona() == null || (getConexion().getUsuario().getPersona().isModProyectos() == false)) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());

            lazyRegistro = new LazyDataModel<DailyRegistro>() {
                private List<DailyRegistro> registros;

                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<DailyRegistro> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    registros = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return registros;
                }

            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        // No seleccionar ningún Daily por defecto: la fecha se establecerá sólo cuando el usuario seleccione un Daily
        getDailyRegistroServicio().cargaInial(this);
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        super.setDoAccion(Url.ACCION_ADICIONAL_1);
        procesoFinal();
    }

    public void refrescar() {

        super.setAccion(Url.ACCION_LISTAR);
        getDailyRegistroServicio().Accion(this);

    }

    public void crear() {

        super.setAccion(Url.ACCION_CREAR);
        getDailyRegistroServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmCrear");
        procesoFinal();

    }

    public void crearTarea() {
        dailyTarea = new DailyTarea();
    }

    public void validarFechaFinTarea(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        Date fechaFin = (Date) value;
        Date fechaInicio = (dailyTarea != null) ? dailyTarea.getFechaInicio() : null;

        if (fechaFin != null && fechaInicio != null && fechaFin.before(fechaInicio)) {
            throw new ValidatorException(
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "La fecha fin no puede ser anterior a la fecha inicio.",
                            null));
        }
    }

    public boolean canFinalizar() {
        boolean tieneSeleccion = (tareasSeleccionadas != null && !tareasSeleccionadas.isEmpty())
                || (objeto != null && objeto.getHice() != null);
        return puedeCrearRegistros() && tieneSeleccion;
    }

    public void guardarTarea() {
        dailyTarea.setPersona(super.getConexion().getUsuario().getPersona());
        dailyTarea.setId(0);
        objeto.setHice(dailyTarea);
        objeto.setHace(dailyTarea);
        this.habilitarGuardado = false;
        super.setDoAccion(ACCION_CREAR);
        getDailyRegistroServicio().Accion(this);
        procesoFinal();
        PrimeFaces.current().ajax().update("frmRegistros:HiceMultiple");
    }

    public void guardar() {
        // Validar que se haya seleccionado al menos una tarea
        if (tareasSeleccionadas == null || tareasSeleccionadas.isEmpty()) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "ADVERTENCIA", "Debe seleccionar al menos una tarea"));
            generarMensajes();
            return;
        }

        DailyDia dia = hashDias.get(diaSeleccionado);

        // Crear un registro por cada tarea seleccionada
        boolean todasValidas = true;
        for (DailyTarea tarea : tareasSeleccionadas) {
            DailyRegistro registroTemp = new DailyRegistro();
            registroTemp.setDailyDia(dia);
            registroTemp.setUsuario(super.getConexion().getUsuario());
            registroTemp.setHice(tarea);
            registroTemp.setHace(tarea);
            registroTemp.setDescripcion(getObjeto().getDescripcion());
            registroTemp.setImpedimento(getObjeto().getImpedimento());

            // Validar que no exista duplicado
            if (!validarDuplicadoParaTarea(registroTemp)) {
                todasValidas = false;
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "ADVERTENCIA", "La tarea '" + tarea.getNombre() + "' ya existe para el día seleccionado"));
            } else {
                // Asignar objeto temporalmente y guardar
                this.objeto = registroTemp;
                super.setAccion(ACCION_GUARDAR);
                getDailyRegistroServicio().Accion(this);

                if (super.isError()) {
                    todasValidas = false;
                }
            }
        }

        if (todasValidas && !super.isError()) {
            // Si el usuario confirmó finalizar antes de guardar, aplicar finalización ahora
            if (this.tareasAFinalizar != null && !this.tareasAFinalizar.isEmpty()) {
                getDailyRegistroServicio().finalizarTareas(this);
                // limpiar flags
                this.finalizarSolicitado = false;
                this.tareasAFinalizar = null;
            }

            limpiarCampos();
            this.tareasSeleccionadas = new ArrayList<>();
            this.dailyTarea = new DailyTarea();
            this.habilitarGuardado = true;
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "ÉXITO", "Se agregaron uno o más registros de manera exitosa."));
        }
        procesoFinal();
    }

    public void editar(DailyRegistro registro) {
        this.objeto = registro;
        super.setAccion(Url.ACCION_EDITAR);
        getDailyRegistroServicio().Accion(this);

        // Sincronizar objeto.hice con la instancia de listaTareas/hashTareas para que
        // el select muestre la tarea seleccionada (misma referencia que las opciones)
        if (objeto != null && objeto.getHice() != null && hashTareas != null) {
            Integer idTarea = objeto.getHice().getId();
            if (idTarea != null) {
                DailyTarea tareaEnLista = hashTareas.get(idTarea);
                if (tareaEnLista != null) {
                    objeto.setHice(tareaEnLista);
                }
            }
        }

        // Limpiar selección previa y, si el registro tiene tarea, precargarla
        this.tareasSeleccionadas = new ArrayList<>();
        if (objeto != null && objeto.getHice() != null) {
            this.tareasSeleccionadas.add(objeto.getHice());
            this.habilitarGuardado = false;
        } else {
            this.habilitarGuardado = true;
        }

        this.tareaAnterior = objeto.getHice();
        this.tituloPanel = "Editar Registro";
        this.editing = true;
        // Actualizar componentes relevantes (select y botones)
        PrimeFaces.current().ajax().update("frmRegistros:Hice");
        PrimeFaces.current().ajax().update("frmRegistros:HiceMultiple");
        PrimeFaces.current().ajax().update("frmRegistros:botonesPanel");
        PrimeFaces.current().ajax().update("frmRegistros");
        procesoFinal();
    }

    public void cancelar() {
        this.objeto = new DailyRegistro();
        this.dailyTarea = new DailyTarea();
        this.tareasSeleccionadas = new ArrayList<>();
        // limpiar estado de finalización si el usuario cancela
        this.finalizarSolicitado = false;
        this.tareasAFinalizar = null;
        listaTareas.removeIf(t -> t.getId() == null);
        this.tituloPanel = "Crear Registro";
        this.editing = false;
        this.habilitarGuardado = true;
        PrimeFaces.current().ajax().update("frmRegistros");
    }

    public void modificar() {
        if (validarDuplicadoEditar()) {
            super.setAccion(ACCION_MODIFICAR);
            getDailyRegistroServicio().Accion(this);
            if (!super.isError()) {
                this.objeto = new DailyRegistro();
                this.dailyTarea = new DailyTarea();
                this.tareasSeleccionadas = new ArrayList<>();
                PrimeFaces.current().ajax().update("frmCrear:panelTarea");
                this.tituloPanel = "Crear Registro";
                this.editing = false;
                PrimeFaces.current().ajax().update("frmRegistros");
                this.habilitarGuardado = true;

                // Si se había solicitado finalizar, aplicarlo después de la modificación
                if (this.finalizarSolicitado && this.tareasAFinalizar != null && !this.tareasAFinalizar.isEmpty()) {
                    getDailyRegistroServicio().finalizarTareas(this);
                    this.finalizarSolicitado = false;
                    this.tareasAFinalizar = null;
                }
            }
            this.dailyTarea = new DailyTarea();
            procesoFinal();
        } else {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "ADVERTENCIA", "No se puede crear un registro con la misma tarea para el mismo día"));
            generarMensajes();
        }
    }

    public void borrar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_BORRAR);
        getDailyRegistroServicio().Accion(this);
        procesoFinal();
        this.objeto = new DailyRegistro();
        PrimeFaces.current().ajax().update("frmRegistros");
    }

    /**
     * Finaliza la tarea asociada a un registro concreto, de forma inmediata
     * (sin depender del flujo de creación/guardado del registro).
     */
    public void finalizarTareaIndividual(DailyRegistro registro) {
        try {
            if (registro == null || registro.getHice() == null || registro.getHice().getId() == null) {
                FacesContext.getCurrentInstance().addMessage(
                        null,
                        new FacesMessage(FacesMessage.SEVERITY_WARN,
                                "ADVERTENCIA",
                                "No se encontró la tarea asociada al registro seleccionado"));
                generarMensajes();
                return;
            }

            // Preparar lista de tareas a finalizar (solo esta)
            if (tareasAFinalizar == null) {
                tareasAFinalizar = new ArrayList<>();
            } else {
                tareasAFinalizar.clear();
            }
            tareasAFinalizar.add(registro.getHice());

            // Finalizar inmediatamente vía servicio
            getDailyRegistroServicio().finalizarTareas(this);

            // Refrescar la tabla de registros y tareas en memoria
            refrescar();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(
                    null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "ERROR",
                            "Error al finalizar la tarea: " + e.getMessage()));
            generarMensajes();
        }
    }

    private String mensajeConfirmacionFinalizar;

    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                    crearLog(getObjeto().toString());
                    break;
                case Url.ACCION_GUARDAR:
                    PrimeFaces.current().ajax().update("frmRegistros");
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                case Url.ACCION_LISTAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmRegistros");
                    break;
            }
        }
        generarMensajes();
    }

    /* ---------------------
    -- METODOS AUXILIARES --
    ------------------------
     */
    public String getNombreArchivoExportacion() {
        if (fechaSeleccionada == null) {
            return "registros";
        }

        // Formatear fecha
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String fecha = sdf.format(fechaSeleccionada);

        // Buscar el daily en la lista
        DailyDailys daily = listaDailys.stream()
                .filter(d -> d.getId().equals(dailySeleccionado))
                .findFirst()
                .orElse(null);

        String nombreDaily = (daily != null) ? daily.getNombre().replaceAll("\\s+", "_") : "daily";

        return nombreDaily + "_" + fecha;
    }

    public void onCampoChange() {
        boolean tieneSeleccion = (tareasSeleccionadas != null && !tareasSeleccionadas.isEmpty())
                || (objeto != null && objeto.getHice() != null);
        this.habilitarGuardado = !tieneSeleccion;
    }

    public void onToggleSelect() {
        if (tareasSeleccionadas != null && !tareasSeleccionadas.isEmpty()) {
            habilitarGuardado = false;
        } else {
            habilitarGuardado = true;
        }
    }

    public void limpiarCampos() {
        objeto = new DailyRegistro();
    }

    public void onDailyChange() {
        // Si no hay fecha seleccionada, establecer hoy por defecto; si el usuario ya eligió una fecha, respetarla
        if (fechaSeleccionada == null) {
            fechaSeleccionada = new Date();
        }
        diaSeleccionado = 0;
        getTipoDailySeleccionado();

        validarDailyYDia();
    }

    public boolean puedeCrearRegistros() {
        // Solo puede crear registros si el daily pertenece a su área
        if (dailySeleccionado != 0 && hashDailys != null) {
            DailyDailys dailySeleccionadoObj = hashDailys.get(dailySeleccionado);
            if (dailySeleccionadoObj != null && dailySeleccionadoObj.getArea() != null) {
                Integer areaUsuario = getConexion().getUsuario().getPersona().getArea().getId();
                Integer areaDailySeleccionado = dailySeleccionadoObj.getArea().getId();

                return Objects.equals(areaUsuario, areaDailySeleccionado);
            }
        }

        return false;
    }

    public void onDiaChange() {
        validarDailyYDia();
    }

    public void validarDailyYDia() {
        if (fechaSeleccionada != null && dailySeleccionado != 0) {
            List<DailyDia> diasFiltrados = new ArrayList<>();
            boolean diaEncontrado = false;

            if (listaDias != null) {
                for (DailyDia d : listaDias) {

                    if (d.getDailyDaily() != null
                            && d.getDailyDaily().getId() != null
                            && d.getDailyDaily().getId().equals(dailySeleccionado)) {

                        diasFiltrados.add(d);

                        if (d.getFecha() != null && compararFechas(d.getFecha(), fechaSeleccionada)) {
                            diaSeleccionado = d.getId();
                            diaEncontrado = true;
                        }
                    }
                }
                dias = diasFiltrados;
            }

            if (diaEncontrado) {
                agregarRegistro = true;
                PrimeFaces.current().ajax().update("frmRegistros:mensajeWrapper");
                refrescar();

                if (registros == null) {
                    registros = new ArrayList<>();
                }

                // Cargar tareas con recurrencia que formen parte de los registros del día
                cargarTareasConRecurrenciaDelDia();
            } else {

                agregarRegistro = false;
                diaSeleccionado = 0;
                addMensaje("No existe un día registrado para la fecha seleccionada en este Daily");
                generarMensajes();
                PrimeFaces.current().ajax().update("frmRegistros:mensajeWrapper");
            }

        } else if (dailySeleccionado != 0 && fechaSeleccionada == null) {
            agregarRegistro = false;
            diaSeleccionado = 0;
            List<DailyDia> diasFiltrados = new ArrayList<>();
            if (listaDias != null) {
                for (DailyDia d : listaDias) {
                    if (d.getDailyDaily() != null
                            && d.getDailyDaily().getId() != null
                            && d.getDailyDaily().getId().equals(dailySeleccionado)) {
                        diasFiltrados.add(d);
                    }
                }
                dias = diasFiltrados;
            }
        } else {
            agregarRegistro = false;
            diaSeleccionado = 0;
        }
    }

    private boolean compararFechas(Object fecha1, Date fecha2) {
        try {
            Date date1;

            if (fecha1 instanceof String) {
                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
                date1 = sdf.parse((String) fecha1);
            } else if (fecha1 instanceof Date) {
                date1 = (Date) fecha1;
            } else {
                return false;
            }

            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
            String fecha1Str = sdf.format(date1);
            String fecha2Str = sdf.format(fecha2);

            return fecha1Str.equals(fecha2Str);

        } catch (Exception e) {
            return false;
        }
    }

    public void isEditar() {
        if (getObjeto().getId() != null) {
            modificar();
        } else {
            guardar();
        }
    }

    public void switchTarea() {
        if (tareaSwitch) {
            getDailyTarea().setRecurrencia(0);
        }
        PrimeFaces.current().ajax().update("frmCrear");
    }

    /**
     * Carga las tareas con recurrencia que formen parte de los registros del
     * día actual y las preselecciona en el formulario
     */
    private void cargarTareasConRecurrenciaDelDia() {
        try {
            if (registros == null || registros.isEmpty()) {
                // Si no hay registros, no preseleccionar nada
                return;
            }

            // Obtener las tareas de los registros del día que tengan recurrencia != 0 y != null
            List<DailyTarea> tareasConRecurrencia = new ArrayList<>();

            for (DailyRegistro registro : registros) {
                if (registro.getHice() != null) {
                    DailyTarea tarea = registro.getHice();
                    // Verificar que la tarea tenga recurrencia != 0 y != null
                    if (tarea.getRecurrencia() != null && tarea.getRecurrencia() != 0) {
                        // Evitar duplicados
                        if (!tareasConRecurrencia.stream()
                                .anyMatch(t -> t.getId() != null && t.getId().equals(tarea.getId()))) {
                            tareasConRecurrencia.add(tarea);
                        }
                    }
                }
            }

            // Preseleccionar las tareas en el objeto
            if (!tareasConRecurrencia.isEmpty()) {
                // Si el objeto no tiene hice, crear una lista vacía
                if (objeto.getHice() == null) {
                    // Para múltiples selecciones, necesitamos una lista
                    // pero hice parece ser una sola tarea. Asignamos la primera
                    objeto.setHice(tareasConRecurrencia.get(0));
                }
            }
        } catch (Exception e) {
            // En caso de error, simplemente no preseleccionar nada
        }
    }

    /**
     * Valida si existe duplicado para una tarea específica
     */
    private boolean validarDuplicadoParaTarea(DailyRegistro registroTemp) {
        try {
            if (registroTemp == null || registroTemp.getHice() == null || registroTemp.getDailyDia() == null) {
                return false;
            }

            int tareaId = registroTemp.getHice().getId();
            int diaId = registroTemp.getDailyDia().getId();
            Integer usuarioId = getConexion().getUsuario().getId();

            // Verificar existencia de registro por tarea + día + usuario
            boolean existeRegistro = registros != null
                    && registros.stream().anyMatch(r
                            -> r.getHice() != null && r.getHice().getId() != null && r.getHice().getId().equals(tareaId)
                    && r.getDailyDia() != null && r.getDailyDia().getId() != null && r.getDailyDia().getId().equals(diaId)
                    && r.getUsuario() != null && r.getUsuario().getId() != null && r.getUsuario().getId().equals(usuarioId)
                    );

            return !existeRegistro;
        } catch (Exception e) {
            return true;
        }
    }

    public boolean validarDuplicado() {
        try {
            if (getObjeto() == null || getObjeto().getHice() == null || getObjeto().getDailyDia() == null) {
                return false;
            }

            int tareaId = getObjeto().getHice().getId();
            int diaId = getObjeto().getDailyDia().getId();
            Integer usuarioId = getConexion().getUsuario().getId();
            // 1) Verificar si listaTareas contiene la tarea por id (anyMatch)
            boolean existeTarea = listaTareas != null
                    && listaTareas.stream()
                            .anyMatch(t -> t != null && t.getId() != null && t.getId().equals(tareaId));

            // 2) Verificar existencia de registro por tarea + día + usuario (anyMatch sobre lista de registros)
            boolean existeRegistro = registros != null
                    && registros.stream().anyMatch(r
                            -> r.getHice() != null && r.getHice().getId() != null && r.getHice().getId().equals(tareaId)
                    && r.getDailyDia() != null && r.getDailyDia().getId() != null && r.getDailyDia().getId().equals(diaId)
                    && r.getUsuario() != null && r.getUsuario().getId() != null && r.getUsuario().getId().equals(usuarioId)
                    );

            if (existeRegistro & existeTarea) {
                return false;
            }
            return true;
        } catch (Exception e) {

        }
        return false;
    }

    ;
    
    public boolean validarDuplicadoEditar() {
        try {
            if (getObjeto() == null || getObjeto().getHace() == null || getObjeto().getDailyDia() == null) {
                // Si falta información clave, no bloquear la edición

                return true;
            }

            int tareaId = getObjeto().getHace().getId();
            int diaId = getObjeto().getDailyDia().getId();
            Integer usuarioId = getConexion().getUsuario().getId();
            getObjeto().setHice(getObjeto().getHace());
            // Si la tarea no cambió respecto a la original, siempre permitir la modificación
            if (tareaAnterior != null && tareaAnterior.getId() != null && tareaAnterior.getId().equals(tareaId)) {
                return true;
            }

            // Si la tarea cambió, verificar que no exista OTRO registro (distinto al actual)
            // con la misma tarea + día + usuario
            boolean existeOtroRegistro = registros != null
                    && registros.stream().anyMatch(r
                            -> r.getId() != null
                    && !r.getId().equals(getObjeto().getId())
                    && r.getHice() != null && r.getHice().getId() != null && r.getHice().getId().equals(tareaId)
                    && r.getDailyDia() != null && r.getDailyDia().getId() != null && r.getDailyDia().getId().equals(diaId)
                    && r.getUsuario() != null && r.getUsuario().getId() != null && r.getUsuario().getId().equals(usuarioId)
                    );

            // Si existe otro con misma tarea+día+usuario, NO permitir; en otro caso, permitir
            return !existeOtroRegistro;
        } catch (Exception e) {
            // Ante cualquier error en la validación, no bloquear la modificación
            return true;
        }
        // Caso por defecto: permitir
        // (no debería alcanzarse porque todos los caminos anteriores retornan)
        // pero lo dejamos como seguridad para no bloquear
        // la edición por un fallo inesperado.
    }

    public DailyRegistroServicioIface getDailyRegistroServicio() {
        return controlador;
    }

    public void setDailyRegistroServicio(DailyRegistroServicioIface dailyRegistroServicio) {
        this.controlador = dailyRegistroServicio;
    }

    public DailyRegistroServicioIface getControlador() {
        return controlador;
    }

    public void setControlador(DailyRegistroServicioIface controlador) {
        this.controlador = controlador;
    }

    public DailyRegistro getObjeto() {
        return objeto;
    }

    public void setObjeto(DailyRegistro objeto) {
        this.objeto = objeto;
    }

    public List<DailyRegistro> getRegistros() {
        return registros;
    }

    public void setRegistros(List<DailyRegistro> registros) {
        this.registros = registros;
    }

    public List<DailyRegistro> getRegistrosTemporal() {
        return registrosTemporal;
    }

    public void setRegistrosTemporal(List<DailyRegistro> registrosTemporal) {
        this.registrosTemporal = registrosTemporal;
    }

    public LazyDataModel<DailyRegistro> getLazyRegistro() {
        return lazyRegistro;
    }

    public void setLazyRegistro(LazyDataModel<DailyRegistro> lazyRegistro) {
        this.lazyRegistro = lazyRegistro;
    }

    public DailyTareaServicioIface getDailyTareaServicio() {
        return dailyTareaServicio;
    }

    public void setDailyTareaServicio(DailyTareaServicioIface dailyTareaServicio) {
        this.dailyTareaServicio = dailyTareaServicio;
    }

    public List<DailyTarea> getListaTareas() {
        // En modo edición, asegurarse de incluir la tarea actual aunque ya esté finalizada
        if (editing && objeto != null && objeto.getHice() != null) {
            DailyTarea tareaActual = objeto.getHice();
            if (listaTareas == null) {
                listaTareas = new ArrayList<>();
            }
            boolean existe = false;
            for (DailyTarea t : listaTareas) {
                if (t != null && t.getId() != null && tareaActual.getId() != null
                        && t.getId().equals(tareaActual.getId())) {
                    existe = true;
                    break;
                }
            }
            if (!existe) {
                listaTareas.add(tareaActual);
            }
        }
        return listaTareas;
    }

    public void setListaTareas(List<DailyTarea> listaTareas) {
        this.listaTareas = listaTareas;
    }

    public HashMap<Integer, DailyTarea> getHashTareas() {
        return hashTareas;
    }

    public void setHashTareas(HashMap<Integer, DailyTarea> hashTareas) {
        this.hashTareas = hashTareas;
    }

    public DailyTarea getDailyTarea() {
        return dailyTarea;
    }

    public void setDailyTarea(DailyTarea dailyTarea) {
        this.dailyTarea = dailyTarea;
    }

    /**
     * Indica si la tarea asociada a un registro pertenece al usuario logueado.
     * Se valida contra la persona de la tarea y la persona de la conexión.
     */
    public boolean esTareaDelUsuario(DailyRegistro registro) {
        try {
            if (registro == null || registro.getHice() == null
                    || registro.getHice().getPersona() == null
                    || registro.getHice().getPersona().getId() == null) {
                return false;
            }
            if (getConexion() == null
                    || getConexion().getUsuario() == null
                    || getConexion().getUsuario().getPersona() == null
                    || getConexion().getUsuario().getPersona().getId() == null) {
                return false;
            }
            Integer personaTareaId = registro.getHice().getPersona().getId();
            Integer personaUsuarioId = getConexion().getUsuario().getPersona().getId();
            return Objects.equals(personaTareaId, personaUsuarioId);
        } catch (Exception e) {
            return false;
        }
    }

    public List<DailyDailys> getListaDailys() {
        return listaDailys;
    }

    public void setListaDailys(List<DailyDailys> listaDailys) {
        this.listaDailys = listaDailys;
    }

    public HashMap<Integer, DailyDailys> getHashDailys() {
        return hashDailys;
    }

    public void setHashDailys(HashMap<Integer, DailyDailys> hashDailys) {
        this.hashDailys = hashDailys;
    }

    public DailyDailys getDailyDailys() {
        return dailyDailys;
    }

    public void setDailyDailys(DailyDailys dailyDailys) {
        this.dailyDailys = dailyDailys;
    }

    public int getDailySeleccionado() {
        return dailySeleccionado;
    }

    public void setDailySeleccionado(int dailySeleccionado) {
        this.dailySeleccionado = dailySeleccionado;
    }

    public ParamConsulta getParamConsultaDias() {
        return paramConsultaDias;
    }

    public void setParamConsultaDias(ParamConsulta paramConsultaDias) {
        this.paramConsultaDias = paramConsultaDias;
    }

    public List<DailyDia> getListaDias() {
        return listaDias;
    }

    public void setListaDias(List<DailyDia> listaDias) {
        this.listaDias = listaDias;
    }

    public HashMap<Integer, DailyDia> getHashDias() {
        return hashDias;
    }

    public void setHashDias(HashMap<Integer, DailyDia> hashDias) {
        this.hashDias = hashDias;
    }

    public DailyDia getDailyDias() {
        return dailyDias;
    }

    public void setDailyDias(DailyDia dailyDias) {
        this.dailyDias = dailyDias;
    }

    public boolean isEditing() {
        return editing;
    }

    public void setEditing(boolean editing) {
        this.editing = editing;
    }

    public List<Persona> getListaPersonasArea() {
        return listaPersonasArea;
    }

    public void setListaPersonasArea(List<Persona> listaPersonasArea) {
        this.listaPersonasArea = listaPersonasArea;
    }

    public Integer getUsuarioFiltroId() {
        return usuarioFiltroId;
    }

    public void setUsuarioFiltroId(Integer usuarioFiltroId) {
        this.usuarioFiltroId = usuarioFiltroId;
    }

    public int getDiaSeleccionado() {
        return diaSeleccionado;
    }

    public void setDiaSeleccionado(int diaSeleccionado) {
        this.diaSeleccionado = diaSeleccionado;
    }

    public boolean isAgregarRegistro() {
        return agregarRegistro;
    }

    public void setAgregarRegistro(boolean agregarRegistro) {
        this.agregarRegistro = agregarRegistro;
    }

    public List<DailyDia> getDias() {
        return dias;
    }

    public void setDias(List<DailyDia> dias) {
        this.dias = dias;
    }

    public boolean isIsLider() {
        return isLider;
    }

    public void setIsLider(boolean isLider) {
        this.isLider = isLider;
    }

    public String getTituloPanel() {
        return tituloPanel;
    }

    public void setTituloPanel(String tituloPanel) {
        this.tituloPanel = tituloPanel;
    }

    public DailyTarea getTareaRecienCreada() {
        return tareaRecienCreada;
    }

    public void setTareaRecienCreada(DailyTarea tarea) {
        this.tareaRecienCreada = tarea;

        if (tarea == null) {
            return;
        }

        if (hashTareas == null) {
            hashTareas = new HashMap<>();
        }
        if (listaTareas == null) {
            listaTareas = new ArrayList<>();
        }

        if (tarea.getId() != null) {
            hashTareas.put(tarea.getId(), tarea);
        }

        if (!listaTareas.contains(tarea)) {
            listaTareas.add(tarea);
        }
    }

    public Boolean getTareaSwitch() {
        return tareaSwitch;
    }

    public void setTareaSwitch(Boolean tareaSwitch) {
        this.tareaSwitch = tareaSwitch;
    }

    public DailyTarea getTareaFinalizar() {
        return tareaFinalizar;
    }

    public void setTareaFinalizar(DailyTarea tareaFinalizar) {
        this.tareaFinalizar = tareaFinalizar;
    }

    public boolean isHabilitarGuardado() {
        return habilitarGuardado;
    }

    public void setHabilitarGuardado(boolean habilitarGuardado) {
        this.habilitarGuardado = habilitarGuardado;
    }

    public Date getFechaSeleccionada() {
        return fechaSeleccionada;
    }

    public void setFechaSeleccionada(Date fechaSeleccionada) {
        this.fechaSeleccionada = fechaSeleccionada;
    }

    public DailyTarea getTareaAnterior() {
        return tareaAnterior;
    }

    public void setTareaAnterior(DailyTarea tareaAnterior) {
        this.tareaAnterior = tareaAnterior;
    }

    public List<DailyTarea> getTareasSeleccionadas() {
        return tareasSeleccionadas;
    }

    public void setTareasSeleccionadas(List<DailyTarea> tareasSeleccionadas) {
        this.tareasSeleccionadas = tareasSeleccionadas;
    }

    public String getMensajeConfirmacionFinalizar() {
        return mensajeConfirmacionFinalizar;
    }

    public boolean isFinalizarSolicitado() {
        return finalizarSolicitado;
    }

    public void setFinalizarSolicitado(boolean finalizarSolicitado) {
        this.finalizarSolicitado = finalizarSolicitado;
    }

    public List<DailyTarea> getTareasAFinalizar() {
        return tareasAFinalizar;
    }

    public void setTareasAFinalizar(List<DailyTarea> tareasAFinalizar) {
        this.tareasAFinalizar = tareasAFinalizar;
    }

    /**
     * Retorna el tipo del daily seleccionado (Daily o Reunión). Si no hay daily
     * seleccionado, retorna una cadena vacía.
     */
    public String getTipoDailySeleccionado() {
        if (dailySeleccionado != 0 && hashDailys != null) {
            DailyDailys dailySeleccionadoObj = hashDailys.get(dailySeleccionado);
            if (dailySeleccionadoObj != null) {
                return dailySeleccionadoObj.getTipoString();
            }
        }
        return "";
    }

}
