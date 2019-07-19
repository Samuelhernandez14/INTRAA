/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.historico.recobro;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.recobro.ReConciliacionRecobro;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public interface RecobroRemoto {
    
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
    List<ReConciliacionRecobro> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (ReConciliacionRecobros) cargado
     * @throws java.lang.Exception
     */
    ReConciliacionRecobro consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (ReConciliacionRecobros)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(ReConciliacionRecobro obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (ReConciliacionRecobros)
     * @throws java.lang.Exception
     */
    void actualizar(ReConciliacionRecobro obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (ReConciliacionRecobros) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    ReConciliacionRecobro eliminar(int id) throws Exception;
    
    /**
     * Consultar todas las ReConciliacionRecobros
     * @param empresaId
     * @return
     * @throws Exception 
     */
    List<ReConciliacionRecobro> consultarTodos(int empresaId) throws Exception;
}
