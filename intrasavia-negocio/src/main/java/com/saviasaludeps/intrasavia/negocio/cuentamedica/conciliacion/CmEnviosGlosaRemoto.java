/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmRadicado;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionEncabezado;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;

public interface CmEnviosGlosaRemoto {    
    
    int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception;
    
    List<CmGlosaRespuesta> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    CmGlosaRespuesta consultar(int id) throws Exception;
    
    int insertarRadicado(CmRadicado obj) throws Exception;
    
    int insertarEncabezado(CmSincronizacionEncabezado obj) throws Exception;
    
}
