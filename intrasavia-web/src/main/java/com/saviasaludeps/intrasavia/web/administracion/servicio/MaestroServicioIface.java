/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.administracion.servicio;

import com.saviasaludeps.intrasavia.web.administracion.bean.MaestroBean;
import com.saviasaludeps.intrasavia.dominio.administracion.MaestroAccion;
import java.util.List;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
public interface MaestroServicioIface {

    void Accion(MaestroBean bean);

    /**
     * Método para consultar acciones por tipo de maestro
     * @param _tipo
     * @return 
     */
    List<MaestroAccion> consultarAcciones(String _tipo);
//    Maestro consultarPorID(String _id);
}
