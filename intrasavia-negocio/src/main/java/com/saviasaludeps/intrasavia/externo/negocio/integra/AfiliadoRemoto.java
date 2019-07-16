/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.externo.negocio.integra;

import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.dominio.webservices.Afiliado;

/**
 *
 * @author rpalacic
 */
public interface AfiliadoRemoto {
    
    /**
     * 
     * @param tipoDocumento
     * @param numeroDocumento
     * @param baseDatos
     * @return
     * @throws Exception 
     */
//    Afiliado consultarAfiliado(String tipoDocumento, String numeroDocumento, BaseDatos baseDatos) throws  Exception;
    
    Afiliado consultarAfiliado(String tipoDocumento, String numeroDocumento, BaseDatos baseDatos) throws  Exception;    
    
}
