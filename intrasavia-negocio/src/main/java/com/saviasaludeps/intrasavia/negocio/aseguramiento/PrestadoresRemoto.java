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
    List<CntPrestador> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (ReConciliacionRecobros) cargado
     * @throws java.lang.Exception
     */
    CntPrestador consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (ReConciliacionRecobros)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(CntPrestador obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (AfAfiliados)
     * @throws java.lang.Exception
     */
    void actualizar(CntPrestador obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (AfAfiliados) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    CntPrestador eliminar(int id) throws Exception;
    
    /**
     * Consultar todos los registros
     * @return
     * @throws Exception 
     */
    List<CntPrestador> consultarTodos() throws Exception;

    /**
     * Método que permite obtener las sedes pertenecientes a un prestador
     * @param divipola
     * @return
     * @throws Exception 
     */
    public List<CntPrestadorSede> consultarListaSedes(String divipola) throws Exception;
    
    /**
     * 
     * @param divipola
     * @return
     * @throws Exception 
     */
    public HashMap<String, CntPrestadorSede> consultarHashSedesPorId(String divipola) throws Exception;
    
    /**
     * 
     * @param divipola
     * @return
     * @throws Exception 
     */
    HashMap<Integer, CntPrestadorSede> consultarHashSedesPorDiviPoli(String divipola) throws Exception;    
    
    /**
     * Método para consultar un registro de CntPrestadorSede por codigo habilitacion Sede
     * @param id
     * @return (ReConciliacionRecobros) cargado
     * @throws java.lang.Exception
     */
    CntPrestadorSede consultarSedePorCodigoHabilitacion(String codigo) throws Exception;

    CntPrestadorSede consultarSedePorId(int id) throws Exception;

    CntPrestadorSede consultarSedePorCodigoHabilitacionTodos(String codigo) throws Exception;

    List<CntPrestadorSede> consultarListaSedesTodos() throws Exception;
}
