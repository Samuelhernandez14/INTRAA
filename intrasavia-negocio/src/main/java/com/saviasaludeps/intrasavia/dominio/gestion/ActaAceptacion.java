/*
 * Módulo: Gestión de Proyectos - Actas de Aceptación
 */
package com.saviasaludeps.intrasavia.dominio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;
import java.util.List;

/**
 * Clase de dominio para Actas de Aceptación.
 * Corresponde a la entidad GpActaAceptacion.
 *
 * @author shernanb
 */
public class ActaAceptacion extends Auditoria {

    private Integer id;
    private String asunto;
    private Integer actaNumero;
    private String lugar;
    private Date fechaReunion;
    private Date fechaCumplimiento;

    // Gestión: estado, observación y seguimiento
    private Integer maeEstado;      // 1=Pendiente 2=En revisión 3=Aprobada 4=Rechazada 5=Cerrada
    private String maeEstadoValor;  // Etiqueta calculada (para la vista)
    private String observacion;
    private Date fechaSeguimiento;
    private List<Solicitud> solicitudesHU;

    // Relaciones
    private Integer gnUsuariosId;
    private String gnUsuariosNombre;

    private Integer gpSolicitudesId;
    private String gpSolicitudesNombre;

    private Integer gpSprintsId;
    private String gpSprintsNombre;

    private Integer intPersonasId;
    private String intPersonasNombreCompleto;
    

    // Reporte PDF
    private ActaAceptacionReporte reporte;

    public ActaAceptacion() {}

    public ActaAceptacion(Integer id) { this.id = id; }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getAsunto() { return asunto; }
    public void setAsunto(String asunto) { this.asunto = asunto; }

    public Integer getActaNumero() { return actaNumero; }
    public void setActaNumero(Integer actaNumero) { this.actaNumero = actaNumero; }

    public String getLugar() { return lugar; }
    public void setLugar(String lugar) { this.lugar = lugar; }

    public Date getFechaReunion() { return fechaReunion; }
    public void setFechaReunion(Date fechaReunion) { this.fechaReunion = fechaReunion; }

    public Date getFechaCumplimiento() { return fechaCumplimiento; }
    public void setFechaCumplimiento(Date fechaCumplimiento) { this.fechaCumplimiento = fechaCumplimiento; }

    public Integer getMaeEstado() { return maeEstado; }
    public void setMaeEstado(Integer maeEstado) {
        this.maeEstado = maeEstado;
        switch (maeEstado != null ? maeEstado : 0) {
            case 1: this.maeEstadoValor = "Pendiente";   break;
            case 2: this.maeEstadoValor = "En revisión"; break;
            case 3: this.maeEstadoValor = "Aprobada";    break;
            case 4: this.maeEstadoValor = "Rechazada";   break;
            case 5: this.maeEstadoValor = "Cerrada";     break;
            default: this.maeEstadoValor = "";
        }
    }

    public String getMaeEstadoValor() { return maeEstadoValor; }
    public void setMaeEstadoValor(String maeEstadoValor) { this.maeEstadoValor = maeEstadoValor; }

    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }

    public Date getFechaSeguimiento() { return fechaSeguimiento; }
    public void setFechaSeguimiento(Date fechaSeguimiento) { this.fechaSeguimiento = fechaSeguimiento; }

    public Integer getGnUsuariosId() { return gnUsuariosId; }
    public void setGnUsuariosId(Integer gnUsuariosId) { this.gnUsuariosId = gnUsuariosId; }

    public String getGnUsuariosNombre() { return gnUsuariosNombre; }
    public void setGnUsuariosNombre(String gnUsuariosNombre) { this.gnUsuariosNombre = gnUsuariosNombre; }

    public Integer getGpSolicitudesId() { return gpSolicitudesId; }
    public void setGpSolicitudesId(Integer gpSolicitudesId) { this.gpSolicitudesId = gpSolicitudesId; }

    public String getGpSolicitudesNombre() { return gpSolicitudesNombre; }
    public void setGpSolicitudesNombre(String gpSolicitudesNombre) { this.gpSolicitudesNombre = gpSolicitudesNombre; }

    public Integer getGpSprintsId() { return gpSprintsId; }
    public void setGpSprintsId(Integer gpSprintsId) { this.gpSprintsId = gpSprintsId; }

    public String getGpSprintsNombre() { return gpSprintsNombre; }
    public void setGpSprintsNombre(String gpSprintsNombre) { this.gpSprintsNombre = gpSprintsNombre; }

    public Integer getIntPersonasId() { return intPersonasId; }
    public void setIntPersonasId(Integer intPersonasId) { this.intPersonasId = intPersonasId; }

    public String getIntPersonasNombreCompleto() { return intPersonasNombreCompleto; }
    public void setIntPersonasNombreCompleto(String v) { this.intPersonasNombreCompleto = v; }

    public ActaAceptacionReporte getReporte() { return reporte; }
    public void setReporte(ActaAceptacionReporte reporte) { this.reporte = reporte; }

    public List<Solicitud> getSolicitudesHU() { return solicitudesHU; }
    public void setSolicitudesHU(List<Solicitud> solicitudesHU) { this.solicitudesHU = solicitudesHU; }
    
    @Override
    public String toString() {
        return "ActaAceptacion{id=" + id + ", actaNumero=" + actaNumero
                + ", asunto=" + asunto + ", maeEstado=" + maeEstado + "}";
    }
}