/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmConciliacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.ReporteConciliacion;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface CmConciliacionRemoto {
    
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
    List<CmConciliacion> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (Personas) cargado
     * @throws java.lang.Exception
     */
    CmConciliacion consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (Personas)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(CmConciliacion obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (Personas)
     * @throws java.lang.Exception
     */
    void actualizar(CmConciliacion obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (Personas) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    CmConciliacion eliminar(int id) throws Exception;
    
    /**
     * Metodo que busca los datos para el reporte de conciliacion
     * @param id
     * @return Lista de datos para generar el reporte
     * @throws Exception 
     */
    List<ReporteConciliacion> reporteConciliacion(int id) throws Exception;
    
    /**
     * Metodo que permite obtener datos de conciliaciones con envio a sap exitoso
     * @param id
     * @return
     * @throws Exception 
     */
    List<ReporteConciliacion> reporteConciliacionEnvioSapExitoso(int id) throws Exception;
    
}
