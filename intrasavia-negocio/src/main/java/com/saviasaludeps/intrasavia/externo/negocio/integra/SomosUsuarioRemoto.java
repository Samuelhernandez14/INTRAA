/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.externo.negocio.integra;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.interno.SomosAcceso;
import com.saviasaludeps.intrasavia.dominio.interno.SomosOperacion;
import com.saviasaludeps.intrasavia.dominio.interno.SomosUsuario;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface SomosUsuarioRemoto {
    
    int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception;
    
    List<SomosUsuario> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    SomosUsuario consultar(int id) throws Exception;
    
    List<SomosOperacion> consultarOperaciones(int usuarioId) throws Exception;
    
    List<SomosAcceso> consultarAccesos(int usuarioId) throws Exception;
    
    List<String> consultarTiposUsuario() throws Exception;
    
    List<String> consultarTiposDocumeto() throws Exception;
    
}
