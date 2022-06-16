/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.mesa.servicio;

import com.saviasaludeps.intrasavia.web.mesa.bean.MsAnsBean;

/**
 *
 * @author sgiraldov
 */
public interface MsAnsServicioIface {
    
    void Accion(MsAnsBean bean);
    
    void cargaInicial(MsAnsBean bean);
    
}
