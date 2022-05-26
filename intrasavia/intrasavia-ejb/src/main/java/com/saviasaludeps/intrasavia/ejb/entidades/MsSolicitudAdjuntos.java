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
 * @author sgiraldov
 */
@Entity
@Table(name = "ms_solicitud_adjuntos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MsSolicitudAdjuntos.findAll", query = "SELECT m FROM MsSolicitudAdjuntos m"),
    @NamedQuery(name = "MsSolicitudAdjuntos.findById", query = "SELECT m FROM MsSolicitudAdjuntos m WHERE m.id = :id"),
    @NamedQuery(name = "MsSolicitudAdjuntos.findByNombreArchivo", query = "SELECT m FROM MsSolicitudAdjuntos m WHERE m.nombreArchivo = :nombreArchivo"),
    @NamedQuery(name = "MsSolicitudAdjuntos.findByRuta", query = "SELECT m FROM MsSolicitudAdjuntos m WHERE m.ruta = :ruta"),
    @NamedQuery(name = "MsSolicitudAdjuntos.findByArchivo", query = "SELECT m FROM MsSolicitudAdjuntos m WHERE m.archivo = :archivo"),
    @NamedQuery(name = "MsSolicitudAdjuntos.findByUsuarioCrea", query = "SELECT m FROM MsSolicitudAdjuntos m WHERE m.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "MsSolicitudAdjuntos.findByTerminalCrea", query = "SELECT m FROM MsSolicitudAdjuntos m WHERE m.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "MsSolicitudAdjuntos.findByFechaHoraCrea", query = "SELECT m FROM MsSolicitudAdjuntos m WHERE m.fechaHoraCrea = :fechaHoraCrea")})
public class MsSolicitudAdjuntos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 256)
    @Column(name = "nombre_archivo")
    private String nombreArchivo;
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
    @JoinColumn(name = "ms_solicitudes_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private MsSolicitudes msSolicitudesId;

    public MsSolicitudAdjuntos() {
    }

    public MsSolicitudAdjuntos(Integer id) {
        this.id = id;
    }

    public MsSolicitudAdjuntos(Integer id, String nombreArchivo, String ruta, String archivo, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombreArchivo = nombreArchivo;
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

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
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

    public MsSolicitudes getMsSolicitudesId() {
        return msSolicitudesId;
    }

    public void setMsSolicitudesId(MsSolicitudes msSolicitudesId) {
        this.msSolicitudesId = msSolicitudesId;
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
        if (!(object instanceof MsSolicitudAdjuntos)) {
            return false;
        }
        MsSolicitudAdjuntos other = (MsSolicitudAdjuntos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MsSolicitudAdjuntos[ id=" + id + " ]";
    }
    
}
