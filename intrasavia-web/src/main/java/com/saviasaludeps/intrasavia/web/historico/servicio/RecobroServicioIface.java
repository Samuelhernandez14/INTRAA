/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;

import com.saviasaludeps.intrasavia.web.gestion.servicio.*;
import com.saviasaludeps.intrasavia.web.historico.bean.RecobroBean;

/**
 *
 * @author Fabian Coronel
 */
public interface RecobroServicioIface {
    
    void Accion(RecobroBean bean);
    
    /**
     * Cargar lista de Zonas
     * @param bean 
     */
    void cargaInial(RecobroBean bean);
    
}
