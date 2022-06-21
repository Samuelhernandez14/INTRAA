/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.registro;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface AreaRemoto {
    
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
    List<Area> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (Areas) cargado
     * @throws java.lang.Exception
     */
    Area consultar(int id) throws Exception;
    
    /**
     * Método para consultar areas donde la persona tiene proyectos
     * @param id
     * @return (Areas) cargado
     * @throws java.lang.Exception
     */
    List<Area> consultarListaPersonaProyecto(int empresaId, int personaId) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (Areas)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(Area obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (Areas)
     * @throws java.lang.Exception
     */
    void actualizar(Area obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (Areas) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    Area eliminar(int id) throws Exception;
    
    /**
     * Consultar todas las Areas
     * @param empresaId
     * @return
     * @throws Exception 
     */
    List<Area> consultarTodas(int empresaId) throws Exception;
    
    /**
     * Consultar todas las Areas en Proyectos y Procesos
     * @param empresaId
     * @return
     * @throws Exception 
     */
    List<Area> consultarTodasFiltro(int empresaId, Integer areaId, Integer areaCargoId, Integer personaId) throws Exception;
    
    /**
     * Consulta lista de areas
     * @param empresaId
     * @return
     * @throws Exception 
     */
    HashMap<Integer, Area> consultarHashTodos(int empresaId) throws Exception;
    
    /**
     * Consulta area por id persona
     * @param idPersona
     * @return
     * @throws Exception 
     */
    Area consultarPorPersona(int idPersona) throws Exception;
    
}
