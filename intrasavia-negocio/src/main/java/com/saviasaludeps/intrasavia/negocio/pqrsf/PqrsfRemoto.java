/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.pqrsf;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.dominio.pqrsf.Pqrsf;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface PqrsfRemoto {
    
//    /**
//     * Método para consultar todos los registros
//     * @return 
//     * @throws java.lang.Exception 
//     */
//    List<Proyecto> consultarTodos() throws Exception;
    
    /**
     * Consulta de cantidad de registros en una lista
     * @param paramConsulta
     * @param baseDatos
     * @return
     * @throws Exception 
     */
    int consultarCantidadLista(ParamConsulta paramConsulta, BaseDatos baseDatos) throws Exception;
    
    /**
     * Consultar lista de registros
     * @param paramConsulta
     * @param baseDatos
     * @return
     * @throws Exception 
     */
    List<Pqrsf> consultarLista(ParamConsulta paramConsulta, BaseDatos baseDatos) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @param baseDatos
     * @return (Proyectos) cargado
     * @throws java.lang.Exception
     */
    Pqrsf consultar(int id, BaseDatos baseDatos) throws Exception;
    
    /**
     * Consulta de Estados
     * @param baseDatos
     * @return
     * @throws Exception 
     */
    HashMap<Integer, String> consultarEstados(BaseDatos baseDatos) throws Exception;
    
    /**
     * Consulta de procesos
     * @param baseDatos
     * @return
     * @throws Exception 
     */
    HashMap<Integer, String> consultarProcesos(BaseDatos baseDatos) throws Exception;
    
}
