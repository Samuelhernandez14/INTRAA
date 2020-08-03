/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.gestion.bean.KanbanBean;
import java.util.List;

public interface KanbanServicioIface {
    
    void Accion(KanbanBean bean);
    
    /**
     * Cargar lista de Tareas
     * @param bean 
     */
    void cargaInicial(KanbanBean bean);

    List<Persona> consultarPersonasPorNombre(int empresaId, String nombre);
    
    void consultarAgrupacionesPorProyecto(KanbanBean bean);  
    List<Agrupador> consultarAgrupadoresPorProyecto(Integer proyectoId);  
    

}
