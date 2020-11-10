/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.especial;

import com.saviasaludeps.intrasavia.dominio.especial.PePrograma;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;

/**
 *
 * @author Jaime Andres Olarte
 */
public interface PeProgramaRemoto {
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
    List<PePrograma> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Consultar lista de registro
     * @return
     * @throws Exception 
     */
    List<PePrograma> consultarTodos() throws Exception;
    
    /**
     * Consulta un registro por Id
     * @param id
     * @return Objecto PePrograma
     * @throws Exception 
     */
    PePrograma consultar(int id) throws Exception;
    
    /**
     * Consultar un registro por codigo programa
     */
    PePrograma consultarPorCodigo(String codigoPrograma) throws Exception;
    
    /**
     * Guarda un registro de PeProgramas
     * @param obj
     * @return
     * @throws Exception 
     */
    int insertar(PePrograma obj) throws Exception;
    
    /**
     * Actualiza un registro PePrograma
     * @param obj
     * @throws Exception 
     */
    void actualizar(PePrograma obj) throws Exception;
    
    /**
     * Elimina un registro PePrograma
     * @param id
     * @return
     * @throws Exception 
     */
    PePrograma eliminar(int id) throws Exception;
}
