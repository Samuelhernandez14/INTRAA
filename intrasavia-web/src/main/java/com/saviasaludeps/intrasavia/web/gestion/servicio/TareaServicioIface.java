/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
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
     * Cargar filtros
     * @param bean 
     */
    void cargaInial(TareaBean bean);
    
    /**
     * Consultar agrupadores por proyecto
     * @param proyectoId
     * @return 
     */
    List<Agrupador> consultarAgrupadoresPorProyecto(Integer proyectoId);  

    /**
     * Consultar personas por area con tarea asignada o responsable del área
     * @param areaId
     * @return 
     */
    List<Persona> consultarAsignadosPorAreaFiltro(Integer areaId);  
    
    void consultarAsignadosPorArea(TareaBean bean);  

}
