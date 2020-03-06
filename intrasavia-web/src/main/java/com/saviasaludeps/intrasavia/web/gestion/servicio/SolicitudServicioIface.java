/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.web.gestion.bean.SolicitudBean;

/**
 *
 * @author raul-palacios
 */
public interface SolicitudServicioIface {
    
    void Accion(SolicitudBean bean);
    
    /**
     * Cargar lista de Zonas
     * @param bean 
     */
    void cargaInial(SolicitudBean bean);
    
}
