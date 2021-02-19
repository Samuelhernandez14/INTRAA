/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.especial;

import com.saviasaludeps.intrasavia.dominio.especial.PeAfiliadosPrograma;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;

/**
 *
 * @author Jaime Andres Olarte
 */
public interface PeAfiliadosProgramaRemoto {
    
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
    List<PeAfiliadosPrograma> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Consulta un registro PeAfiliadosPrograma por id
     * @param id
     * @return PeAfiliadosPrograma
     * @throws Exception 
     */
    PeAfiliadosPrograma consultar(int id) throws Exception;
    
    List<PeAfiliadosPrograma> consultarAfiliados(int idAfiliado) throws Exception;
    
    /**
     * Inserta un registro PeAfiliadosProgramas
     * @param obj
     * @return
     * @throws Exception 
     */
    int insertar(PeAfiliadosPrograma obj) throws Exception;
    
    /**
     * Actualiza un registro de tipo PeAfiliadosProgramas
     * @param obj
     * @throws Exception 
     */
    void actualizar(PeAfiliadosPrograma obj) throws Exception;
    
    /**
     * Elimina un registro PeAfiliadosPrograma
     * @param id
     * @return
     * @throws Exception 
     */
    PeAfiliadosPrograma eliminar(int id) throws Exception;
}
