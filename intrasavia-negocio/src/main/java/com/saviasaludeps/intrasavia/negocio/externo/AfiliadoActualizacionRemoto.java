/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.externo;

import com.saviasaludeps.intrasavia.dominio.externo.AfiliadoActualizacion;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;

/**
 *
 * @author admin
 */
public interface AfiliadoActualizacionRemoto {
    
    /**
     * Método para crear una nuevo registro
     * @param afiliado
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(AfiliadoActualizacion afiliado) throws Exception;

    public List<AfiliadoActualizacion> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
   
    
}
