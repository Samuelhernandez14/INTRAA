/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.webservices.servicio;

import com.saviasaludeps.intrasavia.dominio.webservice.WsConexion;
import com.saviasaludeps.intrasavia.webservices.rest.dominio.AfiliadoLargoDTO;
import com.saviasaludeps.intrasavia.webservices.rest.dominio.AfiliadoCortoDTO;

/**
 *
 * @author raul-palacios
 */
public interface IntegraServicioIface {
    
    /**
     * 
     * @param cadenaAutentecacion
     * @param servicioAfiliado
     * @return 
     * @throws java.lang.Exception 
     */
    WsConexion isAutenticado(String cadenaAutentecacion, Integer servicioAfiliado) throws Exception;
    
    /**
     * 
     * @param tipoDocumento
     * @param documento
     * @param baseDatosId
     * @return 
     * @throws java.lang.Exception 
     */
    AfiliadoLargoDTO consultarAfiliadoLargo(String tipoDocumento, String documento, Integer baseDatosId) throws Exception;
    
    /**
     * 
     * @param tipoDocumento
     * @param documento
     * @param baseDatosId
     * @return
     * @throws Exception 
     */
    AfiliadoCortoDTO consultarAfiliadoCorto(String tipoDocumento, String documento, Integer baseDatosId) throws Exception;
    
    /**
     * 
     * @param tipoDocumento
     * @param documento
     * @return
     * @throws Exception 
     */
    AfiliadoLargoDTO consultarAfiliadoLargoWebServices(String tipoDocumento, String documento, Integer idServicio, String bearerToken) throws Exception;
    
    /**
     * 
     * @param tipoDocumento
     * @param documento
     * @param idServicio
     * @param bearerToken
     * @return
     * @throws Exception 
     */
    AfiliadoCortoDTO consultarAfiliadoCortoWebServices(String tipoDocumento, String documento, Integer idServicio, String bearerToken) throws Exception;
    
}
