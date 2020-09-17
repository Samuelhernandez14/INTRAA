/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.administracion;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.MaestroAccion;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface MaestroRemoto {

    /**
     *
     * @param paramConsulta
     * @return
     * @throws Exception
     */
    int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception;

    /**
     *
     * @param paramConsulta
     * @return
     * @throws Exception
     */
    List<Maestro> consultarLista(ParamConsulta paramConsulta) throws Exception;

    /**
     * Método para consultar un maestro por ID
     *
     * @param id
     * @return
     * @throws java.lang.Exception
     */
    Maestro consultar(int id) throws Exception;

    /**
     * Método para crear un nuev maestro
     *
     * @param obj (Maestros)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(Maestro obj) throws Exception;

    /**
     * Método para actualizar la información de un maestro
     *
     * @param obj (Maestros)
     * @throws java.lang.Exception
     */
    void actualizar(Maestro obj) throws Exception;

    /**
     * Método para eliminar un maestro
     *
     * @param id
     * @return (Maestro) objeto eliminado
     * @throws java.lang.Exception
     */
    Maestro eliminar(int id) throws Exception;

    /**
     * Método para consultar los maestros activos por tipo
     *
     * @param _tipo
     * @return
     * @throws Exception
     */
    List<Maestro> consultarPorTipo(String _tipo) throws Exception;

    /**
     * Método para consultar los maestros activos por tipo
     *
     * @param _tipo
     * @return (HashMap<Integer, Maestro>) Hash con los maestros cargados
     * @throws Exception
     */
    HashMap<Integer, Maestro> consultarHashPorTipo(String _tipo) throws Exception;

    /**
     *
     * @param tipo
     * @return
     * @throws Exception
     */
    HashMap<String, Maestro> consultarHashPorTipoValor(String tipo) throws Exception;

    /**
     * Consultar Acciones de Maestros por Tipo
     *
     * @param tipo
     * @return
     * @throws Exception
     */
    List<MaestroAccion> consultarAcciones(String tipo) throws Exception;

    /**
     * Consultar todos los Maestros
     *
     * @return
     * @throws Exception
     */
    HashMap<Integer, Maestro> consultarHash() throws Exception;

    /**
     * Consultar maestros para módulo de Anexos
     *
     * @return
     * @throws Exception
     */
    HashMap<Integer, Maestro> consultarAnexosHash() throws Exception;

    /**
     * Consultar todos los maetsros
     *
     * @return
     * @throws Exception
     */
    List<Maestro> consultarLista() throws Exception;

    /**
     * Consultar maestro por valor
     *
     * @param valor
     * @return
     * @throws Exception
     */
    public Maestro consultarPorValor(String valor) throws Exception;

    /**
     * Consultar maestro por valor
     *
     * @param valor
     * @param tipoDocumento
     * @return
     * @throws Exception
     */
    public Maestro consultarPorValorTipo(String valor, String tipo) throws Exception;

}
