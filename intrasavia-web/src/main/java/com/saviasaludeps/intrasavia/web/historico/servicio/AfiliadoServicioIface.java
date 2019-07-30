/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;
import com.saviasaludeps.intrasavia.web.historico.bean.AfiliadoBean;

/**
 *
 * @author Fabian Coronel
 */
public interface AfiliadoServicioIface {
    
    void Accion(AfiliadoBean bean);
    
    /**
     * Cargar lista 
     * @param bean 
     */
    void cargaInial(AfiliadoBean bean);
    
}
