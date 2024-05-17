/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Adjunto;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface TareaRemoto {
    
//    /**
//     * Método para consultar todos los registros
//     * @return 
//     * @throws java.lang.Exception 
//     */
//    List<Tarea> consultarTodos() throws Exception;
    
    /**
     * Consulta de cantidad de registros en una lista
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
    List<Tarea> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (Tareas) cargado
     * @throws java.lang.Exception
     */
    Tarea consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (Tareas)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(Tarea obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (Tareas)
     * @throws java.lang.Exception
     */
    void actualizar(Tarea obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (Tareas) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    Tarea eliminar(int id) throws Exception;
    
    /**
     * Consultar todas las Tareas
     * @param proyectoId
     * @param personaId
     * @return
     * @throws Exception 
     */
    List<Tarea> consultarTodas(Integer proyectoId, Integer personaId) throws Exception ;
    
    /**
     * 
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    List<Tarea> consultarTodasPorNombre(ParamConsulta paramConsulta) throws Exception ;

    /**
     * 
     * @param tareaId
     * @return
     * @throws Exception 
     */
    List<Adjunto> consultarAdjuntos(Integer tareaId) throws Exception;
    
    /**
     * 
     * @param obj
     * @return
     * @throws Exception 
     */
    int insertarAdjunto(Adjunto obj) throws Exception;
    
    /**
     * 
     * @param id
     * @return
     * @throws Exception 
     */
    Adjunto eliminarAdjunto(int id) throws Exception;
    
    /**
     * Validar el número de tareas pendientes por finalizar de un proyecto
     * @param idProyecto
     * @return
     * @throws Exception 
     */
    int validarPendientes(int idProyecto) throws Exception;
    
    /**
     * Validar número de tareas asignadas a una tarea
     * @param idAgrupador
     * @return
     * @throws Exception 
     */
    int validarPendientesPorTarea(int idAgrupador) throws Exception;
    
    /**
     * Consulta las tareas para reportes
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    List<Tarea> consultarParaReporte(ParamConsulta paramConsulta) throws Exception;
    
}
