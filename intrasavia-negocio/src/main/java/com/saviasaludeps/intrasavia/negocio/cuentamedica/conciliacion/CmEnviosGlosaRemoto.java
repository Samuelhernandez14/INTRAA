/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmRadicado;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmReintento;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionEncabezado;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;

public interface CmEnviosGlosaRemoto {    
    
    int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception;
    
    List<CmGlosaRespuesta> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    CmGlosaRespuesta consultar(int id) throws Exception;
    
    int insertarRadicado(CmRadicado obj) throws Exception;
    
    int insertarEncabezado(CmSincronizacionEncabezado obj) throws Exception;
    
    int insertDetalle(CmSincronizacionDetalle obj) throws Exception;
    
    List<CmGlosaRespuesta> consultarGlosaRespuestasConciliaciones(int cm_conciliaciones_id) throws Exception;
    
    List<CmGlosaRespuesta> consultarGlosaRespuestasFacturas(int cm_facturas_id) throws Exception;
    List<CmReintento> consultarListaReintentos(ParamConsulta paramConsulta) throws Exception;
    
    int consultarCantidadRadicado(ParamConsulta paramConsulta) throws Exception;
    
    List<CmSincronizacionEncabezado> consultarDetalles(int id) throws Exception;
    
}
