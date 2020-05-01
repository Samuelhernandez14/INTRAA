/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.webservices.rest.servicio;

import javax.ws.rs.FormParam;
import javax.ws.rs.Produces;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.core.Response;
import org.json.JSONException;
import org.json.JSONObject;
import com.saviasaludeps.intrasavia.webservices.rest.objeto.autenticacion.Token;
import com.saviasaludeps.intrasavia.webservices.servicio.TokenServicioIface;
import com.saviasaludeps.intrasavia.webservices.servicio.TokenServicioImpl;
import javax.ws.rs.core.MediaType;

/**
 * REST Web Service
 *
 * @author yjimeneh
 */
@Path("token")
public class TokenServicio {

    @POST
    @Path("/generacion")
    @Produces(MediaType.APPLICATION_JSON)
    public Response token(
            @FormParam("grant_type") String grant_type,
            @FormParam("username") String username,
            @FormParam("password") String password
    ) throws JSONException {
        String result;
        JSONObject jsonObject = new JSONObject();
        try {
            if (grant_type == null || username == null || password == null) {
                throw new Exception("Ip, Usuario o Contraseña incorrecta");
            } else {
                TokenServicioIface servicio = new TokenServicioImpl();
                //Validar comunicacion
                Token token = servicio.consumoToken(username, password, "127.0.0.1", null);
                if (token == null || token.getAccessToken() == null) {
                    throw new Exception("Ip, Usuario o Contraseña incorrecta");
                } else {
                    jsonObject.put("access_token", token.getAccessToken());
                    jsonObject.put("token_type", token.getTokenType());
                    jsonObject.put("expires_in", token.getExpiresIn());
                    result = jsonObject.toString();
                    System.out.println("Token: " + token.getAccessToken());
                }
            }
        } catch (Exception exception) {
            jsonObject.put("error", "invalid_grant");
            jsonObject.put("error_description", exception.getMessage());
            result = jsonObject.toString();
            System.out.println("ERROR: " + exception.getMessage());
        }
        return Response.status(200).entity(result).build();
    }

}
