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
@Table(name = "modulo_versiones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ModuloVersiones.findAll", query = "SELECT m FROM ModuloVersiones m"),
    @NamedQuery(name = "ModuloVersiones.findById", query = "SELECT m FROM ModuloVersiones m WHERE m.id = :id"),
    @NamedQuery(name = "ModuloVersiones.findByVersion", query = "SELECT m FROM ModuloVersiones m WHERE m.version = :version"),
    @NamedQuery(name = "ModuloVersiones.findByFechaVersion", query = "SELECT m FROM ModuloVersiones m WHERE m.fechaVersion = :fechaVersion"),
    @NamedQuery(name = "ModuloVersiones.findByDescripcion", query = "SELECT m FROM ModuloVersiones m WHERE m.descripcion = :descripcion"),
    @NamedQuery(name = "ModuloVersiones.findByUsuarioCrea", query = "SELECT m FROM ModuloVersiones m WHERE m.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "ModuloVersiones.findByTerminalCrea", query = "SELECT m FROM ModuloVersiones m WHERE m.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "ModuloVersiones.findByFechaHoraCrea", query = "SELECT m FROM ModuloVersiones m WHERE m.fechaHoraCrea = :fechaHoraCrea")})
public class ModuloVersiones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "version")
    private String version;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_version")
    @Temporal(TemporalType.DATE)
    private Date fechaVersion;
    @Size(max = 1024)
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
    @JoinColumn(name = "modulos_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Modulos modulosId;

    public ModuloVersiones() {
    }

    public ModuloVersiones(Integer id) {
        this.id = id;
    }

    public ModuloVersiones(Integer id, String version, Date fechaVersion, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.version = version;
        this.fechaVersion = fechaVersion;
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

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public Date getFechaVersion() {
        return fechaVersion;
    }

    public void setFechaVersion(Date fechaVersion) {
        this.fechaVersion = fechaVersion;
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

    public Modulos getModulosId() {
        return modulosId;
    }

    public void setModulosId(Modulos modulosId) {
        this.modulosId = modulosId;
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
        if (!(object instanceof ModuloVersiones)) {
            return false;
        }
        ModuloVersiones other = (ModuloVersiones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.ModuloVersiones[ id=" + id + " ]";
    }
    
}
