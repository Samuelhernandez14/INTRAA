package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.web.gestion.bean.ActaAceptacionBean;

/**
 * Interface del servicio web para Actas de Aceptación.
 * Sigue el mismo patrón que los demás servicios del sistema.
 *
 * @author shernanb
 */
public interface ActaAceptacionServicioIface {

    /** Despacha la acción según bean.getAccion() */
    void Accion(ActaAceptacionBean bean);

    /** Carga inicial de combos (usuarios, sprints, personas) */
    void cargaInicial(ActaAceptacionBean bean);

    /**
     * Carga la lista de solicitudes disponibles para el diálogo de selección múltiple.
     * Aplica filtros de sprint / sistema si están seteados en el bean.
     */
    void cargarSolicitudesGestion(ActaAceptacionBean bean);
}