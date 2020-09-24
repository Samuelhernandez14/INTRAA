/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.servicio;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmConceptoContable;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmConciliacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuestaDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmRadicado;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionEncabezado;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmConciliacionRemoto;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean.CmEnviosGlosaBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmEnviosGlosaRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmGlosaRespuestaRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmRadicadoRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionDetalleRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionEncabezadoRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionPaqueteRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionRemoto;
import com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.DTO.SincronizacionNotificacionFactura;
import com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.servicio.NotificacionFacturaServicio;
import com.saviasaludeps.intrasavia.web.utilidades.Conexion;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Jaime Andres Olarte
 */
public class CmEnviosGlosasServicioImpl extends AccionesBO implements CmEnviosGlosasServicioIface {

    public static final int TIPO_CONCILIACION_INDIVIDUAL = 1;
    public static final int TIPO_CONCILIACION_MASIVA = 2;
    public static final int TIPO_RESPUESTA_GLOSA = 3;
    private Conexion conexion = null;
    
    public static final int TIPO_ACTUALIZACION_CONCILIACION_FINAL   = 1;
    public static final int TIPO_ACTUALIZACION_CONCILIACION_PARCIAL = 2;
    public static final int CANTIDAD_FACURAS_ACTUALIZAR = 50;

    public Conexion getConexion() {
        return conexion;
    }

    public void setConexion(Conexion conexion) {
        this.conexion = conexion;
    }
       
    private CmEnviosGlosaRemoto getCmReintentoGlosaRemoto() throws Exception {
        return (CmEnviosGlosaRemoto) RemotoEJB.getEJBRemoto(("CmEnviosGlosasServicio"), CmEnviosGlosaRemoto.class.getName());
    }

    private CmRadicadoRemoto getCmRadicadoServicioRemoto() throws Exception {
        return (CmRadicadoRemoto) RemotoEJB.getEJBRemoto(("CmRadicadoServicio"), CmRadicadoRemoto.class.getName());
    }

    private CmSincronizacionEncabezadoRemoto getCmSincronizacionEncabezadoRemoto() throws Exception {
        return (CmSincronizacionEncabezadoRemoto) RemotoEJB.getEJBRemoto("CmSincronizacionEncabezadoServicio", CmSincronizacionEncabezadoRemoto.class.getName());
    }

    private CmSincronizacionDetalleRemoto getCmSincronizacionDetalleRemoto() throws Exception {
        return (CmSincronizacionDetalleRemoto) RemotoEJB.getEJBRemoto("CmSincronizacionDetalleServicio", CmSincronizacionDetalleRemoto.class.getName());
    }

    private CmGlosaRespuestaRemoto getCmGlosaRespuestaRemoto() throws Exception {
        return (CmGlosaRespuestaRemoto) RemotoEJB.getEJBRemoto("CmGlosaRespuestaServicio", CmGlosaRespuestaRemoto.class.getName());
    }
    
    private CmConciliacionRemoto getCmConciliacionRemoto() throws Exception {
        return (CmConciliacionRemoto) RemotoEJB.getEJBRemoto("CmConciliacionServicio", CmConciliacionRemoto.class.getName());
    }

    private NotificacionFacturaServicio getNotificacionFacturaServicio() {
        return new NotificacionFacturaServicio();
    }
    
    private CmSincronizacionRemoto getCmSincronizacionRemoto() throws Exception {
        return (CmSincronizacionRemoto) RemotoEJB.getEJBRemoto("CmSincronizacionServicio", CmSincronizacionRemoto.class.getName());
    }
    
    private CmSincronizacionPaqueteRemoto getCmSincronizacionPaqueteRemoto() throws Exception {
        return (CmSincronizacionPaqueteRemoto) RemotoEJB.getEJBRemoto("CmSincronizacionPaqueteServicio", CmSincronizacionPaqueteRemoto.class.getName());
    }

    @Override
    public void Accion(CmEnviosGlosaBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                    ver(bean);
                    break;
                case Url.ACCION_GUARDAR:
                    guardar(bean);
                    break;
                case Url.ACCION_ADICIONAL_1:
                    reintentar(bean);
                    break;
                case Url.ACCION_ADICIONAL_2:
                    switch (bean.getDoAccion()) {
                        case CmEnviosGlosaBean.ACCION_BUSCAR_REINTENTOS:
                            verReintentos(bean);
                            break;
                        case CmEnviosGlosaBean.ACCION_BUSCAR_PAQUETES_REINTENTO:
                            verPaquetesJson(bean);
                            break;
                    }
                    break;

            }
        }
    }

    private void listar(CmEnviosGlosaBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getCmRadicadoServicioRemoto().consultarCantidadRadicado(bean.getParamConsulta()));
            bean.setRegistros(getCmReintentoGlosaRemoto().consultarListaReintentos(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(CmEnviosGlosaBean bean) {
        try {
            bean.setListaDetalles(getCmSincronizacionEncabezadoRemoto().consultarDetalles(bean.getObjeto().getId()));

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(CmEnviosGlosaBean bean) {
        try {
            CmSincronizacion cmSincronizacion = new CmSincronizacion();
            cmSincronizacion.setCmGlosaRespuesta(new CmGlosaRespuesta(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    @Override
    public void cargaInial(CmEnviosGlosaBean bean) {
        try {
            listar(bean);

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    @Override
    public void crearRadicadoXConciliaciones(int cm_conciliaciones_id) {
        try {
            List<CmGlosaRespuesta> listaGlosaRespuesta = getCmGlosaRespuestaRemoto().consultarXCmConciliacionesId(cm_conciliaciones_id);
            procesoRadicado(listaGlosaRespuesta, TIPO_CONCILIACION_MASIVA, cm_conciliaciones_id);

        } catch (Exception ex) {
            Logger.getLogger(CmEnviosGlosasServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void crearRadicadoXFactura(int cm_facturas_id, int tipoRespuesta, int cm_glosa_respuestas_id) {
        try {
            List<CmGlosaRespuesta> listaGlosaRespuesta = getCmGlosaRespuestaRemoto().consultarXCmFacturasId(cm_facturas_id, tipoRespuesta);
            procesoRadicado(listaGlosaRespuesta, TIPO_CONCILIACION_INDIVIDUAL, cm_glosa_respuestas_id);
        } catch (Exception ex) {
            Logger.getLogger(CmEnviosGlosasServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void crearRadicadoXCmGlosaRta(int cm_glosa_respuestas_id) {
        try {
            List<CmGlosaRespuesta> listaGlosaRespuesta = getCmGlosaRespuestaRemoto().consultarXCmGlosaRta(cm_glosa_respuestas_id);
            procesoRadicado(listaGlosaRespuesta, TIPO_RESPUESTA_GLOSA, cm_glosa_respuestas_id);
        } catch (Exception ex) {
            Logger.getLogger(CmEnviosGlosasServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void procesoRadicado(List<CmGlosaRespuesta> listaGlosaRespuesta, int tipoOperacion, int valorOperacion) throws Exception {
        if (!listaGlosaRespuesta.isEmpty()) {
            CmRadicado cmRadicado = new CmRadicado();
            CmSincronizacionEncabezado cmSincronizacionEncabezado = null;
            CmSincronizacionDetalle cmSincronizacionDetalle = null;
            List<CmSincronizacionDetalle> listSincronizacionDetalle = new ArrayList<>();
            if( TIPO_CONCILIACION_MASIVA == tipoOperacion ){
               cmRadicado.setCmConciliacion(new CmConciliacion(valorOperacion));
            }   
            if( TIPO_CONCILIACION_INDIVIDUAL == tipoOperacion || TIPO_RESPUESTA_GLOSA == tipoOperacion ){
               cmRadicado.setCmGlosaRespuesta(new CmGlosaRespuesta(valorOperacion));
            }
            cmRadicado.setEstado_radicado(false);
            cmRadicado.setRadicado(0); //@Alert Verificar como generar el consecutivo que se guarda.
            setVariablesAuditoria(cmRadicado);
            int idCmRadicado = getCmRadicadoServicioRemoto().insertar(cmRadicado);
            BigDecimal valor_documento = BigDecimal.ZERO;
            BigDecimal valor_operacion = BigDecimal.ZERO;

            if (idCmRadicado != 0) {
                int cantidadFacturas = 0;
                int banderaCambioNumero = 0;
                for (CmGlosaRespuesta cmGlosaRespuesta : listaGlosaRespuesta) {
                    cmSincronizacionEncabezado = new CmSincronizacionEncabezado();
                    cmSincronizacionEncabezado.setCmRadicadosId(new CmRadicado(idCmRadicado));
                    listSincronizacionDetalle = new ArrayList<>();
                    cmSincronizacionEncabezado.setEstado(0);
                    cmSincronizacionEncabezado.setProveedorNit(cmGlosaRespuesta.getCmFactura().getNit());
                    cmSincronizacionEncabezado.setNumeroDocumento("" + cmGlosaRespuesta.getCmFactura().getNumeroFacturado());
                    cmSincronizacionEncabezado.setNumeroRadicado("" + cmGlosaRespuesta.getCmFactura().getNumeroRadicado());
                    cmSincronizacionEncabezado.setRegimen(cmGlosaRespuesta.getCmFactura().getRegimen());
                    cmSincronizacionEncabezado.setFechaHoraDocumento(cmGlosaRespuesta.getCmFactura().getFechaRadicacion());
                    cmSincronizacionEncabezado.setFechaHoraProceso(cmGlosaRespuesta.getCmFactura().getFechaPrestacion());
                    setVariablesAuditoria(cmSincronizacionEncabezado);
                    valor_documento = BigDecimal.ZERO;
                    int estadoSincronizacion = CmSincronizacionEncabezado.ESTADO_SIN_VALORES_EPS;
                    for (CmGlosaRespuestaDetalle cmGlosaRespuestaDetalle : cmGlosaRespuesta.getListaGlosaRespuestaDetalle()) {
                       // si existe valor de detalle en eps se agrega a la sincronizacion.
                        if( cmGlosaRespuestaDetalle.getValorPagadoEps() != null && 
                           cmGlosaRespuestaDetalle.getValorPagadoEps().compareTo(new BigDecimal(BigInteger.ZERO)) > 0) {
                           estadoSincronizacion = CmSincronizacionEncabezado.ESTADO_SIN_CONCEPTOS_CANTABLES;
                            for (CmConceptoContable cmConceptoContable : cmGlosaRespuestaDetalle.getCmDetalle().getCmConceptoContableList()) {
                                cmSincronizacionDetalle = new CmSincronizacionDetalle();
                                valor_operacion = BigDecimal.ZERO;
                                cmSincronizacionDetalle.setConsecutivo("0");
                                cmSincronizacionDetalle.setCodigoMunicipio(cmConceptoContable.getCodigoMunicipio());
                                cmSincronizacionDetalle.setConceptoContable("" + cmConceptoContable.getIdConcepto());
                                valor_operacion = cmGlosaRespuestaDetalle.getValorPagadoEps().multiply(cmConceptoContable.getPorcentaje()).divide(BigDecimal.valueOf(100D));
                                valor_documento = valor_documento.add(valor_operacion);
                                cmSincronizacionDetalle.setValorOperacion(valor_operacion);
                                setVariablesAuditoria(cmSincronizacionDetalle);
                                listSincronizacionDetalle.add(cmSincronizacionDetalle);
                            }
                        }
                    }

                    cmSincronizacionEncabezado.setValorDocumento(valor_documento);
                    //el encabezado no tiene detalles a enviar
                    if (listSincronizacionDetalle.isEmpty()) {
                        cmSincronizacionEncabezado.setEstado(estadoSincronizacion);
                    }
                    
                    int idSincronizacionEncabezado = getCmSincronizacionEncabezadoRemoto().insertar(cmSincronizacionEncabezado);

                    for (CmSincronizacionDetalle cmSincronizacionDetalle1 : listSincronizacionDetalle) {
                        cmSincronizacionDetalle1.setCmSincronizacionEncabezadosId(new CmSincronizacionEncabezado(idSincronizacionEncabezado));
                        getCmSincronizacionDetalleRemoto().insertar(cmSincronizacionDetalle1);
                    }
                    
                    cantidadFacturas++;
                    banderaCambioNumero++;
                    if( TIPO_CONCILIACION_MASIVA == tipoOperacion  && CANTIDAD_FACURAS_ACTUALIZAR ==  banderaCambioNumero){
                           actualizarProcesoConciliacion(valorOperacion, cantidadFacturas, TIPO_ACTUALIZACION_CONCILIACION_PARCIAL);
                           banderaCambioNumero = 0;
                    }
                }
               
                List<SincronizacionNotificacionFactura> listSincornizacionNotificacion = new ArrayList<>();
                SincronizacionNotificacionFactura sincronizacionNotificacion = new SincronizacionNotificacionFactura();    
                sincronizacionNotificacion.setRadicadoId(idCmRadicado);
                
                if( TIPO_CONCILIACION_INDIVIDUAL == tipoOperacion || TIPO_RESPUESTA_GLOSA == tipoOperacion ){
                     sincronizacionNotificacion.setGlosaRespuestaId(valorOperacion);
                }
                if( TIPO_CONCILIACION_MASIVA == tipoOperacion ){
                     sincronizacionNotificacion.setConciliacionId(valorOperacion);
                     actualizarProcesoConciliacion(valorOperacion, cantidadFacturas, TIPO_ACTUALIZACION_CONCILIACION_FINAL);
                }
                
                listSincornizacionNotificacion.add(sincronizacionNotificacion);
                getNotificacionFacturaServicio().consumoServicioNotificacionFactura(listSincornizacionNotificacion);  
            }
        }
    }

    private NotificacionFacturaServicio servicioReintento;

    public NotificacionFacturaServicio getServicioReintento() {
        servicioReintento = new NotificacionFacturaServicio();
        return servicioReintento;
    }

    public void setServicioReintento(NotificacionFacturaServicio servicioReintento) {
        this.servicioReintento = servicioReintento;
    }

    public void reintentar(CmEnviosGlosaBean bean) {
        List<SincronizacionNotificacionFactura> listaReintentos = new ArrayList();
        SincronizacionNotificacionFactura reintento = new SincronizacionNotificacionFactura();
        reintento.setRadicadoId(bean.getObjeto().getRadicado());
        listaReintentos.add(reintento);
        getNotificacionFacturaServicio().consumoServicioNotificacionFactura(listaReintentos);
    }
    
     private void verReintentos(CmEnviosGlosaBean bean) {
        try {
            bean.setListaSincronizaciones(getCmSincronizacionRemoto().consultarPorRadicado(bean.getParamConsultaUtilitario()));
            bean.getParamConsultaUtilitario().setParametroConsulta1(null);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
     //al utilizar proceso de envio de envio en hilos las variables
     //sesion de primefaces falla entonces si hay excepcion se procede
     //utilizar el armado de auditoria a pedal.
     private void setVariablesAuditoria( Auditoria objAuditoria){
         
         Url url = null;
         try {
             url = new Url();
         } catch (Exception e) {}

         try {
             if (url != null) {
                 url.auditoriaGuardar(objAuditoria);
             } else {
                 if (getConexion() != null) {
                     objAuditoria.setUsuarioCrea(getConexion().getUsuario().getUsuarioNombre());
                     objAuditoria.setTerminalCrea(getConexion().getIp());
                     objAuditoria.setFechaHoraCrea(new Date());
                 } else {
                     Logger.getLogger("Error en setVariablesAuditoria " + CmEnviosGlosasServicioImpl.class.getName()).
                             log(Level.SEVERE, null, new Exception("Error al obtener objeto URL u Objeto Conexion"));
                 }
             }    
         } catch (Exception ex) {
             Logger.getLogger(CmEnviosGlosasServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
         }
     }
     
    private void actualizarProcesoConciliacion(int idConciliacion, int cantidadFacturas, int tipoActualizacion) {
        try {
            CmConciliacion obj = getCmConciliacionRemoto().consultar(idConciliacion);
            obj.setCantidadFacturasRegistradas(cantidadFacturas);
            if(TIPO_ACTUALIZACION_CONCILIACION_FINAL == tipoActualizacion){
                obj.setHoraFinalizacionRegistro(new Date());
                obj.setEstadoProceso(CmConciliacion.ESTADO_REGISTRADA);
            }
            getCmConciliacionRemoto().actualizar(obj);
        } catch (Exception ex) {
            Logger.getLogger(CmEnviosGlosasServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private void verPaquetesJson(CmEnviosGlosaBean bean) {
        try {
            bean.setListaSincronizacionPaquete(getCmSincronizacionPaqueteRemoto().consultarPorSincronizacion(bean.getParamConsultaUtilitario()));
            bean.getParamConsultaUtilitario().setParametroConsulta1(null);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
}
