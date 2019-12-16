/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;
import com.saviasaludeps.intrasavia.web.historico.bean.MipresTutelasBean;

/**
 *
 * @author Fabian Coronel
 */
public interface MipresTutelasServicioIface {
    
    void Accion(MipresTutelasBean bean);
    
    /**
     * Cargar lista 
     * @param bean 
     */
    void cargaInial(MipresTutelasBean bean);
    
}
