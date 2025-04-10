package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Actividad;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.negocio.gestion.ActividadRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.TareaRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import com.saviasaludeps.intrasavia.web.gestion.servicio.GPReporteServicioIface;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.PostConstruct;
import org.primefaces.PrimeFaces;
import org.primefaces.model.charts.ChartData;
import org.primefaces.model.charts.axes.cartesian.CartesianScales;
import org.primefaces.model.charts.axes.cartesian.linear.CartesianLinearAxes;
import org.primefaces.model.charts.axes.cartesian.linear.CartesianLinearTicks;
import org.primefaces.model.charts.bar.*;
import org.primefaces.model.charts.pie.PieChartDataSet;
import org.primefaces.model.charts.pie.PieChartModel;
import org.springframework.beans.factory.annotation.Autowired;

@ManagedBean
@ViewScoped
public class GPReporteBean extends Url {

    @Autowired
    private GPReporteServicioIface gpReporteServicio;
    private ActividadRemoto actividadRemoto;
    private TareaRemoto tareaRemoto;
    private List<Persona> listaPersonas;
    private List<Proyecto> listaProyectos;
    private List<Tarea> listaTareas;
    private List<Actividad> listaActividad;
    private BarChartModel graficaBarraTareas;
    private PieChartModel graficaTortaTareas;
    private BarChartModel graficaBarraActividades;
    private boolean mostrarGraficas;
    private Date fechaInicio;
    private Date fechaFin;

    //Listas Auxiliares
    public GPReporteBean() {
        this.setParamConsulta(new ParamConsulta());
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
    }

    public void filtrar() {
        getGpReporteServicio().listar(this);
        crearGraficas();
        PrimeFaces.current().ajax().update("frmImpresionAutorizacion:panelGraficas");

    }

    public void crearGraficas() {
        SimpleDateFormat formatoMes = new SimpleDateFormat("MM/yyyy");
        SimpleDateFormat formatoDia = new SimpleDateFormat("dd/MM/yyyy");
        this.graficaBarraTareas = new BarChartModel();
        this.graficaBarraActividades = new BarChartModel();
        ChartData dataBarra = new ChartData();
        ChartData dataBarraActividades = new ChartData();
        this.graficaTortaTareas = new PieChartModel();
        ChartData dataTorta = new ChartData();
        List<Number> listaDataTorta = new ArrayList<Number>();
        PieChartDataSet tortaConjunto = new PieChartDataSet();
        List<String> titulosTorta = new ArrayList<String>();
        List<String> titulos = new ArrayList();
        boolean agregarTitulo = true;
        Date fechaInicio = casterarLocalDateToDate((LocalDate) this.getParamConsulta().getParametroConsulta1());
        Date fechaFin = casterarLocalDateToDate((LocalDate) this.getParamConsulta().getParametroConsulta2());
        int tipo = calcularTiempos(fechaInicio, fechaFin);

        //Colores
        List<String> listaColores = new ArrayList<String>();
        listaColores.add("rgb(255, 99, 132)");
        listaColores.add("rgb(75, 192, 192)");
        listaColores.add("rgb(255, 205, 86)");
        listaColores.add("rgb(201, 203, 207)");
        listaColores.add("rgb(54, 162, 235)");
        listaColores.add("rgb(255, 99, 132)");
        listaColores.add("rgb(75, 192, 192)");
        listaColores.add("rgb(255, 205, 86)");
        listaColores.add("rgb(201, 203, 207)");
        listaColores.add("rgb(54, 162, 235)");

        for (int i = 0; i <= 4; i++) {
            List<Number> listaDataBarraTareas = new ArrayList<Number>();
            Calendar calInicio = calcularTiempoCalendar(fechaInicio, 0);
            Calendar calFin = calcularTiempoCalendar(fechaFin, 1);
            int contadorTorta = 0;
            boolean continuar = true;
            while (continuar) {
                if (!calInicio.getTime().before(fechaFin)) {
                    continuar = false;
                }
                int contadorBarraTareas = 0;
                for (Tarea tarea : getListaTareas()) {
                    if (tarea.getFechaInicio().after(fechaFin)) {
                        break;
                    }
                    long inicio = tarea.getFechaInicio().getTime();
                    long inicioC = calInicio.getTimeInMillis();
                    if (inicioC == inicio && tarea.getEstado() == i) {
                        contadorBarraTareas++;
                        contadorTorta++;
                    }
                }

                listaDataBarraTareas.add(contadorBarraTareas);
                if (tipo == 0) {
                    if (agregarTitulo) {
                        titulos.add(formatoMes.format(calInicio.getTime()));
                    }
                    calInicio.add(Calendar.MONTH, 1);
                    calFin.add(Calendar.MONTH, 1);
                } else {
                    if (agregarTitulo) {
                        titulos.add(formatoDia.format(calInicio.getTime()));
                    }
                    calInicio.add(Calendar.DAY_OF_WEEK, 1);
                    calFin.add(Calendar.DAY_OF_WEEK, 1);
                }
            }

            listaDataTorta.add(contadorTorta);
            BarChartDataSet barraConjunto = new BarChartDataSet();
            barraConjunto.setBackgroundColor(listaColores.get(i));
            String label = (obtenerLabelEstado(i));
            barraConjunto.setLabel(label);
            barraConjunto.setData(listaDataBarraTareas);
            dataBarra.addChartDataSet(barraConjunto);
            titulosTorta.add(label);
            agregarTitulo = false;
        }
        for (int i = 0; i <= 6; i++) {
            List<Number> listaDataBarraActividades = new ArrayList<Number>();
            Calendar calInicio = calcularTiempoCalendar(fechaInicio, 0);
            Calendar calFin = calcularTiempoCalendar(fechaFin, 1);
            boolean continua = true;
            while (continua) {
                if (!calInicio.getTime().before(fechaFin)) {
                    continua = false;
                }
                int contadorBarraActividad = 0;
                for (Actividad act : getListaActividad()) {
                    if (fechaInicio.after(fechaFin)) {
                        break;
                    }
                    long inicio = fechaInicio.getTime();
                    long inicioC = calInicio.getTimeInMillis();
                    if (inicioC == inicio && act.getTipo() == i) {
                        contadorBarraActividad++;
                    }
                }

                listaDataBarraActividades.add(contadorBarraActividad);
                if (tipo == 0) {
                    if (agregarTitulo) {
                        titulos.add(formatoMes.format(calInicio.getTime()));
                    }
                    calInicio.add(Calendar.MONTH, 1);
                    calFin.add(Calendar.MONTH, 1);
                } else {
                    if (agregarTitulo) {
                        titulos.add(formatoDia.format(calInicio.getTime()));
                    }
                    calInicio.add(Calendar.DAY_OF_WEEK, 1);
                    calFin.add(Calendar.DAY_OF_WEEK, 1);
                }
            }
            BarChartDataSet barraConjuntoActividad = new BarChartDataSet();
            barraConjuntoActividad.setBackgroundColor(listaColores.get(i));
            barraConjuntoActividad.setData(listaDataBarraActividades);
            dataBarraActividades.addChartDataSet(barraConjuntoActividad);
            String labelActividad = (obetenerLabelActividad(i));
            barraConjuntoActividad.setLabel(labelActividad);
        }
        //opciones
        BarChartOptions options = new BarChartOptions();
        options.setMaintainAspectRatio(false);
        CartesianScales cScales = new CartesianScales();
        CartesianLinearAxes linearAxes = new CartesianLinearAxes();
        CartesianLinearTicks ticks = new CartesianLinearTicks();
        linearAxes.setTicks(ticks);
        ticks.getStepSize();
        cScales.addYAxesData(linearAxes);
        options.setScales(cScales);
        linearAxes.setBeginAtZero(true);

        //Data para barra tareas
        dataBarra.setLabels(titulos);
        this.graficaBarraTareas.setData(dataBarra);
        this.graficaBarraTareas.setOptions(options);

        //Data para torta
        tortaConjunto.setData(listaDataTorta);
        tortaConjunto.setBackgroundColor(listaColores);
        dataTorta.addChartDataSet(tortaConjunto);
        dataTorta.setLabels(titulosTorta);
        this.graficaTortaTareas.setData(dataTorta);

        //Data para barra Actividades
        dataBarraActividades.setLabels(titulos);
        this.graficaBarraActividades.setData(dataBarraActividades);
        this.graficaBarraActividades.setOptions(options);
        setMostrarGraficas(true);
    }

    public Date casterarLocalDateToDate(LocalDate local) {
        return Date.from(local.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    public Calendar calcularTiempoCalendar(Date fecha, int tipo) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        if (tipo == 0) {
            cal.set(Calendar.HOUR, 0);
            cal.set(Calendar.MINUTE, 0);
            cal.set(Calendar.SECOND, 0);
            cal.set(Calendar.MILLISECOND, 0);
        } else {
            cal.set(Calendar.HOUR, 23);
            cal.set(Calendar.MINUTE, 59);
            cal.set(Calendar.SECOND, 59);
            cal.set(Calendar.MILLISECOND, 999);
        }
        return cal;

    }

    public String obtenerLabelEstado(int estado) {
        switch (estado) {
            case 0:
                return "Pendiente";
            case 1:
                return "En proceso";
            case 2:
                return "Suspendido";
            case 3:
                return "Finalizado";
            case 4:
                return "Cancelado";
            default:
                return "";
        }
    }

    private String obetenerLabelActividad(int actividad) {
        switch (actividad) {
            case 0:
                return "Tiempo";
            case 1:
                return "Reasignación";
            case 2:
                return "Comentario";
            case 3:
                return "Cambio de estado";
            case 4:
                return "Registro";
            case 5:
                return "Inicial";
            case 6:
                return "Avance";
            default:
                return "N/A";
        }
    }

    private int calcularTiempos(Date fechaInicio, Date fechaFin) {

        long diffInMillies = Math.abs(fechaFin.getTime() - fechaInicio.getTime());
        long diffInDays = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);

        if (diffInDays > 30) {
            return 0;
        } else {
            return 1;
        }
    }

    public GPReporteServicioIface getGpReporteServicio() {
        return gpReporteServicio;
    }

    public void setGpReporteServicio(GPReporteServicioIface gpReporteServicio) {
        this.gpReporteServicio = gpReporteServicio;
    }

    public TareaRemoto getTareaRemoto() {
        return tareaRemoto;
    }

    public void setTareaRemoto(TareaRemoto tareaRemoto) {
        this.tareaRemoto = tareaRemoto;
    }

    public List<Persona> getListaPersonas() {
        return listaPersonas;
    }

    public void setListaPersonas(List<Persona> listaPersonas) {
        this.listaPersonas = listaPersonas;
    }

    public List<Proyecto> getListaProyectos() {
        return listaProyectos;
    }

    public void setListaProyectos(List<Proyecto> listaProyectos) {
        this.listaProyectos = listaProyectos;
    }

    public List<Tarea> getListaTareas() {
        return listaTareas;
    }

    public void setListaTareas(List<Tarea> listaTareas) {
        this.listaTareas = listaTareas;
    }

    public List<Actividad> getListaActividad() {
        return listaActividad;
    }

    public void setListaActividad(List<Actividad> listaActividad) {
        this.listaActividad = listaActividad;
    }

    public BarChartModel getGraficaBarraTareas() {
        return graficaBarraTareas;
    }

    public void setGraficaBarraTareas(BarChartModel graficaBarraTareas) {
        this.graficaBarraTareas = graficaBarraTareas;
    }

    public PieChartModel getGraficaTortaTareas() {
        return graficaTortaTareas;
    }

    public void setGraficaTortaTareas(PieChartModel graficaTortaTareas) {
        this.graficaTortaTareas = graficaTortaTareas;
    }

    public boolean isMostrarGraficas() {
        return mostrarGraficas;
    }

    public void setMostrarGraficas(boolean mostrarGraficas) {
        this.mostrarGraficas = mostrarGraficas;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public BarChartModel getGraficaBarraActividades() {
        return graficaBarraActividades;
    }

    public void setGraficaBarraActividades(BarChartModel graficaBarraActividades) {
        this.graficaBarraActividades = graficaBarraActividades;
    }

    public ActividadRemoto getActividadRemoto() {
        return actividadRemoto;
    }

    public void setActividadRemoto(ActividadRemoto actividadRemoto) {
        this.actividadRemoto = actividadRemoto;
    }

}
