
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.web.gestion.bean.GPReporteBean;

public interface GPReporteServicioIface {
    void Accion(GPReporteBean bean);
    void cargaInial(GPReporteBean bean);
    void consultarPorEstado(ParamConsulta paramConsulta);
}
