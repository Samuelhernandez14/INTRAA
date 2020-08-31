package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.dominio.gestion.GPReporteTareaEstado;
import java.util.List;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.model.chart.Axis;
import org.primefaces.model.chart.AxisType;
import org.primefaces.model.chart.BarChartModel;
import org.primefaces.model.chart.ChartSeries;
import com.saviasaludeps.intrasavia.web.gestion.servicio.GPReporteServicioIface;

@ManagedBean
@ViewScoped
public class GPReporteBean extends Url{
    
    private GPReporteServicioIface gpReportesServicio;
    private List<GPReporteTareaEstado> gpReportesPorEstado;
    private BarChartModel modeloBarras;

    public GPReporteBean (){
        Modulo mod = super.validarModulo(Modulo.ID_GP_REPORTES);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            
        }
    }
    
    private void crearModeloDeBarras() {
        modeloBarras = initBarModel();
 
        modeloBarras.setTitle("Bar Chart");
        modeloBarras.setLegendPosition("ne");
 
        Axis xAxis = modeloBarras.getAxis(AxisType.X);
        xAxis.setLabel("Gender");
 
        Axis yAxis = modeloBarras.getAxis(AxisType.Y);
        yAxis.setLabel("Births");
        yAxis.setMin(0);
        yAxis.setMax(200);
    }
    
    private BarChartModel initBarModel() {
        BarChartModel model = new BarChartModel();
 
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
        girls.set("2007", 135);
        girls.set("2008", 120);
 
        model.addSeries(boys);
        model.addSeries(girls);
 
        return model;
    }

    public GPReporteServicioIface getGpReportesServicio() {
        return gpReportesServicio;
    }

    public void setGpReportesServicio(GPReporteServicioIface gpReportesServicio) {
        this.gpReportesServicio = gpReportesServicio;
    }

    public List<GPReporteTareaEstado> getGpReportesPorEstado() {
        return gpReportesPorEstado;
    }

    public void setGpReportesPorEstado(List<GPReporteTareaEstado> gpReportesPorEstado) {
        this.gpReportesPorEstado = gpReportesPorEstado;
    }

    public BarChartModel getModeloBarras() {
        return modeloBarras;
    }

    public void setModeloBarras(BarChartModel modeloBarras) {
        this.modeloBarras = modeloBarras;
    }


    
    

}
