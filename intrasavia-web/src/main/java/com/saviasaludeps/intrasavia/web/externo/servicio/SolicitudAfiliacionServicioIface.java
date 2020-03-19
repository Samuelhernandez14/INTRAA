/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.externo.servicio;

import com.saviasaludeps.intrasavia.web.externo.bean.SolicitudAfiliacionBean;

/**
 *
 * @author admin
 */
public interface SolicitudAfiliacionServicioIface {
    
     void Accion(SolicitudAfiliacionBean bean);
    
    /**
     * Cargar lista de Zonas
     * @param bean 
     */
    void cargaInicial(SolicitudAfiliacionBean bean);
    
}
