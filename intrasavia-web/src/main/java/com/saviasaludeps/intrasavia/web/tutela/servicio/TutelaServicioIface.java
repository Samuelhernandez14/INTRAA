/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.tutela.servicio;

import com.saviasaludeps.intrasavia.web.tutela.bean.TutelaBean;

/**
 *
 * @author raul-palacios
 */
public interface TutelaServicioIface {
    
    void Accion(TutelaBean bean);
    
    /**
     * Cargar lista de Zonas
     * @param bean 
     */
    void cargaInial(TutelaBean bean);
    
}
