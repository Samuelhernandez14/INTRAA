/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.mesa;

import com.saviasaludeps.intrasavia.dominio.mesa.MsHistorico;
import java.util.List;

/**
 *
 * @author sgiraldov
 */
public interface MsHistoricoRemoto {

    /**
     * Inserta el objeto
     *
     * @param obj
     * @return
     * @throws Exception
     */
    int insertar(MsHistorico obj) throws Exception;

    /**
     * Elimina el objeto
     *
     * @param id
     * @return
     * @throws Exception
     */
    MsHistorico eliminar(int id) throws Exception;
    
    /**
     * Lista los historicos por id solicitud
     * @param idSolicitud
     * @return
     * @throws Exception 
     */
    List<MsHistorico> listarPorIdSolicitud(int idSolicitud) throws Exception;
    
    /**
     * Lista los historicos por id tiket
     * @param idTiket
     * @return
     * @throws Exception 
     */
    List<MsHistorico> listarPorIdTiket(int idTiket) throws Exception;
    
}
