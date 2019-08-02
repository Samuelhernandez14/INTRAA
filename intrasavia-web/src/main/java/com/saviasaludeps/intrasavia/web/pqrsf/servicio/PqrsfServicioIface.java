/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.pqrsf.servicio;

import com.saviasaludeps.intrasavia.web.pqrsf.bean.PqrsfBean;
import com.saviasaludeps.intrasavia.web.tutela.servicio.*;

/**
 *
 * @author raul-palacios
 */
public interface PqrsfServicioIface {
    
    void Accion(PqrsfBean bean);
    
    /**
     * Cargar lista de Zonas
     * @param bean 
     */
    void cargaInial(PqrsfBean bean);
    
}
