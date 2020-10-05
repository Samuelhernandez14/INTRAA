/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author drgiraldo
 */
@Entity
@Table(name = "gp_configuracion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GpConfiguracion.findAll", query = "SELECT g FROM GpConfiguracion g")
    , @NamedQuery(name = "GpConfiguracion.findById", query = "SELECT g FROM GpConfiguracion g WHERE g.id = :id")
    , @NamedQuery(name = "GpConfiguracion.findByPersonasId", query = "SELECT g FROM GpConfiguracion g WHERE g.personasId.id = :personaId")
    , @NamedQuery(name = "GpConfiguracion.findByProyectoAsignacion", query = "SELECT g FROM GpConfiguracion g WHERE g.proyectoAsignacion = :proyectoAsignacion")
    , @NamedQuery(name = "GpConfiguracion.findByProyectoGestion", query = "SELECT g FROM GpConfiguracion g WHERE g.proyectoGestion = :proyectoGestion")
    , @NamedQuery(name = "GpConfiguracion.findByTareaAsignacion", query = "SELECT g FROM GpConfiguracion g WHERE g.tareaAsignacion = :tareaAsignacion")
    , @NamedQuery(name = "GpConfiguracion.findByTareaVence", query = "SELECT g FROM GpConfiguracion g WHERE g.tareaVence = :tareaVence")
    , @NamedQuery(name = "GpConfiguracion.findByTareaVencida", query = "SELECT g FROM GpConfiguracion g WHERE g.tareaVencida = :tareaVencida")
    , @NamedQuery(name = "GpConfiguracion.findByTareaGestion", query = "SELECT g FROM GpConfiguracion g WHERE g.tareaGestion = :tareaGestion")
    , @NamedQuery(name = "GpConfiguracion.findByReporteDiario", query = "SELECT g FROM GpConfiguracion g WHERE g.reporteDiario = :reporteDiario")
    , @NamedQuery(name = "GpConfiguracion.findByUsuarioCrea", query = "SELECT g FROM GpConfiguracion g WHERE g.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "GpConfiguracion.findByTerminalCrea", query = "SELECT g FROM GpConfiguracion g WHERE g.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "GpConfiguracion.findByFechaHoraCrea", query = "SELECT g FROM GpConfiguracion g WHERE g.fechaHoraCrea = :fechaHoraCrea")
    , @NamedQuery(name = "GpConfiguracion.findByUsuarioModifica", query = "SELECT g FROM GpConfiguracion g WHERE g.usuarioModifica = :usuarioModifica")
    , @NamedQuery(name = "GpConfiguracion.findByTerminalModifica", query = "SELECT g FROM GpConfiguracion g WHERE g.terminalModifica = :terminalModifica")
    , @NamedQuery(name = "GpConfiguracion.findByFechaHoraModifica", query = "SELECT g FROM GpConfiguracion g WHERE g.fechaHoraModifica = :fechaHoraModifica")})
public class GpConfiguracion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "proyecto_asignacion")
    private boolean proyectoAsignacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "proyecto_gestion")
    private boolean proyectoGestion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tarea_asignacion")
    private boolean tareaAsignacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tarea_vence")
    private boolean tareaVence;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tarea_vencida")
    private boolean tareaVencida;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tarea_gestion")
    private boolean tareaGestion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "reporte_diario")
    private boolean reporteDiario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "terminal_crea")
    private String terminalCrea;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @Size(max = 128)
    @Column(name = "usuario_modifica")
    private String usuarioModifica;
    @Size(max = 16)
    @Column(name = "terminal_modifica")
    private String terminalModifica;
    @Column(name = "fecha_hora_modifica")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraModifica;
    @JoinColumn(name = "personas_id", referencedColumnName = "id")
    @ManyToOne
    private Personas personasId;

    public GpConfiguracion() {
    }

    public GpConfiguracion(Integer id) {
        this.id = id;
    }

    public GpConfiguracion(Integer id, boolean proyectoAsignacion, boolean proyectoGestion, boolean tareaAsignacion, boolean tareaVence, boolean tareaVencida, boolean tareaGestion, boolean reporteDiario, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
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
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public boolean getProyectoAsignacion() {
        return proyectoAsignacion;
    }

    public void setProyectoAsignacion(boolean proyectoAsignacion) {
        this.proyectoAsignacion = proyectoAsignacion;
    }

    public boolean getProyectoGestion() {
        return proyectoGestion;
    }

    public void setProyectoGestion(boolean proyectoGestion) {
        this.proyectoGestion = proyectoGestion;
    }

    public boolean getTareaAsignacion() {
        return tareaAsignacion;
    }

    public void setTareaAsignacion(boolean tareaAsignacion) {
        this.tareaAsignacion = tareaAsignacion;
    }

    public boolean getTareaVence() {
        return tareaVence;
    }

    public void setTareaVence(boolean tareaVence) {
        this.tareaVence = tareaVence;
    }

    public boolean getTareaVencida() {
        return tareaVencida;
    }

    public void setTareaVencida(boolean tareaVencida) {
        this.tareaVencida = tareaVencida;
    }

    public boolean getTareaGestion() {
        return tareaGestion;
    }

    public void setTareaGestion(boolean tareaGestion) {
        this.tareaGestion = tareaGestion;
    }

    public boolean getReporteDiario() {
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

    public Personas getPersonasId() {
        return personasId;
    }

    public void setPersonasId(Personas personasId) {
        this.personasId = personasId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof GpConfiguracion)) {
            return false;
        }
        GpConfiguracion other = (GpConfiguracion) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.GpConfiguracion[ id=" + id + " ]";
    }
    
}
