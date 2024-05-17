
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.web.gestion.bean.GPReporteBean;

public interface GPReporteServicioIface {
    
    void listar(GPReporteBean bean);
    
    void cargaInial(GPReporteBean bean);
    
}
