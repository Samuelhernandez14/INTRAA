/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.CtCtcMedicamento;
import com.saviasaludeps.intrasavia.dominio.historico.CtCtcProcedimiento;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public interface CtcRemoto {
    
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
    List<CtCtcProcedimiento> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (ReConciliacionRecobros) cargado
     * @throws java.lang.Exception
     */
    CtCtcProcedimiento consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (ReConciliacionRecobros)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(CtCtcProcedimiento obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (CtCtcProcedimientos)
     * @throws java.lang.Exception
     */
    void actualizar(CtCtcProcedimiento obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (CtCtcProcedimientos) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    CtCtcProcedimiento eliminar(int id) throws Exception;
    
    /**
     * Consultar todas las CtCtcProcedimientos
     * @param empresaId
     * @return
     * @throws Exception 
     */
    List<CtCtcProcedimiento> consultarTodos(int empresaId) throws Exception;
    
    /**
     * Consulta de cantidad de registros en una lista
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    int consultarCantidadListaMedicamentos(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Consultar lista de registros
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    List<CtCtcMedicamento> consultarListaMedicamentos(ParamConsulta paramConsulta) throws Exception;
}
