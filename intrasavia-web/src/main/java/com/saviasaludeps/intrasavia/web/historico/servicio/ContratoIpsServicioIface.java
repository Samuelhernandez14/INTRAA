/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;

import com.saviasaludeps.intrasavia.web.historico.bean.ContratoIpsBean;

/**
 *
 * @author Fabian Coronel
 */
public interface ContratoIpsServicioIface {
    
    /**
     * 
     * @param bean 
     */
    void Accion(ContratoIpsBean bean);
    
    /**
     * Cargar lista 
     * @param bean 
     */
    void cargaInial(ContratoIpsBean bean);
    
}