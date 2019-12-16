/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.CrContactoDatoClinico;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public interface CentroReguladorRemoto {

    /**
     * Consulta de cantidad de registros en una lista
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
    List<CrContactoDatoClinico> consultarLista(ParamConsulta paramConsulta) throws Exception;

    /**
     * Método para consultar un registro por ID
     *
     * @param id
     * @return (ReConciliacionRecobros) cargado
     * @throws java.lang.Exception
     */
    CrContactoDatoClinico consultar(int id) throws Exception;

    /**
     * Método para crear una nuevo registro
     *
     * @param obj (ReConciliacionRecobros)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(CrContactoDatoClinico obj) throws Exception;

    /**
     * Método para actualizar la información de un registro
     *
     * @param obj (CrDatoClinicos)
     * @throws java.lang.Exception
     */
    void actualizar(CrContactoDatoClinico obj) throws Exception;

    /**
     * Método para eliminar un registro
     *
     * @param id
     * @return (CrDatoClinicos) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    CrContactoDatoClinico eliminar(int id) throws Exception;

    /**
     * Consultar todas las CrDatoClinicos
     *
     * @param empresaId
     * @return
     * @throws Exception
     */
    List<CrContactoDatoClinico> consultarTodos(int empresaId) throws Exception;

    /**
     * Valida si el valor del filtro de la conciliación es una conciliación en
     * la base de datos.
     *
     * @param paramConsulta
     * @return
     * @throws Exception
     */
    boolean filtoXconciliacion(ParamConsulta paramConsulta) throws Exception;

    /**
     * Generar Excel en backend
     *
     * @param paramConsulta
     * @throws Exception
     */
    void extracion(ParamConsulta paramConsulta) throws Exception;
}
