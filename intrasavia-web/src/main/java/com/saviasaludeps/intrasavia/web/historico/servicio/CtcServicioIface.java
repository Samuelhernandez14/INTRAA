/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;
import com.saviasaludeps.intrasavia.web.historico.bean.CtcBean;

/**
 *
 * @author Fabian Coronel
 */
public interface CtcServicioIface {
    
    void Accion(CtcBean bean);
    
    /**
     * Cargar lista 
     * @param bean 
     */
    void cargaInial(CtcBean bean);
    
}
