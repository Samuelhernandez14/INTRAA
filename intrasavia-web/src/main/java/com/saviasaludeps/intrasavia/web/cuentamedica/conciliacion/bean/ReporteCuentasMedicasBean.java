/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmInforme;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.servicio.ReporteCuentasMedicasServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.primefaces.model.StreamedContent;

/**
 *
 * @author admin
 */
@ManagedBean
@ViewScoped
public final class ReporteCuentasMedicasBean extends Url {

    private ReporteCuentasMedicasServicioIface reporteCuentasMedicasServicio;
    private CmInforme objeto;
    public static final int PERIODO_MAXIMO_BUSQUEDA_RADICACION = 6;
    public static final int PERIODO_MAXIMO_BUSQUEDA_CUENTAS_MEDICAS = 12;
    
    private LazyDataModel<CmInforme> lazyInformes;
    private List<CmInforme> registros;
    
    private ParamConsulta paramConsultaUtilitario;
    
    private String mensajeGeneral;

    public CmInforme getObjeto() {
        return objeto;
    }

    public void setObjeto(CmInforme objeto) {
        this.objeto = objeto;
    }

    public ReporteCuentasMedicasServicioIface getReporteCuentasMedicasServicio() {
        return reporteCuentasMedicasServicio;
    }

    public void setReporteCuentasMedicasServicio(ReporteCuentasMedicasServicioIface reporteCuentasMedicasServicio) {
        this.reporteCuentasMedicasServicio = reporteCuentasMedicasServicio;
    }

    public LazyDataModel<CmInforme> getLazyInformes() {
        return lazyInformes;
    }

    public void setLazyInformes(LazyDataModel<CmInforme> lazyInformes) {
        this.lazyInformes = lazyInformes;
    }

    public List<CmInforme> getRegistros() {
        return registros;
    }

    public void setRegistros(List<CmInforme> registros) {
        this.registros = registros;
    }

    public ParamConsulta getParamConsultaUtilitario() {
        if (paramConsultaUtilitario == null) {
            paramConsultaUtilitario = new ParamConsulta();
        }
        return paramConsultaUtilitario;
    }

    public void setParamConsultaUtilitario(ParamConsulta paramConsultaUtilitario) {
        this.paramConsultaUtilitario = paramConsultaUtilitario;
    }

    public String getMensajeGeneral() {
        return mensajeGeneral;
    }

    public void setMensajeGeneral(String mensajeGeneral) {
        this.mensajeGeneral = mensajeGeneral;
    }
      
    public ReporteCuentasMedicasBean() {
        this.objeto = new CmInforme();
        Modulo mod = super.validarModulo(Modulo.ID_FACTURA_REPORTES);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
     
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
              super.setModulo(mod);
            
              lazyInformes = new LazyDataModel<CmInforme>() {

                private List<CmInforme> informes;

                @Override
                public List<CmInforme> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsultaUtilitario().setPrimerRegistro(primerRegistro);
                    getParamConsultaUtilitario().setRegistrosPagina(registrosPagina);
                    getParamConsultaUtilitario().setOrden(orden);
                    getParamConsultaUtilitario().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsultaUtilitario().setFiltros(filtros);
                    refrescar();
                    generarMensajes();
                    informes = getRegistros();
                    setRowCount(getParamConsultaUtilitario().getCantidadRegistros());
                    return informes;
                }

                @Override
                public Object getRowKey(CmInforme conciliacion) {
                    return conciliacion.getId();
                }

                @Override
                public CmInforme getRowData(String conciliacionId) {
                    Integer id = Integer.valueOf(conciliacionId);
                    for (CmInforme informe : informes) {
                        if (id.equals(informe.getId())) {
                            return informe;
                        }
                    }
                    return null;
                }

            };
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
        getReporteCuentasMedicasServicio().Accion(this);
    }
    
     private void procesoFinal() {
        switch (getAccion()) {
            case Url.ACCION_VER:
                  crearLog("Reporte C Medicas",getObjeto().toString());
                  RequestContext.getCurrentInstance().update("frmConsultaInformes");
                break;
            case Url.ACCION_CREAR:
                crearLog("Crear Reporte CM",getObjeto().toString());
                RequestContext.getCurrentInstance().update("frmConsultaInformes");
                break;
            case Url.ACCION_LISTAR:
                crearLog("Listar Reportes CM",getObjeto().toString());
                RequestContext.getCurrentInstance().update("frmConsultaInformes");
                break;
        }
        generarMensajes();
    }
     
      
    public void mostrarFormularioSegunTipoReporte(){
        CmInforme informe = new CmInforme();
        informe.setTipo(this.getObjeto().getTipo());
        this.setObjeto(informe);
        RequestContext.getCurrentInstance().update("frmGenerarReporte:panelBuscarReportes");
        RequestContext.getCurrentInstance().reset("frmGenerarReporte:panelBuscarReportes");
    }
    
    public void generarReporte(){
        if(validar()){
            super.setAccion(ACCION_CREAR);
            getReporteCuentasMedicasServicio().Accion(this);
        }
        if( !this.isError()){
            RequestContext.getCurrentInstance().execute("PF('dialogoGenerarReporte').hide()");
        }
        procesoFinal();
    }
    
    public void limpiarFormularioBusqueda(){
        this.setObjeto(new CmInforme());
        RequestContext.getCurrentInstance().update("frmGenerarReporte:panelBuscarReportes");
        RequestContext.getCurrentInstance().reset("frmGenerarReporte:panelBuscarReportes");
    }
    
    public void verMensajeGeneral( String mensajeGeneral ){
        this.setMensajeGeneral(mensajeGeneral);
        RequestContext.getCurrentInstance().update("frmGeneral");
        RequestContext.getCurrentInstance().reset("frmGeneral");
        RequestContext.getCurrentInstance().execute("PF('dlgGeneral').show()");
    }
    
    public boolean validar(){
        boolean esValida = true;
        
        if (this.getObjeto().getFechaDesde() != null && this.getObjeto().getFechaHasta() != null) {
            /*if (validarExisenciaNitIps() && validarFechaInicioMenor() && validarAnios()) {
                if (esValida) {*/
                    this.getParamConsulta().setParametroConsulta1(this.getObjeto().getFechaDesde());
                    this.getParamConsulta().setParametroConsulta2(this.getObjeto().getFechaHasta());/*
                }
            } else {
                esValida = false;
            }*/
        } else {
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
    
   public boolean validarFechaInicioMenor(){
     boolean isValido = true;
     if (this.getObjeto().getFechaDesde().after(this.getObjeto().getFechaHasta())) {
               this.addError("La fecha inicial de radicación debe ser menor que fecha final de radicación");
               isValido = false;
     }
     return isValido;
   }
   
    public boolean validarExisenciaNitIps() {
        boolean isValido = true;
        if (this.getObjeto().getNit().equals("") && this.getObjeto().getIps().equals("")) {
            this.addError(" Para realizar la búsqueda debe incluir el Nit o Ips. ");
            isValido = false;
        }
        return isValido;
    }
    
    public boolean validarAnios() {
        boolean isValido = true;
        Calendar fechaInicioCalendar = new GregorianCalendar();
        fechaInicioCalendar.setTime(this.getObjeto().getFechaDesde());
        Calendar fechaFinCalendar = new GregorianCalendar();
        fechaFinCalendar.setTime(this.getObjeto().getFechaHasta());
        
        int diferenciaAnios = fechaFinCalendar.get(Calendar.YEAR) - fechaInicioCalendar.get(Calendar.YEAR);
        int diferenciaMeses = diferenciaAnios * 12
                + fechaFinCalendar.get(Calendar.MONTH) - fechaInicioCalendar.get(Calendar.MONTH);
               
        
        if (isValido && PERIODO_MAXIMO_BUSQUEDA_CUENTAS_MEDICAS < diferenciaMeses) {
            isValido = false;
            this.addError(" El período de búsqueda no debe superar los " + PERIODO_MAXIMO_BUSQUEDA_CUENTAS_MEDICAS + " meses. ");
        }
        
        return isValido;
    }
    
    public void verGeneracionInforme(){
        this.setObjeto(new CmInforme());
        RequestContext.getCurrentInstance().reset("frmGenerarReporte");
        RequestContext.getCurrentInstance().update("frmGenerarReporte");
        RequestContext.getCurrentInstance().execute("PF('dialogoGenerarReporte').show()");
        procesoFinal(); 
    }
    
    public boolean habilitarDescarga(CmInforme obj) {
        boolean deshabilitar = false;
        int estado = obj.getEstado();
        if (estado == CmInforme.ESTADO_PROCESO || 
            estado == CmInforme.ESTADO_ERROR || obj.getRegistros() <= 0) {
            deshabilitar = true;
        }
        return deshabilitar;
    }
    
     public boolean validarEstadoError(int estado) {
        boolean deshabilitar = true;
        if ( estado != CmInforme.ESTADO_ERROR) {
            deshabilitar = false;
        }
        return deshabilitar;
    }
    
    public StreamedContent generarArchivoReporte(CmInforme obj) {
        StreamedContent streamedContent = null;
        InputStream stream = null;
        try {
            String archivo = obj.getRuta() + obj.getArchivo();
            Path path = Paths.get(archivo);
            byte[] bytes = Files.readAllBytes(path);
            stream = new ByteArrayInputStream(bytes);
            stream.mark(0);
            streamedContent = new DefaultStreamedContent(stream, "application/txt", obj.getArchivo());
        } catch (IOException ex) {
            streamedContent = null;
            addError("Ocurrió un error descargando el archivo desde la ruta especificada. {"+ex.toString()+"}");
            generarMensajes();
        }finally{
         if( stream != null ){
             try {
                 stream.close();
             } catch (IOException ex) {
                 Logger.getLogger(ReporteCuentasMedicasBean.class.getName()).log(Level.SEVERE, null, ex);
             }
         }
        }
        return streamedContent;
    }
    
}
