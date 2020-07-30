/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.web.gestion.bean.TareaBean;

/**
 *
 * @author raul-palacios
 */
public interface TareaServicioIface {
    
    void Accion(TareaBean bean);
    
    /**
     * Cargar lista de Tareas
     * @param bean 
     */
    void cargaInial(TareaBean bean);
    
    /**
     * Cargar lista de Personas, agrupaciones por proyecto, hijos de agrupaciones
     * @param bean 
     */
    void consultarPersonasPorNombre(TareaBean bean, String nombre);
    
    void consultarAgrupacionesPorProyecto(TareaBean bean);  
    
    void consultarAgrupacionesHijo(TareaBean bean);

    
}
