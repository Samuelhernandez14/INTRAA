/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.solicitud.servicio;

import com.saviasaludeps.intrasavia.dominio.solicitud.GsSolicitud;
import com.saviasaludeps.intrasavia.web.solicitud.bean.GsSolicitudBean;

/**
 *
 * @author raul-palacios
 */
public interface GsSolicitudServicioIface {
    
    /**
     * 
     * @param bean 
     */
    void Accion(GsSolicitudBean bean);
    
    /**
     * 
     * @param bean 
     */
    void cargaInial(GsSolicitudBean bean);
    
    /**
     * Consultar solicitud por Id
     * @param id
     * @return 
     */
    GsSolicitud consultarSolicitud(int id);
}
