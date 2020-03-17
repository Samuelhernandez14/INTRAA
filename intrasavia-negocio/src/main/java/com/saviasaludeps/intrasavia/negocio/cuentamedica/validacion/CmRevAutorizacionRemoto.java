/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.cuentamedica.validacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.validacion.CmRevAutorizacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.validacion.CmRevEntrega;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface CmRevAutorizacionRemoto {
    
    /**
     * Consulta de cantidad de registros en una lista
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Consultar lista de registros
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    List<CmRevAutorizacion> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (Ordenes) cargado
     * @throws java.lang.Exception
     */
    CmRevAutorizacion consultar(int id) throws Exception;
    
    /**
     * 
     * @param obj
     * @param objEntrega
     * @throws Exception 
     */
    void actualizarEntrega(CmRevAutorizacion obj, CmRevEntrega objEntrega) throws Exception;
    
    /**
     * Método para actualizar la entrega y el estado de la Autorizacion
     * @param obj
     * @throws Exception 
     */
    void borrarUltimaEntrega(CmRevAutorizacion obj) throws Exception;
    
}
