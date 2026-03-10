/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.saviasaludeps.intrasavia.negocio.dailys;

import com.saviasaludeps.intrasavia.dominio.dailys.DailyTareaHistorico;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;

/**
 *
 * @author AYPUERTA03-0347
 */
public interface DailyTareaHistoricoRemoto {

    /**
     * Consultar la cantidad de historicos en una lista por el id de la tarea 
     * @param paramConsulta
     * @return
     * @throws Exception
     */
    int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Consultar lista de historicos de una tarea
     * 
     * @param paramConsulta
     * @return
     * @throws Exception
     */
    List<DailyTareaHistorico> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
   /**
    * Metodo para crear un nuevo histtorico
    * @param obj (DailyTareaHistorico)
     * @return 
    * @throws java.lang.Exception
    */
    int insertar(DailyTareaHistorico obj) throws Exception;
}
