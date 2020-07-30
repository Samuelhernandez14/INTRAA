/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.pqrsf.servicio;

import com.saviasaludeps.intrasavia.web.pqrsf.bean.ConsultarAfiliadoBean;

/**
 *
 * @author raul-palacios
 */
public interface ConsultarAfiliadoServicioIface {
    
    void Accion(ConsultarAfiliadoBean bean);
    
    /**
     * Cargar lista de Zonas
     * @param bean 
     */
    void cargaInial(ConsultarAfiliadoBean bean);
    
}
