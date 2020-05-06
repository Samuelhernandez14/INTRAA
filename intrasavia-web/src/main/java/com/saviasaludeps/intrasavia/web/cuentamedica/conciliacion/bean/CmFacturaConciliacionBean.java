/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean;


import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmConciliacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmFactura;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuestaDetalle;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.servicio.CmFacturaConciliacionServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import org.primefaces.event.RowEditEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.ToggleSelectEvent;
import org.primefaces.event.UnselectEvent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public final class CmFacturaConciliacionBean extends Url {

    private CmFacturaConciliacionServicioIface cmFacturaConciliacionServicio;
    private CmFactura objeto;
    private List<CmFactura> registros;
    private List<CmDetalle> registrosDetalles;
    private LazyDataModel<CmFactura> lazyRegistro;
    private LazyDataModel<CmDetalle> lazyDetalles;
    private LazyDataModel<CmGlosaRespuesta> lazyGlosaRespuesta;
    private List<CmGlosaRespuesta> registrosGlosaRespuesta;
    private List<CmGlosaRespuestaDetalle> registrosGlosaRespuestaDetalle;
    private CmGlosaRespuesta cmGlosaRespuesta;
    private LazyDataModel<CmGlosaRespuestaDetalle> lazyGlosaRespuestaDetalle;
    private boolean habilitarBusquedaMuliUsuario;
    private Date fechaMaximaCalendario;
    
    private List<CmFactura> registrosFacturaSelected;
    
    public static int TIPO_CAMPO_VALOR_PAGADO_EPS = 1;
    
    public static final char ACCION_BUSCAR_TODAS_FACTURAS = 'S';
    public static final char ACCION_VER_FACTURA = 'T';
    public static final char ACCION_LISTAR_GLOSA_RESPUESTA = 'U';
    public static final char ACCION_LISTAR_RESPUESTA_DETALLES = 'W';
    public static final char ACCION_LISTAR_DETALLES = 'X';
    public static final char ACCION_GUARDAR_CONCILIACION_IN= 'Z';
    
    private String mensajeGeneral;
    
    private String mensajeFaceGeneral;
    
    CmConciliacion cmConciliacion;
    
    private boolean seleccionarTodosDetalles;
    
    private List<CmDetalle> registrosDetallesSelected;
    
    public boolean seleccionTodasFacturas = false;
    
    private List<CmFactura> registrosConsultaTodasFacturas;
    
    private HashMap<Integer, CmFactura> hashFacturasSelecionadas;
    private HashMap<Integer, CmDetalle> hashDetallesSelecionados;
    
    public CmFacturaConciliacionBean() {
        this.objeto = new CmFactura();
        Modulo mod = super.validarModulo(Modulo.ID_FACTURA_CONCILIACIONES);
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
                    //agrega registros hash datos
                    for (CmFactura factura : lista) {
                        if (getHashFacturasSelecionadas().get(factura.getId()) != null) {
                            getRegistrosFacturaSelected().add(factura);
                        }
                    }
                    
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
        listar();
    }

    public CmFacturaConciliacionServicioIface getCmFacturaConciliacionServicio() {
        return cmFacturaConciliacionServicio;
    }

    public void setCmFacturaConciliacionServicio(CmFacturaConciliacionServicioIface cmFacturaConciliacionServicio) {
        this.cmFacturaConciliacionServicio = cmFacturaConciliacionServicio;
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

    public Date getFechaMaximaCalendario() {
        return fechaMaximaCalendario;
    }

    public void setFechaMaximaCalendario(Date fechaMaximaCalendario) {
        this.fechaMaximaCalendario = fechaMaximaCalendario;
    }

    public List<CmFactura> getRegistrosFacturaSelected() {
        return registrosFacturaSelected;
    }

    public void setRegistrosFacturaSelected(List<CmFactura> registrosFacturaSelected) {
        this.registrosFacturaSelected = registrosFacturaSelected;
    }

    public LazyDataModel<CmGlosaRespuesta> getLazyGlosaRespuesta() {
        return lazyGlosaRespuesta;
    }

    public void setLazyGlosaRespuesta(LazyDataModel<CmGlosaRespuesta> lazyGlosaRespuesta) {
        this.lazyGlosaRespuesta = lazyGlosaRespuesta;
    }

    public List<CmGlosaRespuesta> getRegistrosGlosaRespuesta() {
        return registrosGlosaRespuesta;
    }

    public void setRegistrosGlosaRespuesta(List<CmGlosaRespuesta> registrosGlosaRespuesta) {
        this.registrosGlosaRespuesta = registrosGlosaRespuesta;
    }

    public List<CmGlosaRespuestaDetalle> getRegistrosGlosaRespuestaDetalle() {
        return registrosGlosaRespuestaDetalle;
    }

    public void setRegistrosGlosaRespuestaDetalle(List<CmGlosaRespuestaDetalle> registrosGlosaRespuestaDetalle) {
        this.registrosGlosaRespuestaDetalle = registrosGlosaRespuestaDetalle;
    }

    public CmGlosaRespuesta getCmGlosaRespuesta() {
        return cmGlosaRespuesta;
    }

    public void setCmGlosaRespuesta(CmGlosaRespuesta cmGlosaRespuesta) {
        this.cmGlosaRespuesta = cmGlosaRespuesta;
    }

    public LazyDataModel<CmGlosaRespuestaDetalle> getLazyGlosaRespuestaDetalle() {
        return lazyGlosaRespuestaDetalle;
    }

    public void setLazyGlosaRespuestaDetalle(LazyDataModel<CmGlosaRespuestaDetalle> lazyGlosaRespuestaDetalle) {
        this.lazyGlosaRespuestaDetalle = lazyGlosaRespuestaDetalle;
    }
    
    
    public CmConciliacion getCmConciliacion() {
        if(cmConciliacion == null){
            cmConciliacion = new CmConciliacion();
        }
        return cmConciliacion;
    }

    public void setCmConciliacion(CmConciliacion cmConciliacion) {
        this.cmConciliacion = cmConciliacion;
    }

    public String getMensajeGeneral() {
        return mensajeGeneral;
    }

    public void setMensajeGeneral(String mensajeGeneral) {
        this.mensajeGeneral = mensajeGeneral;
    }

    public boolean isSeleccionarTodosDetalles() {
        return seleccionarTodosDetalles;
    }

    public void setSeleccionarTodosDetalles(boolean seleccionarTodosDetalles) {
        this.seleccionarTodosDetalles = seleccionarTodosDetalles;
    }

    public List<CmDetalle> getRegistrosDetallesSelected() {
        return registrosDetallesSelected;
    }

    public void setRegistrosDetallesSelected(List<CmDetalle> registrosDetallesSelected) {
        this.registrosDetallesSelected = registrosDetallesSelected;
    }

    public String getMensajeFaceGeneral() {
        return mensajeFaceGeneral;
    }

    public void setMensajeFaceGeneral(String mensajeFaceGeneral) {
        this.mensajeFaceGeneral = mensajeFaceGeneral;
    }

    public boolean isSeleccionTodasFacturas() {
        return seleccionTodasFacturas;
    }

    public void setSeleccionTodasFacturas(boolean seleccionTodasFacturas) {
        this.seleccionTodasFacturas = seleccionTodasFacturas;
    }

    public List<CmFactura> getRegistrosConsultaTodasFacturas() {
        return registrosConsultaTodasFacturas;
    }

    public void setRegistrosConsultaTodasFacturas(List<CmFactura> registrosConsultaTodasFacturas) {
        this.registrosConsultaTodasFacturas = registrosConsultaTodasFacturas;
    }

    public HashMap<Integer, CmFactura> getHashFacturasSelecionadas() {
        if (hashFacturasSelecionadas == null) {
            hashFacturasSelecionadas = new HashMap<>();
        }
        return hashFacturasSelecionadas;
    }

    public void setHashFacturasSelecionadas(HashMap<Integer, CmFactura> hashFacturasSelecionadas) {
        this.hashFacturasSelecionadas = hashFacturasSelecionadas;
    }

    public HashMap<Integer, CmDetalle> getHashDetallesSelecionados() {
        if (hashDetallesSelecionados == null) {
            hashDetallesSelecionados = new HashMap<>();
        }
        return hashDetallesSelecionados;
    }

    public void setHashDetallesSelecionados(HashMap<Integer, CmDetalle> hashDetallesSelecionados) {
        this.hashDetallesSelecionados = hashDetallesSelecionados;
    }

    
    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getCmFacturaConciliacionServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmConciliaciones");        
    }
    
    public void refrescarGlosaRespuesta() {
        super.setAccion(ACCION_VER);
        super.setDoAccion(ACCION_LISTAR_GLOSA_RESPUESTA);
        getCmFacturaConciliacionServicio().Accion(this);
        procesoFinal();
    }
    
    public void refrescarDetalles() {
        super.setAccion(ACCION_VER);
        super.setDoAccion(ACCION_LISTAR_DETALLES);
        getCmFacturaConciliacionServicio().Accion(this);
    }
    
     public void refrescarGlosaRespuestaDetalle() {
        super.setAccion(ACCION_VER);
        super.setDoAccion(ACCION_LISTAR_RESPUESTA_DETALLES);
        getCmFacturaConciliacionServicio().Accion(this);
        procesoFinal();
    }

    public void verFactura(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        super.setDoAccion(ACCION_VER_FACTURA);
        getCmFacturaConciliacionServicio().Accion(this);
        inicializarTableDetalles(_id);
        inicializarTablaGlosaRespuesta( );
        RequestContext.getCurrentInstance().update("frmVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }
    
    public void verRespuestaDestallesGlosa(int _idGlosaRespuesta) {
        super.getParamConsulta().setParametroConsulta4(_idGlosaRespuesta);
        super.setAccion(ACCION_VER);
        super.setDoAccion(ACCION_LISTAR_RESPUESTA_DETALLES);
        getCmFacturaConciliacionServicio().Accion(this);
        inicializarTablaGlosaRespuestaDetalles( );
        RequestContext.getCurrentInstance().reset("frmVerGlosaRespuesas");
        RequestContext.getCurrentInstance().update("frmVerGlosaRespuesas");
        RequestContext.getCurrentInstance().execute("PF('dialogoVerGlosaRespuestaDetalles').show()");
        procesoFinal();
    }
    
    public void verGestionarConciliaciones(  ) {

        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_LISTAR);
        
        limpiarFormularioResponderConciliacion();
        
        this.getRegistrosFacturaSelected().clear();
        List<CmFactura> factuasSeleccionadas = new ArrayList<>();
        boolean esValidoProceso = true;
   
        if (getHashFacturasSelecionadas() == null || getHashFacturasSelecionadas().isEmpty()) {
            this.addError("Para realizar la operación debe seleccionar facturas");
            esValidoProceso = false;
        }
        
        for (Map.Entry<Integer, CmFactura> entry : getHashFacturasSelecionadas().entrySet()) {
            Integer key = entry.getKey();
            CmFactura factura = entry.getValue();
            factura.setValorAceptadoIPS(null);
            factura.setValorPagadoEPS(null);
            factura.setPorcentajePagadoEPS(null);
            factura.setPorcentajeAceptadoIPS(null);
            factuasSeleccionadas.add(factura);
            this.getRegistrosFacturaSelected().add(factura);
        }
        
        
        if( esValidoProceso && this.getParamConsulta().getFiltros() != null &&
            this.getParamConsulta().getFiltros().size() > 2){
            this.addError("Para realizar la operación no debe existir mas de 1 filtro aplicado a la lista");
            esValidoProceso = false;
        }
        
        if (esValidoProceso) {
            String nitUnificado = "";
            for (CmFactura factura : factuasSeleccionadas) {
                if (nitUnificado.equals("")) {
                    nitUnificado = factura.getNit();
                }
                if (!factura.getNit().equals(nitUnificado)) {
                    addError("Las facturas deben tener el mismo Nit para ser procesadas");
                    esValidoProceso = false;
                    break;
                }
            }
        }
        
        
        if(esValidoProceso){
            
            CmConciliacion conciliacion =   this.getCmConciliacion();
            
             conciliacion.setValorFacturasGlosaInicialPrecalculado(BigDecimal.ZERO);
             conciliacion.setValorFacturasPendienteActualPrecalculado(BigDecimal.ZERO);
             conciliacion.setValorFacturasPrecalculado(BigDecimal.ZERO);
                    
              for (CmFactura factura : factuasSeleccionadas) {
                conciliacion.setValorFacturasGlosaInicialPrecalculado(
                        conciliacion.getValorFacturasGlosaInicialPrecalculado().
                                add(factura.getValorInicialGlosa()).
                                setScale(4, RoundingMode.HALF_UP)
                );
                conciliacion.setValorFacturasPendienteActualPrecalculado(
                        conciliacion.getValorFacturasPendienteActualPrecalculado().
                                add(factura.getValorPendienteActual()).
                                setScale(4, RoundingMode.HALF_UP)
                );
                conciliacion.setValorFacturasPrecalculado(
                        conciliacion.getValorFacturasPrecalculado().
                                add(factura.getValorFactura()).
                                setScale(4, RoundingMode.HALF_UP)
                );

            } 
              
            actualizaBloqueoFacturas(true);
            if (!this.isError()) {
                getHashFacturasSelecionadas().clear();
                RequestContext.getCurrentInstance().update("frmResponderConciliaciones");
                RequestContext.getCurrentInstance().execute("PF('dialogoGestionarConciliaciones').show()");
            }
   
        }
        procesoFinal();
    }
    
    public void verConciliarIndividual(int _idFactura) {
        getObjeto().setId(_idFactura); 
        super.getParamConsulta().setParametroConsulta3(_idFactura);
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_VER_FACTURA);
        setSeleccionarTodosDetalles(false);
        getCmFacturaConciliacionServicio().Accion(this);
        if(getRegistrosDetallesSelected() != null){
              getRegistrosDetallesSelected().clear();
        }
        inicializarTableDetalles( _idFactura);
        inicializarTablaGlosaRespuesta( );
        RequestContext.getCurrentInstance().update("frmVerConciliacionIndividual");
        RequestContext.getCurrentInstance().execute("PF('dialogoVerConciliacionIndividual').show()");
        procesoFinal();
    }
       
    public void verConciliarRespuesta(int _id) {
        
        List<CmDetalle> detallesSeleccionados = this.getRegistrosDetallesSelected();
        
        if( isSeleccionarTodosDetalles() ){
          detallesSeleccionados = this.getObjeto().getListaCmDetalles();
          this.setRegistrosDetallesSelected(detallesSeleccionados);
        }
        
        limpiarFormularioRepuestaIndividual();
        
        if( detallesSeleccionados.isEmpty() ){
            this.addError("Para realizar la operación debe seleccionar servicios");
        } else {
            
             CmGlosaRespuestaDetalle respuestaDetalle =   this.getObjeto().getCmGlosaRespuestaDetalle();
  
             respuestaDetalle.setValorAceptadoIpsPrecalculado(BigDecimal.ZERO);
             respuestaDetalle.setValorPagadoEpsPrecalculado(BigDecimal.ZERO);
             respuestaDetalle.setValorFacturadoPrecalculado(BigDecimal.ZERO);
             respuestaDetalle.setValorPendienteActualPrecalculado(BigDecimal.ZERO);
                      
            for (CmDetalle detallesSeleccionado : detallesSeleccionados) {
                respuestaDetalle.setValorAceptadoIpsPrecalculado( 
                                 respuestaDetalle.getValorAceptadoIpsPrecalculado().
                                 add(detallesSeleccionado.getValorAceptadoIPS() ).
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
                respuestaDetalle.setValorPendienteActualPrecalculado(
                                 respuestaDetalle.getValorPendienteActualPrecalculado().
                                 add(detallesSeleccionado.getValorPendienteActual()).
                                         setScale(4, RoundingMode.HALF_UP)
                               );
                
            } 
            
            actualizaBloqueoFactura( true );
            
            if ( !this.isError() ) {
                RequestContext.getCurrentInstance().reset("frmConciliacionIndividualResponder");
                RequestContext.getCurrentInstance().update("frmConciliacionIndividualResponder");
                RequestContext.getCurrentInstance().execute("PF('dialogoConciliacionIndividualResponder').show()");
            }else{
                RequestContext.getCurrentInstance().update("frmVerConciliacionIndividual");
            }         
        } 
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
                    RequestContext.getCurrentInstance().update("frmConciliaciones");
                    break;
                case Url.ACCION_LISTAR:
                    crearLog(getObjeto().toString());
                    break;
                case Url.ACCION_ADICIONAL_1:
                    switch (getDoAccion()) {
                        case Url.ACCION_LISTAR:
                            crearLog("Gestionar", "Lista de Registros a conciliar");
                            break;
                        case Url.ACCION_GUARDAR:
                              crearLog("Crear conciliacion", "Creación de Conciliacion");
                              RequestContext.getCurrentInstance().update("frmConciliaciones");
                            break;
                    }
                    break;
                    
                case Url.ACCION_ADICIONAL_2:
                    switch (getDoAccion()) {
                        case ACCION_GUARDAR_CONCILIACION_IN:
                              crearLog("Crear conciliacion individual", "Creación de Conciliacion");
                              RequestContext.getCurrentInstance().update("frmConciliaciones");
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
    
    public void inicializarTablaGlosaRespuesta( ){ 
         lazyGlosaRespuesta = new LazyDataModel<CmGlosaRespuesta>() {
             private List<CmGlosaRespuesta> lista;

             @Override
             public List<CmGlosaRespuesta> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                 getParamConsulta().setPrimerRegistro(primerRegistro);
                 getParamConsulta().setRegistrosPagina(registrosPagina);
                 getParamConsulta().setOrden(orden);
                 getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                 getParamConsulta().setFiltros(filtros);
                 refrescarGlosaRespuesta();
                 lista = getRegistrosGlosaRespuesta();
                 setRowCount(getParamConsulta().getCantidadRegistros());
                 return lista;
             }

             @Override
             public Object getRowKey(CmGlosaRespuesta respuesta) {
                 return respuesta.getId();
             }

             @Override
             public CmGlosaRespuesta getRowData(String respuestaId) {
                 Integer id = Integer.valueOf(respuestaId);
                 for (CmGlosaRespuesta cmRespuesta : lista) {
                     if (id.equals(cmRespuesta.getId())) {
                         return cmRespuesta;
                     }
                 }
                 return null;
             }
         };
    }
    
    public void inicializarTablaGlosaRespuestaDetalles( ){   
         lazyGlosaRespuestaDetalle = new LazyDataModel<CmGlosaRespuestaDetalle>() {
                private List<CmGlosaRespuestaDetalle> lista;
                @Override
                public List<CmGlosaRespuestaDetalle> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescarGlosaRespuestaDetalle();
                    lista = getRegistrosGlosaRespuestaDetalle();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return lista;
                }

                @Override
                public Object getRowKey(CmGlosaRespuestaDetalle cmGlosaRespuestaDetalle) {
                    return cmGlosaRespuestaDetalle.getId();
                }

                @Override
                public CmGlosaRespuestaDetalle getRowData(String personaId) {
                    Integer id = Integer.valueOf(personaId);
                    for (CmGlosaRespuestaDetalle cmGlosaRespuestaDetalle : lista) {
                        if (id.equals(cmGlosaRespuestaDetalle.getId())) {
                            return cmGlosaRespuestaDetalle;
                        }
                    }
                    return null;
                }
            };
    }
    
    public void conversionPorcentaje(int tipoCampo ){
        //MathContext mc  = new MathContext(4);
        CmConciliacion cmConciliacion =  this.getCmConciliacion();  

        BigDecimal valorLimite =  cmConciliacion.getValorFacturasPendienteActualPrecalculado();
        BigDecimal valorPropuesto  = ( TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo ) ? 
                                       cmConciliacion.getValorPagadoEps() : 
                                       cmConciliacion.getValorAceptadoIps();

        BigDecimal promedio;
        BigDecimal procentajeCalculado = new BigDecimal("0");
       
        if (valorPropuesto != null && valorLimite != null) {
            if (valorPropuesto.compareTo(valorLimite) > 0) {
                String msgError = ( TIPO_CAMPO_VALOR_PAGADO_EPS ==  tipoCampo) ? 
                          "El valor pagado EPS no puede ser mayor que valor suma pendiente actual" :
                          "El valor aceptado IPS no puede ser mayor que valor suma pendiente actual";
                this.addError(msgError);
                
                if (TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo) {
                    cmConciliacion.setValorPagadoEps(null);
                } else {
                    cmConciliacion.setValorAceptadoIps(null);
                }
            } else {
                promedio = valorPropuesto.divide(valorLimite, 4, RoundingMode.CEILING);
                procentajeCalculado = promedio.multiply(new BigDecimal(100)).setScale(4, RoundingMode.HALF_UP);
            }
        }
        
        if (procentajeCalculado.equals(new BigDecimal(BigInteger.ZERO))) {
            procentajeCalculado = null;
            generarMensajes();
        }
        
        if (TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo) {
             cmConciliacion.setPorcentajePagadoEps(procentajeCalculado);
         } else {
             cmConciliacion.setPorcentajeAceptadoIps(procentajeCalculado);
         }
    }
    
    public void conversionValor(int tipoCampo ){
        //MathContext mc  = new MathContext(4);
        CmConciliacion cmConciliacion =  this.getCmConciliacion();  
        
        BigDecimal valorFinal = new BigDecimal("0");
 
        BigDecimal porcentaje = (TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo) ? 
                                cmConciliacion.getPorcentajePagadoEps() :
                                cmConciliacion.getPorcentajeAceptadoIps();
        
        BigDecimal valorLimite = cmConciliacion.getValorFacturasPendienteActualPrecalculado();
        
        if( porcentaje != null && valorLimite != null && !porcentaje.equals(new BigDecimal(BigInteger.ZERO)) ){
            BigDecimal promedio = porcentaje.divide(new  BigDecimal(100), 4, RoundingMode.CEILING);
            valorFinal = promedio.multiply(valorLimite).setScale(4, RoundingMode.HALF_UP);
        }
        
        if (valorFinal.equals(new BigDecimal(BigInteger.ZERO))) {
            valorFinal = null;
        }
        
        if(TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo){
            cmConciliacion.setValorPagadoEps(valorFinal);
        }else{
            cmConciliacion.setValorAceptadoIps(valorFinal);
        }
       
    }
    
    public void responderConciliacion() {
         
        boolean validacionProceso = true ;
        CmConciliacion conciliacion  =  this.getCmConciliacion();  
        
        BigDecimal valorIPS =  conciliacion.getValorAceptadoIps();
        BigDecimal valorEPS =  conciliacion.getValorPagadoEps();
        BigDecimal porcentajeIPS =  conciliacion.getPorcentajeAceptadoIps() == null ? 
                                    new BigDecimal("0") :conciliacion.getPorcentajeAceptadoIps() ;
        BigDecimal porcentajeEPS =  conciliacion.getPorcentajePagadoEps() == null ? 
                                    new BigDecimal("0") :conciliacion.getPorcentajePagadoEps();
        BigDecimal valorSumaReponder  =  new BigDecimal("0");
      
         if( valorIPS == null && valorEPS == null){
             this.addError("Debe ingresar ( Valor pagado EPS o Valor aceptado IPS válidos) para continuar el proceso.");
             validacionProceso = false;
         }
         
          if( conciliacion.getValorFacturasPendienteActualPrecalculado().compareTo( new BigDecimal("0")) == 0 ){
             this.addError("El valor suma pendiente actual debe ser mayor a cero.");
             validacionProceso = false;
          }
         
         if( validacionProceso ){
             valorIPS = valorIPS == null ? new BigDecimal("0") : valorIPS;
             valorEPS = valorEPS == null ? new BigDecimal("0") : valorEPS;
 
             conciliacion.setValorAceptadoIps(valorIPS);
             conciliacion.setValorPagadoEps(valorEPS);
             conciliacion.setPorcentajeAceptadoIps(porcentajeIPS);
             conciliacion.setPorcentajePagadoEps(porcentajeEPS);
             
             valorSumaReponder =  valorSumaReponder.add(valorIPS).
                                  add(valorEPS).setScale(4, RoundingMode.HALF_UP);     
            if( valorSumaReponder.compareTo(conciliacion.getValorFacturasPendienteActualPrecalculado()) > 0 ){
               this.addError("La sumatora de los valores ingresados no debe superar el Valor suma pendiente actual.");
               validacionProceso = false;
            }    
         }
         
         if (validacionProceso) {
             super.setAccion(ACCION_ADICIONAL_1);
             super.setDoAccion(ACCION_GUARDAR);
             getCmFacturaConciliacionServicio().Accion(this);
         }

        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoGestionarConciliaciones').hide();");
        } else {
            RequestContext.getCurrentInstance().reset("frmResponderConciliaciones");
            RequestContext.getCurrentInstance().update("frmResponderConciliaciones");
            procesoFinal();
        }
   
    }
    
    public void habilitarBusquedaUsuarioMultiple(){
        RequestContext.getCurrentInstance().reset("frmConciliaciones");
        RequestContext.getCurrentInstance().update("frmConciliaciones"); 
    }
    
    public void mostrarMensajeGeneral(String mensaje) {
        setMensajeGeneral(mensaje);
        RequestContext.getCurrentInstance().reset("frmObservacion");
        RequestContext.getCurrentInstance().update("frmObservacion");
        RequestContext.getCurrentInstance().execute("PF('dlgMsg').show();");
    }
    
    public void cerrarVentanaGestionarConciliaciones(){
        RequestContext.getCurrentInstance().execute("PF('tablaWidgetFacturas').unselectAllRows();");
        getHashFacturasSelecionadas().clear();
        getRegistrosFacturaSelected().clear();
        actualizaBloqueoFacturas( false );
        super.setDoAccion(ACCION_GUARDAR);
        if (super.getMensajes() != null && (super.getMensajes().size() > 0 || super.isError())) {
              procesoFinal();
        }
      
    }
    
    public void limpiarFormularioResponderConciliacion(){
        this.getCmConciliacion().setValorPagadoEps(null);
        this.getCmConciliacion().setPorcentajePagadoEps(null);
        this.getCmConciliacion().setValorAceptadoIps(null);
        this.getCmConciliacion().setPorcentajeAceptadoIps(null);
        this.getCmConciliacion().setObservacion(null);
        this.getCmConciliacion().setTipoEstadoRespuesta(0);
    }
     
    public void refrescarPantallaResponderConciliacion() {
        limpiarFormularioResponderConciliacion();
        RequestContext.getCurrentInstance().reset("frmResponderConciliaciones");
        RequestContext.getCurrentInstance().update("frmResponderConciliaciones");
    }
    
    private void actualizaBloqueoFactura( boolean bloquear) {
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_MODIFICAR);
        String usuarioGestiona =  this.getConexion().getUsuario().getUsuario() +
                                           " (" + getConexion().getUsuario().getNombre() + ")" ;
        String estadoGestion = bloquear ? usuarioGestiona : "" ;
        super.getParamConsulta().setParametroConsulta5(estadoGestion);
        super.getParamConsulta().setParametroConsulta6(usuarioGestiona);
        super.getParamConsulta().setParametroConsulta7(this.getObjeto().getId());
        this.getObjeto().setUsuarioGestiona(usuarioGestiona);
        getCmFacturaConciliacionServicio().Accion(this);
    }

    private void actualizaBloqueoFacturas(boolean bloquear) {
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_MODIFICAR);
        String usuarioGestiona =  this.getConexion().getUsuario().getUsuario() +
                                           " (" + getConexion().getUsuario().getNombre() + ")" ;
        String estadoGestion = bloquear ? usuarioGestiona : "" ;
        super.getParamConsulta().setParametroConsulta5(estadoGestion);
        super.getParamConsulta().setParametroConsulta6(usuarioGestiona);
        getCmFacturaConciliacionServicio().Accion(this);
        super.getParamConsulta().setParametroConsulta5(null);
        super.getParamConsulta().setParametroConsulta6(null);
        super.getParamConsulta().setParametroConsulta7(null);
    }
    
    public void limpiarFormularioRepuestaIndividual(){
        this.getObjeto().getCmGlosaRespuestaDetalle().setValorPagadoEps(null);
        this.getObjeto().getCmGlosaRespuestaDetalle().setPorcentajePagadoEps(null);
        this.getObjeto().getCmGlosaRespuestaDetalle().setValorAceptadoIps(null);
        this.getObjeto().getCmGlosaRespuestaDetalle().setPorcentajeAceptadoIps(null);
        this.getObjeto().getCmGlosaRespuestaDetalle().setTipoEstadoRespuesta(0);
        this.getObjeto().getCmGlosaRespuestaDetalle().setObservacion("");
    }
    
    public void refrescarPantallaResponpuestaConcilicionIndividual() {
        limpiarFormularioRepuestaIndividual();
        RequestContext.getCurrentInstance().reset("frmConciliacionIndividualResponder");
        RequestContext.getCurrentInstance().update("frmConciliacionIndividualResponder");
    }
     
    public void responderConciliacionIndividual() {
         
        boolean validacionProceso = true ;
        CmGlosaRespuestaDetalle respuestaGlosa  =  this.getObjeto().getCmGlosaRespuestaDetalle();  
        
        BigDecimal valorIPS =  respuestaGlosa.getValorAceptadoIps();
        BigDecimal valorEPS =  respuestaGlosa.getValorPagadoEps();
        BigDecimal porcentajeIPS =  respuestaGlosa.getPorcentajeAceptadoIps() == null ? 
                                    new BigDecimal("0") : respuestaGlosa.getPorcentajeAceptadoIps() ;
        BigDecimal porcentajeEPS =  respuestaGlosa.getPorcentajePagadoEps() == null ? 
                                    new BigDecimal("0") : respuestaGlosa.getPorcentajePagadoEps() ;;
        BigDecimal valorSumaReponder  =  new BigDecimal("0");
      
         if( valorIPS == null && valorEPS == null){
             this.addError("Debe ingresar ( Valor pagado EPS o Valor aceptado IPS válidos) para continuar el proceso.");
             validacionProceso = false;
         }
         
          if( respuestaGlosa.getValorPendienteActualPrecalculado().compareTo( new BigDecimal("0")) == 0 ){
             this.addError("El valor suma pendiente actual debe ser mayor a cero.");
             validacionProceso = false;
          }
         
         if( validacionProceso ){
             valorIPS = valorIPS == null ? new BigDecimal("0") : valorIPS;
             valorEPS = valorEPS == null ? new BigDecimal("0") : valorEPS;
             respuestaGlosa.setValorAceptadoIps(valorIPS);
             respuestaGlosa.setValorPagadoEps(valorEPS);
             respuestaGlosa.setPorcentajeAceptadoIps(porcentajeIPS);
             respuestaGlosa.setPorcentajePagadoEps(porcentajeEPS);
             valorSumaReponder =  valorSumaReponder.add(valorIPS).
                                  add(valorEPS).setScale(4, RoundingMode.HALF_UP);     
            if( valorSumaReponder.compareTo(respuestaGlosa.getValorPendienteActualPrecalculado()) > 0 ){
               this.addError("La sumatora de los valores ingresados no debe superar el Valor suma pendiente actual.");
               validacionProceso = false;
            }    
         }
         
         if (validacionProceso) {
             super.setAccion(ACCION_ADICIONAL_2);
             super.setDoAccion(ACCION_GUARDAR_CONCILIACION_IN);
             getCmFacturaConciliacionServicio().Accion(this);
             setMensajeFaceGeneral(this.getMensajes().toString());
             this.getMensajes().clear();
             procesoFinal();
         }

        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoConciliacionIndividualResponder').hide();"); 
            RequestContext.getCurrentInstance().execute("PF('dialogoVerConciliacionIndividual').hide();");
        } else {
            RequestContext.getCurrentInstance().reset("frmConciliacionIndividualResponder");
            RequestContext.getCurrentInstance().update("frmConciliacionIndividualResponder");
            procesoFinal();
        }

    }
     
    public void conversionPorcentajeConciliacionIndividual(int tipoCampo ){
        //MathContext mc  = new MathContext(4);
        CmGlosaRespuestaDetalle respuesta  =  this.getObjeto().getCmGlosaRespuestaDetalle();  

        BigDecimal valorLimite =  respuesta.getValorPendienteActualPrecalculado();
        BigDecimal valorPropuesto  = ( TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo ) ? 
                                       respuesta.getValorPagadoEps() : 
                                       respuesta.getValorAceptadoIps();

        BigDecimal promedio;
        BigDecimal procentajeCalculado = new BigDecimal("0");
       
        if (valorPropuesto != null && valorLimite != null) {
            if (valorPropuesto.compareTo(valorLimite) > 0) {
                String msgError = ( TIPO_CAMPO_VALOR_PAGADO_EPS ==  tipoCampo) ? 
                          "El valor pagado EPS no puede ser mayor que valor suma pendiente actual" :
                          "El valor aceptado IPS no puede ser mayor que valor suma pendiente actual";
                this.addError(msgError);
                
                if (TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo) {
                     respuesta.setValorPagadoEps(null);
                } else {
                    respuesta.setValorAceptadoIps(null);
                }
                RequestContext.getCurrentInstance().update("dialogoConciliacionIndividualResponder");
            } else {
                promedio = valorPropuesto.divide(valorLimite, 4, RoundingMode.CEILING);
                procentajeCalculado = promedio.multiply(new BigDecimal(100)).setScale(4, RoundingMode.HALF_UP);
            }
        }
        
        if (procentajeCalculado.equals(new BigDecimal(BigInteger.ZERO))) {
            procentajeCalculado = null;
            generarMensajes();
        }
        
        if (TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo) {
            respuesta.setPorcentajePagadoEps(procentajeCalculado);
         } else {
             respuesta.setPorcentajeAceptadoIps(procentajeCalculado);
         }
    }
    
    public void conversionValorConciliacionIndividual(int tipoCampo ){
        //MathContext mc  = new MathContext(4);
        CmGlosaRespuestaDetalle respuesta  =  this.getObjeto().getCmGlosaRespuestaDetalle(); 
        
        BigDecimal valorFinal = new BigDecimal("0");
 
        BigDecimal porcentaje = (TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo) ? 
                                respuesta.getPorcentajePagadoEps() :
                                respuesta.getPorcentajeAceptadoIps();
        
        BigDecimal valorLimite = respuesta.getValorPendienteActualPrecalculado();
        
        if( porcentaje != null && valorLimite != null && !porcentaje.equals(new BigDecimal(BigInteger.ZERO)) ){
            BigDecimal promedio = porcentaje.divide(new  BigDecimal(100), 4, RoundingMode.CEILING);
            valorFinal = promedio.multiply(valorLimite).setScale(4, RoundingMode.HALF_UP);
        }
        
        if (valorFinal.equals(new BigDecimal(BigInteger.ZERO))) {
            valorFinal = null;
        }
        
        if(TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo){
            respuesta.setValorPagadoEps(valorFinal);
        }else{
            respuesta.setValorAceptadoIps(valorFinal);
        }
    }
    
    public void cerrarVentanaConciliarRespuestaIndividual() {
        actualizaBloqueoFactura(false);
        setSeleccionarTodosDetalles(false);
        RequestContext.getCurrentInstance().execute("PF('tablaWidgetDetallesConciliacionIndividual').unselectAllRows();");
        if( getMensajeFaceGeneral() != null &&  !getMensajeFaceGeneral().isEmpty()){
            this.addMensaje(getMensajeFaceGeneral());
            RequestContext.getCurrentInstance().reset("frmConciliaciones");
            RequestContext.getCurrentInstance().update("frmConciliaciones");
            generarMensajes();
        }else{
             RequestContext.getCurrentInstance().update("frmVerConciliacionIndividual");
        }
    }
    
    public void procesarFacturasSeleccionadas(ToggleSelectEvent event) {
        if (event.isSelected()) {
            for (CmFactura factura : getRegistrosFacturaSelected()) {
                if (getHashFacturasSelecionadas().get(factura.getId()) == null) {
                    getHashFacturasSelecionadas().put(factura.getId(), factura);
                }
            }     
            
            setSeleccionTodasFacturas(true);
            
        } else {
             for (CmFactura factura : getRegistros()) {
                if (getHashFacturasSelecionadas().get(factura.getId()) != null) {
                    getHashFacturasSelecionadas().remove(factura.getId());
                }
            }
            setSeleccionTodasFacturas(false);
        }
    }
       
    public void onRowSelect(SelectEvent event) {
        CmFactura facturaIn = (CmFactura) event.getObject();
        
        if(isSeleccionTodasFacturas()){
           for (CmFactura factura : getRegistros()) {
                if (getHashFacturasSelecionadas().get(factura.getId()) != null) {
                    getHashFacturasSelecionadas().remove(factura.getId());
                }
            }
            setSeleccionTodasFacturas(false);
        }  
        if (getHashFacturasSelecionadas().get(facturaIn.getId()) == null) {
            getHashFacturasSelecionadas().put(facturaIn.getId(), facturaIn);
        }
    }

    public void onRowUnselect(SelectEvent event) {
        CmFactura factura = (CmFactura) event.getObject();
        if (getHashFacturasSelecionadas().get(factura.getId()) != null) {
            getHashFacturasSelecionadas().remove(factura.getId());
        }
    }
     
    public void selectCheckbox(SelectEvent event) {
        CmFactura factura = (CmFactura) event.getObject();
        if (getHashFacturasSelecionadas().get(factura.getId()) == null) {
            getHashFacturasSelecionadas().put(factura.getId(), factura);
        }
    }
     
    public void unSelectCheckbox(UnselectEvent event) {
        CmFactura factura = (CmFactura) event.getObject();
        if (getHashFacturasSelecionadas().get(factura.getId()) != null) {
            getHashFacturasSelecionadas().remove(factura.getId());
        }
    }
     
    public void onRowEdit(RowEditEvent event ){
        CmFactura factura = (CmFactura) event.getObject();
        if( factura.getValorPagadoEPS() != null && 
            factura.getValorPagadoEPS().compareTo(new BigDecimal("0")) >= 0){
                conversionPorcentajeRow(factura, 1);
        }
        if( factura.getValorAceptadoIPS() != null && 
            factura.getValorAceptadoIPS().compareTo(new BigDecimal("0")) >= 0){
                conversionPorcentajeRow(factura, 2);
        }
        
        if( factura.getValorPagadoEPS() == null &&
            ( factura.getPorcentajePagadoEPS() != null &&
              factura.getPorcentajePagadoEPS().compareTo(new BigDecimal("0")) >= 0)){
                conversionValorRow(factura, 1);
        }
        
        if( factura.getValorAceptadoIPS()== null && 
            ( factura.getPorcentajeAceptadoIPS() != null &&
              factura.getPorcentajeAceptadoIPS().compareTo(new BigDecimal("0")) >= 0)){
                conversionValorRow(factura, 2);
        }
        
        
        BigDecimal valorIPS = factura.getValorAceptadoIPS() == null ? new BigDecimal("0") : factura.getValorAceptadoIPS();
        BigDecimal valorEPS = factura.getValorPagadoEPS() == null ? new BigDecimal("0") : factura.getValorPagadoEPS();
        
        BigDecimal valorSumaReponder  =  new BigDecimal("0");
        valorSumaReponder =  valorSumaReponder.add(valorIPS).
                               add(valorEPS).setScale(4, RoundingMode.HALF_UP);     
         if( valorSumaReponder.compareTo(factura.getValorPendienteActual()) > 0 ){
            this.addError("La sumatora de valor EPS e IPS no debe superar el valor pendiente actual.");
            generarMensajes();
            factura.setValorAceptadoIPS(null);
            factura.setValorPagadoEPS(null);
            factura.setPorcentajeAceptadoIPS(null);
            factura.setPorcentajePagadoEPS(null);
         } 
        
        if ( super.isError() ) {
               RequestContext.getCurrentInstance().update("frmResponderConciliaciones");
        }

    }
    
    public void conversionPorcentajeRow(CmFactura factura, int tipoCampo){

        BigDecimal valorLimite =  factura.getValorPendienteActual();
        BigDecimal valorPropuesto  = ( TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo ) ? 
                                       factura.getValorPagadoEPS() : 
                                       factura.getValorAceptadoIPS();
        BigDecimal promedio;
        BigDecimal procentajeCalculado = new BigDecimal("0");
       
        if (valorPropuesto != null && valorLimite != null) {
            if (valorPropuesto.compareTo(valorLimite) > 0) {
                String msgError = ( TIPO_CAMPO_VALOR_PAGADO_EPS ==  tipoCampo) ? 
                          "El valor pagado EPS no puede ser mayor que valor pendiente actual" :
                          "El valor aceptado IPS no puede ser mayor que valor pendiente actual";
                this.addError(msgError);
                
                if (TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo) {
                     factura.setValorPagadoEPS(null);
                } else {
                    factura.setValorAceptadoIPS(null);
                }
            } else {
                promedio = valorPropuesto.divide(valorLimite, 4, RoundingMode.CEILING);
                procentajeCalculado = promedio.multiply(new BigDecimal(100)).setScale(4, RoundingMode.HALF_UP);
            }
        }
        
        if (procentajeCalculado.equals(new BigDecimal(BigInteger.ZERO))) {
            procentajeCalculado = null;
            generarMensajes();
        }
        
        if (TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo) {
            factura.setPorcentajePagadoEPS(procentajeCalculado);
         } else {
             factura.setPorcentajeAceptadoIPS(procentajeCalculado);
         }
    }
    
    public void conversionValorRow(CmFactura factura, int tipoCampo){
        
        BigDecimal valorFinal = new BigDecimal("0");
 
        BigDecimal porcentaje = (TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo) ? 
                                factura.getPorcentajePagadoEPS() :
                                factura.getPorcentajeAceptadoIPS();
        
        BigDecimal valorLimite = factura.getValorPendienteActual();
        
        if( porcentaje != null && valorLimite != null && !porcentaje.equals(new BigDecimal(BigInteger.ZERO)) ){
            BigDecimal promedio = porcentaje.divide(new  BigDecimal(100), 4, RoundingMode.CEILING);
            valorFinal = promedio.multiply(valorLimite).setScale(4, RoundingMode.HALF_UP);
        }
        
        if (valorFinal.equals(new BigDecimal(BigInteger.ZERO))) {
            valorFinal = null;
        }
        
        if(TIPO_CAMPO_VALOR_PAGADO_EPS == tipoCampo){
            factura.setValorPagadoEPS(valorFinal);
        }else{
            factura.setValorAceptadoIPS(valorFinal);
        }
    }
        
}
