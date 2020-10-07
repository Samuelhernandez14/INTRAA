package com.saviasaludeps.intrasavia.negocio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Adjunto;
import com.saviasaludeps.intrasavia.dominio.gestion.GpReporteTareaVencidasSinTerminar;

import java.util.List;


public interface GpReporteRemoto {
    
    /**
     * Consultar tareas vencidas sin terminar
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    List<GpReporteTareaVencidasSinTerminar> consultarTareasVencidasSinTerminar(ParamConsulta paramConsulta) throws Exception;
    
}
