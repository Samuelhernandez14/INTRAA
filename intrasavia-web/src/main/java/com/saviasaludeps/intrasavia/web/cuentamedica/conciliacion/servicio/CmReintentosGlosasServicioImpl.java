/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.servicio;

import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmReintentoGlosaRemoto;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean.CmReintentosGlosaBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.LinkedHashMap;

/**
 *
 * @author Jaime Andres Olarte
 */
public class CmReintentosGlosasServicioImpl extends AccionesBO implements CmReintentosGlosasServicioIface {

    private CmReintentoGlosaRemoto getCmReintentoGlosaRemoto() throws Exception {
        return (CmReintentoGlosaRemoto) RemotoEJB.getEJBRemoto(("CmReintentosGlosasServicio"), CmReintentoGlosaRemoto.class.getName());
    }

    @Override
    public void Accion(CmReintentosGlosaBean bean) {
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

    private void listar(CmReintentosGlosaBean bean) {
        try {
           bean.getParamConsulta().setCantidadRegistros(getCmReintentoGlosaRemoto().consultarCantidadLista(bean.getParamConsulta()));
           bean.setRegistros(getCmReintentoGlosaRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void ver(CmReintentosGlosaBean bean) {
        try {
            
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(CmReintentosGlosaBean bean) {
        try {
            
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    @Override
    public void cargaInial(CmReintentosGlosaBean bean) {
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



    

}
