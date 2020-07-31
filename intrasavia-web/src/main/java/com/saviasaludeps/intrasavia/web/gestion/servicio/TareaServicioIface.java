/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.gestion.bean.TareaBean;
import java.util.List;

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
     * @param empresaId
     * @param nombre 
     * @return  
     */
    List<Persona> consultarPersonasPorNombre(int empresaId, String nombre);
    
    void consultarAgrupacionesPorProyecto(TareaBean bean);  
    
//    void consultarAgrupacionesHijo(String nombre);

    
}
