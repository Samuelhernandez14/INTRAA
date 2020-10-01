/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.registro;

import com.saviasaludeps.intrasavia.dominio.registro.GpConfiguracion;

/**
 *
 * @author Jaime Andres Olarte
 */
public interface GpConfiguracionRemoto {
    
    /**
     * Método para guardar un registro
     * @param obj
     * @return
     * @throws Exception 
     */
    int insertar(GpConfiguracion obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     *
     * @param obj (GpConfiguracion)
     * @throws java.lang.Exception
     */
    void actualizar(GpConfiguracion obj) throws Exception;
    
    /**
     * Consultar configuración por id
     * @param obj
     * @throws Exception 
     */
    GpConfiguracion consultar(int id) throws Exception;
    
}
