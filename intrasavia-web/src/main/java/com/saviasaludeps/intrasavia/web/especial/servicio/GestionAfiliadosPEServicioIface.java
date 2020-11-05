/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.especial.servicio;

import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.web.especial.bean.GestionAfiliadosPEBean;

/**
 *
 * @author Jaime Andres Olarte
 */
public interface GestionAfiliadosPEServicioIface {
    
    
    /**
     * Método de acciones central
     * @param bean 
     */
    void Accion(GestionAfiliadosPEBean bean);
    
    /**
     * Método para cargar inicial del Bean
     * @param bean
     */
    void cargaInicial(GestionAfiliadosPEBean bean);
    
    AsegAfiliado consultarAfiliado(GestionAfiliadosPEBean bean) throws Exception;
}
