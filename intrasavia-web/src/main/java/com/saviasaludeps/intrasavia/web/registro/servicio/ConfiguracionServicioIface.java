/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.registro.servicio;

import com.saviasaludeps.intrasavia.web.registro.bean.ConfiguracionBean;

/**
 *
 * @author Jaime Andres Olarte
 */
public interface ConfiguracionServicioIface {
    void Accion(ConfiguracionBean bean);    
    /**
     * Cargar lista de Zonas
     * @param bean
     * @throws Exception 
     */
    void cargaInial(ConfiguracionBean bean);
}
