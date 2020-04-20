/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.*;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public interface PrestadoresRemoto {
    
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
    List<CntPrestadores> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (ReConciliacionRecobros) cargado
     * @throws java.lang.Exception
     */
    CntPrestadores consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (ReConciliacionRecobros)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(CntPrestadores obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (AfAfiliados)
     * @throws java.lang.Exception
     */
    void actualizar(CntPrestadores obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (AfAfiliados) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    CntPrestadores eliminar(int id) throws Exception;
    
    /**
     * Consultar todos los registros
     * @param empresaId
     * @return
     * @throws Exception 
     */
    List<CntPrestadores> consultarTodos() throws Exception;

    /**
     * Método que permite obtener las sedes pertenecientes a un prestador
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    public List<CntPrestadorSedes> consultarListaSedes(String divipola) throws Exception;
    
    /**
     * 
     * @return
     * @throws Exception 
     */
    public HashMap<String, CntPrestadorSedes> consultarHashSedesPorId(String divipola) throws Exception;
    
}
