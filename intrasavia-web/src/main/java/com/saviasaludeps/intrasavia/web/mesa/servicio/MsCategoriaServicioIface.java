/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.mesa.servicio;

import com.saviasaludeps.intrasavia.web.mesa.bean.MsCategoriaBean;

/**
 *
 * @author sgiraldov
 */
public interface MsCategoriaServicioIface {
    
    void Accion(MsCategoriaBean bean);
    
    void cargaInicial(MsCategoriaBean bean);
    
}
