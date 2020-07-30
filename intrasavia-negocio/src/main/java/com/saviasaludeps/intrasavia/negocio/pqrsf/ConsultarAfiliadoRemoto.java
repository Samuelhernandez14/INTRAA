/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.pqrsf;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.pqrsf.Afiliado;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface ConsultarAfiliadoRemoto {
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
    List<Afiliado> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
}
