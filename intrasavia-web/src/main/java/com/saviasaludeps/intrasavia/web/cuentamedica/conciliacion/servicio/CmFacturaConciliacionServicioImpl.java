/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.servicio;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmConciliacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmFactura;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuestaDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CntPrestador;
import com.saviasaludeps.intrasavia.negocio.administracion.UbicacionRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmConciliacionRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmDetalleRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmFacturaConciliacionRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmFacturaRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmGlosaRespuestaDetalleRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmGlosaRespuestaRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean.CmFacturaConciliacionBean;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;

/**
 *
 * @author raul-palacios
 */
public class CmFacturaConciliacionServicioImpl extends AccionesBO implements CmFacturaConciliacionServicioIface {
      
    private UbicacionRemoto getUbicacionRemoto() throws Exception {
        return (UbicacionRemoto) RemotoEJB.getEJBRemoto("UbicacionServicio", UbicacionRemoto.class.getName());
    }
    
    private CmGlosaRespuestaDetalleRemoto getCmGlosaRespuestaDetalleRemoto() throws Exception {
        return (CmGlosaRespuestaDetalleRemoto) RemotoEJB.getEJBRemoto("CmGlosaRespuestaDetalleServicio", CmGlosaRespuestaDetalleRemoto.class.getName());
    }
    
    private CmFacturaConciliacionRemoto getCmFacturaConciliacionRemoto() throws Exception {
        return (CmFacturaConciliacionRemoto) RemotoEJB.getEJBRemoto("CmFacturaConciliacionServicio", CmFacturaConciliacionRemoto.class.getName());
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
    
    private CmConciliacionRemoto getCmConciliacionRemoto() throws Exception {
        return (CmConciliacionRemoto) RemotoEJB.getEJBRemoto("CmConciliacionServicio", CmConciliacionRemoto.class.getName());
    }
    
    @Override
    public void Accion(CmFacturaConciliacionBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                      switch (bean.getDoAccion()) {
                          case CmFacturaConciliacionBean.ACCION_VER_FACTURA:
                              ver(bean);
                            break;
                           case CmFacturaConciliacionBean.ACCION_LISTAR_DETALLES:
                              listarDetalles(bean);
                            break;
                          case CmFacturaConciliacionBean.ACCION_LISTAR_GLOSA_RESPUESTA:
                              listarGlosaRespuesta(bean);
                              break;
                          case CmFacturaConciliacionBean.ACCION_LISTAR_RESPUESTA_DETALLES:
                              listarGlosaRespuestaDetalles(bean);
                              break;
                           case CmFacturaConciliacionBean.ACCION_BUSCAR_TODAS_FACTURAS:
                              listarTodasFacturas(bean);
                               break;
                    }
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
                 case Url.ACCION_ADICIONAL_1:   
                     switch (bean.getDoAccion()) {
                         case Url.ACCION_GUARDAR:
                             guardarConciliacionRespuesta(bean);
                             break;
                         case Url.ACCION_MODIFICAR:
                             actualizarBloqueoFacturas(bean);
                             break;
                     }
                    break;
                case Url.ACCION_ADICIONAL_2:
                        switch (bean.getDoAccion()) {
                          case CmFacturaConciliacionBean.ACCION_VER_FACTURA:
                              ver(bean);
                            break;
                           case CmFacturaConciliacionBean.ACCION_LISTAR_DETALLES:
                              listarDetalles(bean);
                            break;
                          case CmFacturaConciliacionBean.ACCION_LISTAR_GLOSA_RESPUESTA:
                              listarGlosaRespuesta(bean);
                              break;
                          case CmFacturaConciliacionBean.ACCION_LISTAR_RESPUESTA_DETALLES:
                              listarGlosaRespuestaDetalles(bean);
                              break;
                           case CmFacturaConciliacionBean.ACCION_GUARDAR_CONCILIACION_IN:
                              guardarConciliacionIndividual(bean);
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
    
    private void listarTodasFacturas(CmFacturaConciliacionBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getCmFacturaConciliacionRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistrosConsultaTodasFacturas(getCmFacturaConciliacionRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
     private void listar(CmFacturaConciliacionBean bean) {
        try {
            bean.getParamConsulta().setParametroConsulta4(bean.isHabilitarBusquedaMuliUsuario());
            bean.getParamConsulta().setCantidadRegistros(getCmFacturaConciliacionRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getCmFacturaConciliacionRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void listarDetalles(CmFacturaConciliacionBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getCmFacturaConciliacionRemoto().consultarCantidadListaDetalles(bean.getParamConsulta()));
            bean.setRegistrosDetalles(getCmFacturaConciliacionRemoto().consultarListaDetalles(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void ver(CmFacturaConciliacionBean bean) {
        try {
          bean.setObjeto( getCmFacturaConciliacionRemoto().consultar(bean.getObjeto().getId()) ) ;
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
 
    
    @Override
    public void cargaInial(CmFacturaConciliacionBean bean) {
        try {
            //bean.setUbicacionesRecursiva(getUbicacionRemoto().consultarMunicipios());
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }
    
    private void guardarConciliacionRespuesta(CmFacturaConciliacionBean bean) {
        try {
           
            if (verificarBloqueoFacturaPermitido(bean)) {

                CmConciliacion cmConciliacion = new CmConciliacion();
                cmConciliacion.setValorPagadoEps(bean.getCmConciliacion().getValorPagadoEps());
                int idPrestador = (bean.getRegistrosFacturaSelected() != null
                        && !bean.getRegistrosFacturaSelected().isEmpty())
                        ? bean.getRegistrosFacturaSelected().get(0).getCntPrestador().getId() : 0;
                cmConciliacion.setCntPrestadores(new CntPrestador(idPrestador));
                cmConciliacion.setPorcentajePagadoEps(bean.getCmConciliacion().getPorcentajePagadoEps());
                bean.auditoriaGuardar(cmConciliacion);
                int idConciliacion = getCmConciliacionRemoto().insertar(cmConciliacion);

                for (CmFactura cmFactura : bean.getRegistrosFacturaSelected()) {
                    if (cmFactura.getValorPendienteActual().compareTo(new BigDecimal(BigInteger.ZERO)) > 0) {

                        CmGlosaRespuesta respuesta = new CmGlosaRespuesta();
                        respuesta.setCmFactura(new CmFactura(cmFactura.getId()));
                        respuesta.setCmConciliacion(new CmConciliacion(idConciliacion));
                        respuesta.setTipoRespuesta(bean.getCmConciliacion().getTipoEstadoRespuesta());
                        respuesta.setValorCobroDetalle(new BigDecimal("0"));
                        respuesta.setValorPagado(new BigDecimal("0"));
                        respuesta.setValorPendiente(new BigDecimal("0"));
                        respuesta.setValorFacturado(cmFactura.getValorFactura());
                        respuesta.setObservacion(bean.getCmConciliacion().getObservacion());
                        respuesta.setEstadoSincronizacion(CmGlosaRespuesta.ESTADO_SINCRONIZACION_ACEPTADA);
                        //calcula valor pagado Eps, valor aceptado IPS
                        calculaValoresRespuestaGlosa(respuesta, cmFactura, cmConciliacion);
                        bean.auditoriaGuardar(respuesta);
                        int idRespuestaGlosa = getCmGlosaRespuestaRemoto().insertar(respuesta);

                        CmGlosaRespuestaDetalle respuestaDetalle = new CmGlosaRespuestaDetalle();
                        respuestaDetalle.setPorcentajePagadoEps(bean.getCmConciliacion().getPorcentajePagadoEps());
                        respuestaDetalle.setPorcentajeAceptadoIps(bean.getCmConciliacion().getPorcentajeAceptadoIps());
                        respuestaDetalle.setObservacion(bean.getCmConciliacion().getObservacion());

                        for (CmDetalle detalle : cmFactura.getListaCmDetalles()) {

                            if (detalle.getValorPendienteActual().compareTo(new BigDecimal(BigInteger.ZERO)) > 0) {
                                respuestaDetalle.setDocumento(detalle.getDocumento());
                                respuestaDetalle.setCmGlosaRespuesta(new CmGlosaRespuesta(idRespuestaGlosa));
                                respuestaDetalle.setCmDetalle(new CmDetalle(detalle.getId()));
                                // se toman estos valores de detalle
                                respuestaDetalle.setValorCobroDetalle(detalle.getValorTotalDetalle());
                                respuestaDetalle.setValorFacturado(detalle.getValorFacturado());

                                //se calculan y asignan valores para CMGLOSA_RESPUESTA_DETALLE
                                //(valor pagadoEps, valoraceptadoIps, valorPagado, valor pendiente)
                                calcularPorcentajesRespuestaDetalle(detalle, respuestaDetalle);
                           
                                bean.auditoriaGuardar(respuestaDetalle);
                                getCmGlosaRespuestaDetalleRemoto().insertar(respuestaDetalle);
                                
                                //actualiza: valor pendiente actual detalle - valor pagado respuesta detalle
                                actualizarValorPendienteActualDetalles(detalle, respuestaDetalle,bean);

                            }
                        }
                        //actualizo pendiente actual CMFACTURAS
                        actualizarValorPendienteActualFactura(cmFactura, cmConciliacion,bean);
                       
                    }
                }
                bean.addMensaje(" Se ha creado la conciliación de id " + idConciliacion);
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
     
    private void calculaValoresRespuestaGlosa(CmGlosaRespuesta respuesta, CmFactura cmFactura, CmConciliacion cmConciliacion ){ 
        //Sumo los valores pendientes de la factura y aplico el porcentaje 
        //para conocer el valor pagado eps
        //MathContext mc  = new MathContext(4);
        BigDecimal valorSumatoriaPendienteActual = new BigDecimal(BigInteger.ZERO);
        for (CmDetalle detalle : cmFactura.getListaCmDetalles()) {
            if (detalle.getValorPendienteActual().compareTo(new BigDecimal(BigInteger.ZERO)) > 0) {
                valorSumatoriaPendienteActual =
                        valorSumatoriaPendienteActual.
                                add(detalle.getValorPendienteActual()).
                                setScale(4, RoundingMode.HALF_UP);
                
            }
        }
        
        BigDecimal porcentajeEPS = cmConciliacion.getPorcentajePagadoEps() == null ? 
                                new BigDecimal("0") : cmConciliacion.getPorcentajePagadoEps();
        
        BigDecimal porcentajeIPS = cmConciliacion.getPorcentajeAceptadoIps() == null ? 
                                new BigDecimal("0") : cmConciliacion.getPorcentajeAceptadoIps();
            
        
        BigDecimal promedioEPS = porcentajeEPS.divide(new  BigDecimal(100), 4, RoundingMode.CEILING);
        BigDecimal valorPagadoEps = promedioEPS.multiply(valorSumatoriaPendienteActual);
        respuesta.setValorPagadoEps(valorPagadoEps);
        
        BigDecimal promedioIPS = porcentajeIPS.divide(new  BigDecimal(100), 4, RoundingMode.CEILING);
        BigDecimal valorAceptadoIPS = promedioIPS.multiply(valorSumatoriaPendienteActual);
        respuesta.setValorAceptadoIps(valorAceptadoIPS);
        
    }
     
    private void actualizarValorPendienteActualFactura(CmFactura factura,
                                                  CmConciliacion cmConciliacion, 
                                                  CmFacturaConciliacionBean bean) throws Exception{
           // MathContext mc  = new MathContext(4);
            BigDecimal valorPendienteActual = factura.getValorPendienteActual() == null ? 
                                              new BigDecimal("0") : factura.getValorPendienteActual();
            BigDecimal porcentajeEPS = cmConciliacion.getPorcentajePagadoEps() == null ? 
                                new BigDecimal("0") : cmConciliacion.getPorcentajePagadoEps();

             BigDecimal promedioEPS = porcentajeEPS.divide(new  BigDecimal(100), 4, RoundingMode.CEILING);
             BigDecimal nuevoValorPagadoEps = promedioEPS.multiply(valorPendienteActual);
        
             BigDecimal nuevoPendientaActual = valorPendienteActual.subtract(nuevoValorPagadoEps)
                                             .setScale(4, RoundingMode.HALF_UP);
             factura.setValorPendienteActual(nuevoPendientaActual);
            
             bean.auditoriaModificar(factura);
             getCmFacturaRemoto().actualizar(factura);
     }
     
    private void actualizarValorPendienteActualDetalles(CmDetalle detalle,
               CmGlosaRespuestaDetalle respuestaDetalle, CmFacturaConciliacionBean bean) throws Exception{ 
            //MathContext mc  = new MathContext(4);
            BigDecimal valorPendienteActual = detalle.getValorPendienteActual() == null ? 
                                              new BigDecimal("0") : detalle.getValorPendienteActual();
            BigDecimal nuevoPendientaActual = valorPendienteActual.subtract(respuestaDetalle.getValorPagado())
                                             .setScale(4, RoundingMode.HALF_UP);
            detalle.setValorPendienteActual(nuevoPendientaActual);
            bean.auditoriaModificar(detalle);
            getCmDetalleRemoto().actualizar(detalle);
     }

     
    private void calcularPorcentajesRespuestaDetalle(CmDetalle detalle, CmGlosaRespuestaDetalle respuestaDetalle){

        BigDecimal porcentajePagadoEPS =  respuestaDetalle.getPorcentajePagadoEps();
        BigDecimal porcentajeAceptadoIPS =  respuestaDetalle.getPorcentajeAceptadoIps();
        //MathContext mc  = new MathContext(4);
        BigDecimal valorPendientePagoDetalle = detalle.getValorPendienteActual() == null ? 
                                         new BigDecimal("0") : detalle.getValorPendienteActual() ;
        
        respuestaDetalle.setValorPagadoEps  ( new BigDecimal(BigInteger.ZERO));
        respuestaDetalle.setValorAceptadoIps( new BigDecimal(BigInteger.ZERO));

        //se calcula porcentaje(ips,eps)  con base al valor pendiente de cada detalle
        if( porcentajePagadoEPS != null ){
            BigDecimal promedio = porcentajePagadoEPS.divide(new  BigDecimal(100), 4, RoundingMode.CEILING);
            respuestaDetalle.setValorPagadoEps(promedio.multiply(valorPendientePagoDetalle).setScale(4, RoundingMode.HALF_UP));
        }
        if( porcentajeAceptadoIPS != null ){
            BigDecimal promedio = porcentajeAceptadoIPS.divide(new  BigDecimal(100), 4, RoundingMode.CEILING);
            respuestaDetalle.setValorAceptadoIps( promedio.multiply(valorPendientePagoDetalle).setScale(4, RoundingMode.HALF_UP));
        }
        
        // Valor pagado = valor aceptado ips + valor pagado eps
         BigDecimal valorPagado = respuestaDetalle.getValorAceptadoIps().
                    add(respuestaDetalle.getValorPagadoEps()).setScale(4, RoundingMode.HALF_UP);
         respuestaDetalle.setValorPagado(valorPagado);
        
         //Valor pendiente = valor pendiente en detalle -  valor pagado(eps+ips)
         BigDecimal valorPendiente = valorPendientePagoDetalle.subtract(respuestaDetalle.getValorPagado())
                                     .setScale(4, RoundingMode.HALF_UP);
         respuestaDetalle.setValorPendiente(valorPendiente);
              
     }

    private void actualizarBloqueoFacturas(CmFacturaConciliacionBean bean) {
        try {
            for (CmFactura cmFactura : bean.getRegistrosFacturaSelected()) {
                 bean.getParamConsulta().setParametroConsulta7(cmFactura.getId());
                 getCmFacturaRemoto().actualizarEstadoGestion(bean.getParamConsulta()); 
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void listarGlosaRespuesta(CmFacturaConciliacionBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getCmGlosaRespuestaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistrosGlosaRespuesta(getCmGlosaRespuestaRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void listarGlosaRespuestaDetalles(CmFacturaConciliacionBean bean) {
        try {
            bean.setCmGlosaRespuesta(getCmGlosaRespuestaRemoto().consultar((int) bean.getParamConsulta().getParametroConsulta4()));
            bean.getParamConsulta().setCantidadRegistros(getCmGlosaRespuestaDetalleRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistrosGlosaRespuestaDetalle(getCmGlosaRespuestaDetalleRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private boolean verificarBloqueoFacturaPermitido(CmFacturaConciliacionBean bean) {
        boolean facturaPermitida = true;
        try {
            for (CmFactura cmFactura : bean.getRegistrosFacturaSelected()) {
                CmFactura facturaActual = getCmFacturaConciliacionRemoto().consultar(cmFactura.getId());
                if (     facturaActual.getUsuarioGestiona() != null && (
                         !facturaActual.getUsuarioGestiona().equals(bean.getParamConsulta().getParametroConsulta6()) &&
                         !facturaActual.getUsuarioGestiona().equals("") &&  
                         !facturaActual.getUsuarioGestiona().equals("NULL")
                        )
                    ) {
                    facturaPermitida = false;
                    bean.addError("La Factura de id " + facturaActual.getId() + " y número de radicado " + facturaActual.getNumeroRadicado() + ", esta bloqueda por el usuario : " + facturaActual.getUsuarioGestiona());
                    break;
                }
            }
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }

        return facturaPermitida;
    }
      
    private void guardarConciliacionIndividual(CmFacturaConciliacionBean bean) {

          try {
              if (verificarBloqueoFacturaIndividual(bean)) {
                  
                CmGlosaRespuestaDetalle respuestaDetalle = bean.getObjeto().getCmGlosaRespuestaDetalle();
                
                BigDecimal valorPendienteTotalRespuestaDetalle =  new BigDecimal("0");
                BigDecimal valorPagadoTotalRespuestaDetalle    =  new BigDecimal("0");
                BigDecimal valorFacturadoTotalRespuestaDetalle =  new BigDecimal("0");
                 
                CmConciliacion cmConciliacion = new CmConciliacion();
                cmConciliacion.setValorPagadoEps(respuestaDetalle.getValorPagadoEps());
                int idPrestador = bean.getObjeto().getCntPrestador().getId();
                cmConciliacion.setCntPrestadores(new CntPrestador(idPrestador));
                cmConciliacion.setPorcentajePagadoEps(respuestaDetalle.getPorcentajePagadoEps());
                bean.auditoriaGuardar(cmConciliacion);
                int idConciliacion = getCmConciliacionRemoto().insertar(cmConciliacion);
                 
                CmGlosaRespuesta respuesta = new CmGlosaRespuesta();
                respuesta.setCmFactura(new CmFactura(bean.getObjeto().getId()));
                respuesta.setTipoRespuesta(respuestaDetalle.getTipoEstadoRespuesta());
                
                respuesta.setValorCobroDetalle(new BigDecimal("0"));
                respuesta.setValorPendiente(new BigDecimal("0"));
                respuesta.setValorPagado(new BigDecimal("0"));
                respuesta.setValorFacturado(new BigDecimal("0"));
                
                respuesta.setCmConciliacion(new CmConciliacion(idConciliacion));   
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
                        bean.auditoriaGuardar(respuestaDetalle);
                        getCmGlosaRespuestaDetalleRemoto().insertar(respuestaDetalle);

                        valorPagadoTotalRespuestaDetalle = valorPagadoTotalRespuestaDetalle.
                                add(respuestaDetalle.getValorPagado()).
                                setScale(4, RoundingMode.HALF_UP);

                        valorPendienteTotalRespuestaDetalle = valorPendienteTotalRespuestaDetalle.
                                add(respuestaDetalle.getValorPendiente()).
                                setScale(4, RoundingMode.HALF_UP);

                        valorFacturadoTotalRespuestaDetalle = valorPendienteTotalRespuestaDetalle.
                                add(respuestaDetalle.getValorFacturado()).
                                setScale(4, RoundingMode.HALF_UP);

                        //actualiza: valor pendiente actual detalle - valor pagado respuesta detalle
                        actualizarValorPendienteActualDetalles(detalle, respuestaDetalle, bean);
                    }
                }
                
                //actualiza : respuesta con acumulados de sumas de detalles
                respuesta.setValorCobroDetalle(valorFacturadoTotalRespuestaDetalle);
                respuesta.setValorFacturado(valorFacturadoTotalRespuestaDetalle);
                respuesta.setValorPagado(valorPagadoTotalRespuestaDetalle);
                respuesta.setValorPendiente(valorPendienteTotalRespuestaDetalle);
                getCmGlosaRespuestaRemoto().actualizar(respuesta);
                
                CmFactura factura = bean.getObjeto();
                actualizarPendienteActualFactura(factura, respuesta);
                bean.auditoriaModificar(factura);
                getCmFacturaRemoto().actualizar(factura);
                bean.addMensaje(" Se creo la respuesta conciliacion de manera exitosa con id " + idRespuesta);
              }
          } catch (Exception e) {
              bean.addError(e.getMessage());
          }
    }
          
    private boolean verificarBloqueoFacturaIndividual(CmFacturaConciliacionBean bean) {
        boolean facturaPermitida = false;
        try {
            CmFactura facturaActual = getCmFacturaConciliacionRemoto().consultar(bean.getObjeto().getId());
            if ( facturaActual.getUsuarioGestiona()== null || (
                   facturaActual.getUsuarioGestiona().equals(bean.getParamConsulta().getParametroConsulta6()) || 
                  (facturaActual.getUsuarioGestiona().equals("") || facturaActual.getUsuarioGestiona().equals("NULL"))
                 )
               ) {
                facturaPermitida = true;
            }else{
               bean.addError("Factura bloqueda por el usuario : " + facturaActual.getUsuarioGestiona());
            }
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }

        return facturaPermitida;
    }
       
    private void actualizarPendienteActualFactura(CmFactura factura, CmGlosaRespuesta glosaRespuesta){
            //MathContext mc  = new MathContext(4);
            BigDecimal valorPendienteActual = factura.getValorPendienteActual() == null ? 
                                              new BigDecimal("0") : factura.getValorPendienteActual();
            BigDecimal nuevoPendientaActual = valorPendienteActual.subtract(glosaRespuesta.getValorPagadoEps())
                                             .setScale(4, RoundingMode.HALF_UP);
            factura.setValorPendienteActual(nuevoPendientaActual);
     }

    
}
