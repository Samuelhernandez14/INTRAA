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
@Table(name = "gp_adjuntos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GpAdjuntos.findAll", query = "SELECT g FROM GpAdjuntos g"),
    @NamedQuery(name = "GpAdjuntos.findById", query = "SELECT g FROM GpAdjuntos g WHERE g.id = :id"),
    @NamedQuery(name = "GpAdjuntos.findByTipo", query = "SELECT g FROM GpAdjuntos g WHERE g.tipo = :tipo"),
    @NamedQuery(name = "GpAdjuntos.findByNombre", query = "SELECT g FROM GpAdjuntos g WHERE g.nombre = :nombre"),
    @NamedQuery(name = "GpAdjuntos.findByRuta", query = "SELECT g FROM GpAdjuntos g WHERE g.ruta = :ruta"),
    @NamedQuery(name = "GpAdjuntos.findByArchivo", query = "SELECT g FROM GpAdjuntos g WHERE g.archivo = :archivo"),
    @NamedQuery(name = "GpAdjuntos.findByUsuarioCrea", query = "SELECT g FROM GpAdjuntos g WHERE g.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "GpAdjuntos.findByTerminalCrea", query = "SELECT g FROM GpAdjuntos g WHERE g.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "GpAdjuntos.findByFechaHoraCrea", query = "SELECT g FROM GpAdjuntos g WHERE g.fechaHoraCrea = :fechaHoraCrea")})
public class GpAdjuntos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo")
    private int tipo;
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
    @JoinColumn(name = "gp_tareas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GpTareas gpTareasId;

    public GpAdjuntos() {
    }

    public GpAdjuntos(Integer id) {
        this.id = id;
    }

    public GpAdjuntos(Integer id, int tipo, String nombre, String ruta, String archivo, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.tipo = tipo;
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

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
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

    public GpTareas getGpTareasId() {
        return gpTareasId;
    }

    public void setGpTareasId(GpTareas gpTareasId) {
        this.gpTareasId = gpTareasId;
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
        if (!(object instanceof GpAdjuntos)) {
            return false;
        }
        GpAdjuntos other = (GpAdjuntos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.GpAdjuntos[ id=" + id + " ]";
    }
    
}
