/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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
 * @author sgiraldov
 */
@Entity
@Table(name = "gp_tarea_dependencias")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GpTareaDependencias.findAll", query = "SELECT g FROM GpTareaDependencias g"),
    @NamedQuery(name = "GpTareaDependencias.findById", query = "SELECT g FROM GpTareaDependencias g WHERE g.id = :id"),
    @NamedQuery(name = "GpTareaDependencias.findByBloqueante", query = "SELECT g FROM GpTareaDependencias g WHERE g.bloqueante = :bloqueante"),
    @NamedQuery(name = "GpTareaDependencias.findByDependenciaHorizontal", query = "SELECT g FROM GpTareaDependencias g WHERE g.dependenciaHorizontal = :dependenciaHorizontal"),
    @NamedQuery(name = "GpTareaDependencias.findByUsuarioCrea", query = "SELECT g FROM GpTareaDependencias g WHERE g.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "GpTareaDependencias.findByTerminalCrea", query = "SELECT g FROM GpTareaDependencias g WHERE g.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "GpTareaDependencias.findByFechaHoraCrea", query = "SELECT g FROM GpTareaDependencias g WHERE g.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "GpTareaDependencias.findByUsuarioModifica", query = "SELECT g FROM GpTareaDependencias g WHERE g.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "GpTareaDependencias.findByTerminalModifica", query = "SELECT g FROM GpTareaDependencias g WHERE g.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "GpTareaDependencias.findByFechaHoraModifica", query = "SELECT g FROM GpTareaDependencias g WHERE g.fechaHoraModifica = :fechaHoraModifica")})
public class GpTareaDependencias implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "bloqueante")
    private boolean bloqueante;
    @Basic(optional = false)
    @NotNull
    @Column(name = "dependencia_horizontal")
    private boolean dependenciaHorizontal;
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
    @JoinColumn(name = "gp_tareas_padre_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GpTareas gpTareasPadreId;
    @JoinColumn(name = "gp_tareas_hijo_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GpTareas gpTareasHijoId;

    public GpTareaDependencias() {
    }

    public GpTareaDependencias(Integer id) {
        this.id = id;
    }

    public GpTareaDependencias(Integer id, boolean bloqueante, boolean dependenciaHorizontal, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.bloqueante = bloqueante;
        this.dependenciaHorizontal = dependenciaHorizontal;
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

    public boolean getBloqueante() {
        return bloqueante;
    }

    public void setBloqueante(boolean bloqueante) {
        this.bloqueante = bloqueante;
    }

    public boolean getDependenciaHorizontal() {
        return dependenciaHorizontal;
    }

    public void setDependenciaHorizontal(boolean dependenciaHorizontal) {
        this.dependenciaHorizontal = dependenciaHorizontal;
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

    public GpTareas getGpTareasPadreId() {
        return gpTareasPadreId;
    }

    public void setGpTareasPadreId(GpTareas gpTareasPadreId) {
        this.gpTareasPadreId = gpTareasPadreId;
    }

    public GpTareas getGpTareasHijoId() {
        return gpTareasHijoId;
    }

    public void setGpTareasHijoId(GpTareas gpTareasHijoId) {
        this.gpTareasHijoId = gpTareasHijoId;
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
        if (!(object instanceof GpTareaDependencias)) {
            return false;
        }
        GpTareaDependencias other = (GpTareaDependencias) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.GpTareaDependencias[ id=" + id + " ]";
    }
    
}
