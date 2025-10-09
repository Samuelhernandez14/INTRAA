/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.saviasaludeps.intrasavia.negocio.dailys;

import com.saviasaludeps.intrasavia.dominio.dailys.DailyDia;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;

/**
 *
 * @author AYPUERTA03-0347
 */
public interface DailyDiaRemoto {

    /**
     * Consultar cantidad de registros en una lista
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
    List<DailyDia> consultarLista(ParamConsulta paramConsulta) throws Exception;

    /**
     * Consultar
     *
     * @param id
     * @return
     * @throws Exception
     */
    DailyDia consultar(int id) throws Exception;

    /**
     * Metodo para crear un nuevo registro
     *
     * @param obj (DailyDia)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(DailyDia obj) throws Exception;

    /**
     * Metodo para actualizar la informacion de un registro
     *
     * @param obj (DailyDia)
     * @throws java.lang.Exception
     */
    void actualizar(DailyDia obj) throws Exception;

    /**
     * Metodo para eliminar un registro
     *
     * @param id
     * @return (DailyDia) la persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    DailyDia eliminar(int id) throws Exception;

    int consultarCantidadPorDaily(int dailyId) throws Exception;

    List<DailyDia> consultarListaPorDaily(int dailyId, int primerRegistro, int registrosPagina) throws Exception;

}
