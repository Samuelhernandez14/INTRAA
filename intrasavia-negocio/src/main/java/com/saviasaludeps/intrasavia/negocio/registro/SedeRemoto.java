/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.registro;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Sede;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface SedeRemoto {
    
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
    List<Sede> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (Sedes) cargado
     * @throws java.lang.Exception
     */
    Sede consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (Sedes)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(Sede obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (Sedes)
     * @throws java.lang.Exception
     */
    void actualizar(Sede obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (Sedes) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    Sede eliminar(int id) throws Exception;
    
    /**
     * Consultar todas las Sedes de una empresa y retornarlas en List
     * @param empresaId
     * @return
     * @throws Exception 
     */
    List<Sede> consultarTodas(Integer empresaId) throws Exception;
    
    /**
     * Consultar todas las Sedes de una empresa y retornarlas en Hash
     * @param empresaId
     * @return
     * @throws Exception 
     */
    HashMap<Integer, Sede> consultarTodasHash(Integer empresaId) throws Exception;
    
}
