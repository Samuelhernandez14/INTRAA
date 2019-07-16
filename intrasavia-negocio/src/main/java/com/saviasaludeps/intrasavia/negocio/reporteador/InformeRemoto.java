/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.reporteador;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.reporteador.Campo;
import com.saviasaludeps.intrasavia.dominio.reporteador.Informe;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface InformeRemoto {
    
//    /**
//     * Método para consultar todos los registros
//     * @return 
//     * @throws java.lang.Exception 
//     */
//    List<Informe> consultarTodos() throws Exception;
    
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
    List<Informe> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (Informes) cargado
     * @throws java.lang.Exception
     */
    Informe consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (Informes)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(Informe obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (Informes)
     * @throws java.lang.Exception
     */
    void actualizar(Informe obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (Informes) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    Informe eliminar(int id) throws Exception;
    
    /**
     * Consultar todas las Informes
     * @param empresaId
     * @return
     * @throws Exception 
     */
    List<Informe> consultarTodas(int empresaId) throws Exception;
    
    /**
     * Método para consultar lista de campos por informe
     * @param informeId
     * @return
     * @throws Exception 
     */
    List<Campo> consultarListaCampos(int informeId) throws Exception;
    
    /**
     * 
     * @param lista
     * @throws Exception 
     */
    void campoActualizacionMasiva(List<Campo> lista) throws Exception;
    
    /**
     * 
     * @param obj
     * @return
     * @throws Exception 
     */
    int campoInsertar(Campo obj) throws Exception;
    
    /**
     * 
     * @param obj
     * @throws Exception 
     */
    void campoActualizar(Campo obj) throws Exception;
    
    /**
     * 
     * @param id
     * @return
     * @throws Exception 
     */
    Campo campoEliminar(int id) throws Exception;
    
    
    
}
