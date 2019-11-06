/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.CtMipresPrescripcionObj;
import com.saviasaludeps.intrasavia.dominio.historico.CtMipresPrescripcionTutela;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public interface MipresRemoto {
    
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
    List<CtMipresPrescripcionObj> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (ReConciliacionRecobros) cargado
     * @throws java.lang.Exception
     */
    CtMipresPrescripcionObj consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (ReConciliacionRecobros)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(CtMipresPrescripcionObj obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (CtMipresPrescripcionObjs)
     * @throws java.lang.Exception
     */
    void actualizar(CtMipresPrescripcionObj obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (CtMipresPrescripcionObjs) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    CtMipresPrescripcionObj eliminar(int id) throws Exception;
    
    /**
     * Consultar todas las CtMipresPrescripcionObjs
     * @param empresaId
     * @return
     * @throws Exception 
     */
    List<CtMipresPrescripcionObj> consultarTodos(int empresaId) throws Exception;
    
        /**
     * Consulta de cantidad de registros en una lista
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    int consultarCantidadListaTutelas(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Consultar lista de registros
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    List<CtMipresPrescripcionTutela> consultarListaTutelas(ParamConsulta paramConsulta) throws Exception;
}
