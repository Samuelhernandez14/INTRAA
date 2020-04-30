/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegEncuestaPreguntas;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegTabulacionEncuestas;
import java.util.List;

/**
 *
 * @author Jose Perez Hernandez
 */
public interface EncuestaRemoto {
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (AsegTabulacionEncuestas) cargado
     * @throws java.lang.Exception
     */
    AsegTabulacionEncuestas consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (AsegTabulacionEncuestas)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(AsegTabulacionEncuestas obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (AsegTabulacionEncuestas)
     * @throws java.lang.Exception
     */
    void actualizar(AsegTabulacionEncuestas obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (AsegTabulacionEncuestas) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    AsegTabulacionEncuestas eliminar(int id) throws Exception;
    
    /**
     * Consultar todos las Traslados
     * @param empresaId
     * @return
     * @throws Exception 
     */
    List<AsegTabulacionEncuestas> consultarTodos() throws Exception;
    
    /**
     * consultar preguntas de la encuesta de afiliación
     * @return
     * @throws Exception 
     */
    public List<AsegEncuestaPreguntas> consultarPreguntasEncuesta() throws Exception;
    
    /**
     * 
     * @param id
     * @return
     * @throws Exception 
     */
    public List<AsegTabulacionEncuestas> consultarPorAfiliado(int id) throws Exception;
    
}
