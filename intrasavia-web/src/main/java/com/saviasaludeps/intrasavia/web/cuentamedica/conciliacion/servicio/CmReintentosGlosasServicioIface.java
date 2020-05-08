/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.servicio;

import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean.CmReintentosGlosaBean;

/**
 *
 * @author Jaime Andres Olarte
 */
public interface CmReintentosGlosasServicioIface {
    
    /**
     * Método de acciones central
     * @param bean 
     */
    void Accion(CmReintentosGlosaBean bean);
    
    /**
     * Métodopara carhas inicial de variables
     * @param bean 
     */
    void cargaInial(CmReintentosGlosaBean bean);    
    
}
