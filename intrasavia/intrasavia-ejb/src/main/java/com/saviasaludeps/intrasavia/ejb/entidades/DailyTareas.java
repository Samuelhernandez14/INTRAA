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
 * @author stive
 */
@Entity
@Table(name = "daily_tareas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "DailyTareas.findAll", query = "SELECT d FROM DailyTareas d"),
    @NamedQuery(name = "DailyTareas.findById", query = "SELECT d FROM DailyTareas d WHERE d.id = :id"),
    @NamedQuery(name = "DailyTareas.findByEstado", query = "SELECT d FROM DailyTareas d WHERE d.estado = :estado"),
    @NamedQuery(name = "DailyTareas.findByNombre", query = "SELECT d FROM DailyTareas d WHERE d.nombre = :nombre"),
    @NamedQuery(name = "DailyTareas.findByRecurrencia", query = "SELECT d FROM DailyTareas d WHERE d.recurrencia = :recurrencia"),
    @NamedQuery(name = "DailyTareas.findByRecurrenciaDuracionTarea", query = "SELECT d FROM DailyTareas d WHERE d.recurrenciaDuracionTarea = :recurrenciaDuracionTarea"),
    @NamedQuery(name = "DailyTareas.findByDescripcion", query = "SELECT d FROM DailyTareas d WHERE d.descripcion = :descripcion"),
    @NamedQuery(name = "DailyTareas.findByFechaInicio", query = "SELECT d FROM DailyTareas d WHERE d.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "DailyTareas.findByFechaFin", query = "SELECT d FROM DailyTareas d WHERE d.fechaFin = :fechaFin"),
    @NamedQuery(name = "DailyTareas.findByFechaInicioReal", query = "SELECT d FROM DailyTareas d WHERE d.fechaInicioReal = :fechaInicioReal"),
    @NamedQuery(name = "DailyTareas.findByFechaFinReal", query = "SELECT d FROM DailyTareas d WHERE d.fechaFinReal = :fechaFinReal"),
    @NamedQuery(name = "DailyTareas.findByAvance", query = "SELECT d FROM DailyTareas d WHERE d.avance = :avance"),
    @NamedQuery(name = "DailyTareas.findByPriorizacion", query = "SELECT d FROM DailyTareas d WHERE d.priorizacion = :priorizacion"),
    @NamedQuery(name = "DailyTareas.findByMaeEstado", query = "SELECT d FROM DailyTareas d WHERE d.maeEstado = :maeEstado"),
    @NamedQuery(name = "DailyTareas.findByUsuarioCrea", query = "SELECT d FROM DailyTareas d WHERE d.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "DailyTareas.findByTerminalCrea", query = "SELECT d FROM DailyTareas d WHERE d.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "DailyTareas.findByFechaHoraCrea", query = "SELECT d FROM DailyTareas d WHERE d.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "DailyTareas.findByUsuarioModifica", query = "SELECT d FROM DailyTareas d WHERE d.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "DailyTareas.findByTerminalModifica", query = "SELECT d FROM DailyTareas d WHERE d.terminalModifica = :terminalModifica")})
public class DailyTareas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "estado")
    private Integer estado;
    @Size(max = 256)
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "recurrencia")
    private Integer recurrencia;
    @Column(name = "recurrencia_duracion_tarea")
    private Integer recurrenciaDuracionTarea;
    @Size(max = 2048)
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "fecha_inicio")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Column(name = "fecha_fin")
    @Temporal(TemporalType.DATE)
    private Date fechaFin;
    @Column(name = "fecha_inicio_real")
    @Temporal(TemporalType.DATE)
    private Date fechaInicioReal;
    @Column(name = "fecha_fin_real")
    @Temporal(TemporalType.DATE)
    private Date fechaFinReal;
    @Column(name = "avance")
    private Integer avance;
    @Column(name = "priorizacion")
    private Integer priorizacion;
    @Column(name = "mae_estado")
    private Integer maeEstado;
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
    @JoinColumn(name = "personas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntPersonas personasId;
    @JoinColumn(name = "personas_id_crea", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntPersonas personasIdCrea;

    public DailyTareas() {
    }

    public DailyTareas(Integer id) {
        this.id = id;
    }

    public DailyTareas(Integer id, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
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

    public Integer getEstado() {
        return estado;
    }

    public void setEstado(Integer estado) {
        this.estado = estado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getRecurrencia() {
        return recurrencia;
    }

    public void setRecurrencia(Integer recurrencia) {
        this.recurrencia = recurrencia;
    }

    public Integer getRecurrenciaDuracionTarea() {
        return recurrenciaDuracionTarea;
    }

    public void setRecurrenciaDuracionTarea(Integer recurrenciaDuracionTarea) {
        this.recurrenciaDuracionTarea = recurrenciaDuracionTarea;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Date getFechaInicioReal() {
        return fechaInicioReal;
    }

    public void setFechaInicioReal(Date fechaInicioReal) {
        this.fechaInicioReal = fechaInicioReal;
    }

    public Date getFechaFinReal() {
        return fechaFinReal;
    }

    public void setFechaFinReal(Date fechaFinReal) {
        this.fechaFinReal = fechaFinReal;
    }

    public Integer getAvance() {
        return avance;
    }

    public void setAvance(Integer avance) {
        this.avance = avance;
    }

    public Integer getPriorizacion() {
        return priorizacion;
    }

    public void setPriorizacion(Integer priorizacion) {
        this.priorizacion = priorizacion;
    }

    public Integer getMaeEstado() {
        return maeEstado;
    }

    public void setMaeEstado(Integer maeEstado) {
        this.maeEstado = maeEstado;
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

    public IntPersonas getPersonasId() {
        return personasId;
    }

    public void setPersonasId(IntPersonas personasId) {
        this.personasId = personasId;
    }

    public IntPersonas getPersonasIdCrea() {
        return personasIdCrea;
    }

    public void setPersonasIdCrea(IntPersonas personasIdCrea) {
        this.personasIdCrea = personasIdCrea;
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
        if (!(object instanceof DailyTareas)) {
            return false;
        }
        DailyTareas other = (DailyTareas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.DailyTareas[ id=" + id + " ]";
    }
    
}
