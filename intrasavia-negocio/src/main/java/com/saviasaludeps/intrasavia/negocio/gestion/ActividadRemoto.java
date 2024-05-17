/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Actividad;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface ActividadRemoto {
    
//    /**
//     * Método para consultar todos los registros
//     * @return 
//     * @throws java.lang.Exception 
//     */
//    List<Actividad> consultarTodos() throws Exception;
    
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
    List<Actividad> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (Actividades) cargado
     * @throws java.lang.Exception
     */
    Actividad consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (Actividades)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(Actividad obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (Actividades)
     * @throws java.lang.Exception
     */
    void actualizar(Actividad obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (Actividades) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    Actividad eliminar(int id) throws Exception;
    
    /**
     * Consultar todas las Actividades
     * @param empresaId
     * @param proyectoId
     * @param tareaId
     * @return
     * @throws Exception 
     */
    List<Actividad> consultarTodas(int empresaId, Integer proyectoId, Integer tareaId) throws Exception;
    /**
     * consultar las actividades para reporte
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    List<Actividad> consultarParaReporte(ParamConsulta paramConsulta) throws Exception;
    
}
