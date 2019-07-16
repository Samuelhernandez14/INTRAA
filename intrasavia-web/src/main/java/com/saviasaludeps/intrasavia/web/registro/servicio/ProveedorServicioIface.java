/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.registro.servicio;

import com.saviasaludeps.intrasavia.web.registro.bean.ProveedorBean;

/**
 *
 * @author raul-palacios
 */
public interface ProveedorServicioIface {

    void Accion(ProveedorBean bean);
    
    void cargaInicial(ProveedorBean bean);
    
}
