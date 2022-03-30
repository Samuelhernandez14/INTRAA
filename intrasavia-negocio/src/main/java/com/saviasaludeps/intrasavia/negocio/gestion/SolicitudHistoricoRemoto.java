/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.SolicitudHistorico;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface SolicitudHistoricoRemoto {
    

    /**
     * Consultar de cantidad de registros en una lista
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Consultar lista de registros
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    List<SolicitudHistorico> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Consultar
     * @param id
     * @return
     * @throws Exception 
     */

    SolicitudHistorico consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (Solicitud)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(SolicitudHistorico obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (Solicitud)
     * @throws java.lang.Exception
     */
    void actualizar(SolicitudHistorico obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (Solicitud) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    SolicitudHistorico eliminar(int id) throws Exception;
    
    /**
     * Consultar todos los Proyectos por empresa y usuario si lo tiene
     * @param empresaId
     * @param usuarioId
     * @return
     * @throws Exception 
     */
    List<SolicitudHistorico> consultarTodos(int empresaId, Integer usuarioId) throws Exception;
    
    /**
     * Lista el historico de la solicitud
     * @param idSolicitud
     * @return
     * @throws Exception 
     */
    List<SolicitudHistorico> listarPorIdSolicitud(int idSolicitud) throws Exception;
    
}
