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
@Table(name = "gp_solicitud_comentartios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GpSolicitudComentartios.findAll", query = "SELECT g FROM GpSolicitudComentartios g"),
    @NamedQuery(name = "GpSolicitudComentartios.findById", query = "SELECT g FROM GpSolicitudComentartios g WHERE g.id = :id"),
    @NamedQuery(name = "GpSolicitudComentartios.findByMaeTipo", query = "SELECT g FROM GpSolicitudComentartios g WHERE g.maeTipo = :maeTipo"),
    @NamedQuery(name = "GpSolicitudComentartios.findByComentario", query = "SELECT g FROM GpSolicitudComentartios g WHERE g.comentario = :comentario"),
    @NamedQuery(name = "GpSolicitudComentartios.findByUsuarioCrea", query = "SELECT g FROM GpSolicitudComentartios g WHERE g.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "GpSolicitudComentartios.findByTerminalCrear", query = "SELECT g FROM GpSolicitudComentartios g WHERE g.terminalCrear = :terminalCrear"),
    @NamedQuery(name = "GpSolicitudComentartios.findByFechaHoraCrea", query = "SELECT g FROM GpSolicitudComentartios g WHERE g.fechaHoraCrea = :fechaHoraCrea")})
public class GpSolicitudComentartios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_tipo")
    private int maeTipo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 4096)
    @Column(name = "comentario")
    private String comentario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "terminal_crear")
    private String terminalCrear;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @JoinColumn(name = "gp_solicitudes_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GpSolicitudes gpSolicitudesId;

    public GpSolicitudComentartios() {
    }

    public GpSolicitudComentartios(Integer id) {
        this.id = id;
    }

    public GpSolicitudComentartios(Integer id, int maeTipo, String comentario, String usuarioCrea, String terminalCrear, Date fechaHoraCrea) {
        this.id = id;
        this.maeTipo = maeTipo;
        this.comentario = comentario;
        this.usuarioCrea = usuarioCrea;
        this.terminalCrear = terminalCrear;
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getMaeTipo() {
        return maeTipo;
    }

    public void setMaeTipo(int maeTipo) {
        this.maeTipo = maeTipo;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public String getTerminalCrear() {
        return terminalCrear;
    }

    public void setTerminalCrear(String terminalCrear) {
        this.terminalCrear = terminalCrear;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public GpSolicitudes getGpSolicitudesId() {
        return gpSolicitudesId;
    }

    public void setGpSolicitudesId(GpSolicitudes gpSolicitudesId) {
        this.gpSolicitudesId = gpSolicitudesId;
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
        if (!(object instanceof GpSolicitudComentartios)) {
            return false;
        }
        GpSolicitudComentartios other = (GpSolicitudComentartios) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.GpSolicitudComentartios[ id=" + id + " ]";
    }
    
}
