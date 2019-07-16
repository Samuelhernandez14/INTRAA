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
public interface VisualizacionRemoto {
    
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
     * 
     * @param informeId
     * @return
     * @throws Exception 
     */
    List<Campo> consultarListaCampos(int informeId) throws Exception;
    
}
