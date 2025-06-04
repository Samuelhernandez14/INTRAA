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
@Table(name = "modulo_manuales")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ModuloManuales.findAll", query = "SELECT m FROM ModuloManuales m"),
    @NamedQuery(name = "ModuloManuales.findById", query = "SELECT m FROM ModuloManuales m WHERE m.id = :id"),
    @NamedQuery(name = "ModuloManuales.findByVersion", query = "SELECT m FROM ModuloManuales m WHERE m.version = :version"),
    @NamedQuery(name = "ModuloManuales.findByFechaVersion", query = "SELECT m FROM ModuloManuales m WHERE m.fechaVersion = :fechaVersion"),
    @NamedQuery(name = "ModuloManuales.findByActual", query = "SELECT m FROM ModuloManuales m WHERE m.actual = :actual"),
    @NamedQuery(name = "ModuloManuales.findByDescripcion", query = "SELECT m FROM ModuloManuales m WHERE m.descripcion = :descripcion"),
    @NamedQuery(name = "ModuloManuales.findByNombre", query = "SELECT m FROM ModuloManuales m WHERE m.nombre = :nombre"),
    @NamedQuery(name = "ModuloManuales.findByRuta", query = "SELECT m FROM ModuloManuales m WHERE m.ruta = :ruta"),
    @NamedQuery(name = "ModuloManuales.findByArchivo", query = "SELECT m FROM ModuloManuales m WHERE m.archivo = :archivo"),
    @NamedQuery(name = "ModuloManuales.findByUsuarioCrea", query = "SELECT m FROM ModuloManuales m WHERE m.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "ModuloManuales.findByTerminalCrea", query = "SELECT m FROM ModuloManuales m WHERE m.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "ModuloManuales.findByFechaHoraCrea", query = "SELECT m FROM ModuloManuales m WHERE m.fechaHoraCrea = :fechaHoraCrea")})
public class ModuloManuales implements Serializable {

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
    @Basic(optional = false)
    @NotNull
    @Column(name = "actual")
    private boolean actual;
    @Size(max = 124)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 256)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 512)
    @Column(name = "ruta")
    private String ruta;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "archivo")
    private String archivo;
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

    public ModuloManuales() {
    }

    public ModuloManuales(Integer id) {
        this.id = id;
    }

    public ModuloManuales(Integer id, String version, Date fechaVersion, boolean actual, String nombre, String ruta, String archivo, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.version = version;
        this.fechaVersion = fechaVersion;
        this.actual = actual;
        this.nombre = nombre;
        this.ruta = ruta;
        this.archivo = archivo;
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

    public boolean getActual() {
        return actual;
    }

    public void setActual(boolean actual) {
        this.actual = actual;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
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
        if (!(object instanceof ModuloManuales)) {
            return false;
        }
        ModuloManuales other = (ModuloManuales) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.ModuloManuales[ id=" + id + " ]";
    }
    
}
