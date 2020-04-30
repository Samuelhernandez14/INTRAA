/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegRadicadoNovedades;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegRegistroNovedades;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;

/**
 *
 * @author Jaime Andres Olarte
 */
public interface NovedadAfiliadoRemoto {    
    
    int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception;
    
    List<AsegRegistroNovedades> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    AsegRegistroNovedades consultar(int id) throws Exception;
    
    int insertar(AsegRegistroNovedades obj) throws Exception;
    
    void actualizar(AsegRegistroNovedades obj) throws Exception;
    
    AsegRegistroNovedades eliminar(int id) throws Exception;
    
    /**
     * Función para consultar la lista de RadicadoNovedades asociadas a un afiliado
     * @param id Id del Afiliado
     * @return
     * @throws Exception 
     */
    List<AsegRadicadoNovedades> consultarPorAfiliado(int id)throws Exception;
}
