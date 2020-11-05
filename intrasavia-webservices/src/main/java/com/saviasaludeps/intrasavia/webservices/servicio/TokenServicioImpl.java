/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.webservices.servicio;

import com.saviasaludeps.intrasavia.dominio.webservice.WsToken;
import com.saviasaludeps.intrasavia.negocio.webservice.WebserviceRemoto;
import com.saviasaludeps.intrasavia.webservices.rest.objeto.autenticacion.Token;
import com.saviasaludeps.intrasavia.webservices.utilidades.RemotoEJB;

/**
 *
 * @author yjimeneh
 */
public class TokenServicioImpl implements TokenServicioIface {

    private WebserviceRemoto getWebserviceRemoto() throws Exception {
        return (WebserviceRemoto) RemotoEJB.getEJBRemoto("WebserviceServicio", WebserviceRemoto.class.getName());
    }

    @Override
    public Token consumoToken(String usuario, String contrasena, String ip, String llave) throws Exception {
        Token token = null;
        WsToken wsToken = getWebserviceRemoto().generarToken(usuario, contrasena, llave, ip, 3600);
        if (wsToken == null) {
            token = new Token();
            token.setAccessToken("");
            token.setExpiresIn("");
            token.setErrorDescription("Usuario o contraseña incorrectos");
            token.setTokenType("");
        } else {
            token = new Token();
            token.setAccessToken(wsToken.getToken());
            token.setExpiresIn(String.valueOf(wsToken.getTiempo()));
            token.setErrorDescription("Token generado de manera exitosa");
            token.setTokenType("");
        }
        return token;
    }

}
