package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.dominio.gestion.GPReporteTareaEstado;
import com.saviasaludeps.intrasavia.dominio.gestion.GpReporteTarea;
import com.saviasaludeps.intrasavia.dominio.gestion.GpReporteActividad;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import java.util.List;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.model.chart.Axis;
import org.primefaces.model.chart.AxisType;
import org.primefaces.model.chart.BarChartModel;
import org.primefaces.model.chart.ChartSeries;
import com.saviasaludeps.intrasavia.web.gestion.servicio.GPReporteServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.DateUtil;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.annotation.PostConstruct;
import org.primefaces.model.chart.CategoryAxis;
import org.primefaces.model.chart.LineChartModel;
import org.primefaces.model.chart.LineChartSeries;
import org.primefaces.model.chart.MeterGaugeChartModel;
import org.primefaces.model.chart.PieChartModel;

@ManagedBean
@ViewScoped
public class GPReporteBean extends Url {

    private GPReporteServicioIface gpReporteServicio;
    private List<GPReporteTareaEstado> gpReportesPorEstado;
    private List<GpReporteTarea> listaTareasVencidaSinTerminar;
    private List<GpReporteTarea> listaTareasFinalizadas;
    private List<GpReporteTarea> listaTareasPendientes;
    private List<GpReporteActividad> listaActividades;
    private BarChartModel modeloTareas;
    private BarChartModel modeloActividades;
    private MeterGaugeChartModel modeloAcelerador;
    private LineChartModel modeloLinear;
    private LineChartModel modeloLinear2;
    private PieChartModel modeloTorta;
    private Tarea objeto;
    private List<Proyecto> listaProyectos;
    private HashMap<Integer, Proyecto> hashProyectos;
    private List<Agrupador> listaAgrupadores;
    private List<Area> listaAreas;
    private HashMap<Integer, Agrupador> hashAgrupadores;
    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;
    private Proyecto proyectoFiltro;
    private Persona personaFiltro;
    private Agrupador agrupadorFiltro;
    private List<Persona> listaPersonasFiltro;
    private List<GnMaestro> listaSedes;
    private GnMaestro sedeFiltro;
    private Area areaFiltro;
    private int cantidadMaxTareas;
    private int cantidadMaxActividades;
    private String estiloModeloBarras;
    private int tipo;

    public GPReporteBean() {
        Modulo mod = super.validarModulo(Modulo.ID_GP_REPORTES);
        if (mod == null) {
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
        getGpReporteServicio().cargaInial(this);
        Calendar calQuincena = Calendar.getInstance();
        calQuincena.add(Calendar.WEEK_OF_MONTH, -1);
        getParamConsulta().setParametroConsulta2(DateUtil.removerTiempo(calQuincena.getTime()));
        getParamConsulta().setParametroConsulta3(DateUtil.setFinalDia(new Date()));
        this.tipo = GpReporteTarea.TIPO_DIARIO;
        listar();
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        getGpReporteServicio().Accion(this);
        crearModeloDeTareas();
        crearModeloDeActividades();
        crearModeloAcelerador();
        crearModeloLinear();
        crearModeloTorta();
        procesoFinal();
    }

    public void refrescar() {
        try {
            super.setAccion(Url.ACCION_LISTAR);
            getGpReporteServicio().Accion(this);
            if (!listaTareasFinalizadas.isEmpty() || !listaTareasPendientes.isEmpty() || !listaTareasVencidaSinTerminar.isEmpty()) {
                crearModeloDeTareas();
                crearModeloAcelerador();
                crearModeloLinear();
                crearModeloTorta();
            } else {
                addError("Sin resultados");
            }
            procesoFinal();
        } catch (Exception ex) {
            return;
        }
    }

    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    break;
                case Url.ACCION_LISTAR:

                    break;
            }
        }
        generarMensajes();
    }

    /* FILTROS */
    public void cargarAgrupacionesFiltro() {
        try {
            if (proyectoFiltro != null) {
                Proyecto proyecto = new Proyecto(proyectoFiltro.getId());
                listaAgrupadores = getGpReporteServicio().consultarAgrupadoresPorProyecto((proyecto == null) ? null : proyecto.getId());
            } else {
                listaAgrupadores = new ArrayList<Agrupador>();
            }
            refrescar();
        } catch (Exception ex) {
            addError("Error cargando las carpetas: " + ex.toString());
        }
    }

    private List<GpReporteTarea> generarFechas(Date fechaInicio, Date fechaFin, int tipo) {
        List<GpReporteTarea> listaFechas = new ArrayList<>();
        try {
            if (tipo == GpReporteTarea.TIPO_DIARIO) {
                Calendar c = Calendar.getInstance();
                long difMilesimas = Math.abs(fechaInicio.getTime() - fechaFin.getTime());
                long diasConsulta = TimeUnit.DAYS.convert(difMilesimas, TimeUnit.MILLISECONDS);
                for (int x = 0; x < diasConsulta; x++) {
                    listaFechas.add(new GpReporteTarea(fechaInicio, 0));
                    c.setTime(fechaInicio);
                    c.add(Calendar.DAY_OF_MONTH, 1);
                    fechaInicio = c.getTime();
                }
            }
            if (tipo == GpReporteTarea.TIPO_MENSUAL) {
                Calendar cInicio = Calendar.getInstance();
                cInicio.setTime(fechaInicio);
                Calendar cFin = Calendar.getInstance();
                cFin.setTime(fechaFin);
                int diffAnio = cFin.get(Calendar.YEAR) - cInicio.get(Calendar.YEAR);
                int mesesConsulta = diffAnio * 12 + cFin.get(Calendar.MONTH) - cInicio.get(Calendar.MONTH);
                Calendar c = Calendar.getInstance();
                for (int x = 0; x < (mesesConsulta + 1); x++) {
                    listaFechas.add(new GpReporteTarea(fechaInicio, 0));
                    c.setTime(fechaInicio);
                    c.add(Calendar.MONTH, 1);
                    fechaInicio = c.getTime();
                }
            }
        } catch (Exception e) {
            e.printStackTrace(System.out);
        }
        return listaFechas;
    }

    /* MODELOS E INICIALIZADORES PARA LOS GRÁFICOS */
    private void crearModeloDeTareas() {
        modeloTareas = initModeloTareas();
        if (modeloTareas != null) {
            cantidadMaxTareas = (int) (cantidadMaxTareas + (cantidadMaxTareas * 0.05) + 1);
            modeloTareas.setTitle("Tareas por estado");
            modeloTareas.setLegendPosition("nw");
            modeloTareas.setAnimate(true);
            Axis xAxis = modeloTareas.getAxis(AxisType.X);
            xAxis.setLabel("Fecha");
            xAxis.setMin(8);
            xAxis.setMax(100);
            Axis yAxis = modeloTareas.getAxis(AxisType.Y);
            yAxis.setLabel("Cantidad");
            yAxis.setMin(0);
            yAxis.setMax(cantidadMaxTareas);
        }
    }

    private void crearModeloDeActividades() {
        modeloActividades = initModeloActividades();
        if (modeloActividades != null) {
            cantidadMaxActividades = (int) (cantidadMaxActividades + (cantidadMaxActividades * 0.05) + 1);
            modeloTareas.setTitle("Tareas por estado");
            modeloTareas.setLegendPosition("nw");
            modeloTareas.setAnimate(true);
            Axis xAxis = modeloTareas.getAxis(AxisType.X);
            xAxis.setLabel("Fecha");
            xAxis.setMin(8);
            xAxis.setMax(100);
            Axis yAxis = modeloTareas.getAxis(AxisType.Y);
            yAxis.setLabel("Cantidad");
            yAxis.setMin(0);
            yAxis.setMax(cantidadMaxActividades);
        }
    }

    private void crearModeloAcelerador() {
        modeloAcelerador = initMeterGaugeModel();
        modeloAcelerador.setTitle("Tareas Completadas");
        modeloAcelerador.setSeriesColors("CA0F0F,F39016,0087CA,61DC66");
        modeloAcelerador.setMouseoverHighlight(true);
    }

    private LineChartModel initModeloLinear() {
        LineChartModel model = new LineChartModel();
        LineChartSeries series1 = new LineChartSeries();
        series1.setLabel("Gestión kanban");
        series1.set(1, 2);
        series1.set(2, 1);
        series1.set(3, 3);
        series1.set(4, 6);
        series1.set(5, 8);
        LineChartSeries series2 = new LineChartSeries();
        series2.setLabel("Notificación factura");
        series2.set(1, 6);
        series2.set(2, 3);
        series2.set(3, 2);
        series2.set(4, 7);
        series2.set(5, 9);
        model.addSeries(series1);
        model.addSeries(series2);
        return model;
    }

    private void crearModeloTorta() {
        modeloTorta = new PieChartModel();
        modeloTorta.set("Pendientes", 4);
        modeloTorta.set("En ejecución", 2);
        modeloTorta.set("Suspendida", 5);
        modeloTorta.set("Finalizada", 16);
        modeloTorta.set("Cancelada", 15);
        modeloTorta.setTitle("Tareas por estado");
        modeloTorta.setLegendPosition("w");
        modeloTorta.setShadow(true);
    }

    private void crearModeloLinear() {
        modeloLinear = initModeloLinear();
        modeloLinear.setTitle("Tareas por Proyecto");
        modeloLinear.setLegendPosition("e");
        Axis yAxis = modeloLinear.getAxis(AxisType.Y);
        yAxis.setMin(0);
        yAxis.setMax(10);
        modeloLinear2 = initModeloCategoria();
        modeloLinear2.setTitle("Tareas por proyecto");
        modeloLinear2.setLegendPosition("e");
        modeloLinear2.setShowPointLabels(true);
        modeloLinear2.getAxes().put(AxisType.X, new CategoryAxis("Years"));
        yAxis = modeloLinear2.getAxis(AxisType.Y);
        yAxis.setLabel("Births");
        yAxis.setMin(0);
        yAxis.setMax(200);
    }

    private MeterGaugeChartModel initMeterGaugeModel() {
        List<Number> intervals = new ArrayList<Number>() {
            {
                add(20);
                add(50);
                add(120);
                add(220);
            }
        };
        MeterGaugeChartModel modelo = new MeterGaugeChartModel(140, intervals);
        modelo.setShadow(true);
        return modelo;
    }

    private BarChartModel initModeloTareas() {
        try {
            SimpleDateFormat dateFormat = null;
            switch (this.tipo) {
                case GpReporteTarea.TIPO_DIARIO:
                    dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                    break;
                case GpReporteTarea.TIPO_MENSUAL:
                    dateFormat = new SimpleDateFormat("yyyy-MM");
                    break;
                case GpReporteTarea.TIPO_ANUAL:
                    dateFormat = new SimpleDateFormat("yyyy");
                    break;
            }
            List<GpReporteTarea> listaFechas = generarFechas(
                    (Date) getParamConsulta().getParametroConsulta2(),
                    (Date) getParamConsulta().getParametroConsulta3(),
                    this.tipo
            );
            //AGREGAR FECHAS FALTANTES
            for (GpReporteTarea tarea : listaFechas) {
                if (!isSetFecha(getListaTareasVencidaSinTerminar(), dateFormat.format(tarea.getFechaInicio()), dateFormat)) {
                    getListaTareasVencidaSinTerminar().add(tarea);
                }
                if (!isSetFecha(getListaTareasPendientes(), dateFormat.format(tarea.getFechaInicio()), dateFormat)) {
                    getListaTareasPendientes().add(tarea);
                }
                if (!isSetFecha(getListaTareasFinalizadas(), dateFormat.format(tarea.getFechaInicio()), dateFormat)) {
                    getListaTareasFinalizadas().add(tarea);
                }
            }
            Collections.sort(getListaTareasFinalizadas(), new Comparator<GpReporteTarea>() {
                public int compare(GpReporteTarea o1, GpReporteTarea o2) {
                    return o1.getFechaInicio().compareTo(o2.getFechaInicio());
                }
            }
            );
            Collections.sort(getListaTareasPendientes(), new Comparator<GpReporteTarea>() {
                public int compare(GpReporteTarea o1, GpReporteTarea o2) {
                    return o1.getFechaInicio().compareTo(o2.getFechaInicio());
                }
            }
            );
            Collections.sort(getListaTareasVencidaSinTerminar(), new Comparator<GpReporteTarea>() {
                public int compare(GpReporteTarea o1, GpReporteTarea o2) {
                    return o1.getFechaInicio().compareTo(o2.getFechaInicio());
                }
            }
            );
            BarChartModel model = new BarChartModel();
            model.setShowPointLabels(true);
            ChartSeries vencidas = new ChartSeries();
            vencidas.setLabel("Pendientes Vencidas");
            ChartSeries finalizados = new ChartSeries();
            finalizados.setLabel("Finalizadas");
            ChartSeries pendientes = new ChartSeries();
            pendientes.setLabel("Pendientes");
            for (GpReporteTarea tarea : getListaTareasVencidaSinTerminar()) {
                vencidas.set(dateFormat.format(tarea.getFechaInicio()), tarea.getCantidad());
                if (cantidadMaxTareas < tarea.getCantidad()) {
                    cantidadMaxTareas = tarea.getCantidad();
                }
            }
            for (GpReporteTarea tarea : getListaTareasPendientes()) {
                pendientes.set(dateFormat.format(tarea.getFechaInicio()), tarea.getCantidad());
                if (cantidadMaxTareas < tarea.getCantidad()) {
                    cantidadMaxTareas = tarea.getCantidad();
                }
            }
            for (GpReporteTarea tarea : getListaTareasFinalizadas()) {
                finalizados.set(dateFormat.format(tarea.getFechaInicio()), tarea.getCantidad());
                if (cantidadMaxTareas < tarea.getCantidad()) {
                    cantidadMaxTareas = tarea.getCantidad();
                }
            }
            //AGREGAR SERIES AL MODELO
            if (finalizados.getData().size() > 0) {
                model.addSeries(finalizados);
            }
            if (pendientes.getData().size() > 0) {
                model.addSeries(pendientes);
            }
            if (vencidas.getData().size() > 0) {
                model.addSeries(vencidas);
            }
            if (model.getSeries().size() > 0) {
                getAnchoBarrasHorizontales(finalizados.getData().size());
                model.setExtender("extender");
                model.setShowDatatip(false);
                model.setShowPointLabels(true);
                return model;
            } else {
                return null;
            }
        } catch (Exception ex) {
            addError("Error: " + ex.toString());
            return null;
        }
    }

    private BarChartModel initModeloActividades() {
        try {
            BarChartModel model = new BarChartModel();
            model.setShowPointLabels(true);
            ChartSeries actividades = new ChartSeries();
            actividades.setLabel("Actividades de Tiempo");
            for (GpReporteActividad actividad : getListaActividades()) {
                actividades.set(actividad.getNombreCompleto(), actividad.getTotalHoras());
                if (cantidadMaxActividades < actividad.getTotalHoras()) {
                    cantidadMaxTareas = ((int) Math.round(actividad.getTotalHoras()));
                }
            }
            //AGREGAR SERIES AL MODELO
            if (actividades.getData().size() > 0) {
                model.addSeries(actividades);
            }
            if (model.getSeries().size() > 0) {
                getAnchoBarrasHorizontales(actividades.getData().size());
                model.setExtender("extender");
                model.setShowDatatip(false);
                model.setShowPointLabels(true);
                return model;
            } else {
                return null;
            }
        } catch (Exception ex) {
            addError("Error: " + ex.toString());
            return null;
        }
    }
    
    private LineChartModel initModeloCategoria() {
        LineChartModel model = new LineChartModel();
        ChartSeries boys = new ChartSeries();
        boys.setLabel("Boys");
        boys.set("2004", 120);
        boys.set("2005", 100);
        boys.set("2006", 44);
        boys.set("2007", 150);
        boys.set("2008", 25);
        ChartSeries girls = new ChartSeries();
        girls.setLabel("Girls");
        girls.set("2004", 52);
        girls.set("2005", 60);
        girls.set("2006", 110);
        girls.set("2007", 90);
        girls.set("2008", 120);
        model.addSeries(boys);
        model.addSeries(girls);
        return model;
    }

    /* ESTILOS DINAMICOS */
    private void getAnchoBarrasHorizontales(int cantidad) {
        //Altura dinamica
        this.estiloModeloBarras = "height:300px;";
        if (cantidad <= 10) {
            this.estiloModeloBarras += "width:100%;";
        }
        if (cantidad > 10 && cantidad <= 15) {
            this.estiloModeloBarras += "width:1400px;";
        }
        if (cantidad > 15 && cantidad <= 25) {
            this.estiloModeloBarras += "width:2800px;";
        }
        if (cantidad > 25 && cantidad <= 35) {
            this.estiloModeloBarras += "width:3600px;";
        }
        if (cantidad > 35) {
            this.estiloModeloBarras += "width:4800px;";
        }

    }

    /* GETTERS SETTERS */
    public List<GPReporteTareaEstado> getGpReportesPorEstado() {
        return gpReportesPorEstado;
    }

    public void setGpReportesPorEstado(List<GPReporteTareaEstado> gpReportesPorEstado) {
        this.gpReportesPorEstado = gpReportesPorEstado;
    }

    public Tarea getObjeto() {
        return objeto;
    }

    public void setObjeto(Tarea objeto) {
        this.objeto = objeto;
    }

    public GPReporteServicioIface getGpReporteServicio() {
        return gpReporteServicio;
    }

    public void setGpReporteServicio(GPReporteServicioIface gpReporteServicio) {
        this.gpReporteServicio = gpReporteServicio;
    }

    public MeterGaugeChartModel getModeloAcelerador() {
        return modeloAcelerador;
    }

    public void setModeloAcelerador(MeterGaugeChartModel modeloAcelerador) {
        this.modeloAcelerador = modeloAcelerador;
    }

    public LineChartModel getModeloLinear() {
        return modeloLinear;
    }

    public void setModeloLinear(LineChartModel modeloLinear) {
        this.modeloLinear = modeloLinear;
    }

    public LineChartModel getModeloLinear2() {
        return modeloLinear2;
    }

    public void setModeloLinear2(LineChartModel modeloLinear2) {
        this.modeloLinear2 = modeloLinear2;
    }

    public PieChartModel getModeloTorta() {
        return modeloTorta;
    }

    public void setModeloTorta(PieChartModel modeloTorta) {
        this.modeloTorta = modeloTorta;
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

    public Proyecto getProyectoFiltro() {
        return proyectoFiltro;
    }

    public void setProyectoFiltro(Proyecto proyectoFiltro) {
        this.proyectoFiltro = proyectoFiltro;
    }

    public Agrupador getAgrupadorFiltro() {
        return agrupadorFiltro;
    }

    public void setAgrupadorFiltro(Agrupador agrupadorFiltro) {
        this.agrupadorFiltro = agrupadorFiltro;
    }

    public List<Persona> getListaPersonasFiltro() {
        return listaPersonasFiltro;
    }

    public void setListaPersonasFiltro(List<Persona> listaPersonasFiltro) {
        this.listaPersonasFiltro = listaPersonasFiltro;
    }

    public Persona getPersonaFiltro() {
        return personaFiltro;
    }

    public void setPersonaFiltro(Persona personaFiltro) {
        this.personaFiltro = personaFiltro;
    }

    public List<GpReporteTarea> getListaTareasVencidaSinTerminar() {
        return listaTareasVencidaSinTerminar;
    }

    public void setListaTareasVencidaSinTerminar(List<GpReporteTarea> listaTareasVencidaSinTerminar) {
        this.listaTareasVencidaSinTerminar = listaTareasVencidaSinTerminar;
    }

    public List<GnMaestro> getListaSedes() {
        return listaSedes;
    }

    public void setListaSedes(List<GnMaestro> listaSedes) {
        this.listaSedes = listaSedes;
    }

    public GnMaestro getSedeFiltro() {
        return sedeFiltro;
    }

    public void setSedeFiltro(GnMaestro sedeFiltro) {
        this.sedeFiltro = sedeFiltro;
    }

    public List<Area> getListaAreas() {
        return listaAreas;
    }

    public void setListaAreas(List<Area> listaAreas) {
        this.listaAreas = listaAreas;
    }

    public List<GpReporteTarea> getListaTareasFinalizadas() {
        return listaTareasFinalizadas;
    }

    public void setListaTareasFinalizadas(List<GpReporteTarea> listaTareasFinalizadas) {
        this.listaTareasFinalizadas = listaTareasFinalizadas;
    }

    public List<GpReporteTarea> getListaTareasPendientes() {
        return listaTareasPendientes;
    }

    public void setListaTareasPendientes(List<GpReporteTarea> listaTareasPendientes) {
        this.listaTareasPendientes = listaTareasPendientes;
    }

    public Area getAreaFiltro() {
        return areaFiltro;
    }

    public void setAreaFiltro(Area areaFiltro) {
        this.areaFiltro = areaFiltro;
    }

    public String getEstiloModeloBarras() {
        return estiloModeloBarras;
    }

    public void setEstiloModeloBarras(String estiloModeloBarras) {
        this.estiloModeloBarras = estiloModeloBarras;
    }

    private boolean isFechasZero(HashMap<Date, Integer> hashList1, HashMap<Date, Integer> hashList2) {
        //VALIDAR SI HAY UNA FECHA EN 0 EN EL HASLIST1 Y VALIDAR SI ESA MISMA FECHA ESTA EN 0 EN EL HASHLIST2
        for (Map.Entry fechaCantidad1 : hashList1.entrySet()) {
            if ((Integer) fechaCantidad1.getValue() == 0) {
                Integer cantidad = (Integer) hashList2.get(fechaCantidad1.getKey());
                if (cantidad != null) {
                    if (cantidad == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean isSetFecha(final List<GpReporteTarea> listaReporte, String fecha, SimpleDateFormat df) {
        if (listaReporte != null) {
            for (GpReporteTarea tarea : listaReporte) {
                if (df.format(tarea.getFechaInicio()).equals(fecha)) {
                    return true;
                }
            }
        }        
        return false;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public BarChartModel getModeloTareas() {
        return modeloTareas;
    }

    public void setModeloTareas(BarChartModel modeloTareas) {
        this.modeloTareas = modeloTareas;
    }

    public BarChartModel getModeloActividades() {
        return modeloActividades;
    }

    public void setModeloActividades(BarChartModel modeloActividades) {
        this.modeloActividades = modeloActividades;

    }

    public int getCantidadMaxTareas() {
        return cantidadMaxTareas;
    }

    public void setCantidadMaxTareas(int cantidadMaxTareas) {
        this.cantidadMaxTareas = cantidadMaxTareas;
    }

    public int getCantidadMaxActividades() {
        return cantidadMaxActividades;
    }

    public void setCantidadMaxActividades(int cantidadMaxActividades) {
        this.cantidadMaxActividades = cantidadMaxActividades;
    }

    public List<GpReporteActividad> getListaActividades() {
        return listaActividades;
    }

    public void setListaActividades(List<GpReporteActividad> listaActividades) {
        this.listaActividades = listaActividades;
    }
    
}