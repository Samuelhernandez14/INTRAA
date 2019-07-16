/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.web.gestion.bean.ProyectoBean;

/**
 *
 * @author raul-palacios
 */
public interface ProyectoServicioIface {
    
    void Accion(ProyectoBean bean);
    
    /**
     * Cargar lista de Zonas
     * @param bean 
     */
    void cargaInial(ProyectoBean bean);
    
}
