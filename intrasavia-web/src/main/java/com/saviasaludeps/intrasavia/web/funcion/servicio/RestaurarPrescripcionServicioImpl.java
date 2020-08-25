/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.funcion.servicio;

import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.integra.funcion.RestaurarPrescripcionRemoto;
import com.saviasaludeps.intrasavia.negocio.reporteador.BaseDatosRemoto;
import com.saviasaludeps.intrasavia.web.funcion.bean.PrescripcionBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Jaime Andres Olarte
 */
public class RestaurarPrescripcionServicioImpl extends AccionesBO implements RestaurarPrescripcionServicioIface {

    private static final int BASE_DATOS_SQL = 4;
    private static final String MENSAJE_ERROR = "error";

    private RestaurarPrescripcionRemoto getRestaurarPrescripcionRemoto() throws Exception {
        return (RestaurarPrescripcionRemoto) RemotoEJB.getEJBRemotoExterno("RestaurarPrescripcionServicio", RestaurarPrescripcionRemoto.class.getName());
    }

    private BaseDatosRemoto getBaseDatosRemoto() throws Exception {
        return (BaseDatosRemoto) RemotoEJB.getEJBRemoto("BaseDatosServicio", BaseDatosRemoto.class.getName());
    }

    @Override
    public void Accion(PrescripcionBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_EDITAR: {
                    try {
                        BaseDatos baseDatos = getBaseDatosRemoto().consultar(BASE_DATOS_SQL);
                        String mensaje = getRestaurarPrescripcionRemoto().crear(bean.getObjeto(), baseDatos);

                        if (mensaje.contains(MENSAJE_ERROR)) {                            
                            bean.addError(mensaje);
                        } else {
                            bean.addMensaje(mensaje);
                        }
                    } catch (Exception ex) {
                        bean.addError("Error al momento de realizar el guardado.");
                        bean.crearLog(ex.getMessage());
                    }
                    break;
                }
            }
        }
    }

}
