/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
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

    void consultarAsignadosPorArea(TareaBean bean);
    
    void consultarAsignadosPorArea(TareaBean bean, Integer modulo);
    
    void consultarAsignadosPorNombre(TareaBean bean);  

    /**
     * Indica si ya existe al menos una tarea asociada a la solicitud indicada.
     */
    boolean existeTareaParaSolicitud(TareaBean bean, Integer solicitudId);

}
