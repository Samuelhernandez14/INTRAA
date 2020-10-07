/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.Reporte;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;

/**
 *
 * @author rpalacic
 */
public interface ReporteCuentasMedicasRemoto {
    
    /**
     * Generar reporte motivos
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    Reporte generarReporteMotivos(ParamConsulta paramConsulta) throws Exception;
    
    /**
     * Generar reporte eps
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    Reporte generarReporteRespuestaDetalles(ParamConsulta paramConsulta) throws Exception;
  
    /**
    * Metodo que permite consultar detalles que no tengan respuesta asociada
    * @param paramConsulta
    * @return
    * @throws Exception 
    */ 
    Reporte generarReporteDetallesSinRespuestas(ParamConsulta paramConsulta) throws Exception;
    /**
     * Metodo que permite consultar todas las 2 respuestas de una factura
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    Reporte generarReporteRespuestasPorDetalle(ParamConsulta paramConsulta) throws Exception;
    
    
}
