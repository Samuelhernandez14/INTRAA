/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.servicio;

import com.saviasaludeps.intrasavia.web.aseguramiento.bean.PortabilidadBean;

/**
 *
 * @author Jaime Andres Olarte
 */
public interface PortabilidadServicioIface {
    void Accion(PortabilidadBean bean);
    
    /**
     * Cargar lista 
     * @param bean 
     */
    void cargaInial(PortabilidadBean bean);
    
    void listarSedesMunicpio(PortabilidadBean bean, String divipoliMunicipio);
    
    void consultarAfiliado(PortabilidadBean bean);  
}
