/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.registro;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Jaime Andres Olarte
 */
public class GpConfiguracion implements Serializable {
    
    private static final long serialVersionUID = 1L;
    private Integer id;
    private boolean proyectoAsignacion;
    private boolean proyectoGestion;
    private boolean tareaAsignacion;
    private boolean tareaVence;
    private boolean tareaVencida;
    private boolean tareaGestion;
    private boolean reporteDiario;
    private String usuarioCrea;
    private String terminalCrea;
    private Date fechaHoraCrea;
    private String usuarioModifica;
    private String terminalModifica;
    private Date fechaHoraModifica;
    private Persona persona;
    
    public static final int TIPO_NOTIFICACION_PROYECTO_ASIGNACION=0;
    public static final int TIPO_NOTIFICACION_PROYECTO_GESTION=1;
    public static final int TIPO_NOTIFICACION_TAREA_ASIGNACION=2;
    public static final int TIPO_NOTIFICACION_TAREA_VENCE=3;
    public static final int TIPO_NOTIFICACION_TAREA_GESTION=4;
    public static final int TIPO_NOTIFICACION_REPORTE_DIARIO=5;

    public GpConfiguracion() {
    }

    public GpConfiguracion(Integer id, boolean proyectoAsignacion, boolean proyectoGestion, boolean tareaAsignacion, boolean tareaVence, boolean tareaVencida, boolean tareaGestion, boolean reporteDiario, String usuarioCrea, String terminalCrea, Date fechaHoraCrea, String usuarioModifica, String terminalModifica, Date fechaHoraModifica, Persona persona) {
        this.id = id;
        this.proyectoAsignacion = proyectoAsignacion;
        this.proyectoGestion = proyectoGestion;
        this.tareaAsignacion = tareaAsignacion;
        this.tareaVence = tareaVence;
        this.tareaVencida = tareaVencida;
        this.tareaGestion = tareaGestion;
        this.reporteDiario = reporteDiario;
        this.usuarioCrea = usuarioCrea;
        this.terminalCrea = terminalCrea;
        this.fechaHoraCrea = fechaHoraCrea;
        this.usuarioModifica = usuarioModifica;
        this.terminalModifica = terminalModifica;
        this.fechaHoraModifica = fechaHoraModifica;
        this.persona = persona;
    }
    

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public boolean isProyectoAsignacion() {
        return proyectoAsignacion;
    }

    public void setProyectoAsignacion(boolean proyectoAsignacion) {
        this.proyectoAsignacion = proyectoAsignacion;
    }

    public boolean isProyectoGestion() {
        return proyectoGestion;
    }

    public void setProyectoGestion(boolean proyectoGestion) {
        this.proyectoGestion = proyectoGestion;
    }

    public boolean isTareaAsignacion() {
        return tareaAsignacion;
    }

    public void setTareaAsignacion(boolean tareaAsignacion) {
        this.tareaAsignacion = tareaAsignacion;
    }

    public boolean isTareaVence() {
        return tareaVence;
    }

    public void setTareaVence(boolean tareaVence) {
        this.tareaVence = tareaVence;
    }

    public boolean isTareaVencida() {
        return tareaVencida;
    }

    public void setTareaVencida(boolean tareaVencida) {
        this.tareaVencida = tareaVencida;
    }

    public boolean isTareaGestion() {
        return tareaGestion;
    }

    public void setTareaGestion(boolean tareaGestion) {
        this.tareaGestion = tareaGestion;
    }

    public boolean isReporteDiario() {
        return reporteDiario;
    }

    public void setReporteDiario(boolean reporteDiario) {
        this.reporteDiario = reporteDiario;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public String getTerminalCrea() {
        return terminalCrea;
    }

    public void setTerminalCrea(String terminalCrea) {
        this.terminalCrea = terminalCrea;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    public String getTerminalModifica() {
        return terminalModifica;
    }

    public void setTerminalModifica(String terminalModifica) {
        this.terminalModifica = terminalModifica;
    }

    public Date getFechaHoraModifica() {
        return fechaHoraModifica;
    }

    public void setFechaHoraModifica(Date fechaHoraModifica) {
        this.fechaHoraModifica = fechaHoraModifica;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }
    
}
