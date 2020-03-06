/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface AgrupadorRemoto {
    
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
    List<Agrupador> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (Contratos) cargado
     * @throws java.lang.Exception
     */
    Agrupador consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (Contratos)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(Agrupador obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (Contratos)
     * @throws java.lang.Exception
     */
    void actualizar(Agrupador obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (Contratos) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    Agrupador eliminar(int id) throws Exception;
    
    /**
     * Consultar todas las Contratos
     * @param proyectoId
     * @param agrupadorId
     * @return
     * @throws Exception 
     */
    List<Agrupador> consultarTodos(Integer proyectoId, Integer agrupadorId) throws Exception;
    
    /**
     * Metodo que permite consultar agrupaciones hijo
     * @param IdAgrupadorPadre
     * @return
     * @throws Exception 
     */
    List<Agrupador> consultarHijos( Integer IdAgrupadorPadre ) throws Exception; 
    
}
