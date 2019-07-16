/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.generador;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.reporteador.Informe;

/**
 *
 * @author rpalacic
 */
public interface GeneradorRemoto {
    
    /**
     * Generar reportes periodicos
     * @param informe
     * @param paramConsulta
     * @throws Exception 
     */
    void generarConsulta(Informe informe, ParamConsulta paramConsulta) throws Exception;
    
}
