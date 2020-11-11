/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.webservices.servicio;

import com.saviasaludeps.intrasavia.webservices.rest.objeto.afiliado.SolicitudAfiliado;
import com.saviasaludeps.intrasavia.webservices.rest.portabilidad.SolicitudConsultaPortabilidad;
import com.saviasaludeps.intrasavia.webservices.rest.portabilidad.SolicitudPortabilidad;
import javax.ws.rs.core.Response;

/**
 *
 * @author yjimenez
 */
public interface AfiliadoServicioIface {

    /**
     *
     * @param solicitud
     * @param idServicio
     * @param bearerToken
     * @param ipUsuario
     * @return
     * @throws Exception
     */
    Response solicitudPortabilidad(SolicitudPortabilidad solicitud, Integer idServicio, String bearerToken, String ipUsuario) throws Exception;

    /**
     *
     * @param solicitud
     * @param idServicio
     * @param bearerToken
     * @param ipUsuario
     * @return
     * @throws Exception
     */
    Response consultarSolicitudPortabilidad(SolicitudConsultaPortabilidad solicitud, Integer idServicio, String bearerToken, String ipUsuario) throws Exception;

    /**
     *
     * @param solicitudAfiliado
     * @param idServicio
     * @param bearerToken
     * @param ipUsuario
     * @return
     * @throws Exception
     */
    Response consultarAfiliado(SolicitudAfiliado solicitudAfiliado, Integer idServicio, String bearerToken, String ipUsuario) throws Exception;

}
