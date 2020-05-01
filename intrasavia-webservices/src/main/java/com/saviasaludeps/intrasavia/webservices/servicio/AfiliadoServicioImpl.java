/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.webservices.servicio;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliados;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;
import com.saviasaludeps.intrasavia.webservices.rest.portabilidad.DetalleRespuestaPortabilidad;
import com.saviasaludeps.intrasavia.webservices.rest.portabilidad.RespuestaPortabilidad;
import com.saviasaludeps.intrasavia.webservices.rest.portabilidad.RespuestaSolicitudPortabilidad;
import com.saviasaludeps.intrasavia.webservices.rest.portabilidad.SolicitudConsultaPortabilidad;
import com.saviasaludeps.intrasavia.webservices.rest.portabilidad.SolicitudPortabilidad;
import com.saviasaludeps.intrasavia.webservices.utilidades.PropApl;
import com.saviasaludeps.intrasavia.webservices.utilidades.RemotoEJB;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.ws.rs.core.Response;

/**
 *
 * @author yjimeneh
 */
public class AfiliadoServicioImpl implements AfiliadoServicioIface {

    private AfiliadoRemoto getAfiliadoRemoto() throws Exception {
        return (AfiliadoRemoto) RemotoEJB.getEJBRemoto("AfiliadoServicio", AfiliadoRemoto.class.getName());
    }

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    @Override
    public Response solicitudPortabilidad(SolicitudPortabilidad solicitud, String bearerToken, String ipUsuario) throws Exception {
        Response response = null;
        GsonBuilder gsonBuilderRespuesta = new GsonBuilder();
        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
        DateFormat dateFormat2 = new SimpleDateFormat("dd/MM/yyyy");
        gsonBuilderRespuesta.setDateFormat("yyyy-MM-dd"); //Formato fecha 
        gsonBuilderRespuesta.serializeNulls();
        Gson gson = gsonBuilderRespuesta.create();
        try {
            String tokenWs = PropApl.getInstance().get(PropApl.WS_SERVIDOR_TOKEN);
            if (bearerToken != null && bearerToken.equals(tokenWs)) {
                if (solicitud != null) {
                    Maestro mae = getMaestroRemoto().consultarPorValor(solicitud.getTipoDocumento());
                    if (mae != null) {

                        AsegAfiliados afiliado = getAfiliadoRemoto().consultar(mae.getId(), solicitud.getDocumento());
                        if (afiliado != null) {
                            RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                            respuesta.setRc("0");
                            respuesta.setMsg("SUCCESS!!!");
                            respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                            DetalleRespuestaPortabilidad detalle = new DetalleRespuestaPortabilidad();
                            detalle.setTipoDocumento(solicitud.getTipoDocumento());
                            detalle.setDocumento(solicitud.getDocumento());
                            detalle.setPrimerNombre(afiliado.getPrimerNombre());
                            detalle.setSegundoNombre(afiliado.getSegundoNombre());
                            detalle.setPrimerApellido(afiliado.getPrimerApellido());
                            detalle.setSegundoApellido(afiliado.getSegundoApellido());
                            detalle.setFechaNacimiento(dateFormat2.format(afiliado.getFechaNacimiento()));
                            detalle.setTipoPortabilidad("Temporal");
                            detalle.setEstadoSolicitud("En Trámite");
                            detalle.setCodigoRespuesta("1");
                            respuesta.setRespuesta(detalle);
                            response = Response.status(200).entity(gson.toJson(respuesta)).build();
                        } else {
                            RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                            respuesta.setRc("2");
                            respuesta.setMsg("AFILIADO NO ENCONTRADO");
                            respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                            response = Response.status(400).entity(gson.toJson(respuesta)).build();
                        }
                    } else {
                        RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                        respuesta.setRc("2");
                        respuesta.setMsg("AFILIADO NO ENCONTRADO");
                        respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                        response = Response.status(400).entity(gson.toJson(respuesta)).build();
                    }
                } else {
                    RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                    respuesta.setRc("2");
                    respuesta.setMsg("DATOS INVALIDOS.");
                    respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                    response = Response.status(400).entity(gson.toJson(respuesta)).build();

                }

            } else {
                throw new Exception("Token inválido");
            }

        } catch (Exception e) {

            throw new Exception("ERROR. " + "MENSAJE: " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response consultarSolicitudPortabilidad(SolicitudConsultaPortabilidad solicitud, String bearerToken, String ipUsuario) throws Exception {
        Response response = null;
        GsonBuilder gsonBuilderRespuesta = new GsonBuilder();
        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
        DateFormat dateFormat2 = new SimpleDateFormat("dd/MM/yyyy");
        gsonBuilderRespuesta.setDateFormat("yyyy-MM-dd"); //Formato fecha 
        gsonBuilderRespuesta.serializeNulls();
        Gson gson = gsonBuilderRespuesta.create();
        try {
            String tokenWs = PropApl.getInstance().get(PropApl.WS_SERVIDOR_TOKEN);
            if (bearerToken != null && bearerToken.equals(tokenWs)) {
                RespuestaSolicitudPortabilidad respuesta = new RespuestaSolicitudPortabilidad();
                response = Response.status(200).entity(gson.toJson(respuesta)).build();
            } else {
                throw new Exception("Token inválido");
            }

        } catch (Exception e) {

            throw new Exception("ERROR. " + "MENSAJE: " + e.getMessage());
        }
        return response;
    }

}
