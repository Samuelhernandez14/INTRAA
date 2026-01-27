/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.saviasaludeps.intrasavia.negocio.dailys;

import com.saviasaludeps.intrasavia.dominio.dailys.DailyRegistro;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;

/**
 *
 * @author AYPUERTA03-0347
 */
public interface DailyRegistroRemoto {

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
    List<DailyRegistro> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Consultar cantidad de registros en total
     * @param paramConsulta 
     * @return 
     * @throws Exception
     */
    int consultarCantidadListaTodos(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Consultar lista de registros en total
     * @param paramConsulta
     * @return 
     * @throws Exception
     */
    List<DailyRegistro> consultarListaTodos(ParamConsulta paramConsulta) throws Exception;

    /**
     * Consultar
     *
     * @param id
     * @return
     * @throws Exception
     */
    DailyRegistro consultar(int id) throws Exception;

    /**
     * Método para crear una nuevo registro
     *
     * @param obj (DailyRegistro)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(DailyRegistro obj) throws Exception;

    /**
     * Método para actualizar la información de un registro
     *
     * @param obj (DailyRegistro)
     * @throws java.lang.Exception
     */
    void actualizar(DailyRegistro obj) throws Exception;

    /**
     * Metodo para eliminar un registro
     *
     * @param id
     * @return (DailyRegistro) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    DailyRegistro eliminar(int id) throws Exception;
}
