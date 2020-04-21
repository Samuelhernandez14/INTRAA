/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.servicio;
import com.saviasaludeps.intrasavia.web.aseguramiento.bean.AfiliadosBean;

/**
 *
 * @author Fabian Coronel
 */
public interface AfiliadosServicioIface {
    
    void Accion(AfiliadosBean bean);
    
    /**
     * Cargar lista 
     * @param bean 
     */
    void cargaInial(AfiliadosBean bean);
    
    /**
     * 
     * @param bean 
     */
    void consultarSedesMunicipio(AfiliadosBean bean);
    
    /**
     * 
     * @param bean 
     */
    public void consultarUbicacion(AfiliadosBean bean);
    
    /**
     * 
     * @param bean 
     */
    public void consultarPrestadorSede(AfiliadosBean bean);
    
}
