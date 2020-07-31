/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.web.gestion.bean.KanbanBean;

public interface KanbanServicioIface {
    
    void Accion(KanbanBean bean);
    
    /**
     * Cargar lista de Tareas
     * @param bean 
     */
    void cargaInicial(KanbanBean bean);

    void consultarPersonasPorNombre(KanbanBean bean, String nombre);
    
    void consultarAgrupacionesPorProyecto(KanbanBean bean);  
    

}
