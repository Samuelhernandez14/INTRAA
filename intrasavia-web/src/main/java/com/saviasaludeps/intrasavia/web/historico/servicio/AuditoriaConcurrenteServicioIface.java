/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;
import com.saviasaludeps.intrasavia.web.historico.bean.AuditoriaConcurrenteBean;

/**
 *
 * @author Fabian Coronel
 */
public interface AuditoriaConcurrenteServicioIface {
    
    void Accion(AuditoriaConcurrenteBean bean);
    
    /**
     * Cargar lista 
     * @param bean 
     */
    void cargaInial(AuditoriaConcurrenteBean bean);
    
}
