/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;
import com.saviasaludeps.intrasavia.web.historico.bean.MipresBean;

/**
 *
 * @author Fabian Coronel
 */
public interface MipresServicioIface {
    
    void Accion(MipresBean bean);
    
    /**
     * Cargar lista 
     * @param bean 
     */
    void cargaInial(MipresBean bean);
    
}
