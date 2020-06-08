/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.funcion.servicio;

import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.integra.funcion.FechaContratoRemoto;
import com.saviasaludeps.intrasavia.integra.funcion.TecnologiaRemoto;
import com.saviasaludeps.intrasavia.negocio.reporteador.BaseDatosRemoto;
import com.saviasaludeps.intrasavia.web.funcion.bean.FechaContratoBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Jaime Andres Olarte
 */
public class FechaContratoServicioImpl extends AccionesBO implements FechaContratoServicioIface {

    private static final int BASE_DATOS_SQL = 4;
    private static final String MENSAJE_CORRECTO = "SUCCESS";
    private BaseDatos baseDatosSqlServer = null;

    private FechaContratoRemoto getFechaContratoRemoto() throws Exception {
        return (FechaContratoRemoto) RemotoEJB.getEJBRemotoExterno("FechaContratoServicio", FechaContratoRemoto.class.getName());
    }

    private BaseDatosRemoto getBaseDatosRemoto() throws Exception {
        return (BaseDatosRemoto) RemotoEJB.getEJBRemoto("BaseDatosServicio", BaseDatosRemoto.class.getName());
    }

    public BaseDatos getBaseDatosSqlServer() {
        if (baseDatosSqlServer == null) {
            try {
                baseDatosSqlServer = getBaseDatosRemoto().consultar(BASE_DATOS_SQL);
            } catch (Exception ex) {
                Logger.getLogger(TecnologiaServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return baseDatosSqlServer;
    }

    @Override
    public void Accion(FechaContratoBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_EDITAR:
                    try {
                        String mensaje = getFechaContratoRemoto().editar(bean.getObjeto(), getBaseDatosSqlServer());

                        if (mensaje.equals(MENSAJE_CORRECTO)) {
                            bean.addMensaje("El registro se actualizo correctamente.");
                        } else {
                            bean.addError("Error al intentar actualizar, por favor contacte con el administrador.");
                        }
                    } catch (Exception ex) {
                        Logger.getLogger(TecnologiaServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    break;

            }
        }

    }

}
