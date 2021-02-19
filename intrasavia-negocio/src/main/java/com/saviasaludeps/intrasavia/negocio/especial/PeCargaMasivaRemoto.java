/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.especial;

import com.saviasaludeps.intrasavia.dominio.especial.PeCarga;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;

/**
 *
 * @author Jaime Andres Olarte
 */
public interface PeCargaMasivaRemoto {
    
    /**
     * Consulta de cantidad de registros en una lista
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Consultar lista de registros
     * @param paramConsulta Parametros de la consulta de registros
     * @return Lista de registros consultados
     * @throws Exception 
     */
    List<PeCarga> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Inserta un registro de tipo PeCarga
     * @param obj
     * @return
     * @throws Exception 
     */
    int insertar(PeCarga obj) throws Exception;
    
    /**
     * Actualiza un registro de tipo PeCarga
     * @param obj
     * @throws Exception 
     */
    void actualizar(PeCarga obj) throws Exception;
    
    /**
     * Consulta un registro por id
     * @param id
     * @return
     * @throws Exception 
     */
    PeCarga consultar(int id) throws Exception;
}
