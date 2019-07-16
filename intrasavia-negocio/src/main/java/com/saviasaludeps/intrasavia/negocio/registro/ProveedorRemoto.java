/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.registro;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface ProveedorRemoto {
    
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
    List<Proveedor> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (Proveedores) cargado
     * @throws java.lang.Exception
     */
    Proveedor consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (Proveedores)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(Proveedor obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (Proveedores)
     * @throws java.lang.Exception
     */
    void actualizar(Proveedor obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (Proveedores) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    Proveedor eliminar(int id) throws Exception;
    
    /**
     * Consultar todas las Proveedores
     * @param empresaId
     * @return
     * @throws Exception 
     */
    List<Proveedor> consultarTodas(int empresaId) throws Exception;
    
}
