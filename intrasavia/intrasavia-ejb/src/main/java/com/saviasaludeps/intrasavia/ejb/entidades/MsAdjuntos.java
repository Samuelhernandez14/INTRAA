/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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
@Table(name = "ms_adjuntos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MsAdjuntos.findAll", query = "SELECT m FROM MsAdjuntos m"),
    @NamedQuery(name = "MsAdjuntos.findById", query = "SELECT m FROM MsAdjuntos m WHERE m.msAdjuntosPK.id = :id"),
    @NamedQuery(name = "MsAdjuntos.findByNombreArchivo", query = "SELECT m FROM MsAdjuntos m WHERE m.nombreArchivo = :nombreArchivo"),
    @NamedQuery(name = "MsAdjuntos.findByRuta", query = "SELECT m FROM MsAdjuntos m WHERE m.ruta = :ruta"),
    @NamedQuery(name = "MsAdjuntos.findByArchivo", query = "SELECT m FROM MsAdjuntos m WHERE m.archivo = :archivo"),
    @NamedQuery(name = "MsAdjuntos.findByExiste", query = "SELECT m FROM MsAdjuntos m WHERE m.msAdjuntosPK.existe = :existe"),
    @NamedQuery(name = "MsAdjuntos.findByUsuarioCrea", query = "SELECT m FROM MsAdjuntos m WHERE m.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "MsAdjuntos.findByTerminalCrea", query = "SELECT m FROM MsAdjuntos m WHERE m.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "MsAdjuntos.findByFechaHoraCrea", query = "SELECT m FROM MsAdjuntos m WHERE m.fechaHoraCrea = :fechaHoraCrea")})
public class MsAdjuntos implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected MsAdjuntosPK msAdjuntosPK;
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
    @JoinColumn(name = "ms_gestiones_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private MsGestiones msGestionesId;
    @JoinColumn(name = "ms_solicitudes_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MsSolicitudes msSolicitudesId;
    @JoinColumn(name = "ms_tikets_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private MsTikets msTiketsId;

    public MsAdjuntos() {
    }

    public MsAdjuntos(MsAdjuntosPK msAdjuntosPK) {
        this.msAdjuntosPK = msAdjuntosPK;
    }

    public MsAdjuntos(MsAdjuntosPK msAdjuntosPK, String nombreArchivo, String ruta, String archivo, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.msAdjuntosPK = msAdjuntosPK;
        this.nombreArchivo = nombreArchivo;
        this.ruta = ruta;
        this.archivo = archivo;
        this.usuarioCrea = usuarioCrea;
        this.terminalCrea = terminalCrea;
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public MsAdjuntos(int id, boolean existe) {
        this.msAdjuntosPK = new MsAdjuntosPK(id, existe);
    }

    public MsAdjuntosPK getMsAdjuntosPK() {
        return msAdjuntosPK;
    }

    public void setMsAdjuntosPK(MsAdjuntosPK msAdjuntosPK) {
        this.msAdjuntosPK = msAdjuntosPK;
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

    public MsGestiones getMsGestionesId() {
        return msGestionesId;
    }

    public void setMsGestionesId(MsGestiones msGestionesId) {
        this.msGestionesId = msGestionesId;
    }

    public MsSolicitudes getMsSolicitudesId() {
        return msSolicitudesId;
    }

    public void setMsSolicitudesId(MsSolicitudes msSolicitudesId) {
        this.msSolicitudesId = msSolicitudesId;
    }

    public MsTikets getMsTiketsId() {
        return msTiketsId;
    }

    public void setMsTiketsId(MsTikets msTiketsId) {
        this.msTiketsId = msTiketsId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (msAdjuntosPK != null ? msAdjuntosPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MsAdjuntos)) {
            return false;
        }
        MsAdjuntos other = (MsAdjuntos) object;
        if ((this.msAdjuntosPK == null && other.msAdjuntosPK != null) || (this.msAdjuntosPK != null && !this.msAdjuntosPK.equals(other.msAdjuntosPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MsAdjuntos[ msAdjuntosPK=" + msAdjuntosPK + " ]";
    }
    
}
