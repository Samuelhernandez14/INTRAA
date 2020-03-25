/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.solicitud;

import com.saviasaludeps.intrasavia.dominio.solicitud.GsNotificacion;

/**
 *
 * @author Jaime Andres Olarte
 */
public interface GsNotificacionLocal {
    
    int insertar(GsNotificacion notificacion) throws Exception;
    
    void actualizar(GsNotificacion obj) throws Exception;
    
    GsNotificacion eliminar(int id) throws Exception;
}
