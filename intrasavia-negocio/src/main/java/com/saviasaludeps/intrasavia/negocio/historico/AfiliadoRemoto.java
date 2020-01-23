/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliado;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliadoNovedades;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public interface AfiliadoRemoto {
    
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
    List<AfAfiliado> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (ReConciliacionRecobros) cargado
     * @throws java.lang.Exception
     */
    AfAfiliado consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (ReConciliacionRecobros)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(AfAfiliado obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (AfAfiliados)
     * @throws java.lang.Exception
     */
    void actualizar(AfAfiliado obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (AfAfiliados) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    AfAfiliado eliminar(int id) throws Exception;
    
    /**
     * Consultar todas las AfAfiliados
     * @param empresaId
     * @return
     * @throws Exception 
     */
    List<AfAfiliado> consultarTodos(int empresaId) throws Exception;

    /**
     * Método que permite obtener el historial de novedades 
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    public List<AfAfiliadoNovedades> consultarHistorialNovedad(ParamConsulta paramConsulta) throws Exception;
}
