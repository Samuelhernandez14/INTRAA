package com.saviasaludeps.intrasavia.negocio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.GpReporteActividad;
import com.saviasaludeps.intrasavia.dominio.gestion.GpReporteTarea;

import java.util.List;


public interface GpReporteRemoto {
    
    /**
     * Consultar tareas por estado
     * @param paramConsulta
     * ParametroConsulta1 int[] estados tarea
     * ParametroConsulta2 Date fecha inicio
     * ParametroConsulta3 Date fecha fin
     * ParametroConsulta4 int[] estados proyecto
     * ParametroConsulta5 int Proyecto
     * ParametroConsulta6 int Carpeta
     * ParametroConsulta7 int Asignado
     * ParametroConsulta8 int Sede
     * ParametroConsulta9 int Area
     * @return
     * @throws Exception 
     */
    List<GpReporteTarea> consultarTareasVencidasSinTerminar(int empresaId, int tipo, ParamConsulta paramConsulta) throws Exception;
    
    List<GpReporteTarea> consultarTareasFinalizadas(int empresaId, int tipo, ParamConsulta paramConsulta) throws Exception;
    
    List<GpReporteTarea> consultarTareasPendientes(int empresaId, int tipo, ParamConsulta paramConsulta) throws Exception;
    
    List<GpReporteActividad> consultarActividades(int empresaId, int tipo, ParamConsulta paramConsulta) throws Exception;
    
}
