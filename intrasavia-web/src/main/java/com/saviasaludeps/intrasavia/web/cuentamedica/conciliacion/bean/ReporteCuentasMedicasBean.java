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
import java.util.Calendar;
import java.util.GregorianCalendar;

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
    public static final int PERIODO_MAXIMO_BUSQUEDA_RADICACION = 6;
    public static final int PERIODO_MAXIMO_BUSQUEDA_CUENTAS_MEDICAS = 12;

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
        Reporte reporte = new Reporte();
        reporte.setTipoReporte(this.getObjeto().getTipoReporte());
        this.setObjeto(reporte);
        RequestContext.getCurrentInstance().update("frmReportes:panelBuscarReportes");
        RequestContext.getCurrentInstance().reset("frmReportes:panelBuscarReportes");
    }
    
    public void buscarReporte(){
        if(validar()){
            super.setAccion(ACCION_VER);
            getReporteCuentasMedicasServicio().Accion(this);
        }
        procesoFinal();
    }
    
    public void limpiarFormularioBusqueda(){
        this.setObjeto(new Reporte());
        RequestContext.getCurrentInstance().update("frmReportes:panelBuscarReportes");
        RequestContext.getCurrentInstance().reset("frmReportes:panelBuscarReportes");
    }
    
    public boolean validar(){
        boolean esValida = true;
        
      if( this.getObjeto().getFechaFinRadicacion() != null && this.getObjeto().getFechaInicioRadicacion() != null ){
          if (this.getObjeto().getFechaInicioRadicacion().after(this.getObjeto().getFechaFinRadicacion())) {
               this.addError("La fecha inicial de radicación debe ser menor que fecha final de radicación");
               esValida = false;
          } else {
              esValida = validarAnios();
              if (esValida) {
                  this.getParamConsulta().setParametroConsulta1(this.getObjeto().getFechaInicioRadicacion());
                  this.getParamConsulta().setParametroConsulta2(this.getObjeto().getFechaFinRadicacion());
              }
          }
      }else{
         esValida = false;
         this.addError("Por favor ingrese las fechas de radicación.");
      } 
      
      if( this.getObjeto().getNit() != null && !this.getObjeto().getNit().equals("")){
          if(this.getObjeto().getNit().trim().length()>4){
            this.getParamConsulta().setParametroConsulta3(this.getObjeto().getNit() );     
          }else{
           esValida = false;
           this.addError("El Nit debe tener más de 4 caracteres.");
          } 
      }
      
      if( this.getObjeto().getIps() != null && !this.getObjeto().getIps().equals("")){ 
         if(this.getObjeto().getIps().trim().length() > 4 ){
             this.getParamConsulta().setParametroConsulta4(this.getObjeto().getIps() );
         }else{
           esValida = false;
           this.addError("La Ips debe tener más de 4 caracteres.");
         }
      }
      
      return esValida;
    }
    
    public boolean validarAnios() {
        boolean isValido = true;
        Calendar fechaInicioCalendar = new GregorianCalendar();
        fechaInicioCalendar.setTime(this.getObjeto().getFechaInicioRadicacion());
        Calendar fechaFinCalendar = new GregorianCalendar();
        fechaFinCalendar.setTime(this.getObjeto().getFechaFinRadicacion());
        
        int diferenciaAnios = fechaFinCalendar.get(Calendar.YEAR) - fechaInicioCalendar.get(Calendar.YEAR);
        int diferenciaMeses = diferenciaAnios * 12
                + fechaFinCalendar.get(Calendar.MONTH) - fechaInicioCalendar.get(Calendar.MONTH);
       
        if (diferenciaMeses > PERIODO_MAXIMO_BUSQUEDA_RADICACION
                && PERIODO_MAXIMO_BUSQUEDA_CUENTAS_MEDICAS >= diferenciaMeses) {
            if (this.getObjeto().getNit().equals("") && this.getObjeto().getIps().equals("") ) {
                isValido = false;
                this.addError(" Para la búsqueda en períodos entre "
                        + PERIODO_MAXIMO_BUSQUEDA_RADICACION + " meses y " + PERIODO_MAXIMO_BUSQUEDA_CUENTAS_MEDICAS + " meses,"
                        + " se debe utilizar filtro de Nit o Ips.");
            }
        }
        
        if (isValido && PERIODO_MAXIMO_BUSQUEDA_CUENTAS_MEDICAS < diferenciaMeses) {
            isValido = false;
            this.addError(" El período de búsqueda no debe superar los " + PERIODO_MAXIMO_BUSQUEDA_CUENTAS_MEDICAS + " meses. ");
        }
        
        return isValido;
    }
    
}
