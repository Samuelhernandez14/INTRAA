/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.dominio.gestion.SolicitudAdjunto;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface SolicitudRemoto {
    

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
    List<Solicitud> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Consultar
     * @param id
     * @return
     * @throws Exception 
     */

    Solicitud consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (Solicitud)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(Solicitud obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (Solicitud)
     * @throws java.lang.Exception
     */
    void actualizar(Solicitud obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (Solicitud) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    Solicitud eliminar(int id) throws Exception;
    
    /**
     * Consultar todos los Proyectos por empresa y usuario si lo tiene
     * @param empresaId
     * @param usuarioId
     * @return
     * @throws Exception 
     */
    List<Solicitud> consultarTodos(int empresaId, Integer usuarioId) throws Exception;

    /**
     * Consultar cantidad de solicitud por sistemas
     * @param idSistema
     * @return
     * @throws Exception 
     */
    int consultarCantidadPorSistemas(int idSistema) throws Exception;

    /**
     * Metodo que permite modificar orden de solicitud
     * @param obj
     * @throws Exception 
     */
    void actualizarOrden(Solicitud obj) throws Exception;
    
    List<SolicitudAdjunto> consultarAdjuntos(Integer tareaId) throws Exception;
    
    int insertarAdjunto(SolicitudAdjunto obj) throws Exception;

    SolicitudAdjunto eliminarAdjunto(int id) throws Exception;
    
    /**
     * Obtiene la lista de solicitudes de un sprint
     * @param idSprint
     * @return
     * @throws Exception 
     */
    List<Solicitud> getListaPorIdSprint(int idSprint) throws Exception;
    
    /**
     * Consulta la cantidad de solicitudes con las validaciones de sprint
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    int consultarCantidadListaParaSprint(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Consula la lista de solicitudes con las validaciones de sprint
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    List<Solicitud> consultarListaParaSprint(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Actualiza el sprint de la solicitud
     * @param obj
     * @throws Exception 
     */
    void actualizarSprint(Solicitud obj) throws Exception;
    
     /**
       * Actualiza solo el campo gp_acta_aceptacion_id de la solicitud.
       * Se usa para asociar/desasociar la HU a un acta.
       * @param obj solicitud con gpActaAceptacionId seteado (null para desasociar)
      */
    void actualizarActaAceptacion(Solicitud obj) throws Exception;
    
}
