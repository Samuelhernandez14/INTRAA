/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface ProyectoRemoto {

//    /**
//     * Método para consultar todos los registros
//     * @return 
//     * @throws java.lang.Exception 
//     */
//    List<Proyecto> consultarTodos() throws Exception;
    /**
     * Consulta de cantidad de registros en una lista
     *
     * @param paramConsulta
     * @return
     * @throws Exception
     */
    int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception;

    /**
     * Consultar lista de registros
     *
     * @param paramConsulta
     * @return
     * @throws Exception
     */
    List<Proyecto> consultarLista(ParamConsulta paramConsulta) throws Exception;

    /**
     * Consulatr lista de registros sin paginación
     *
     * @param paramConsulta
     * @return
     * @throws Exception
     */
    List<Proyecto> consultarListaSinPaginacion(ParamConsulta paramConsulta) throws Exception;

    /**
     * Método para consultar un registro por ID
     *
     * @param id
     * @return (Proyectos) cargado
     * @throws java.lang.Exception
     */
    Proyecto consultar(int id) throws Exception;

    /**
     * Método para crear una nuevo registro
     *
     * @param obj (Proyectos)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(Proyecto obj) throws Exception;

    /**
     * Método para actualizar la información de un registro
     *
     * @param obj (Proyectos)
     * @throws java.lang.Exception
     */
    void actualizar(Proyecto obj) throws Exception;

    /**
     * Método para eliminar un registro
     *
     * @param id
     * @return (Proyectos) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    Proyecto eliminar(int id) throws Exception;

    /**
     * Consultar todos los Proyectos por empresa y persona si lo tiene
     *
     * @param empresaId (Obligatorio)
     * @param areaId (Opcional) área asignada a los proyectos
     * @param personaId (Opcional) persona asignada a los proyectos
     * @param nombre (opcional) Like del nombre
     * @param estados (opcional) Array de id de estados del proyecto
     * @return
     * @throws Exception
     */
    List<Proyecto> consultarTodos(int empresaId, Integer areaId, Integer areaCargoId, Integer personaId, Integer[] estados) throws Exception;

    /**
     * Actualizar avances y fechas inicio y final de prosecto partiendo de sus tareas
     * @param idProyecto
     * @throws Exception 
     */
    void actualizarAvance(int idProyecto) throws Exception;
    
    /**
     * Listar todos los proyectos por empresa
     * @param empresaId
     * @return
     * @throws Exception 
     */
    List<Proyecto> consultarTodosPorEmpresa(int empresaId) throws Exception;

}
