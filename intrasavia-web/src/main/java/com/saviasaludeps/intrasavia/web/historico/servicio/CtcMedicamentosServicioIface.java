/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;
import com.saviasaludeps.intrasavia.web.historico.bean.CtcMedicamentosBean;

/**
 *
 * @author Fabian Coronel
 */
public interface CtcMedicamentosServicioIface {
    
    void Accion(CtcMedicamentosBean bean);
    
    /**
     * Cargar lista 
     * @param bean 
     */
    void cargaInial(CtcMedicamentosBean bean);
    
}
