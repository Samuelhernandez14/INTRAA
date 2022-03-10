/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.registro;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface PersonaRemoto {
    
//    /**
//     * Método para consultar todos los registros
//     * @return 
//     * @throws java.lang.Exception 
//     */
//    List<Persona> consultarTodos() throws Exception;
    /**
     * Consulta de cantidad de registros en una lista
     *
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Consultar lista de registros
     *
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    List<Persona> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     *
     * @param id
     * @return (Personas) cargado
     * @throws java.lang.Exception
     */
    Persona consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     *
     * @param obj (Personas)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(Persona obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     *
     * @param obj (Personas)
     * @throws java.lang.Exception
     */
    void actualizar(Persona obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     *
     * @param id
     * @return (Personas) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    Persona eliminar(int id) throws Exception;
    
    /**
     * Consultar todas las Personas
     *
     * @param empresaId
     * @return
     * @throws Exception 
     */
    List<Persona> consultarTodas(int empresaId) throws Exception;
    
    /**
     * Consultar todas las Personas
     *
     * @param empresaId
     * @param modulo
     * @return
     * @throws Exception 
     */
    List<Persona> consultarTodas(int empresaId, Integer modulo) throws Exception;
    
    /**
     * Método para consultar personas a cargo
     * @param empresaId
     * @param personaId
     * @return
     * @throws Exception 
     */
    List<Persona> consultarTodasFiltroAreaCargo(int empresaId, Integer personaId, Integer directivoId) throws Exception;
    
    /**
     * Método pára consultar personas de manera segmentrada dependiedo de las 
     * variables ingresadas.
     *
     * @param empresaId (Obligatorio) Id de la empresa
     * @param areaId (Opcional) Id del área de la persona
     * @param areaCargoId (Opcional) Id del área a cargo de la persona
     * @param personaId (Opcional) Id de la persona
     * personas del área.
     * @param proyectoId (Opcional) Id del proyecto para restringir la consulta
     * @param nombre (Opcional) segmento del nombre y/o apellido para consulta
     * LIKE
     * @return Retirna lista de personas encontradas
     * @throws java.lang.Exception 
     */
    List<Persona> consultarLista(int empresaId, Integer areaId, Integer areaCargoId, Integer personaID, Integer proyectoId, String nombre, Integer modulo) throws Exception;
    
    Persona consultarPorUsuario(int usuarioId) throws Exception;
    
    List<Persona> consultarTodasPorArea(Integer[] areaId) throws Exception;
    
    List<Persona> consultarTodasPorArea(Integer[] areaId, Integer modulo) throws Exception;
    
    List<Persona> consultarTodasPorNombre(int empresasId, String nombre) throws Exception;
    
    /**
     * COnsulta de todos los jefes de área
     * @param empresaId
     * @param modulo
     * @return 
     */
    List<Persona> consultarJefesDeArea(int empresaId, Integer modulo);
    
}
