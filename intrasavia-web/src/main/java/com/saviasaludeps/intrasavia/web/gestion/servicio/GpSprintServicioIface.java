/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.web.gestion.bean.GpSprintBean;

/**
 *
 * @author sgiraldov
 */
public interface GpSprintServicioIface {
    
    void Accion(GpSprintBean bean);
    
    /**
     * Cargar lista de sprint
     * @param bean 
     */
    void cargaInial(GpSprintBean bean);
    
    /**
     * Lista las solicitudes
     * @param bean 
     */
    void listarSolicitudes(GpSprintBean bean);
    
    /**
     * Elimina la solicitud
     * @param bean 
     */
    void eliminarSolicitud(GpSprintBean bean);
    
}
