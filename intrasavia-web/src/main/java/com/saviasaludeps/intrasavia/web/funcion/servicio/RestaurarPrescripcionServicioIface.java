/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.funcion.servicio;

import com.saviasaludeps.intrasavia.web.funcion.bean.PrescripcionBean;



/**
 *
 * @author Jaime Andres Olarte
 */
public interface RestaurarPrescripcionServicioIface {
    /**
     * Método de cominucación entre el Bean y la Base de datos.
     * @param bean 
     */
    void Accion(PrescripcionBean bean);
}
