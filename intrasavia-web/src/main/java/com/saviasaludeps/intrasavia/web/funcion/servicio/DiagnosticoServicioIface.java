/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.funcion.servicio;

import com.saviasaludeps.intrasavia.web.funcion.bean.DiagnosticoBean;

/**
 *
 * @author Jaime Andres Olarte
 */
public interface DiagnosticoServicioIface {
    void Accion(DiagnosticoBean bean);
    
    /**
     * Cargar lista de Zonas
     * @param bean 
     */
    void cargaInial(DiagnosticoBean bean);
}
