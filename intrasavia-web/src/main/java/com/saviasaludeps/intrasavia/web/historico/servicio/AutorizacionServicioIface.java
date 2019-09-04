/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;
import com.saviasaludeps.intrasavia.web.historico.bean.AutorizacionBean;

/**
 *
 * @author Fabian Coronel
 */
public interface AutorizacionServicioIface {
    
    void Accion(AutorizacionBean bean);
    
    /**
     * Cargar lista 
     * @param bean 
     */
    void cargaInial(AutorizacionBean bean);
    
}
