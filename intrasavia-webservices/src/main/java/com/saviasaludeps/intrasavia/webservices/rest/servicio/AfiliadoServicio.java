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
import com.saviasaludeps.intrasavia.webservices.servicio.IntegraServicioIface;
import com.saviasaludeps.intrasavia.webservices.servicio.IntegraServicioImpl;
import javax.ws.rs.Produces;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.core.MediaType;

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
                if(afiliadoDto == null){
                    afiliadoDto = new AfiliadoCortoDTO();
                    afiliadoDto.setRespuesta(RespuestaAfiliadoDTO.CODIGO_RESPUESTA_AFILIADO_NO_ENCONTRADO);
                }else{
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
                if(afiliadoDTO == null){
                    respuesta.setAfiliado(null);
                    respuesta.setRespuesta(RespuestaAfiliadoDTO.CODIGO_RESPUESTA_AFILIADO_NO_ENCONTRADO);
                }else{
                    respuesta.setAfiliado(afiliadoDTO);
                    respuesta.setRespuesta(RespuestaAfiliadoDTO.CODIGO_RESPUESTA_AFILIADO_ENCONTRADO);
                }
            }
        } catch (Exception ex) {
            respuesta.setRespuesta(RespuestaAfiliadoDTO.CODIGO_RESPUESTA_ERROR_COMUNICACION, ex.getMessage());
        }
        return respuesta;
    }
}
