/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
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
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "int_tareas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "IntTareas.findAll", query = "SELECT i FROM IntTareas i"),
    @NamedQuery(name = "IntTareas.findById", query = "SELECT i FROM IntTareas i WHERE i.id = :id"),
    @NamedQuery(name = "IntTareas.findByEstado", query = "SELECT i FROM IntTareas i WHERE i.estado = :estado"),
    @NamedQuery(name = "IntTareas.findByNotificaciones", query = "SELECT i FROM IntTareas i WHERE i.notificaciones = :notificaciones"),
    @NamedQuery(name = "IntTareas.findByFechaHoraActividad", query = "SELECT i FROM IntTareas i WHERE i.fechaHoraActividad = :fechaHoraActividad"),
    @NamedQuery(name = "IntTareas.findByFechaHoraMaxima", query = "SELECT i FROM IntTareas i WHERE i.fechaHoraMaxima = :fechaHoraMaxima"),
    @NamedQuery(name = "IntTareas.findByAccion", query = "SELECT i FROM IntTareas i WHERE i.accion = :accion"),
    @NamedQuery(name = "IntTareas.findByUsuarioCrea", query = "SELECT i FROM IntTareas i WHERE i.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "IntTareas.findByTerminalCrea", query = "SELECT i FROM IntTareas i WHERE i.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "IntTareas.findByFechaHoraCrea", query = "SELECT i FROM IntTareas i WHERE i.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "IntTareas.findByUsuarioModifica", query = "SELECT i FROM IntTareas i WHERE i.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "IntTareas.findByTerminalModifica", query = "SELECT i FROM IntTareas i WHERE i.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "IntTareas.findByFechaHoraModifica", query = "SELECT i FROM IntTareas i WHERE i.fechaHoraModifica = :fechaHoraModifica")})
public class IntTareas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "estado")
    private int estado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "notificaciones")
    private int notificaciones;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_actividad")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraActividad;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_maxima")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraMaxima;
    @Basic(optional = false)
    @NotNull
    @Column(name = "accion")
    private int accion;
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
    @OneToMany(mappedBy = "intTareasId", fetch = FetchType.LAZY)
    private List<IntRecursoHistoricos> intRecursoHistoricosList;
    @JoinColumn(name = "personas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntPersonas personasId;
    @JoinColumn(name = "int_recursos_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntRecursos intRecursosId;

    public IntTareas() {
    }

    public IntTareas(Integer id) {
        this.id = id;
    }

    public IntTareas(Integer id, int estado, int notificaciones, Date fechaHoraActividad, Date fechaHoraMaxima, int accion, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.estado = estado;
        this.notificaciones = notificaciones;
        this.fechaHoraActividad = fechaHoraActividad;
        this.fechaHoraMaxima = fechaHoraMaxima;
        this.accion = accion;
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

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public int getNotificaciones() {
        return notificaciones;
    }

    public void setNotificaciones(int notificaciones) {
        this.notificaciones = notificaciones;
    }

    public Date getFechaHoraActividad() {
        return fechaHoraActividad;
    }

    public void setFechaHoraActividad(Date fechaHoraActividad) {
        this.fechaHoraActividad = fechaHoraActividad;
    }

    public Date getFechaHoraMaxima() {
        return fechaHoraMaxima;
    }

    public void setFechaHoraMaxima(Date fechaHoraMaxima) {
        this.fechaHoraMaxima = fechaHoraMaxima;
    }

    public int getAccion() {
        return accion;
    }

    public void setAccion(int accion) {
        this.accion = accion;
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

    @XmlTransient
    public List<IntRecursoHistoricos> getIntRecursoHistoricosList() {
        return intRecursoHistoricosList;
    }

    public void setIntRecursoHistoricosList(List<IntRecursoHistoricos> intRecursoHistoricosList) {
        this.intRecursoHistoricosList = intRecursoHistoricosList;
    }

    public IntPersonas getPersonasId() {
        return personasId;
    }

    public void setPersonasId(IntPersonas personasId) {
        this.personasId = personasId;
    }

    public IntRecursos getIntRecursosId() {
        return intRecursosId;
    }

    public void setIntRecursosId(IntRecursos intRecursosId) {
        this.intRecursosId = intRecursosId;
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
        if (!(object instanceof IntTareas)) {
            return false;
        }
        IntTareas other = (IntTareas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.IntTareas[ id=" + id + " ]";
    }
    
}
