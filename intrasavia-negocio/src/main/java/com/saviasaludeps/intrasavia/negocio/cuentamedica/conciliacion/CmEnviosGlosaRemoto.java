/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmReintento;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;

public interface CmEnviosGlosaRemoto {
    
    List<CmReintento> consultarListaReintentos(ParamConsulta paramConsulta) throws Exception;
    
}
