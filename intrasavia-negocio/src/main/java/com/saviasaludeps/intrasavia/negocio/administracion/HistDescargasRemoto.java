/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.administracion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.HistDescarga;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface HistDescargasRemoto {
    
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
    List<HistDescarga> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un maestro por ID
     * @param id
     * @return 
     * @throws java.lang.Exception 
     */
    HistDescarga consultar(int id) throws Exception;
    
    /**
     * Método para crear un nuev maestro
     * @param obj (HistDescargas)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(HistDescarga obj) throws Exception;
    
    /**
     * Método para actualizar la información de un maestro
     * @param obj (HistDescargas)
     * @throws java.lang.Exception
     */
    void actualizar(HistDescarga obj) throws Exception;
    
    /**
     * Método para eliminar un maestro
     * @param id
     * @return (HistDescarga) objeto eliminado
     * @throws java.lang.Exception
     */
    HistDescarga eliminar(int id) throws Exception;
    
    /**
     * Método para consultar los maestros activos por tipo
     * @param _tipo
     * @return
     * @throws Exception 
     */
    List<HistDescarga> consultarPorTipo(String _tipo) throws Exception;
    
    /**
     * Método para consultar los maestros activos por tipo
     * @param _tipo
     * @return (HashMap<Integer, HistDescarga>) Hash con los maestros cargados
     * @throws Exception 
     */
    HashMap<Integer, HistDescarga> consultarHashPorTipo(String _tipo) throws Exception;
    
    /**
     * 
     * @param tipo
     * @return
     * @throws Exception 
     */
    HashMap<String, HistDescarga> consultarHashPorTipoValor(String tipo) throws Exception;
    

    
    /**
     * Consultar todos los HistDescargas
     * @return
     * @throws Exception 
     */
    HashMap<Integer, HistDescarga> consultarHash() throws Exception;
    
    /**
     * Consultar maestros para módulo de Anexos
     * @return
     * @throws Exception 
     */
    HashMap<Integer, HistDescarga> consultarAnexosHash() throws Exception;
    
    /**
     * Consultar todos los maetsros
     * @return
     * @throws Exception 
     */
    List<HistDescarga> consultarLista() throws Exception;
    
    /**
     * 
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    boolean existeRegistro(ParamConsulta paramConsulta) throws Exception;
    
}
