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
@Table(name = "cm_rev_entregas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmRevEntregas.findAll", query = "SELECT c FROM CmRevEntregas c"),
    @NamedQuery(name = "CmRevEntregas.findById", query = "SELECT c FROM CmRevEntregas c WHERE c.id = :id"),
    @NamedQuery(name = "CmRevEntregas.findByEntrega", query = "SELECT c FROM CmRevEntregas c WHERE c.entrega = :entrega"),
    @NamedQuery(name = "CmRevEntregas.findByFactura", query = "SELECT c FROM CmRevEntregas c WHERE c.factura = :factura"),
    @NamedQuery(name = "CmRevEntregas.findByUsuarioCrea", query = "SELECT c FROM CmRevEntregas c WHERE c.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "CmRevEntregas.findByTerminalCrea", query = "SELECT c FROM CmRevEntregas c WHERE c.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "CmRevEntregas.findByFechaHoraCrea", query = "SELECT c FROM CmRevEntregas c WHERE c.fechaHoraCrea = :fechaHoraCrea")})
public class CmRevEntregas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "entrega")
    private int entrega;
    @Size(max = 16)
    @Column(name = "factura")
    private String factura;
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
    @JoinColumn(name = "cm_rev_autorizaciones_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private CmRevAutorizaciones cmRevAutorizacionesId;

    public CmRevEntregas() {
    }

    public CmRevEntregas(Integer id) {
        this.id = id;
    }

    public CmRevEntregas(Integer id, int entrega, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.entrega = entrega;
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

    public int getEntrega() {
        return entrega;
    }

    public void setEntrega(int entrega) {
        this.entrega = entrega;
    }

    public String getFactura() {
        return factura;
    }

    public void setFactura(String factura) {
        this.factura = factura;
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

    public CmRevAutorizaciones getCmRevAutorizacionesId() {
        return cmRevAutorizacionesId;
    }

    public void setCmRevAutorizacionesId(CmRevAutorizaciones cmRevAutorizacionesId) {
        this.cmRevAutorizacionesId = cmRevAutorizacionesId;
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
        if (!(object instanceof CmRevEntregas)) {
            return false;
        }
        CmRevEntregas other = (CmRevEntregas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.CmRevEntregas[ id=" + id + " ]";
    }
    
}
