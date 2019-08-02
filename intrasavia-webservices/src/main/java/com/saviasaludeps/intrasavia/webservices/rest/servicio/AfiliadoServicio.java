/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.webservices.rest.servicio;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.saviasaludeps.intrasavia.dominio.webservice.WsConexion;
import com.saviasaludeps.intrasavia.webservices.rest.dominio.AfiliadoLargoDTO;
import com.saviasaludeps.intrasavia.webservices.rest.dominio.AfiliadoCortoDTO;
import com.saviasaludeps.intrasavia.webservices.rest.dominio.RespuestaAfiliadoDTO;
import com.saviasaludeps.intrasavia.webservices.servicio.IntegraServicioIface;
import com.saviasaludeps.intrasavia.webservices.servicio.IntegraServicioImpl;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.UriInfo;
import javax.ws.rs.Produces;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.core.MediaType;
//import javax.ws.rs.core.Response;
//import org.primefaces.json.JSONObject;

/**
 * REST Web Service
 *
 * @author rpalacic
 */
@Path("afiliado")
public class AfiliadoServicio {

    @Context
    private UriInfo context;
    private AfiliadoLargoDTO AfiliadoTutelaDTO;

    /**
     * Creates a new instance of AfiliadoServicio
     */
    public AfiliadoServicio() {
        
    }

    private static final int SERVICIO_CONSULTAR_AFILIADO = 1;
    private static final int SERVICIO_CONSULTAR_AFILIADO_2 = 2;
    private static final String TOKEN= "dummy";
    
    private static final int SERVICIO_TOKEN = 1;
    private static final int SERVICIO_CONSUMO = 2;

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
//            if (conexion == null) {
//                afiliadoDto.setRespuesta(AfiliadoCortoDTO.CODIGO_RESPUESTA_ERROR_AUTENTICACION);
//            } else {
//                afiliadoDto = servicio.consultarAfiliadoCorto(tipoDocumento, documento, conexion.getBaseDatos().getId());
//            }
            if (conexion == null) {
                afiliadoDto.setRespuesta(RespuestaAfiliadoDTO.CODIGO_RESPUESTA_ERROR_AUTENTICACION);
            } else {
                afiliadoDto = servicio.consultarAfiliadoCortoWebServices(tipoDocumento, documento,SERVICIO_CONSULTAR_AFILIADO, TOKEN);
                afiliadoDto.setRespuesta(RespuestaAfiliadoDTO.CODIGO_RESPUESTA_AFILIADO_ENCONTRADO);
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
                respuesta.setAfiliado(servicio.consultarAfiliadoLargoWebServices(tipoDocumento, documento,SERVICIO_CONSULTAR_AFILIADO, TOKEN));
                respuesta.setRespuesta(RespuestaAfiliadoDTO.CODIGO_RESPUESTA_AFILIADO_ENCONTRADO);
            }
        } catch (Exception ex) {
            respuesta.setRespuesta(RespuestaAfiliadoDTO.CODIGO_RESPUESTA_ERROR_COMUNICACION, ex.getMessage());
        }
        return respuesta;
//        return Response.status(200).entity(resultado).build();
    }
}
