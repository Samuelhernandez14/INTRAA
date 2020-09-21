/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.web.gestion.bean.ActividadBean;
import java.util.List;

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
    
    List<Agrupador> consultarAgrupadoresPorProyecto(Integer proyectoId);  

}
