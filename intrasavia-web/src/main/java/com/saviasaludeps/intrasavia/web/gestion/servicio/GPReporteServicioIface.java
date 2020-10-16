
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.web.gestion.bean.GPReporteBean;
import java.util.List;

public interface GPReporteServicioIface {
    
    void Accion(GPReporteBean bean);
    
    void cargaInial(GPReporteBean bean);
    
    void consultarPorEstado(ParamConsulta paramConsulta);
    
    List<Agrupador> consultarAgrupadoresPorProyecto(Integer proyectoId);
}
