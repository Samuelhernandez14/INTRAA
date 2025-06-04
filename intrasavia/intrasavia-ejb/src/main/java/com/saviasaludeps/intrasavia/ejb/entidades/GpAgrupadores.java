/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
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
@Table(name = "gp_agrupadores")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GpAgrupadores.findAll", query = "SELECT g FROM GpAgrupadores g"),
    @NamedQuery(name = "GpAgrupadores.findById", query = "SELECT g FROM GpAgrupadores g WHERE g.id = :id"),
    @NamedQuery(name = "GpAgrupadores.findByNombre", query = "SELECT g FROM GpAgrupadores g WHERE g.nombre = :nombre"),
    @NamedQuery(name = "GpAgrupadores.findByDescripcion", query = "SELECT g FROM GpAgrupadores g WHERE g.descripcion = :descripcion"),
    @NamedQuery(name = "GpAgrupadores.findByUsuarioCrea", query = "SELECT g FROM GpAgrupadores g WHERE g.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "GpAgrupadores.findByTerminalCrea", query = "SELECT g FROM GpAgrupadores g WHERE g.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "GpAgrupadores.findByFechaHoraCrea", query = "SELECT g FROM GpAgrupadores g WHERE g.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "GpAgrupadores.findByUsuarioModifica", query = "SELECT g FROM GpAgrupadores g WHERE g.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "GpAgrupadores.findByTerminalModifica", query = "SELECT g FROM GpAgrupadores g WHERE g.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "GpAgrupadores.findByFechaHoraModifica", query = "SELECT g FROM GpAgrupadores g WHERE g.fechaHoraModifica = :fechaHoraModifica")})
public class GpAgrupadores implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "nombre")
    private String nombre;
    @Size(max = 2048)
    @Column(name = "descripcion")
    private String descripcion;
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
    @OneToMany(mappedBy = "gpAgrupadoresId", fetch = FetchType.LAZY)
    private List<GpAgrupadores> gpAgrupadoresList;
    @JoinColumn(name = "gp_agrupadores_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private GpAgrupadores gpAgrupadoresId;
    @JoinColumn(name = "gp_proyectos_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private GpProyectos gpProyectosId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "gpAgrupadoresId", fetch = FetchType.LAZY)
    private List<GpTareas> gpTareasList;

    public GpAgrupadores() {
    }

    public GpAgrupadores(Integer id) {
        this.id = id;
    }

    public GpAgrupadores(Integer id, String nombre, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombre = nombre;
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

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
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
    public List<GpAgrupadores> getGpAgrupadoresList() {
        return gpAgrupadoresList;
    }

    public void setGpAgrupadoresList(List<GpAgrupadores> gpAgrupadoresList) {
        this.gpAgrupadoresList = gpAgrupadoresList;
    }

    public GpAgrupadores getGpAgrupadoresId() {
        return gpAgrupadoresId;
    }

    public void setGpAgrupadoresId(GpAgrupadores gpAgrupadoresId) {
        this.gpAgrupadoresId = gpAgrupadoresId;
    }

    public GpProyectos getGpProyectosId() {
        return gpProyectosId;
    }

    public void setGpProyectosId(GpProyectos gpProyectosId) {
        this.gpProyectosId = gpProyectosId;
    }

    @XmlTransient
    public List<GpTareas> getGpTareasList() {
        return gpTareasList;
    }

    public void setGpTareasList(List<GpTareas> gpTareasList) {
        this.gpTareasList = gpTareasList;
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
        if (!(object instanceof GpAgrupadores)) {
            return false;
        }
        GpAgrupadores other = (GpAgrupadores) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.GpAgrupadores[ id=" + id + " ]";
    }
    
}
