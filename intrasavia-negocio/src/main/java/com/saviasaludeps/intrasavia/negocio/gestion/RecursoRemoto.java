/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.interno.Recurso;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface RecursoRemoto {
    
//    /**
//     * Método para consultar todos los registros
//     * @return 
//     * @throws java.lang.Exception 
//     */
//    List<Recurso> consultarTodos() throws Exception;
    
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
    List<Recurso> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (Recursos) cargado
     * @throws java.lang.Exception
     */
    Recurso consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (Recursos)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(Recurso obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (Recursos)
     * @throws java.lang.Exception
     */
    void actualizar(Recurso obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (Recursos) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    Recurso eliminar(int id) throws Exception;
    
}
