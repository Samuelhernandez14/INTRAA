package com.saviasaludeps.intrasavia.dominio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;


public class ActaAceptacionReporte extends Auditoria {

    private Integer id;
    private String asunto;
    private Integer actaNumero;
    private String lugar;
    private Date fechaReunion;
    private Date fechaCumplimiento;

    // Usuario (gn_usuarios)
    private Integer usuarioId;
    private String usuarioNombre;
    private String usuarioCorreo;
    private String usuarioTelefono;

    // Solicitud (gp_solicitudes)
    private Integer solicitudId;
    private String solicitudNombre;
    private String solicitudQue;
    private String solicitudPara;
    private String solicitudComo;
    private String solicitudCriteriosAceptacion;
    private String solicitudProcesosAfectados;
    private Integer solicitudPrioridad;
    private Integer solicitudEstado;

    // Sprint (gp_sprints)
    private Integer sprintId;
    private String sprintNombre;
    private String sprintDescripcion;
    private Date sprintFechaInicio;
    private Date sprintFechaFinal;
    private Date sprintFechaDespliegue;
    private String sprintVersionDespliegue;

    // Persona (int_personas)
    private Integer personaId;
    private String personaNombreCompleto;
    private String personaDocumento;
    private String personaCargo;
    private String personaCorreo;
    private String personaTelefono;

    public ActaAceptacionReporte() {}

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

    public Integer getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Integer usuarioId) { this.usuarioId = usuarioId; }

    public String getUsuarioNombre() { return usuarioNombre; }
    public void setUsuarioNombre(String usuarioNombre) { this.usuarioNombre = usuarioNombre; }

    public String getUsuarioCorreo() { return usuarioCorreo; }
    public void setUsuarioCorreo(String usuarioCorreo) { this.usuarioCorreo = usuarioCorreo; }

    public String getUsuarioTelefono() { return usuarioTelefono; }
    public void setUsuarioTelefono(String usuarioTelefono) { this.usuarioTelefono = usuarioTelefono; }

    public Integer getSolicitudId() { return solicitudId; }
    public void setSolicitudId(Integer solicitudId) { this.solicitudId = solicitudId; }

    public String getSolicitudNombre() { return solicitudNombre; }
    public void setSolicitudNombre(String solicitudNombre) { this.solicitudNombre = solicitudNombre; }

    public String getSolicitudQue() { return solicitudQue; }
    public void setSolicitudQue(String solicitudQue) { this.solicitudQue = solicitudQue; }

    public String getSolicitudPara() { return solicitudPara; }
    public void setSolicitudPara(String solicitudPara) { this.solicitudPara = solicitudPara; }

    public String getSolicitudComo() { return solicitudComo; }
    public void setSolicitudComo(String solicitudComo) { this.solicitudComo = solicitudComo; }

    public String getSolicitudCriteriosAceptacion() { return solicitudCriteriosAceptacion; }
    public void setSolicitudCriteriosAceptacion(String v) { this.solicitudCriteriosAceptacion = v; }

    public String getSolicitudProcesosAfectados() { return solicitudProcesosAfectados; }
    public void setSolicitudProcesosAfectados(String v) { this.solicitudProcesosAfectados = v; }

    public Integer getSolicitudPrioridad() { return solicitudPrioridad; }
    public void setSolicitudPrioridad(Integer solicitudPrioridad) { this.solicitudPrioridad = solicitudPrioridad; }

    public Integer getSolicitudEstado() { return solicitudEstado; }
    public void setSolicitudEstado(Integer solicitudEstado) { this.solicitudEstado = solicitudEstado; }

    public Integer getSprintId() { return sprintId; }
    public void setSprintId(Integer sprintId) { this.sprintId = sprintId; }

    public String getSprintNombre() { return sprintNombre; }
    public void setSprintNombre(String sprintNombre) { this.sprintNombre = sprintNombre; }

    public String getSprintDescripcion() { return sprintDescripcion; }
    public void setSprintDescripcion(String sprintDescripcion) { this.sprintDescripcion = sprintDescripcion; }

    public Date getSprintFechaInicio() { return sprintFechaInicio; }
    public void setSprintFechaInicio(Date sprintFechaInicio) { this.sprintFechaInicio = sprintFechaInicio; }

    public Date getSprintFechaFinal() { return sprintFechaFinal; }
    public void setSprintFechaFinal(Date sprintFechaFinal) { this.sprintFechaFinal = sprintFechaFinal; }

    public Date getSprintFechaDespliegue() { return sprintFechaDespliegue; }
    public void setSprintFechaDespliegue(Date sprintFechaDespliegue) { this.sprintFechaDespliegue = sprintFechaDespliegue; }

    public String getSprintVersionDespliegue() { return sprintVersionDespliegue; }
    public void setSprintVersionDespliegue(String v) { this.sprintVersionDespliegue = v; }

    public Integer getPersonaId() { return personaId; }
    public void setPersonaId(Integer personaId) { this.personaId = personaId; }

    public String getPersonaNombreCompleto() { return personaNombreCompleto; }
    public void setPersonaNombreCompleto(String v) { this.personaNombreCompleto = v; }

    public String getPersonaDocumento() { return personaDocumento; }
    public void setPersonaDocumento(String personaDocumento) { this.personaDocumento = personaDocumento; }

    public String getPersonaCargo() { return personaCargo; }
    public void setPersonaCargo(String personaCargo) { this.personaCargo = personaCargo; }

    public String getPersonaCorreo() { return personaCorreo; }
    public void setPersonaCorreo(String personaCorreo) { this.personaCorreo = personaCorreo; }

    public String getPersonaTelefono() { return personaTelefono; }
    public void setPersonaTelefono(String personaTelefono) { this.personaTelefono = personaTelefono; }

    @Override
    public String toString() {
        return "ActaAceptacionReporte{" + "id=" + id + ", asunto=" + asunto
                + ", actaNumero=" + actaNumero + '}';
    }
}