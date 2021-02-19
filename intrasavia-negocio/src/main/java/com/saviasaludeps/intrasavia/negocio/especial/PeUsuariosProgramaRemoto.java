/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.especial;

import com.saviasaludeps.intrasavia.dominio.especial.PeUsuariosPrograma;
import java.util.List;

/**
 *
 * @author Jaime Andres Olarte
 */
public interface PeUsuariosProgramaRemoto {
    
    /**
     * Consulta los usuarios responsables(PeUsuariosPrograma) de un Programa(PePrograma)
     * @param idPrograma
     * @return
     * @throws Exception 
     */
    List<PeUsuariosPrograma> consultarPorPrograma(int idPrograma) throws Exception;
    
    /**
     * Consulta los usuario responsables de un programa que esten activos
     */
    List<PeUsuariosPrograma> consultarPorProgramaActivo(int idPrograma) throws Exception;
    
    /**
     * Inserta un registro de tipo PeUsuariosProgramas
     * @param obj
     * @return
     * @throws Exception 
     */
    int insertar(PeUsuariosPrograma obj) throws Exception;
    
    /**
     * Actualiza un registro de tipo PeUsuariosProgramas
     * @param obj
     * @throws Exception 
     */
    void actualizar(PeUsuariosPrograma obj) throws Exception;
    
    /**
     * 
     * @param id
     * @return
     * @throws Exception 
     */
    PeUsuariosPrograma eliminar(int id) throws Exception;

    public List<PeUsuariosPrograma> consultarTodos() throws Exception;
}
