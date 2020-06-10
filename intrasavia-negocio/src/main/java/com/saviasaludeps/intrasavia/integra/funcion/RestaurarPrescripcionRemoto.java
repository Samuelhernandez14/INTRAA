/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.integra.funcion;

import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;

/**
 *
 * @author Jaime Andres Olarte
 */
public interface RestaurarPrescripcionRemoto {
    String crear(RestaurarPrescripcion restaurarPrescripcion, BaseDatos baseDatos);
}
