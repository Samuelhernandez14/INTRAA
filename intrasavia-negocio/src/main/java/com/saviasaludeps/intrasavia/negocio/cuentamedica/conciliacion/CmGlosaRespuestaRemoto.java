/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.ReporteRespuestaGlosa;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public interface CmGlosaRespuestaRemoto {
    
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
    List<CmGlosaRespuesta> consultarLista(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Método para consultar un registro por ID
     * @param id
     * @return (Personas) cargado
     * @throws java.lang.Exception
     */
    CmGlosaRespuesta consultar(int id) throws Exception;
    
    /**
     * Método para crear una nuevo registro
     * @param obj (Personas)
     * @return (int) id del registro generado
     * @throws java.lang.Exception
     */
    int insertar(CmGlosaRespuesta obj) throws Exception;
    
    /**
     * Método para actualizar la información de un registro
     * @param obj (Personas)
     * @throws java.lang.Exception
     */
    void actualizar(CmGlosaRespuesta obj) throws Exception;
    
    /**
     * Método para eliminar un registro
     * @param id
     * @return (Personas) La persistencia del objeto eliminado
     * @throws java.lang.Exception
     */
    CmGlosaRespuesta eliminar(int id) throws Exception;
    
    /**
     * Saca el reporte de respuesta glosa
     * @param id
     * @return 
     */
    List<ReporteRespuestaGlosa> reporteRespuestaGlosa(int id);
    
    List<CmGlosaRespuesta> consultarXCmConciliacionesId(int cm_conciliaciones_id) throws Exception;
    
    List<CmGlosaRespuesta> consultarXCmFacturasId(int cm_facturas_id, int tipoRespuesta) throws Exception;
    
    List<CmGlosaRespuesta> consultarXCmGlosaRta(int cm_glosa_respuestas_id) throws Exception;
    /**
     * Metodo que permite consultar la cantidad de respuestas por conciliacion.
     * @param cm_conciliaciones_id
     * @return
     * @throws Exception 
     */
    int consultarCantidadPorConciliacion(int cm_conciliaciones_id) throws Exception;

    /**
     * Metodo que permite generar un reporte con los items enviados a sap
     * @param idGlosa
     * @return 
     */
    int verificacionEnvioSapExitoso(int idGlosa);
}
