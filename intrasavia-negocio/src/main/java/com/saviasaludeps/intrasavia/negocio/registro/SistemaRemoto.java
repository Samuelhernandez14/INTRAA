/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.registro;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface SistemaRemoto {
    
//    /**
//     * Método para consultar todos los registros
//     * @return 
//     * @throws java.lang.Exception 
//     */
//    List<Sistema> consultarTodos() throws Exception;
    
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
    List<Sistema> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (Sistemas) cargado
     * @throws java.lang.Exception
     */
    Sistema consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (Sistemas)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(Sistema obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (Sistemas)
     * @throws java.lang.Exception
     */
    void actualizar(Sistema obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (Sistemas) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    Sistema eliminar(int id) throws Exception;
    
    /**
     * Consultar todas las Sistemas
     * @param empresaId
     * @return
     * @throws Exception 
     */
    List<Sistema> consultarTodos(int empresaId) throws Exception;
    
}
