/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.GpSprint;
import java.util.List;

/**
 *
 * @author sgiraldov
 */
public interface GpSprintRemoto {
    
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
    List<GpSprint> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Consultar
     * @param id
     * @return
     * @throws Exception 
     */

    GpSprint consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (GpSprint)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(GpSprint obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (GpSprint)
     * @throws java.lang.Exception
     */
    void actualizar(GpSprint obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (GpSprint) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    GpSprint eliminar(int id) throws Exception;
    
    /**
     * Método para listar todos los sprints
     * @return
     * @throws Exception 
     */
    List<GpSprint> listarTodos() throws Exception;
    
}
