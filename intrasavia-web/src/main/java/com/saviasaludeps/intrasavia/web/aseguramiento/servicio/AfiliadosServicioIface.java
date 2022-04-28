/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.servicio;
import com.saviasaludeps.intrasavia.web.aseguramiento.bean.AfiliadosBean;

/**
 *
 * @author Jose Perez Hernandez
 */
public interface AfiliadosServicioIface {
    
    void Accion(AfiliadosBean bean);
    
    /**
     * Cargar lista 
     * @param bean 
     */
    void cargaInicial(AfiliadosBean bean);
    
    /**
     * 
     * @param bean 
     */
    void consultarSedesMunicipio(AfiliadosBean bean);
    
    /**
     * 
     * @param bean 
     */
    public void consultarAfiliadoExistente(AfiliadosBean bean);
    
    /**
     * 
     * @param bean 
     */
    public void consultarAfiliadoCabezaFamilia(AfiliadosBean bean);
    
    /**
     * 
     * @param bean 
     */
    public void consultarAfiliadoCabezaFamiliaEditar(AfiliadosBean bean);
    
    /**
     * 
     * @param bean 
     */
    public void consultarListaCausaNovedad(AfiliadosBean bean);
    
    /**
     * 
     * @param bean 
     */
    public void guardarAnexosNovedades(AfiliadosBean bean);
    
    /**
     * Genera el reporte de derechos y deberes
     * @param bean 
     */
    public void reporte016(AfiliadosBean bean);
    
    /**
     * Genera el reporte formulario afiliacion
     * @param bean 
     */
    public void reporteAfiliacion(AfiliadosBean bean);
    
    /**
     * 
     * @param bean 
     */
    public void consultarAfiliadosHomonimos(AfiliadosBean bean);
}
