/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.servicio;

import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.web.aseguramiento.bean.PortabilidadBean;
import java.util.List;

/**
 *
 * @author Jaime Andres Olarte
 */
public interface PortabilidadServicioIface {
    
    /**
     * Método de acciones central
     * @param bean 
     */
    void Accion(PortabilidadBean bean);
    
    /**
     * Métodopara carhas inicial de variables
     * @param bean 
     */
    void cargaInial(PortabilidadBean bean);
    
    /**
     * Método para consultar lista de sedes por divipoli-Municipio
     * @param divipoliMunicipio 
     * @return  
     * @throws java.lang.Exception  
     */
    List<CntPrestadorSede> listarSedesPorMunicipio(String divipoliMunicipio) throws Exception;
    
    /**
     * Consultya de un afiliado por documento
     * @param tipoDocumento
     * @param numeroDocumento
     * @return
     * @throws Exception 
     */
    AsegAfiliado consultarAfiliado(int tipoDocumento, String numeroDocumento) throws Exception;  
  
    
    /**
     * 
     * @param bean 
     */
    public void reportePortabilidad(PortabilidadBean bean);
}
