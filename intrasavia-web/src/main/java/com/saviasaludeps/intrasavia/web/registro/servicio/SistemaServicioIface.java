/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.registro.servicio;

import com.saviasaludeps.intrasavia.web.registro.bean.SistemaBean;

/**
 *
 * @author raul-palacios
 */
public interface SistemaServicioIface {
    
    void Accion(SistemaBean bean);
    
    /**
     * Cargar lista de Zonas
     * @param bean 
     */
    void cargaInial(SistemaBean bean);
    
}
