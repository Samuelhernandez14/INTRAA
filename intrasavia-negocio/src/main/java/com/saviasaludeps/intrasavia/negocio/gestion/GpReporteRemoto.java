package com.saviasaludeps.intrasavia.negocio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.GpReporteTarea;

import java.util.List;


public interface GpReporteRemoto {
    
    /**
     * Consultar tareas vencidas sin terminar
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    List<GpReporteTarea> consultarTareasVencidasSinTerminar(ParamConsulta paramConsulta) throws Exception;
    
    List<GpReporteTarea> consultarTareasFinalizadas(ParamConsulta paramConsulta) throws Exception;
    
    List<GpReporteTarea> consultarTareasPendientes(ParamConsulta paramConsulta) throws Exception;
    
}
