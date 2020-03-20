/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.solicitud.servicio;

import com.saviasaludeps.intrasavia.dominio.solicitud.GsZona;
import com.saviasaludeps.intrasavia.web.solicitud.bean.GsZonaBean;

/**
 *
 * @author raul-palacios
 */
public interface GsZonaServicioIface {

    void Accion(GsZonaBean bean);
    
    /**
     * 
     * @param id
     * @return 
     */
    GsZona consultar(int id);
    
}
