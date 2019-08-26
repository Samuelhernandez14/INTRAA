/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;

import com.saviasaludeps.intrasavia.web.historico.bean.CuentaMedicaBean;

/**
 *
 * @author Fabian Coronel
 */
public interface CuentaMedicaServicioIface {
    
     void Accion(CuentaMedicaBean bean);
    
    /**
     * Cargar lista de Zonas
     * @param bean 
     */
    void cargaInial(CuentaMedicaBean bean);
    
}
