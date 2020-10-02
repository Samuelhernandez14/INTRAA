/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.administracion;

import com.saviasaludeps.intrasavia.dominio.administracion.GnConfiguracionObj;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface ConfiguracionRemoto {
    
    /**
     * 
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * 
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    List<GnConfiguracionObj> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un maestro por ID
     * @param id
     * @return 
     * @throws java.lang.Exception 
     */
    GnConfiguracionObj consultar(int id) throws Exception;
    
    /**
     * Método para crear un nuev maestro
     * @param obj (GnConfiguracionObjs)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(GnConfiguracionObj obj) throws Exception;
    
    /**
     * Método para actualizar la información de un maestro
     * @param obj (GnConfiguracionObjs)
     * @throws java.lang.Exception
     */
    void actualizar(GnConfiguracionObj obj) throws Exception;
    
    /**
     * Metodo para consultar un nuevo Id para guardar
     * @return (int) id más alto de la tabla
     * @throws Exception 
     */
    int consultarIdNuevo() throws Exception;
//    
//    /**
//     * Método para eliminar un maestro
//     * @param id
//     * @return (GnConfiguracionObj) objeto eliminado
//     * @throws java.lang.Exception
//     */
//    GnConfiguracionObj eliminar(int id) throws Exception;
//    
//    /**
//     * Método para consultar los maestros activos por tipo
//     * @param _tipo
//     * @return
//     * @throws Exception 
//     */
//    List<GnConfiguracionObj> consultarPorTipo(String _tipo) throws Exception;
    
    /**
     * Método para consultar los maestros activos por tipo
     * @return (HashMap<Integer, String>) Hash con los maestros cargados 
     */
    HashMap<Integer, String> consultarHash();
    
//    /**
//     * 
//     * @param tipo
//     * @return
//     * @throws Exception 
//     */
//    HashMap<String, GnConfiguracionObj> consultarHashPorTipoValor(String tipo) throws Exception;
//    
//
//    
//    /**
//     * Consultar todos los GnConfiguracionObjs
//     * @return
//     * @throws Exception 
//     */
//    HashMap<Integer, GnConfiguracionObj> consultarHash() throws Exception;
//    
//    /**
//     * Consultar maestros para módulo de Anexos
//     * @return
//     * @throws Exception 
//     */
//    HashMap<Integer, GnConfiguracionObj> consultarAnexosHash() throws Exception;
//    
//    /**
//     * Consultar todos los maetsros
//     * @return
//     * @throws Exception 
//     */
//    List<GnConfiguracionObj> consultarLista() throws Exception;
    
}
