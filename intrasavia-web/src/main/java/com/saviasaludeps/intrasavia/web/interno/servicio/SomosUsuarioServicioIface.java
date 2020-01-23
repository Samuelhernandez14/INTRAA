/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.interno.servicio;

import com.saviasaludeps.intrasavia.web.interno.bean.SomosUsuarioBean;

/**
 *
 * @author raul-palacios
 */
public interface SomosUsuarioServicioIface {

    void Accion(SomosUsuarioBean bean);
    
    void cargaInicial(SomosUsuarioBean bean);
    
}
