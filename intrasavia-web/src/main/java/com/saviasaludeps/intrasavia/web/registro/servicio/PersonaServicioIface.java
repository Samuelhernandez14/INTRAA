/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.registro.servicio;

import com.saviasaludeps.intrasavia.web.registro.bean.PersonaBean;

/**
 *
 * @author raul-palacios
 */
public interface PersonaServicioIface {
    
    void Accion(PersonaBean bean);
    
    /**
     * Cargar lista de Zonas
     * @param bean
     * @throws Exception 
     */
    void cargaInial(PersonaBean bean);
    
}
