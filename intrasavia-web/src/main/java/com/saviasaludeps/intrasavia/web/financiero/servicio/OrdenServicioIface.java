/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.financiero.servicio;

import com.saviasaludeps.intrasavia.web.financiero.bean.OrdenBean;

/**
 *
 * @author raul-palacios
 */
public interface OrdenServicioIface {
    
    void Accion(OrdenBean bean);
    
    /**
     * Cargar lista de Zonas
     * @param bean 
     */
    void cargaInial(OrdenBean bean);
    
}
