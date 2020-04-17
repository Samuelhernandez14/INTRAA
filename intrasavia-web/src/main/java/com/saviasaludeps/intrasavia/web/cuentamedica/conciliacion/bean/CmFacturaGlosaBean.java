/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmFactura;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuestaDetalle;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.servicio.CmFacturaGlosaServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public final class CmFacturaGlosaBean extends Url {

    private CmFacturaGlosaServicioIface cmFacturaGlosaServicio;
    private CmFactura objeto;
    private List<CmFactura> registros;
    private List<CmDetalle> registrosDetalles;
    private LazyDataModel<CmFactura> lazyRegistro;
    private LazyDataModel<CmDetalle> lazyDetalles;

    private HashMap<Integer, Ubicacion> ubicacionesRecursiva;
    private boolean habilitarBusquedaMuliUsuario;
    
    private Date fechaMaximaCalendario;
    
    private List<CmDetalle> registrosDetallesSelected;
    
    public static int TIPO_CAMPO_VALOR_PAGADO_EPS = 1;

    public CmFacturaGlosaBean() {
        this.objeto = new CmFactura();
        Modulo mod = super.validarModulo(Modulo.ID_FACTURA_GLOSAS);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        this.fechaMaximaCalendario = new Date();
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            lazyRegistro = new LazyDataModel<CmFactura>() {
                private List<CmFactura> lista;
                @Override
                public List<CmFactura> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    lista = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return lista;
                }

                @Override
                public Object getRowKey(CmFactura caso) {
                    return caso.getId();
                }

                @Override
                public CmFactura getRowData(String personaId) {
                    Integer id = Integer.valueOf(personaId);
                    for (CmFactura cmFactura : lista) {
                        if (id.equals(cmFactura.getId())) {
                            return cmFactura;
                        }
                    }
                    return null;
                }
            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getCmFacturaGlosaServicio().cargaInial(this);
        listar();
    }

    public CmFacturaGlosaServicioIface getCmFacturaGlosaServicio() {
        return cmFacturaGlosaServicio;
    }

    public void setCmFacturaGlosaServicio(CmFacturaGlosaServicioIface cmFacturaGlosaServicio) {
        this.cmFacturaGlosaServicio = cmFacturaGlosaServicio;
    }

    public CmFactura getObjeto() {
        return objeto;
    }

    public void setObjeto(CmFactura objeto) {
        this.objeto = objeto;
    }

    public LazyDataModel<CmFactura> getLazyRegistro() {
        return lazyRegistro;
    }

    public void setLazyRegistro(LazyDataModel<CmFactura> lazyRegistro) {
        this.lazyRegistro = lazyRegistro;
    }

    public List<CmDetalle> getRegistrosDetalles() {
        return registrosDetalles;
    }

    public void setRegistrosDetalles(List<CmDetalle> registrosDetalles) {
        this.registrosDetalles = registrosDetalles;
    }

    public LazyDataModel<CmDetalle> getLazyDetalles() {
        return lazyDetalles;
    }

    public void setLazyDetalles(LazyDataModel<CmDetalle> lazyDetalles) {
        this.lazyDetalles = lazyDetalles;
    }

    public List<CmDetalle> getRegistrosDetallesSelected() {
        return registrosDetallesSelected;
    }

    public void setRegistrosDetallesSelected(List<CmDetalle> registrosDetallesSelected) {
        this.registrosDetallesSelected = registrosDetallesSelected;
    }
    
    
    public List<CmFactura> getRegistros() {
        return registros;
    }

    public void setRegistros(List<CmFactura> registros) {
        this.registros = registros;
    }
    
    public boolean isHabilitarBusquedaMuliUsuario() {
        return habilitarBusquedaMuliUsuario;
    }

    public void setHabilitarBusquedaMuliUsuario(boolean habilitarBusquedaMuliUsuario) {
        this.habilitarBusquedaMuliUsuario = habilitarBusquedaMuliUsuario;
    }

    public HashMap<Integer, Ubicacion> getUbicacionesRecursiva() {
        return ubicacionesRecursiva;
    }

    public void setUbicacionesRecursiva(HashMap<Integer, Ubicacion> ubicacionesRecursiva) {
        this.ubicacionesRecursiva = ubicacionesRecursiva;
    }

    public Date getFechaMaximaCalendario() {
        return fechaMaximaCalendario;
    }

    public void setFechaMaximaCalendario(Date fechaMaximaCalendario) {
        this.fechaMaximaCalendario = fechaMaximaCalendario;
    }
    
    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }
    
    public void refrescarDetalles() {
        super.setAccion(Url.ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_LISTAR);
        getCmFacturaGlosaServicio().Accion(this);
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getCmFacturaGlosaServicio().Accion(this);
        procesoFinal();
    }
    
    public void verDetalles(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_VER);
        getCmFacturaGlosaServicio().Accion(this);
        inicializarTableDetalles(_id);
        RequestContext.getCurrentInstance().update("frmVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }
    
     public void verDetallesGestionar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_VER);
        getCmFacturaGlosaServicio().Accion(this);
        inicializarTableDetalles(_id);
        RequestContext.getCurrentInstance().update("frmVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoGestionarGlosas').show()");
        procesoFinal();
    }
     
    public void verRespuestaGlosa(int _id) {
        
        List<CmDetalle> detallesSeleccionados = getRegistrosDetallesSelected();
        
        if( detallesSeleccionados.isEmpty() ){
            this.addError("Para realizar la operacion debe seleccionar servicios");
        } else {
            
             CmGlosaRespuestaDetalle respuestaDetalle =   this.getObjeto().getCmGlosaRespuestaDetalle();
  
             respuestaDetalle.setValorAceptadoIpsPrecalculado(BigDecimal.ZERO);
             respuestaDetalle.setValorPagadoEpsPrecalculado(BigDecimal.ZERO);
             respuestaDetalle.setValorFacturadoPrecalculado(BigDecimal.ZERO);
             respuestaDetalle.setValorPendientePrecalculado(BigDecimal.ZERO);
                      
            for (CmDetalle detallesSeleccionado : detallesSeleccionados) {
                respuestaDetalle.setValorAceptadoIpsPrecalculado( 
                                 respuestaDetalle.getValorAceptadoIpsPrecalculado().
                                 add(detallesSeleccionado.getValorAceptadoIps() ).
                                         setScale(4, RoundingMode.HALF_UP)
                               );
                 respuestaDetalle.setValorPagadoEpsPrecalculado(
                                 respuestaDetalle.getValorPagadoEpsPrecalculado().
                                 add( detallesSeleccionado.getValorPagado()).
                                         setScale(4, RoundingMode.HALF_UP)
                                );
                respuestaDetalle.setValorFacturadoPrecalculado(
                                  respuestaDetalle.getValorFacturadoPrecalculado().
                                  add(detallesSeleccionado.getValorFacturado()).
                                          setScale(4, RoundingMode.HALF_UP)
                                );
                respuestaDetalle.setValorPendientePrecalculado(
                                 respuestaDetalle.getValorPendientePrecalculado().
                                 add(detallesSeleccionado.getValorPendiente()).
                                         setScale(4, RoundingMode.HALF_UP)
                               );
                
            }
            
            RequestContext.getCurrentInstance().update("frmVer");
            RequestContext.getCurrentInstance().execute("PF('dialogoRespuestaGlosas').show()");
        }
        procesoFinal();
        
    }
    
    public void conversionPorcentaje(int tipoCampo ){
        MathContext mc  = new MathContext(4);
        CmGlosaRespuestaDetalle respuesta  =  this.getObjeto().getCmGlosaRespuestaDetalle();  

        BigDecimal valorLimite =  respuesta.getValorPendientePrecalculado();
        BigDecimal valorPropuesto  = ( TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo ) ? 
                                       respuesta.getValorPagadoEps() : 
                                       respuesta.getValorAceptadoIps();

        BigDecimal promedio;
        BigDecimal procentajeCalculado = new BigDecimal("0");
       
        if (valorPropuesto != null && valorLimite != null) {
            if (valorPropuesto.compareTo(valorLimite) > 0) {
                String msgError = ( TIPO_CAMPO_VALOR_PAGADO_EPS ==  tipoCampo) ? 
                          "El valor pagado EPS no puede ser mayor que valor suma pendiente" :
                          "El valor aceptado IPS no puede ser mayor que valor suma pendiente";
                this.addError(msgError);
            } else {
                promedio = valorPropuesto.divide(valorLimite, 4, RoundingMode.CEILING);
                procentajeCalculado = promedio.multiply(new BigDecimal(100), mc).setScale(4, RoundingMode.HALF_UP);
            }
        }
        
        if (TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo) {
             respuesta.setPorcentajePagadoEps(procentajeCalculado);
         } else {
             respuesta.setPorcentajeAceptadoIps(procentajeCalculado);
         }
         procesoFinal();
    }
    
     public void conversionValor(int tipoCampo ){
        MathContext mc  = new MathContext(4);
        CmGlosaRespuestaDetalle respuesta  =  this.getObjeto().getCmGlosaRespuestaDetalle(); 
        
        BigDecimal valorFinal = new BigDecimal("0");
 
        BigDecimal porcentaje = (TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo) ? 
                                respuesta.getPorcentajePagadoEps() :
                                respuesta.getPorcentajeAceptadoIps();
        
        BigDecimal valorLimite = respuesta.getValorPendientePrecalculado();
        
        if( porcentaje != null && valorLimite != null ){
            BigDecimal promedio = porcentaje.divide(new  BigDecimal(100), 4, RoundingMode.CEILING);
            valorFinal = promedio.multiply(valorLimite, mc);
        }
        
        if(TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo){
            respuesta.setValorPagadoEps(valorFinal);
        }else{
            respuesta.setValorAceptadoIps(valorFinal);
        }
    }
     
    
     public void responderGlosa() {
         
        boolean validacionProceso = true ;
        CmGlosaRespuestaDetalle respuestaGlosa  =  this.getObjeto().getCmGlosaRespuestaDetalle();  
        
        BigDecimal valorIPS =  respuestaGlosa.getValorAceptadoIps();
        BigDecimal valorEPS =  respuestaGlosa.getValorPagadoEps();
        BigDecimal valorSumaReponder  =  new BigDecimal("0");
      
         if( valorIPS == null && valorEPS == null){
             this.addError("Debe ingresar ( Valor pagado EPS o Valor aceptado IPS) para continuar el proceso.");
             validacionProceso = false;
         }
         
         if( validacionProceso ){
             valorSumaReponder =  valorSumaReponder.add(valorIPS).
                                  add(valorEPS).setScale(4, RoundingMode.HALF_UP);     
            if( valorSumaReponder.compareTo(respuestaGlosa.getValorPendientePrecalculado()) > 0 ){
               this.addError("La sumatora de los valores ingresados no debe superar el Valor suma pendiente.");
               validacionProceso = false;
            }    
         }
         
         if (validacionProceso) {
             super.setAccion(ACCION_GUARDAR);
             getCmFacturaGlosaServicio().Accion(this);
         }

         if (!super.isError()) {
             RequestContext.getCurrentInstance().execute("PF('dialogoRespuestaGlosas').hide();");
         }

        RequestContext.getCurrentInstance().update("frmVer"); 
        procesoFinal();
    }
    
    public void verGlosas(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_LISTAR);
        getCmFacturaGlosaServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVerGlosas').show()");
        procesoFinal();
    }
    
    public void gestionarGlosas(int _id ) {
        RequestContext.getCurrentInstance().update("frmGestionarGlosas");
        RequestContext.getCurrentInstance().execute("PF('dialogoGestionarGlosas').show()");
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case Url.ACCION_VER:
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                    crearLog(getObjeto().toString());
                    break;
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    crearLog(getObjeto().toString());
                    RequestContext.getCurrentInstance().update("frmGlosas");
                    break;
                case Url.ACCION_LISTAR:
                    crearLog(getObjeto().toString());
                    break;
                case Url.ACCION_ADICIONAL_2:
                    switch (getDoAccion()) {
                        case Url.ACCION_LISTAR:
                            crearLog("Buscar Glosas", "Lista de glosas");
                            break;
                        case Url.ACCION_CREAR:
                            crearLog("Crear Gestión", "Creación de Registro");
                            break;
                    }
                    break;
            }
        }
        generarMensajes();
    }
    
    public void inicializarTableDetalles(Integer idFactura){
        
        super.getParamConsulta().setParametroConsulta3(idFactura);
         lazyDetalles = new LazyDataModel<CmDetalle>() {
                private List<CmDetalle> lista;
                @Override
                public List<CmDetalle> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescarDetalles();
                    lista = getRegistrosDetalles();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return lista;
                }

                @Override
                public Object getRowKey(CmDetalle caso) {
                    return caso.getId();
                }

                @Override
                public CmDetalle getRowData(String personaId) {
                    Integer id = Integer.valueOf(personaId);
                    for (CmDetalle cmDetalle : lista) {
                        if (id.equals(cmDetalle.getId())) {
                            return cmDetalle;
                        }
                    }
                    return null;
                }
            };
    }
    
    public void habilitarBusquedaUsuarioMultiple(){
        RequestContext.getCurrentInstance().reset("frmGlosas");
        RequestContext.getCurrentInstance().update("frmGlosas"); 
    }
}
