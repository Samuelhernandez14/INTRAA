/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.Reporte;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.servicio.ReporteCuentasMedicasServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;

/**
 *
 * @author admin
 */
@ManagedBean
@ViewScoped
public final class ReporteCuentasMedicasBean extends Url {

    private ReporteCuentasMedicasServicioIface reporteCuentasMedicasServicio;
    private Reporte objeto;

    public Reporte getObjeto() {
        return objeto;
    }

    public void setObjeto(Reporte objeto) {
        this.objeto = objeto;
    }

    public ReporteCuentasMedicasServicioIface getReporteCuentasMedicasServicio() {
        return reporteCuentasMedicasServicio;
    }

    public void setReporteCuentasMedicasServicio(ReporteCuentasMedicasServicioIface reporteCuentasMedicasServicio) {
        this.reporteCuentasMedicasServicio = reporteCuentasMedicasServicio;
    }
    
    
    
    public ReporteCuentasMedicasBean() {
        this.objeto = new Reporte();
        Modulo mod = super.validarModulo(Modulo.ID_FACTURA_REPORTES);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
     
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
        }
    }

    @PostConstruct
    public void postConstruct() {
        listar();
    }
    
    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }
    
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
   
    }
    
     private void procesoFinal() {
        switch (getAccion()) {
            case Url.ACCION_VER:
                  crearLog("Reporte C Medicas",getObjeto().toString());
                  RequestContext.getCurrentInstance().update("frmReportes");
                break;
            case Url.ACCION_CREAR:
            case Url.ACCION_EDITAR:
            case Url.ACCION_GUARDAR:
                //crearLog(getObjeto().toString());
                break;
            case Url.ACCION_MODIFICAR:
            case Url.ACCION_BORRAR:
            case Url.ACCION_LISTAR:
                //crearLog(getObjeto().toString());
                break;
        }
        generarMensajes();
    }
     
      
    public void mostrarFormularioSegunTipoReporte(){
         //setRenderFiltrosPorFecha( usaFiltroPorFechas( this.getObjeto().getIdTipoInforme() ) );
         limpiarFormularioBusqueda();
    }
    
    public void buscarReporte(){
        validar();
        super.setAccion(ACCION_VER);
        getReporteCuentasMedicasServicio().Accion(this);
        procesoFinal();
    }
    
    public void limpiarFormularioBusqueda(){
        RequestContext.getCurrentInstance().update("frmReportes:panelBuscarReportes");
        RequestContext.getCurrentInstance().reset("frmReportes:panelBuscarReportes");
    }
    
    public void validar(){
      if( this.getObjeto().getFechaFinRadicacion() != null && this.getObjeto().getFechaInicioRadicacion() != null ){
        this.getParamConsulta().setParametroConsulta1(this.getObjeto().getFechaInicioRadicacion());
        this.getParamConsulta().setParametroConsulta2(this.getObjeto().getFechaFinRadicacion());
      }
    }
    
}
