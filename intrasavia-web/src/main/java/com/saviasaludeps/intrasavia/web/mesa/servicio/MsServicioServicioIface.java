/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.mesa.servicio;

import com.saviasaludeps.intrasavia.web.mesa.bean.MsServicioBean;

/**
 *
 * @author sgiraldov
 */
public interface MsServicioServicioIface {
    
    void Accion(MsServicioBean bean);
    
    void cargaInicial(MsServicioBean bean);
    
}
