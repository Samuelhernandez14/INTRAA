/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliados;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.*;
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
    List<AsegAfiliados> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (ReConciliacionRecobros) cargado
     * @throws java.lang.Exception
     */
    AsegAfiliados consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (ReConciliacionRecobros)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(AsegAfiliados obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (AfAfiliados)
     * @throws java.lang.Exception
     */
    void actualizar(AsegAfiliados obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (AfAfiliados) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    AsegAfiliados eliminar(int id) throws Exception;
    
    /**
     * Consultar todas las AfAfiliados
     * @param empresaId
     * @return
     * @throws Exception 
     */
    List<AsegAfiliados> consultarTodos() throws Exception;
    
    /**
     * Método que permite consultar el grupo Familiar asociado al Afiliado
     * @param tipoDocumento
     * @param numeroDocumento
     * @return
     * @throws Exception 
     */
    public List<AsegAfiliados> consultarGrupoFamiliar(Integer tipoDocumentoCF,String numeroDocumentoCF) throws Exception;
    

    /**
     * Método que permite consultar un afiliado por su tipo de documento y numero de documento
     * @param tipodocumento
     * @param numeroDocumento
     * @return
     * @throws Exception 
     */
    AsegAfiliados consultar(Integer tipodocumento,String numeroDocumento) throws Exception;
    
}
