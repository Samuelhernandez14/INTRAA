/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.registro.servicio;

import com.saviasaludeps.intrasavia.dominio.registro.Sede;
import com.saviasaludeps.intrasavia.web.registro.bean.SedeBean;

/**
 *
 * @author raul-palacios
 */
public interface SedeServicioIface {

    void Accion(SedeBean bean);
    
    /**
     * 
     * @param id
     * @return 
     */
    Sede consultarSede(int id);
    
}
