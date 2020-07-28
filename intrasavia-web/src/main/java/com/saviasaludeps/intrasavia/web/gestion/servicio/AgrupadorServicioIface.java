/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.web.gestion.bean.AgrupadorBean;


/**
 *
 * @author raul-palacios
 */
public interface AgrupadorServicioIface {
    
    void Accion(AgrupadorBean bean);
    
    /**
     * Cargar lista de agrupadores y proyectos
     * @param bean 
     */
    void cargaInial(AgrupadorBean bean);
    void consultarPorProyecto(AgrupadorBean bean);
    
}
