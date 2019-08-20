/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;
import com.saviasaludeps.intrasavia.web.historico.bean.CuentasMedicasBean;

/**
 *
 * @author Fabian Coronel
 */
public interface CuentasMedicasServicioIface {
    
     void Accion(CuentasMedicasBean bean);
    
    /**
     * Cargar lista de Zonas
     * @param bean 
     */
    void cargaInial(CuentasMedicasBean bean);
    
}
