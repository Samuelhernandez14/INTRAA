/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.webservices.rest.servicio;

import com.saviasaludeps.intrasavia.dominio.webservice.WsConexion;
import com.saviasaludeps.intrasavia.webservices.rest.dominio.AfiliadoLargoDTO;
import com.saviasaludeps.intrasavia.webservices.rest.dominio.AfiliadoCortoDTO;
import com.saviasaludeps.intrasavia.webservices.rest.dominio.RespuestaAfiliadoDTO;
import com.saviasaludeps.intrasavia.webservices.rest.objeto.afiliado.SolicitudAfiliado;
import com.saviasaludeps.intrasavia.webservices.rest.portabilidad.SolicitudConsultaPortabilidad;
import com.saviasaludeps.intrasavia.webservices.rest.portabilidad.SolicitudPortabilidad;
import com.saviasaludeps.intrasavia.webservices.servicio.AfiliadoServicioIface;
import com.saviasaludeps.intrasavia.webservices.servicio.AfiliadoServicioImpl;
import com.saviasaludeps.intrasavia.webservices.servicio.IntegraServicioIface;
import com.saviasaludeps.intrasavia.webservices.servicio.IntegraServicioImpl;
import java.io.IOException;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import org.json.JSONException;

/**
 * REST Web Service
 *
 * @author rpalacic
 */
@Path("afiliado")
public class AfiliadoServicio {

    /**
     * Creates a new instance of AfiliadoServicio
     */
    public AfiliadoServicio() {

    }

    private static final int SERVICIO_CONSULTAR_AFILIADO = 1;
    private static final int SERVICIO_CONSULTAR_AFILIADO_2 = 2;
    private static final int SERVICIO_CONSULTAR_AFILIADO_3 = 3;
    private static final int SERVICIO_PORTABILIDAD = 4;
    private static final int SERVICIO_CONSULTAR_PORTABILIDAD = 5;

    /**
     *
     * @param tipoDocumento
     * @param documento
     * @param cadenaAutentecacion
     * @return
     * @throws java.lang.Exception
     */
    @GET
    @Path("/consultar-afiliado-corto/{tipoDocumento}/{documento}")
    @Produces(MediaType.APPLICATION_JSON)
    public AfiliadoCortoDTO consultarAfiliadoCorto(
            @PathParam("tipoDocumento") String tipoDocumento,
            @PathParam("documento") String documento,
            @HeaderParam("authorization") String cadenaAutentecacion
    ) throws Exception {
        AfiliadoCortoDTO afiliadoDto = new AfiliadoCortoDTO();
        try {
            IntegraServicioIface servicio = new IntegraServicioImpl();
            WsConexion conexion = servicio.isAutenticado(cadenaAutentecacion, SERVICIO_CONSULTAR_AFILIADO);
            if (conexion == null) {
                afiliadoDto.setRespuesta(RespuestaAfiliadoDTO.CODIGO_RESPUESTA_ERROR_AUTENTICACION);
            } else {
                afiliadoDto = servicio.consultarAfiliadoCorto(tipoDocumento, documento, conexion.getServicio().getWsExternoServicio().getBasesDatos());
                if (afiliadoDto == null) {
                    afiliadoDto = new AfiliadoCortoDTO();
                    afiliadoDto.setRespuesta(RespuestaAfiliadoDTO.CODIGO_RESPUESTA_AFILIADO_NO_ENCONTRADO);
                } else {
                    afiliadoDto.setRespuesta(RespuestaAfiliadoDTO.CODIGO_RESPUESTA_AFILIADO_ENCONTRADO);
                }
            }
        } catch (Exception ex) {
            afiliadoDto.setRespuesta(RespuestaAfiliadoDTO.CODIGO_RESPUESTA_ERROR_COMUNICACION, ex.getMessage());
        }
        return afiliadoDto;
    }

    @GET
    @Path("/consultar-afiliado-largo/{tipoDocumento}/{documento}")
    @Produces(MediaType.APPLICATION_JSON)
    public RespuestaAfiliadoDTO consultarAfiliadoLargo(
            @PathParam("tipoDocumento") String tipoDocumento,
            @PathParam("documento") String documento,
            @HeaderParam("authorization") String cadenaAutentecacion
    ) throws Exception {
        RespuestaAfiliadoDTO respuesta = new RespuestaAfiliadoDTO();
        try {
            IntegraServicioIface servicio = new IntegraServicioImpl();
            WsConexion conexion = servicio.isAutenticado(cadenaAutentecacion, SERVICIO_CONSULTAR_AFILIADO_2);
            if (conexion == null) {
                respuesta.setRespuesta(RespuestaAfiliadoDTO.CODIGO_RESPUESTA_ERROR_AUTENTICACION);
            } else {
                AfiliadoLargoDTO afiliadoDTO = servicio.consultarAfiliadoLargo(tipoDocumento, documento, conexion.getServicio().getWsExternoServicio().getBasesDatos());
                if (afiliadoDTO == null) {
                    respuesta.setAfiliado(null);
                    respuesta.setRespuesta(RespuestaAfiliadoDTO.CODIGO_RESPUESTA_AFILIADO_NO_ENCONTRADO);
                } else {
                    respuesta.setAfiliado(afiliadoDTO);
                    respuesta.setRespuesta(RespuestaAfiliadoDTO.CODIGO_RESPUESTA_AFILIADO_ENCONTRADO);
                }
            }
        } catch (Exception ex) {
            respuesta.setRespuesta(RespuestaAfiliadoDTO.CODIGO_RESPUESTA_ERROR_COMUNICACION, ex.getMessage());
        }
        return respuesta;
    }

    @POST
    @Path("/portabilidad")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response solicitudPortabilidad(
            SolicitudPortabilidad solicitudPortabilidad,
            @HeaderParam("authorization") String bearerToken
    ) throws Exception {

        try {
            try {
                AfiliadoServicioIface servicioAfiliado = new AfiliadoServicioImpl();
                String ipDevice = "127.0.0.1";
                return servicioAfiliado.solicitudPortabilidad(solicitudPortabilidad, SERVICIO_PORTABILIDAD, bearerToken.replace("Bearer", "").trim(), ipDevice);

            } catch (JSONException exception) {
                return Response.status(200).entity("Sin respuesta 1 - MENSAJE: " + exception.getMessage()).build();
            } catch (IOException exception) {
                return Response.status(400).entity(exception.getMessage()).build();
            } catch (Exception exception) {
                return Response.status(401).entity("Sin respuesta 2 - MENSAJE: " + exception.getMessage()).build();
            }
        } catch (NullPointerException e) {
            return Response.status(200).entity("Inicie Sesión").build();
        }

    }

    @POST
    @Path("/consultaPortabilidad")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response consultaPortabilidad(
            SolicitudConsultaPortabilidad solicitudConsultaPortabilidad,
            @HeaderParam("authorization") String bearerToken
    ) throws Exception {

        try {
            try {
                AfiliadoServicioIface servicioAfiliado = new AfiliadoServicioImpl();
                String ipDevice = "127.0.0.1";
                return servicioAfiliado.consultarSolicitudPortabilidad(solicitudConsultaPortabilidad, SERVICIO_CONSULTAR_PORTABILIDAD, bearerToken.replace("Bearer", "").trim(), ipDevice);

            } catch (JSONException exception) {
                return Response.status(200).entity("Sin respuesta 1 - MENSAJE: " + exception.getMessage()).build();
            } catch (IOException exception) {
                return Response.status(400).entity(exception.getMessage()).build();
            } catch (Exception exception) {
                return Response.status(401).entity("Sin respuesta 2 - MENSAJE: " + exception.getMessage()).build();
            }
        } catch (NullPointerException e) {
            return Response.status(200).entity("Inicie Sesión").build();
        }
    }

    @POST
    @Path("/consultar-afiliado")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response consultarAfiliado(
            SolicitudAfiliado solicitudAfiliado,
            @HeaderParam("authorization") String bearerToken
    ) throws Exception {
        try {
            try {
                AfiliadoServicioIface servicioAfiliado = new AfiliadoServicioImpl();
                String ipDevice = "127.0.0.1";
                return servicioAfiliado.consultarAfiliado(solicitudAfiliado, SERVICIO_CONSULTAR_AFILIADO_3, bearerToken.replace("Bearer", "").trim(), ipDevice);

            } catch (JSONException exception) {
                return Response.status(200).entity("Sin respuesta 1 - MENSAJE: " + exception.getMessage()).build();
            } catch (Exception exception) {
                return Response.status(401).entity("Sin respuesta 2 - MENSAJE: " + exception.getMessage()).build();
            }
        } catch (NullPointerException e) {
            return Response.status(200).entity("Inicie Sesión").build();
        }
    }

}
