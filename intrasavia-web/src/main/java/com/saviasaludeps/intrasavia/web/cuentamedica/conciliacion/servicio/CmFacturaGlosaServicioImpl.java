/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.servicio;


import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmFactura;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuestaDetalle;
import com.saviasaludeps.intrasavia.negocio.administracion.UbicacionRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmDetalleRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmFacturaGlosaRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmFacturaRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmGlosaRespuestaDetalleRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmGlosaRespuestaRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean.CmFacturaGlosaBean;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;

/**
 *
 * @author raul-palacios
 */
public class CmFacturaGlosaServicioImpl extends AccionesBO implements CmFacturaGlosaServicioIface {
    

    
    private UbicacionRemoto getUbicacionRemoto() throws Exception {
        return (UbicacionRemoto) RemotoEJB.getEJBRemoto("UbicacionServicio", UbicacionRemoto.class.getName());
    }
    
    private CmFacturaGlosaRemoto getCmFacturaGlosaRemoto() throws Exception {
        return (CmFacturaGlosaRemoto) RemotoEJB.getEJBRemoto("CmFacturaGlosaServicio", CmFacturaGlosaRemoto.class.getName());
    }
    
    private CmGlosaRespuestaDetalleRemoto getCmGlosaRespuestaDetalleRemoto() throws Exception {
        return (CmGlosaRespuestaDetalleRemoto) RemotoEJB.getEJBRemoto("CmGlosaRespuestaDetalleServicio", CmGlosaRespuestaDetalleRemoto.class.getName());
    }
    
    private CmGlosaRespuestaRemoto getCmGlosaRespuestaRemoto() throws Exception {
        return (CmGlosaRespuestaRemoto) RemotoEJB.getEJBRemoto("CmGlosaRespuestaServicio", CmGlosaRespuestaRemoto.class.getName());
    }
    
    private CmDetalleRemoto getCmDetalleRemoto() throws Exception {
        return (CmDetalleRemoto) RemotoEJB.getEJBRemoto("CmDetalleServicio", CmDetalleRemoto.class.getName());
    }
    
    private CmFacturaRemoto getCmFacturaRemoto() throws Exception {
        return (CmFacturaRemoto) RemotoEJB.getEJBRemoto("CmFacturaServicio", CmFacturaRemoto.class.getName());
    }
    
    @Override
    public void Accion(CmFacturaGlosaBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                    break;
                case Url.ACCION_CREAR:              
                    break;
                case Url.ACCION_GUARDAR:    
                    break;
                case Url.ACCION_EDITAR:                   
                    break;
                case Url.ACCION_MODIFICAR:           
                    break;
                case Url.ACCION_BORRAR:
                    break;
                case CmFacturaGlosaBean.ACCION_LISTAR_GLOSA_RESPUESTA:
                    listarGlosaRespuesta(bean);
                    break;
                case CmFacturaGlosaBean.ACCION_LISTAR_RESPUESTA_DETALLES:
                    listarGlosaRespuestaDetalles(bean);
                    break;
                case CmFacturaGlosaBean.ACCION_LISTAR_DETALLES:
                    listarDetalles(bean);
                    break;
                case Url.ACCION_ADICIONAL_1:   
                    switch (bean.getDoAccion()) {
                            case Url.ACCION_VER:
                              verFactura(bean);
                            break;
                    }
                    break;
                case Url.ACCION_ADICIONAL_2:
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_VER:
                              verFactura(bean);
                            break;
                        case Url.ACCION_GUARDAR:    
                              guardarRespuesta(bean);
                            break;
                         case Url.ACCION_MODIFICAR:    
                              actualizarBloqueoFactura(bean);
                            break;    
                            
             
                    }
                    break;
                case Url.ACCION_ADICIONAL_3:
                    break;
                default:
                    break;
            }
        } else {
            System.err.println("Sesion inactiva");
        }
    }
    
    private void listar(CmFacturaGlosaBean bean) {
        try {
            bean.getParamConsulta().setParametroConsulta4(bean.isHabilitarBusquedaMuliUsuario());
            bean.getParamConsulta().setCantidadRegistros(getCmFacturaGlosaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getCmFacturaGlosaRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void listarDetalles(CmFacturaGlosaBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getCmFacturaGlosaRemoto().consultarCantidadListaDetalles(bean.getParamConsulta()));
            bean.setRegistrosDetalles(getCmFacturaGlosaRemoto().consultarListaDetalles(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void listarGlosaRespuesta(CmFacturaGlosaBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getCmGlosaRespuestaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistrosGlosaRespuesta(getCmGlosaRespuestaRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void listarGlosaRespuestaDetalles(CmFacturaGlosaBean bean) {
        try {
            bean.setCmGlosaRespuesta(getCmGlosaRespuestaRemoto().consultar((int) bean.getParamConsulta().getParametroConsulta4()));
            bean.getParamConsulta().setCantidadRegistros(getCmGlosaRespuestaDetalleRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistrosGlosaRespuestaDetalle(getCmGlosaRespuestaDetalleRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
          
    private void verFactura(CmFacturaGlosaBean bean) {
        try {
            bean.setObjeto( getCmFacturaGlosaRemoto().consultar(bean.getObjeto().getId()) );
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void actualizarBloqueoFactura(CmFacturaGlosaBean bean){
        try {
            getCmFacturaRemoto().actualizarEstadoGestion(bean.getParamConsulta());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
     private void guardarRespuesta(CmFacturaGlosaBean bean) {
        try {
            
            if (verificarBloqueoFacturaPermitido(bean)) {
                
                CmGlosaRespuestaDetalle respuestaDetalle = bean.getObjeto().getCmGlosaRespuestaDetalle();

                CmGlosaRespuesta respuesta = new CmGlosaRespuesta();
                respuesta.setCmFactura(new CmFactura(bean.getObjeto().getId()));
                respuesta.setTipoRespuesta(respuestaDetalle.getTipoEstadoRespuesta());
                respuesta.setValorCobroDetalle(new BigDecimal("0"));
                respuesta.setValorPendiente(new BigDecimal("0"));
                respuesta.setValorPagado(new BigDecimal("0"));
                respuesta.setValorFacturado(bean.getObjeto().getValorFactura());
                respuesta.setValorPagadoEps(respuestaDetalle.getValorPagadoEps());
                respuesta.setValorAceptadoIps(respuestaDetalle.getValorAceptadoIps());
                respuesta.setObservacion(respuestaDetalle.getObservacion());
                respuesta.setEstadoSincronizacion(CmGlosaRespuesta.ESTADO_SINCRONIZACION_ACEPTADA);
                bean.auditoriaGuardar(respuesta);

                int idRespuesta = getCmGlosaRespuestaRemoto().insertar(respuesta);

                for (CmDetalle detalle : bean.getRegistrosDetallesSelected()) {

                    if (detalle.getValorPendienteActual().compareTo(new BigDecimal(BigInteger.ZERO)) > 0) {
                        respuestaDetalle.setDocumento(detalle.getDocumento());
                        respuestaDetalle.setCmGlosaRespuesta(new CmGlosaRespuesta(idRespuesta));
                        respuestaDetalle.setCmDetalle(new CmDetalle(detalle.getId()));
                        // se toman estos valores de detalle
                        respuestaDetalle.setValorCobroDetalle(detalle.getValorTotalDetalle());
                        respuestaDetalle.setValorFacturado(detalle.getValorFacturado());

                        //se calculan y asignan valores para CMGLOSA_RESPUESTA_DETALLE
                        //(valor pagadoEps, valoraceptadoIps, valorPagado, valor pendiente)
                        calcularPorcentajesRespuestaDetalle(detalle, respuestaDetalle);
                        //se calcula valor pendinte actual a CM_DETALLES
                        actualizarPendienteActualDetalles(detalle, respuestaDetalle);

                        bean.auditoriaGuardar(respuestaDetalle);
                        getCmGlosaRespuestaDetalleRemoto().insertar(respuestaDetalle);

                        bean.auditoriaModificar(detalle);
                        getCmDetalleRemoto().actualizar(detalle);
                    }
                }
                CmFactura factura = bean.getObjeto();
                actualizarPendienteActualFactura(factura, respuesta);
                bean.auditoriaModificar(factura);
                getCmFacturaRemoto().actualizar(factura);
                bean.addMensaje(" Se creo la respuesta glosa de manera exitosa con id " + idRespuesta);
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
     
    private void actualizarPendienteActualFactura(CmFactura factura, CmGlosaRespuesta glosaRespuesta){
            MathContext mc  = new MathContext(4);
            BigDecimal valorPendienteActual = factura.getValorPendienteActual() == null ? 
                                              new BigDecimal("0") : factura.getValorPendienteActual();
            BigDecimal nuevoPendientaActual = valorPendienteActual.subtract(glosaRespuesta.getValorPagadoEps(), mc)
                                             .setScale(4, RoundingMode.HALF_UP);
            factura.setValorPendienteActual(nuevoPendientaActual);
     }
     
     private void actualizarPendienteActualDetalles(CmDetalle detalle, CmGlosaRespuestaDetalle respuestaDetalle){
            MathContext mc  = new MathContext(4);
            BigDecimal valorPendienteActual = detalle.getValorPendienteActual() == null ? 
                                              new BigDecimal("0") : detalle.getValorPendienteActual();
            BigDecimal nuevoPendientaActual = valorPendienteActual.subtract(respuestaDetalle.getValorPagadoEps(), mc)
                                             .setScale(4, RoundingMode.HALF_UP);
            detalle.setValorPendienteActual(nuevoPendientaActual);
     }

     
     private void calcularPorcentajesRespuestaDetalle(CmDetalle detalle, CmGlosaRespuestaDetalle respuestaDetalle){

        BigDecimal porcentajePagadoEPS =  respuestaDetalle.getPorcentajePagadoEps();
        BigDecimal porcentajeAceptadoIPS =  respuestaDetalle.getPorcentajeAceptadoIps();
        MathContext mc  = new MathContext(4);
        BigDecimal valorPendientePagoDetalle = detalle.getValorPendienteActual() == null ? 
                                         new BigDecimal("0") : detalle.getValorPendienteActual() ;
        BigDecimal valorPagadoDetalle  = detalle.getValorPagado() == null ?
                                          new BigDecimal("0") : detalle.getValorPagado() ;
        
        respuestaDetalle.setValorPagadoEps  ( new BigDecimal(BigInteger.ZERO));
        respuestaDetalle.setValorAceptadoIps( new BigDecimal(BigInteger.ZERO));

        //se calcula porcentaje(ips,eps)  con base al valor pendiente de cada detalle
        if( porcentajePagadoEPS != null ){
            BigDecimal promedio = porcentajePagadoEPS.divide(new  BigDecimal(100), 4, RoundingMode.CEILING);
            respuestaDetalle.setValorPagadoEps(promedio.multiply(valorPendientePagoDetalle, mc).setScale(4, RoundingMode.HALF_UP));
        }
        if( porcentajeAceptadoIPS != null ){
            BigDecimal promedio = porcentajeAceptadoIPS.divide(new  BigDecimal(100), 4, RoundingMode.CEILING);
            respuestaDetalle.setValorAceptadoIps( promedio.multiply(valorPendientePagoDetalle, mc).setScale(4, RoundingMode.HALF_UP));
        }
        
        // Valor pagado = valor pagado en detalle + valor pagado eps
         BigDecimal valorPagado = valorPagadoDetalle.
                    add(respuestaDetalle.getValorPagadoEps()).setScale(4, RoundingMode.HALF_UP);
         respuestaDetalle.setValorPagado(valorPagado);
        
         //Valor pendiente = valor pendiente en detalle -  valor pagado eps
         BigDecimal valorPendiente = valorPendientePagoDetalle.subtract(respuestaDetalle.getValorPagadoEps(), mc)
                                     .setScale(4, RoundingMode.HALF_UP);
         respuestaDetalle.setValorPendiente(valorPendiente);
              
     }

    
    @Override
    public void cargaInial(CmFacturaGlosaBean bean) {
        try {
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }
    
    private boolean verificarBloqueoFacturaPermitido(CmFacturaGlosaBean bean) {
        boolean facturaPermitida = false;
        try {
            CmFactura facturaActual = getCmFacturaGlosaRemoto().consultar(bean.getObjeto().getId());
            if (facturaActual.getUsuarioGestiona().equals(bean.getParamConsulta().getParametroConsulta6())) {
                facturaPermitida = true;
            }else{
               bean.addError("Factura bloqueda por el usuario : " + facturaActual.getUsuarioGestiona());
            }
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }

        return facturaPermitida;
    }

}
