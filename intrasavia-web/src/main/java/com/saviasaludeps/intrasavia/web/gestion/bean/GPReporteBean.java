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
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.PostConstruct;
import org.primefaces.PrimeFaces;
import org.springframework.beans.factory.annotation.Autowired;
import software.xdev.chartjs.model.charts.BarChart;
import software.xdev.chartjs.model.charts.PieChart;
import software.xdev.chartjs.model.color.RGBAColor;
import software.xdev.chartjs.model.data.BarData;
import software.xdev.chartjs.model.data.PieData;
import software.xdev.chartjs.model.dataset.BarDataset;
import software.xdev.chartjs.model.dataset.PieDataset;
import software.xdev.chartjs.model.options.BarOptions;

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
    private String graficaBarraTareas;
    private String graficaTortaTareas;
    private String graficaBarraActividades;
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
        Date fechaInicio = casterarLocalDateToDate((LocalDate) this.getParamConsulta().getParametroConsulta1());
        Date fechaFin = casterarLocalDateToDate((LocalDate) this.getParamConsulta().getParametroConsulta2());
        int tipo = calcularTiempos(fechaInicio, fechaFin);

        List<String> etiquetasTiempo = generarEtiquetasTiempo(fechaInicio, fechaFin, tipo);

        // ================= Pie Chart =================
        PieDataset pieDataset = new PieDataset()
                .setData(generarDataTorta())
                .setLabel("Distribución de tareas por estado")
                .addBackgroundColors(
                        new RGBAColor(255, 99, 132),
                        new RGBAColor(54, 162, 235),
                        new RGBAColor(255, 205, 86),
                        new RGBAColor(75, 192, 192),
                        new RGBAColor(201, 203, 207)
                );

        this.graficaTortaTareas = new PieChart()
                .setData(new PieData()
                        .addDataset(pieDataset)
                        .setLabels(generarLabelsEstados())).toJson();

        // ================= Bar Chart de Tareas =================
        BarData barDataTareas = new BarData().setLabels(etiquetasTiempo);
        List<String> colores = generarColores();

        for (int i = 0; i <= 4; i++) {
            BarDataset dataset = new BarDataset()
                    .setLabel(obtenerLabelEstado(i))
                    .setData(generarDataBarraTareas(i, fechaInicio, fechaFin, tipo))
                    .setBackgroundColor(colores.get(i));

            barDataTareas.addDataset(dataset);
        }

        this.graficaBarraTareas = new BarChart()
                .setData(barDataTareas)
                .setOptions(new BarOptions().setMaintainAspectRatio(false)).toJson();

        // ================= Bar Chart de Actividades =================
        BarData barDataActividades = new BarData().setLabels(etiquetasTiempo);

        for (int i = 0; i <= 6; i++) {
            BarDataset dataset = new BarDataset()
                    .setLabel(obetenerLabelActividad(i))
                    .setData(generarDataBarraActividades(i, fechaInicio, fechaFin, tipo))
                    .setBackgroundColor(colores.get(i % colores.size()));

            barDataActividades.addDataset(dataset);
        }

        this.graficaBarraActividades = new BarChart()
                .setData(barDataActividades)
                .setOptions(new BarOptions().setMaintainAspectRatio(false)).toJson();

        setMostrarGraficas(true);
    }

    private List<String> generarEtiquetasTiempo(Date inicio, Date fin, int tipo) {
        List<String> etiquetas = new ArrayList<>();
        Calendar cal = calcularTiempoCalendar(inicio, 0);
        SimpleDateFormat formato = (tipo == 0) ? new SimpleDateFormat("MM/yyyy") : new SimpleDateFormat("dd/MM/yyyy");

        while (!cal.getTime().after(fin)) {
            etiquetas.add(formato.format(cal.getTime()));
            if (tipo == 0) {
                cal.add(Calendar.MONTH, 1);
            } else {
                cal.add(Calendar.DAY_OF_WEEK, 1);
            }
        }
        return etiquetas;
    }

    private List<Number> generarDataTorta() {
        List<Number> data = new ArrayList<>();
        for (int i = 0; i <= 4; i++) {
            int contador = 0;
            for (Tarea tarea : getListaTareas()) {
                if (tarea.getEstado() == i) {
                    contador++;
                }
            }
            data.add(contador);
        }
        return data;
    }

    private List<String> generarLabelsEstados() {
        List<String> labels = new ArrayList<>();
        for (int i = 0; i <= 4; i++) {
            labels.add(obtenerLabelEstado(i));
        }
        return labels;
    }

    private List<Number> generarDataBarraTareas(int estado, Date inicio, Date fin, int tipo) {
        List<Number> data = new ArrayList<>();
        Calendar cal = calcularTiempoCalendar(inicio, 0);

        while (!cal.getTime().after(fin)) {
            int contador = 0;
            for (Tarea tarea : getListaTareas()) {
                if (tarea.getEstado() == estado
                        && esMismaUnidadTiempo(tarea.getFechaInicio(), cal.getTime(), tipo)) {
                    contador++;
                }
            }
            data.add(contador);
            if (tipo == 0) {
                cal.add(Calendar.MONTH, 1);
            } else {
                cal.add(Calendar.DAY_OF_WEEK, 1);
            }
        }
        return data;
    }

    private List<Number> generarDataBarraActividades(int tipoActividad, Date inicio, Date fin, int tipo) {
        List<Number> data = new ArrayList<>();
        Calendar cal = calcularTiempoCalendar(inicio, 0);

        while (!cal.getTime().after(fin)) {
            int contador = 0;
            for (Actividad act : getListaActividad()) {
                if (act.getTipo() == tipoActividad
                        && esMismaUnidadTiempo(act.getFechaHora(), cal.getTime(), tipo)) {
                    contador++;
                }
            }
            data.add(contador);
            if (tipo == 0) {
                cal.add(Calendar.MONTH, 1);
            } else {
                cal.add(Calendar.DAY_OF_WEEK, 1);
            }
        }
        return data;
    }

    private boolean esMismaUnidadTiempo(Date fecha1, Date fecha2, int tipo) {
        Calendar cal1 = Calendar.getInstance();
        cal1.setTime(fecha1);
        Calendar cal2 = Calendar.getInstance();
        cal2.setTime(fecha2);

        if (tipo == 0) {
            return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR)
                    && cal1.get(Calendar.MONTH) == cal2.get(Calendar.MONTH);
        } else {
            return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR)
                    && cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR);
        }
    }

    private List<String> generarColores() {
        return Arrays.asList(
                "rgb(255, 99, 132)",
                "rgb(54, 162, 235)",
                "rgb(255, 205, 86)",
                "rgb(75, 192, 192)",
                "rgb(201, 203, 207)",
                "rgb(153, 102, 255)",
                "rgb(255, 159, 64)"
        );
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

    public String getGraficaBarraTareas() {
        return graficaBarraTareas;
    }

    public void setGraficaBarraTareas(String graficaBarraTareas) {
        this.graficaBarraTareas = graficaBarraTareas;
    }

    public String getGraficaTortaTareas() {
        return graficaTortaTareas;
    }

    public void setGraficaTortaTareas(String graficaTortaTareas) {
        this.graficaTortaTareas = graficaTortaTareas;
    }

    public String getGraficaBarraActividades() {
        return graficaBarraActividades;
    }

    public void setGraficaBarraActividades(String graficaBarraActividades) {
        this.graficaBarraActividades = graficaBarraActividades;
    }

    public ActividadRemoto getActividadRemoto() {
        return actividadRemoto;
    }

    public void setActividadRemoto(ActividadRemoto actividadRemoto) {
        this.actividadRemoto = actividadRemoto;
    }

}
