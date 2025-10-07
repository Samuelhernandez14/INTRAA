/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.servicios.dailys;

import com.saviasaludeps.intrasavia.dominio.dailys.DailyDaily;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author AYPUERTA03-0347
 */
@Local
public interface DailyDailyLocal {
    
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
    List<DailyDaily> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Consultar
     *
     * @param id
     * @return
     * @throws Exception
     */
    DailyDaily consultar(int id) throws Exception;

    /**
     * Método para crear una nuevo registro
     *
     * @param obj (DailyDaily)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(DailyDaily obj) throws Exception;

    /**
     * Método para actualizar la información de un registro
     *
     * @param obj (DailyDaily)
     * @throws java.lang.Exception
     */
    void actualizar(DailyDaily obj) throws Exception;

    /**
     * Metodo para eliminar un registro
     *
     * @param id
     * @return (DailyDaily) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    DailyDaily eliminar(int id) throws Exception;
}
