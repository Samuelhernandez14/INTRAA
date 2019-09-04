/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;
import com.saviasaludeps.intrasavia.web.historico.bean.CentroReguladorBean;

/**
 *
 * @author Fabian Coronel
 */
public interface CentroReguladorServicioIface {
    
    void Accion(CentroReguladorBean bean);
    
    /**
     * Cargar lista 
     * @param bean 
     */
    void cargaInial(CentroReguladorBean bean);
    
}
