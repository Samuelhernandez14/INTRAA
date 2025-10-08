/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.saviasaludeps.intrasavia.negocio.dailys;

import com.saviasaludeps.intrasavia.dominio.dailys.DailyDailys;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;

/**
 *
 * @author AYPUERTA03-0347
 */
public interface DailyDailyRemoto {

    /**
     * Consultar de cantidad de registros en una lista
     *
     * @param paramConsulta
     * @return
     * @throws Exception
     */
    int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception;

    /**
     * Consultar lista de registros
     *
     * @param paramConsulta
     * @return
     * @throws Exception
     */
    List<DailyDailys> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    
    /**
     * Consultar
     *
     * @param id
     * @return
     * @throws Exception
     */
    DailyDailys consultar(int id) throws Exception;

    /**
     * Método para crear una nuevo registro
     *
     * @param obj (DailyDailys)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(DailyDailys obj) throws Exception;

    /**
     * Método para actualizar la información de un registro
     *
     * @param obj (DailyDailys)
     * @throws java.lang.Exception
     */
    void actualizar(DailyDailys obj) throws Exception;

    /**
     * Metodo para eliminar un registro
     *
     * @param id
     * @return (DailyDailys) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    DailyDailys eliminar(int id) throws Exception;
}
