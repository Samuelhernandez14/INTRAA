/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.saviasaludeps.intrasavia.negocio.dailys;

import com.saviasaludeps.intrasavia.dominio.dailys.DailyTarea;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;

/**
 *
 * @author AYPUERTA03-0347
 */
public interface DailyTareaRemoto {

    /**
     * Consultar de cantidad de registros en una lista
     *
     * @param paramConsulta
     * @return
     * @throws Exception
     */
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception;

    /**
     * Consultar lista de registros
     *
     * @param paramConsulta
     * @return
     * @throws Exception
     */
    public List<DailyTarea> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    

    /**
     * Metodo para consultar un registro por id
     *
     * @param id
     * @return obj (DailyTarea) cargado
     * @throws java.lang.Exception
     */
    DailyTarea consultar(int id) throws Exception;

    /**
     * Metodo para crear un nuevo registro
     *
     * @param obj (DailyTarea)
     * @return (int) del registro generado
     * @throws java.lang.Exception
     */
    int insertar(DailyTarea obj) throws Exception;

    /**
     * Metodo para actualizar la informacion de un registro
     *
     * @param obj (DailyTarea)
     * @throws java.lang.Exception
     */
    void actualizar(DailyTarea obj) throws Exception;

    /**
     * Metodo para eliminar un registro
     *
     * @param id
     * @return (DailyTarea) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    DailyTarea eliminar(int id) throws Exception;

    /**
     * Metodo para marcar una tarea como finalizada
     *
     * @param obj (DailyTarea)
     * @throws java.lang.Exception
     *
     */
    void finalizarTarea (DailyTarea obj) throws Exception;
}
