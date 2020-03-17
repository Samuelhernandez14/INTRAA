/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.validacion.servicio;

import com.saviasaludeps.intrasavia.web.cuentamedica.validacion.bean.CmRevAutorizacionBean;

/**
 *
 * @author raul-palacios
 */
public interface CmRevAutorizacionServicioIface {
    
    void Accion(CmRevAutorizacionBean bean);
    
    /**
     * Cargar lista de Zonas
     * @param bean 
     */
    void cargaInial(CmRevAutorizacionBean bean);
    
}
