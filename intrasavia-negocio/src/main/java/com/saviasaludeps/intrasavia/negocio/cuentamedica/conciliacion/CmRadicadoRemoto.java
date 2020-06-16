/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmRadicado;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;

/**
 *
 * @author yjimenez
 */
public interface CmRadicadoRemoto {

    /**
     * Método para consultar un registro por ID
     *
     * @param id
     * @return (CmRadicado) cargado
     * @throws java.lang.Exception
     */
    CmRadicado consultar(int id) throws Exception;

    /**
     * Método para crear una nuevo registro
     *
     * @param obj (CmRadicado)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(CmRadicado obj) throws Exception;

    /**
     * Método para actualizar la información de un registro
     *
     * @param obj (CmRadicado)
     * @throws java.lang.Exception
     */
    void actualizar(CmRadicado obj) throws Exception;

    /**
     * Método para eliminar un registro
     *
     * @param id
     * @return (CmRadicado) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    CmRadicado eliminar(int id) throws Exception;
    
    /**
     * Consulta la cantidad de CmRadicados 
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    int consultarCantidadRadicado(ParamConsulta paramConsulta) throws Exception;

}
