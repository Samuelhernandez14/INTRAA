/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.mesa;

import com.saviasaludeps.intrasavia.dominio.mesa.MsHorario;

/**
 *
 * @author sgiraldov
 */
public interface MsHorarioRemoto {
    
    /**
     * Inserta el objeto
     *
     * @param obj
     * @return
     * @throws Exception
     */
    int insertar(MsHorario obj) throws Exception;


    /**
     * Elimina el objeto
     *
     * @param id
     * @return
     * @throws Exception
     */
    MsHorario eliminar(int id) throws Exception;
    
}
