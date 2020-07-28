/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.web.gestion.bean.ActividadBean;

/**
 *
 * @author raul-palacios
 */
public interface ActividadServicioIface {
    
    void Accion(ActividadBean bean);
    
    /**
     * Cargar lista de Zonas
     * @param bean 
     */
    void cargaInial(ActividadBean bean);
    void consultarTodasPorNombre(ActividadBean bean);
    
    
//    /**
//     * Cargar tareas por proyecto seleccionado
//     * @param bean 
//     */
//    void cargaTareas(ActividadBean bean);
    
}
