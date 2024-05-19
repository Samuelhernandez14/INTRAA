package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Actividad;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.negocio.gestion.TareaRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import com.saviasaludeps.intrasavia.web.gestion.servicio.GPReporteServicioIface;
import java.io.Console;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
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
import org.primefaces.model.charts.pie.PieChartModel;
import org.springframework.beans.factory.annotation.Autowired;

@ManagedBean
@ViewScoped
public class GPReporteBean extends Url {

    @Autowired
    private GPReporteServicioIface gpReporteServicio;
    private TareaRemoto tareaRemoto;
    private List<Persona> listaPersonas;
    private List<Proyecto> listaProyectos;
    private List<Tarea> listaTareas;
    private List<Actividad> listaActividad;
    List<Number> listaEstados = new ArrayList<>();
    private BarChartModel graficaBarraTareas;
    private PieChartModel graficaTortaTareas;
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
        ChartData dataBarra = new ChartData();
        this.graficaTortaTareas = new PieChartModel();
        List<String> titulos = new ArrayList();
        boolean agregarTitulo = true;
        Date fechaInicio = casterarLocalDateToDate((LocalDate) this.getParamConsulta().getParametroConsulta1());
        Date fechaFin = casterarLocalDateToDate((LocalDate) this.getParamConsulta().getParametroConsulta2());  
        int tipo = calcularTiempos(fechaInicio, fechaFin);
        for (int i = 0; i <= 4; i++) {
            List<Number> listaDataBarraTareas = new ArrayList<>();
            int contadorBarraTareas = 0;
            Calendar calInicio = calcularTiempoCalendar(fechaInicio,0);
            Calendar calFin = calcularTiempoCalendar(fechaFin,1);
              while(calInicio.getTime().before(fechaFin)){
                  for (Tarea tarea : getListaTareas()) {
                      if (tarea.getFechaHoraCrea().after(calInicio.getTime())
                              && tarea.getFechaHoraCrea().before(calFin.getTime())
                              && tarea.getEstado() == i) {
                          contadorBarraTareas++;
                          contadorE(tarea.getEstado(), 0);
                      }
//                    if (tarea.getEstado() == i) {
//                        //Llenar torta
//                    }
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
            BarChartDataSet barraConjunto = new BarChartDataSet();
            barraConjunto.setLabel((obtenerLabelEstado(i)));
            barraConjunto.setData(listaEstados);
            dataBarra.addChartDataSet(barraConjunto);
            agregarTitulo = false;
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
        
        dataBarra.setLabels(titulos);
        this.graficaBarraTareas.setData(dataBarra);
        this.graficaBarraTareas.setOptions(options);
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
        switch(estado) {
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

    private List<Number> contadorE(int numero, int tipo) {
        int estado1 = 0;
        int estado2 = 0;
        int estado3 = 0;
        int estado4 = 0;
        int estado5 = 0;

        if (tipo == 0) {
            // Diagrama de barras
            if (numero == 0) {
                estado1 += 1;
            } else if (numero == 1) {
                estado2 += 1;
            } else if (numero == 2) {
                estado3 += 1;
            } else if (numero == 3) {
                estado4 += 1;
            } else if (numero == 4) {
                estado5 += 1;
            }

            listaEstados.add(estado1);
            listaEstados.add(estado2);
            listaEstados.add(estado3);
            listaEstados.add(estado4);
            listaEstados.add(estado5);

        } else {
            //diagrama de tortas
            
        }
        return listaEstados;
    }

}
