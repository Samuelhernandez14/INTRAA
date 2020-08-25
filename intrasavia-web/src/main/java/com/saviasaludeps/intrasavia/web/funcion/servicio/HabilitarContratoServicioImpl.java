/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.funcion.servicio;

import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.integra.funcion.HabilitarContratoRemoto;
import com.saviasaludeps.intrasavia.negocio.reporteador.BaseDatosRemoto;
import com.saviasaludeps.intrasavia.web.funcion.bean.HabilitarContratoBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Jaime Andres Olarte
 */
public class HabilitarContratoServicioImpl extends AccionesBO implements HabilitarContratoServicioIface {

    private static final int BASE_DATOS_SQL = 4;
    private static final String MENSAJE_ERROR = "error";

    private HabilitarContratoRemoto getHabilitarContratoRemoto() throws Exception {
        return (HabilitarContratoRemoto) RemotoEJB.getEJBRemotoExterno("HabilitarContratoServicio", HabilitarContratoRemoto.class.getName());
    }

    private BaseDatosRemoto getBaseDatosRemoto() throws Exception {
        return (BaseDatosRemoto) RemotoEJB.getEJBRemoto("BaseDatosServicio", BaseDatosRemoto.class.getName());
    }

    @Override
    public void Accion(HabilitarContratoBean bean) {
        try {
            if (super.ValidarSesion(bean)) {
                switch (bean.getAccion()) {
                    case Url.ACCION_EDITAR:
                        BaseDatos baseDatos = getBaseDatosRemoto().consultar(BASE_DATOS_SQL);
                        String mensaje = getHabilitarContratoRemoto().editar(bean.getObjeto(), baseDatos);
                        
                        if (mensaje.contains(MENSAJE_ERROR)) {                            
                            bean.addError(mensaje);
                        } else {
                            bean.addMensaje(mensaje);
                        }
                        
                        break;
                }
            }
        } catch (Exception ex) {
            bean.addError("Error al momento de realizar la acción.");
            bean.crearLog(ex.getMessage());
        }
    }

}
