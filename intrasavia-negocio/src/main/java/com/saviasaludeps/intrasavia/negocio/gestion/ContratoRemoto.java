/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.contrato.ContratoAdjunto;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface ContratoRemoto {
    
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
    List<Contrato> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (Contratos) cargado
     * @throws java.lang.Exception
     */
    Contrato consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (Contratos)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(Contrato obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (Contratos)
     * @throws java.lang.Exception
     */
    void actualizar(Contrato obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (Contratos) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    Contrato eliminar(int id) throws Exception;
    
    /**
     * Consultar todas las Contratos
     * @param empresaId
     * @return
     * @throws Exception 
     */
    List<Contrato> consultarTodos(int empresaId) throws Exception;
    
    /**
     * Consulta los adjuntos por Contrato
     * @param pcContratosId
     * @return
     * @throws Exception 
     */
    List<ContratoAdjunto> consultarContratoAdjuntos(int pcContratosId) throws Exception;
    
    int insertarContratoAdjunto(ContratoAdjunto obj) throws Exception;
    
    ContratoAdjunto eliminarContratoAdjunto(int id) throws Exception;
    
}
