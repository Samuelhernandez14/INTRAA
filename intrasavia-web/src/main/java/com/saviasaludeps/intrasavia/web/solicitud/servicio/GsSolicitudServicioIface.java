/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.solicitud.servicio;

import com.saviasaludeps.intrasavia.dominio.solicitud.GsMensaje;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsSolicitud;
import com.saviasaludeps.intrasavia.web.solicitud.bean.GsSolicitudBean;
import java.util.List;

/**
 *
 * @author raul-palacios
 */
public interface GsSolicitudServicioIface {
    
    /**
     * 
     * @param bean 
     */
    void Accion(GsSolicitudBean bean);
    
    /**
     * 
     * @param bean 
     */
    void cargaInial(GsSolicitudBean bean);
    
    /**
     * Consultar solicitud por Id
     * @param id
     * @return 
     */
    GsSolicitud consultarSolicitud(int id);
    
    /**
     * Consulta de ñlista de mensajes por tipo y estado
     * @param tipo
     * @param estado
     * @return 
     */
    List<GsMensaje> consultarMenajesPorTipoEstado(int tipo, int estado);
}
