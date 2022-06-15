/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.mesa;

import com.saviasaludeps.intrasavia.dominio.mesa.MsAdjunto;
import java.util.List;

/**
 *
 * @author sgiraldov
 */
public interface MsAdjuntoRemoto {

    /**
     * Inserta el objeto
     *
     * @param obj
     * @throws Exception
     */
    void insertar(MsAdjunto obj) throws Exception;

    /**
     * Elimina el objeto
     *
     * @param id
     * @return
     * @throws Exception
     */
    MsAdjunto eliminar(int id) throws Exception;
    
    /**
     * Lista los adjuntos por el id de la solicitud
     * @param idSolicitud
     * @return
     * @throws Exception 
     */
    List<MsAdjunto> listarPorIdSolicitud(int idSolicitud) throws Exception;
    
}
