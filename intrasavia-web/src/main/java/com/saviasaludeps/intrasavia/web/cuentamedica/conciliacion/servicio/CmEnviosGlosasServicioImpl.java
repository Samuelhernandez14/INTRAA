/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.servicio;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmRadicado;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionDetalles;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionEncabezado;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean.CmEnviosGlosaBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.LinkedHashMap;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmEnviosGlosaRemoto;

/**
 *
 * @author Jaime Andres Olarte
 */
public class CmEnviosGlosasServicioImpl extends AccionesBO implements CmEnviosGlosasServicioIface {

    private CmEnviosGlosaRemoto getCmReintentoGlosaRemoto() throws Exception {
        return (CmEnviosGlosaRemoto) RemotoEJB.getEJBRemoto(("CmReintentosGlosasServicio"), CmEnviosGlosaRemoto.class.getName());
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
    
    
    public static void crearRadicado(int cm_conciliaciones_id) {
        CmRadicado cmRadicado = new CmRadicado();
        CmSincronizacionEncabezado cmSincronizacionEncabezado = new CmSincronizacionEncabezado();
        CmSincronizacionDetalles cmSincronizacionDetalles = new CmSincronizacionDetalles();
    }
    
    public static void crearRadicado(int cm_facturas_id, String tipoProceso) {
        CmRadicado cmRadicado = new CmRadicado();
        CmSincronizacionEncabezado cmSincronizacionEncabezado = new CmSincronizacionEncabezado();
        CmSincronizacionDetalles cmSincronizacionDetalles = new CmSincronizacionDetalles();
    }

}
