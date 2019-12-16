/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.recobrostutelas;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.recobrostutela.RecobroTutela;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface RecobroTutelaRemoto {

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
    List<RecobroTutela> consultarLista(ParamConsulta paramConsulta) throws Exception;

    /**
     * Método para consultar un usuario por ID
     *
     * @param id
     * @return (RecobroTutelas) cargado
     * @throws java.lang.Exception
     */
    RecobroTutela consultar(int id) throws Exception;

    /**
     * Método para crear una nueva Empresa
     *
     * @param per (RecobroTutelas)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(RecobroTutela rol) throws Exception;

    /**
     * Método para actualizar la información de una Empresa
     *
     * @param per (RecobroTutelas)
     * @throws java.lang.Exception
     */
    void actualizar(RecobroTutela per) throws Exception;

    /**
     * Método para eliminar un usuario
     *
     * @param id
     * @return (RecobroTutelas) Objetop eliminado
     * @throws java.lang.Exception
     */
    RecobroTutela eliminar(int id) throws Exception;

    /**
     * Consultar usuario por nombre de usuario
     *
     * @param usuario
     * @return
     * @throws Exception
     */
    RecobroTutela consultarPorRecobroTutela(String rol) throws Exception;

    /**
     *
     * @param empresaId
     * @return
     * @throws Exception
     */
    HashMap<Integer, RecobroTutela> consultarHashTodos(int empresaId) throws Exception;

    /**
     * Método para consultar todos los registros
     *
     * @return
     * @throws java.lang.Exception
     */
    List<RecobroTutela> consultarTodos() throws Exception;
}
