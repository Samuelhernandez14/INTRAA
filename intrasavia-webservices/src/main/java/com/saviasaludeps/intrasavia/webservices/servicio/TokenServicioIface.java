/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.webservices.servicio;

import com.saviasaludeps.intrasavia.webservices.rest.objeto.autenticacion.Token;

/**
 *
 * @author yjimeneh
 */
public interface TokenServicioIface {

    
    /**
     *
     * @param usuario
     * @param contrasena
     * @param ip
     * @param llave
     * @return
     * @throws Exception
     */
    Token consumoToken(String usuario, String contrasena, String ip, String llave) throws Exception;

}
