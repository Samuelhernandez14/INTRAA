/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.administracion;

import com.saviasaludeps.intrasavia.dominio.administracion.MaestroRelacion;
import java.util.List;

/**
 *
 * @author sgiraldov
 */
public interface MaestroRelacionRemoto {
    
    /**
     * Método para crear una nueva Relacion entre tablas tipomaestro
     *
     * @param obj (MaestroTipoRelaciones)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(MaestroRelacion obj) throws Exception;
    
    /**
     * Método para consultar los registros activos
     * @param id
     * @return
     * @throws Exception
     */
    List<MaestroRelacion> consultarPadresPorIdMaestroHijo(int id)throws Exception;
    
    /**
     * Método para eliminar un MaestroTipoRelacion
     * @param id
     * @return (Empresa) objeto eliminado
     * @throws java.lang.Exception
     */
    MaestroRelacion eliminar(int id)throws Exception;
    
}
