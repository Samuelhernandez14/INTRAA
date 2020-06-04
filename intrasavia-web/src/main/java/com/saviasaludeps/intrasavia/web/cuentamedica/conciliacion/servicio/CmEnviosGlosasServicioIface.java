/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.servicio;

import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean.CmEnviosGlosaBean;

/**
 *
 * @author Jaime Andres Olarte
 */
public interface CmEnviosGlosasServicioIface {
    
    /**
     * Método de acciones central
     * @param bean 
     */
    void Accion(CmEnviosGlosaBean bean);
    
    /**
     * Métodopara carhas inicial de variables
     * @param bean 
     */
    void cargaInial(CmEnviosGlosaBean bean);
    
    /**
     * Crea el radicado a partir de una conciliacion
     * @param cm_conciliaciones_id 
     */
    void crearRadicadoXConciliaciones(int cm_conciliaciones_id);
    
    /**
     * Crea el radicado a partir de la factura
     * @param cm_facturas_id 
     */
    void crearRadicadoXFactura(int cm_facturas_id);
    
}
