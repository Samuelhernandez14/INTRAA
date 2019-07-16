/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.reporteador;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface BaseDatosRemoto {
    
//    /**
//     * Método para consultar todos los registros
//     * @return 
//     * @throws java.lang.Exception 
//     */
//    List<BaseDatos> consultarTodos() throws Exception;
    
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
    List<BaseDatos> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (BasesDatos) cargado
     * @throws java.lang.Exception
     */
    BaseDatos consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (BasesDatos)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(BaseDatos obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (BasesDatos)
     * @throws java.lang.Exception
     */
    void actualizar(BaseDatos obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (BasesDatos) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    BaseDatos eliminar(int id) throws Exception;
    
    /**
     * Consultar todas las BasesDatos
     * @return
     * @throws Exception 
     */
    List<BaseDatos> consultarTodas() throws Exception;
    
}
