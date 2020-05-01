/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.webservices.servicio;

import com.saviasaludeps.intrasavia.webservices.rest.objeto.autenticacion.Token;
import com.saviasaludeps.intrasavia.webservices.utilidades.PropApl;

/**
 *
 * @author yjimeneh
 */
public class TokenServicioImpl implements TokenServicioIface {

    @Override
    public Token consumoToken(String usuario, String contrasena, String ip, String llave) throws Exception {
        Token token = null;
        String usuarioWs = PropApl.getInstance().get(PropApl.WS_USUARIO_TOKEN);
        String contrasenaWs = PropApl.getInstance().get(PropApl.WS_CONTRASENA_TOKEN);
        String tokenWs = PropApl.getInstance().get(PropApl.WS_SERVIDOR_TOKEN);
        if (!usuario.equals(usuarioWs) || !contrasena.equals(contrasenaWs)) {
            token = new Token();
            token.setAccessToken("");
            token.setExpiresIn("");
            token.setErrorDescription("Usuario o contraseña incorrectos");
            token.setTokenType("");
        } else {
            token = new Token();
            token.setAccessToken(tokenWs);
            token.setExpiresIn("");
            token.setErrorDescription("Token generado de manera exitosa");
            token.setTokenType("");
        }
        return token;
    }

}
