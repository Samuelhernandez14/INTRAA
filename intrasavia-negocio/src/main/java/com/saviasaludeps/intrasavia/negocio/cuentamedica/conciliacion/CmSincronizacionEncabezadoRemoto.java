/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionEncabezado;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;

/**
 *
 * @author yjimenez
 */
public interface CmSincronizacionEncabezadoRemoto {

    /**
     * Método para consultar un registro por ID
     *
     * @param id
     * @return (CmSincronizacionEncabezado) cargado
     * @throws java.lang.Exception
     */
    CmSincronizacionEncabezado consultar(int id) throws Exception;

    /**
     * Método para crear una nuevo registro
     *
     * @param obj (CmSincronizacionEncabezado)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(CmSincronizacionEncabezado obj) throws Exception;

    /**
     * Método para actualizar la información de un registro
     *
     * @param obj (CmSincronizacionEncabezado)
     * @throws java.lang.Exception
     */
    void actualizar(CmSincronizacionEncabezado obj) throws Exception;

    /**
     * Método para eliminar un registro
     *
     * @param id
     * @return (CmSincronizacionEncabezado) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    CmSincronizacionEncabezado eliminar(int id) throws Exception;

    /**
     * Método para consultar CmSincronizacionEncabezado por id
     *
     * @param id
     * @return
     * @throws Exception
     */
    List<CmSincronizacionEncabezado> consultarDetalles(int id) throws Exception;

    /**
     * Método para consultar CmSincronizacionEncabezado por id
     *
     * @param nitProveedor
     * @param numeroDocumento
     * @return
     * @throws Exception
     */
    CmSincronizacionEncabezado consultarEnacabezadoNitNumeroDocumento(String nitProveedor, String numeroDocumento) throws Exception;

    /**
     * Metodo que consulta cantidad de items encontrados en parametro de consulta.
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception;

    /**
     * Metodo que permite consultar encabezados segun criterio busqueda.
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    List<CmSincronizacionEncabezado> consultarLista(ParamConsulta paramConsulta) throws Exception;

}
