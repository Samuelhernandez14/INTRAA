package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.web.gestion.bean.ActaAceptacionBean;

/**
 * Interface del servicio web para Actas de Aceptación.
 * Sigue el mismo patrón que OrdenServicioIface.
 *
 * @author shernanb
 */
public interface ActaAceptacionServicioIface {
    void Accion(ActaAceptacionBean bean);
    void cargaInicial(ActaAceptacionBean bean);
    void cargarSolicitudesGestion(ActaAceptacionBean bean);
}