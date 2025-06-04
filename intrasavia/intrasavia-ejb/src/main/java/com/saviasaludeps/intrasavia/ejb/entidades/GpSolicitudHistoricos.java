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
@Table(name = "gp_solicitud_historicos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GpSolicitudHistoricos.findAll", query = "SELECT g FROM GpSolicitudHistoricos g"),
    @NamedQuery(name = "GpSolicitudHistoricos.findById", query = "SELECT g FROM GpSolicitudHistoricos g WHERE g.id = :id"),
    @NamedQuery(name = "GpSolicitudHistoricos.findByTipo", query = "SELECT g FROM GpSolicitudHistoricos g WHERE g.tipo = :tipo"),
    @NamedQuery(name = "GpSolicitudHistoricos.findByMaeEstado", query = "SELECT g FROM GpSolicitudHistoricos g WHERE g.maeEstado = :maeEstado"),
    @NamedQuery(name = "GpSolicitudHistoricos.findByDescripcion", query = "SELECT g FROM GpSolicitudHistoricos g WHERE g.descripcion = :descripcion"),
    @NamedQuery(name = "GpSolicitudHistoricos.findByUsuarioCrea", query = "SELECT g FROM GpSolicitudHistoricos g WHERE g.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "GpSolicitudHistoricos.findByTerminalCrea", query = "SELECT g FROM GpSolicitudHistoricos g WHERE g.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "GpSolicitudHistoricos.findByFechaHoraCrea", query = "SELECT g FROM GpSolicitudHistoricos g WHERE g.fechaHoraCrea = :fechaHoraCrea")})
public class GpSolicitudHistoricos implements Serializable {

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
    @Column(name = "mae_estado")
    private int maeEstado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 4098)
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
    @JoinColumn(name = "gp_solicitudes_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GpSolicitudes gpSolicitudesId;
    @JoinColumn(name = "personas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntPersonas personasId;
    @OneToMany(mappedBy = "gpSolicitudHistoricosId", fetch = FetchType.LAZY)
    private List<GpSolicitudAdjuntos> gpSolicitudAdjuntosList;

    public GpSolicitudHistoricos() {
    }

    public GpSolicitudHistoricos(Integer id) {
        this.id = id;
    }

    public GpSolicitudHistoricos(Integer id, int tipo, int maeEstado, String descripcion, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.tipo = tipo;
        this.maeEstado = maeEstado;
        this.descripcion = descripcion;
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

    public int getMaeEstado() {
        return maeEstado;
    }

    public void setMaeEstado(int maeEstado) {
        this.maeEstado = maeEstado;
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

    public GpSolicitudes getGpSolicitudesId() {
        return gpSolicitudesId;
    }

    public void setGpSolicitudesId(GpSolicitudes gpSolicitudesId) {
        this.gpSolicitudesId = gpSolicitudesId;
    }

    public IntPersonas getPersonasId() {
        return personasId;
    }

    public void setPersonasId(IntPersonas personasId) {
        this.personasId = personasId;
    }

    @XmlTransient
    public List<GpSolicitudAdjuntos> getGpSolicitudAdjuntosList() {
        return gpSolicitudAdjuntosList;
    }

    public void setGpSolicitudAdjuntosList(List<GpSolicitudAdjuntos> gpSolicitudAdjuntosList) {
        this.gpSolicitudAdjuntosList = gpSolicitudAdjuntosList;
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
        if (!(object instanceof GpSolicitudHistoricos)) {
            return false;
        }
        GpSolicitudHistoricos other = (GpSolicitudHistoricos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.GpSolicitudHistoricos[ id=" + id + " ]";
    }
    
}
