/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.contrato.servicio;

import com.saviasaludeps.intrasavia.web.contrato.bean.ContratoBean;

/**
 *
 * @author sgiraldov
 */
public interface ContratoServicioIface {
    
    void Accion(ContratoBean bean);
    
    /**
     * Cargar lista de Zonas
     * @param bean 
     */
    void cargaInial(ContratoBean bean);

    
}
