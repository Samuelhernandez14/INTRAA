/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.AuAnexo4Obj;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public interface AutorizacionRemoto {
    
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
    List<AuAnexo4Obj> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (ReConciliacionRecobros) cargado
     * @throws java.lang.Exception
     */
    AuAnexo4Obj consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (ReConciliacionRecobros)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(AuAnexo4Obj obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (AuAnexo4Objs)
     * @throws java.lang.Exception
     */
    void actualizar(AuAnexo4Obj obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (AuAnexo4Objs) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    AuAnexo4Obj eliminar(int id) throws Exception;
    
    /**
     * Consultar todas las AuAnexo4Objs
     * @param empresaId
     * @return
     * @throws Exception 
     */
    List<AuAnexo4Obj> consultarTodos(int empresaId) throws Exception;
    
    /**
     * Valida si el valor del  filtro de la conciliación es una conciliación en la base de datos. 
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    boolean filtoXconciliacion(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Generar Excel en backend
     * @param paramConsulta
     * @throws Exception 
     */
    void extracion(ParamConsulta paramConsulta) throws Exception;
}
