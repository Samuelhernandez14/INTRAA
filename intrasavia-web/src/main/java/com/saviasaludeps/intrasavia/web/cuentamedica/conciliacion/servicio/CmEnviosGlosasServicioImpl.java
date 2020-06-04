/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.servicio;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmConceptoContable;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuestaDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmRadicado;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionEncabezado;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean.CmEnviosGlosaBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.LinkedHashMap;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmEnviosGlosaRemoto;
import java.math.BigDecimal;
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

    private CmEnviosGlosaRemoto getCmReintentoGlosaRemoto() throws Exception {
        return (CmEnviosGlosaRemoto) RemotoEJB.getEJBRemoto(("CmEnviosGlosasServicio"), CmEnviosGlosaRemoto.class.getName());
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

            }
        }
    }

    private void listar(CmEnviosGlosaBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getCmReintentoGlosaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getCmReintentoGlosaRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(CmEnviosGlosaBean bean) {
        try {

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

            //Estado Sincronización
            bean.setHashEstadoSincronizacion(new LinkedHashMap());
            bean.getHashEstadoSincronizacion().put(0, "Creada");
            bean.getHashEstadoSincronizacion().put(1, "Enviada");
            bean.getHashEstadoSincronizacion().put(2, "Aceptada");
            bean.getHashEstadoSincronizacion().put(3, "Rechazada");
            bean.getHashEstadoSincronizacion().put(4, "Manual");

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    @Override
    public void crearRadicadoXConciliaciones(int cm_conciliaciones_id) {
        try {
            List<CmGlosaRespuesta> listaGlosaRespuesta = getCmReintentoGlosaRemoto().consultarGlosaRespuestasConciliaciones(cm_conciliaciones_id);
            procesoRadicado(listaGlosaRespuesta);

        } catch (Exception ex) {
            Logger.getLogger(CmEnviosGlosasServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void crearRadicadoXFactura(int cm_facturas_id) {
        try {
            List<CmGlosaRespuesta> listaGlosaRespuesta = getCmReintentoGlosaRemoto().consultarGlosaRespuestasFacturas(cm_facturas_id);
            procesoRadicado(listaGlosaRespuesta);
        } catch (Exception ex) {
            Logger.getLogger(CmEnviosGlosasServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void procesoRadicado(List<CmGlosaRespuesta> listaGlosaRespuesta) throws Exception {
        if (!listaGlosaRespuesta.isEmpty()) {
            CmRadicado cmRadicado = new CmRadicado();
            CmSincronizacionEncabezado cmSincronizacionEncabezado = null;
            CmSincronizacionDetalle cmSincronizacionDetalle = null;
            List<CmSincronizacionDetalle> listSincronizacionDetalle = new ArrayList<>();
            Url url = new Url();

            cmRadicado.setEstado_radicado(false);
            cmRadicado.setRadicado(0); //@Alert Verificar como generar el consecutivo que se guarda.
            url.auditoriaGuardar(cmRadicado);
            int idCmRadicado = getCmReintentoGlosaRemoto().insertarRadicado(cmRadicado);
            BigDecimal valor_documento = BigDecimal.ZERO;
            BigDecimal valor_operacion = BigDecimal.ZERO;

            if (idCmRadicado != 0) {
                for (CmGlosaRespuesta cmGlosaRespuesta : listaGlosaRespuesta) {
                    cmSincronizacionEncabezado = new CmSincronizacionEncabezado();
                    cmSincronizacionEncabezado.setCmRadicadosId(new CmRadicado(idCmRadicado));
                    cmSincronizacionEncabezado.setEstado(0);
                    cmSincronizacionEncabezado.setProveedorNit(cmGlosaRespuesta.getCmFactura().getNit());
                    cmSincronizacionEncabezado.setNumeroDocumento("" + cmGlosaRespuesta.getCmFactura().getId());
                    cmSincronizacionEncabezado.setNumeroRadicado("" + cmGlosaRespuesta.getCmFactura().getNumeroRadicado());
                    cmSincronizacionEncabezado.setRegimen(cmGlosaRespuesta.getCmFactura().getRegimen());
                    cmSincronizacionEncabezado.setFechaHoraDocumento(cmGlosaRespuesta.getCmFactura().getFechaRadicacion());
                    cmSincronizacionEncabezado.setFechaHoraProceso(cmGlosaRespuesta.getCmFactura().getFechaPrestacion());
                    url.auditoriaGuardar(cmSincronizacionEncabezado);
                    valor_documento = BigDecimal.ZERO;

                    for (CmGlosaRespuestaDetalle cmGlosaRespuestaDetalle : cmGlosaRespuesta.getListaGlosaRespuestaDetalle()) {
                        for (CmConceptoContable cmConceptoContable : cmGlosaRespuestaDetalle.getCmDetalle().getCmConceptoContableList()) {
                            cmSincronizacionDetalle = new CmSincronizacionDetalle();
                            valor_operacion = BigDecimal.ZERO;
                            cmSincronizacionDetalle.setConsecutivo("0");
                            cmSincronizacionDetalle.setCodigoMunicipio(cmConceptoContable.getCodigoMunicipio());
                            cmSincronizacionDetalle.setConceptoContable("" + cmConceptoContable.getIdConcepto());
                            valor_operacion = cmGlosaRespuestaDetalle.getValorPagadoEps().multiply(cmConceptoContable.getPorcentaje()).divide(BigDecimal.valueOf(100D));
                            valor_documento = valor_documento.add(valor_operacion);
                            cmSincronizacionDetalle.setValorOperacion(valor_operacion);
                            url.auditoriaGuardar(cmSincronizacionDetalle);
                            listSincronizacionDetalle.add(cmSincronizacionDetalle);
                        }
                    }

                    cmSincronizacionEncabezado.setValorDocumento(valor_documento);
                    int idSincronizacionEncabezado = getCmReintentoGlosaRemoto().insertarEncabezado(cmSincronizacionEncabezado);

                    for (CmSincronizacionDetalle cmSincronizacionDetalle1 : listSincronizacionDetalle) {
                        cmSincronizacionDetalle1.setCmSincronizacionEncabezadosId(new CmSincronizacionEncabezado(idSincronizacionEncabezado));
                        getCmReintentoGlosaRemoto().insertDetalle(cmSincronizacionDetalle1);
                    }
                }
            }
        }
    }

}
