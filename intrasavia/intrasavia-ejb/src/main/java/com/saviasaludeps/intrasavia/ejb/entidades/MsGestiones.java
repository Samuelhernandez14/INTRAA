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
@Table(name = "ms_gestiones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MsGestiones.findAll", query = "SELECT m FROM MsGestiones m"),
    @NamedQuery(name = "MsGestiones.findById", query = "SELECT m FROM MsGestiones m WHERE m.id = :id"),
    @NamedQuery(name = "MsGestiones.findByPublica", query = "SELECT m FROM MsGestiones m WHERE m.publica = :publica"),
    @NamedQuery(name = "MsGestiones.findByDescripcion", query = "SELECT m FROM MsGestiones m WHERE m.descripcion = :descripcion"),
    @NamedQuery(name = "MsGestiones.findByUsuarioCrea", query = "SELECT m FROM MsGestiones m WHERE m.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "MsGestiones.findByTerminalCrea", query = "SELECT m FROM MsGestiones m WHERE m.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "MsGestiones.findByFechaHoraCrea", query = "SELECT m FROM MsGestiones m WHERE m.fechaHoraCrea = :fechaHoraCrea")})
public class MsGestiones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "publica")
    private boolean publica;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 4096)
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
    @JoinColumn(name = "ms_solicitudes_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MsSolicitudes msSolicitudesId;
    @JoinColumn(name = "ms_tikets_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private MsTikets msTiketsId;
    @OneToMany(mappedBy = "msGestionesId", fetch = FetchType.LAZY)
    private List<MsAdjuntos> msAdjuntosList;

    public MsGestiones() {
    }

    public MsGestiones(Integer id) {
        this.id = id;
    }

    public MsGestiones(Integer id, boolean publica, String descripcion, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.publica = publica;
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

    public boolean getPublica() {
        return publica;
    }

    public void setPublica(boolean publica) {
        this.publica = publica;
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

    @XmlTransient
    public List<MsAdjuntos> getMsAdjuntosList() {
        return msAdjuntosList;
    }

    public void setMsAdjuntosList(List<MsAdjuntos> msAdjuntosList) {
        this.msAdjuntosList = msAdjuntosList;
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
        if (!(object instanceof MsGestiones)) {
            return false;
        }
        MsGestiones other = (MsGestiones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MsGestiones[ id=" + id + " ]";
    }
    
}
