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
 * @author ccmartinez
 */
@Entity
@Table(name = "gp_sprints")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GpSprints.findAll", query = "SELECT g FROM GpSprints g"),
    @NamedQuery(name = "GpSprints.findById", query = "SELECT g FROM GpSprints g WHERE g.id = :id"),
    @NamedQuery(name = "GpSprints.findByNombre", query = "SELECT g FROM GpSprints g WHERE g.nombre = :nombre"),
    @NamedQuery(name = "GpSprints.findByDescripcion", query = "SELECT g FROM GpSprints g WHERE g.descripcion = :descripcion"),
    @NamedQuery(name = "GpSprints.findByFechaInicio", query = "SELECT g FROM GpSprints g WHERE g.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "GpSprints.findByFechaFinal", query = "SELECT g FROM GpSprints g WHERE g.fechaFinal = :fechaFinal"),
    @NamedQuery(name = "GpSprints.findByFechaInicioReal", query = "SELECT g FROM GpSprints g WHERE g.fechaInicioReal = :fechaInicioReal"),
    @NamedQuery(name = "GpSprints.findByFechaFinReal", query = "SELECT g FROM GpSprints g WHERE g.fechaFinReal = :fechaFinReal"),
    @NamedQuery(name = "GpSprints.findByFechaDespliegue", query = "SELECT g FROM GpSprints g WHERE g.fechaDespliegue = :fechaDespliegue"),
    @NamedQuery(name = "GpSprints.findByVersionDespliegue", query = "SELECT g FROM GpSprints g WHERE g.versionDespliegue = :versionDespliegue"),
    @NamedQuery(name = "GpSprints.findByUsuarioCrea", query = "SELECT g FROM GpSprints g WHERE g.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "GpSprints.findByTerminalCrea", query = "SELECT g FROM GpSprints g WHERE g.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "GpSprints.findByFechaHoraCrea", query = "SELECT g FROM GpSprints g WHERE g.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "GpSprints.findByUsuarioModifica", query = "SELECT g FROM GpSprints g WHERE g.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "GpSprints.findByTerminalModifica", query = "SELECT g FROM GpSprints g WHERE g.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "GpSprints.findByFechaHoraModifica", query = "SELECT g FROM GpSprints g WHERE g.fechaHoraModifica = :fechaHoraModifica"),
    @NamedQuery(name = "GpSprints.findByEstado", query = "SELECT g FROM GpSprints g WHERE g.estado = :estado")})
public class GpSprints implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 32)
    @Column(name = "nombre")
    private String nombre;
    @Size(max = 512)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_inicio")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Column(name = "fecha_final")
    @Temporal(TemporalType.DATE)
    private Date fechaFinal;
    @Column(name = "fecha_inicio_real")
    @Temporal(TemporalType.DATE)
    private Date fechaInicioReal;
    @Column(name = "fecha_fin_real")
    @Temporal(TemporalType.DATE)
    private Date fechaFinReal;
    @Column(name = "fecha_despliegue")
    @Temporal(TemporalType.DATE)
    private Date fechaDespliegue;
    @Size(max = 8)
    @Column(name = "version_despliegue")
    private String versionDespliegue;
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
    @Basic(optional = false)
    @NotNull
    @Column(name = "estado")
    private int estado;
    @OneToMany(mappedBy = "gpSprintsId", fetch = FetchType.LAZY)
    private List<GpSolicitudes> gpSolicitudesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "gpSprintsId", fetch = FetchType.LAZY)
    private List<GpActaAceptacion> gpActaAceptacionList;

    public GpSprints() {
    }

    public GpSprints(Integer id) {
        this.id = id;
    }

    public GpSprints(Integer id, String nombre, Date fechaInicio, String usuarioCrea, String terminalCrea, Date fechaHoraCrea, int estado) {
        this.id = id;
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.usuarioCrea = usuarioCrea;
        this.terminalCrea = terminalCrea;
        this.fechaHoraCrea = fechaHoraCrea;
        this.estado = estado;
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

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFinal() {
        return fechaFinal;
    }

    public void setFechaFinal(Date fechaFinal) {
        this.fechaFinal = fechaFinal;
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

    public Date getFechaDespliegue() {
        return fechaDespliegue;
    }

    public void setFechaDespliegue(Date fechaDespliegue) {
        this.fechaDespliegue = fechaDespliegue;
    }

    public String getVersionDespliegue() {
        return versionDespliegue;
    }

    public void setVersionDespliegue(String versionDespliegue) {
        this.versionDespliegue = versionDespliegue;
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

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    @XmlTransient
    public List<GpSolicitudes> getGpSolicitudesList() {
        return gpSolicitudesList;
    }

    public void setGpSolicitudesList(List<GpSolicitudes> gpSolicitudesList) {
        this.gpSolicitudesList = gpSolicitudesList;
    }

    @XmlTransient
    public List<GpActaAceptacion> getGpActaAceptacionList() {
        return gpActaAceptacionList;
    }

    public void setGpActaAceptacionList(List<GpActaAceptacion> gpActaAceptacionList) {
        this.gpActaAceptacionList = gpActaAceptacionList;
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
        if (!(object instanceof GpSprints)) {
            return false;
        }
        GpSprints other = (GpSprints) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.GpSprints[ id=" + id + " ]";
    }
    
}
