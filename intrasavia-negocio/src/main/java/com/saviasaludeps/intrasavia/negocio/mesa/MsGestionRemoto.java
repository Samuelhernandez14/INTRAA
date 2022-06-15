/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.mesa;

import com.saviasaludeps.intrasavia.dominio.mesa.MsGestion;
import java.util.List;

/**
 *
 * @author sgiraldov
 */
public interface MsGestionRemoto {

    /**
     * Inserta el objeto
     *
     * @param obj
     * @return
     * @throws Exception
     */
    int insertar(MsGestion obj) throws Exception;

    /**
     * Elimina el objeto
     *
     * @param id
     * @return
     * @throws Exception
     */
    MsGestion eliminar(int id) throws Exception;
    
    /**
     * Lista las gestiones por id de solicitud
     * @param idSolicitud
     * @return
     * @throws Exception 
     */
    List<MsGestion> listaPorIdSolicitud(int idSolicitud) throws Exception;
    
}
