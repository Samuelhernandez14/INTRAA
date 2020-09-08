/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmFactura;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;
import java.util.Map;

/**
 *
 * @author rpalacic
 */
public interface CmFacturaRemoto {
    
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
    List<CmFactura> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (Personas) cargado
     * @throws java.lang.Exception
     */
    CmFactura consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (Personas)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(CmFactura obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (Personas)
     * @throws java.lang.Exception
     */
    void actualizar(CmFactura obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (Personas) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    CmFactura eliminar(int id) throws Exception;
    
    /**
     * Metodo que permite actualizar el estado de asignacion de quien esta utilizando la plantilla
     * @param paramConsulta
     * @throws Exception 
     */
    public void actualizarEstadoGestion(ParamConsulta paramConsulta) throws Exception ;

    /**
     * Metodo que trae las facturas que estan bloquedas , de un grupo dado.
     * @param paramConsulta param 1 id de facturas, param 2 usuario actual
     * @return
     * @throws Exception 
     */
    public String consultarFacturasBloquedas(ParamConsulta paramConsulta) throws Exception;

    /**
     * Metodo que permite consultar las Ips de una factura dado un nit o descripcion 
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    public Map<String, String> consultarIps(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Metodo que permite obtener facturas 
     * @param paramConsulta por id radicado
     * @return
     * @throws Exception 
     */
    public List<CmFactura> consultarPorRadicado(ParamConsulta paramConsulta) throws Exception ;
    /**
     * Metodo que permite obtener las facturas en forma de mapa 
     * @param paramConsulta por id radicado
     * @return
     * @throws java.lang.Exception 
     */
    public Map<String, CmFactura> hashCosultarPorRadicado(ParamConsulta paramConsulta) throws java.lang.Exception;
    
    /**
     * metodo que permite realizar historial de proceso a una factura
     * @param paramConsulta
     * @throws Exception 
     */
    public void actualizarHistorialProcesoFactura(ParamConsulta paramConsulta) throws Exception;
    
}
