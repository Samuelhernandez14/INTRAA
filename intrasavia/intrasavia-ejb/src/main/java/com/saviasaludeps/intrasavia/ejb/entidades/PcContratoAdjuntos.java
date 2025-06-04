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
@Table(name = "pc_contrato_adjuntos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PcContratoAdjuntos.findAll", query = "SELECT p FROM PcContratoAdjuntos p"),
    @NamedQuery(name = "PcContratoAdjuntos.findById", query = "SELECT p FROM PcContratoAdjuntos p WHERE p.id = :id"),
    @NamedQuery(name = "PcContratoAdjuntos.findByTipoAdjunto", query = "SELECT p FROM PcContratoAdjuntos p WHERE p.tipoAdjunto = :tipoAdjunto"),
    @NamedQuery(name = "PcContratoAdjuntos.findByAdjunto", query = "SELECT p FROM PcContratoAdjuntos p WHERE p.adjunto = :adjunto"),
    @NamedQuery(name = "PcContratoAdjuntos.findByUsuarioCrea", query = "SELECT p FROM PcContratoAdjuntos p WHERE p.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "PcContratoAdjuntos.findByTerminalCrea", query = "SELECT p FROM PcContratoAdjuntos p WHERE p.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "PcContratoAdjuntos.findByFechaHoraCrea", query = "SELECT p FROM PcContratoAdjuntos p WHERE p.fechaHoraCrea = :fechaHoraCrea")})
public class PcContratoAdjuntos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo_adjunto")
    private int tipoAdjunto;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 256)
    @Column(name = "adjunto")
    private String adjunto;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "terminal_crea")
    private String terminalCrea;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @JoinColumn(name = "pc_contratos_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private PcContratos pcContratosId;

    public PcContratoAdjuntos() {
    }

    public PcContratoAdjuntos(Integer id) {
        this.id = id;
    }

    public PcContratoAdjuntos(Integer id, int tipoAdjunto, String adjunto, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.tipoAdjunto = tipoAdjunto;
        this.adjunto = adjunto;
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

    public int getTipoAdjunto() {
        return tipoAdjunto;
    }

    public void setTipoAdjunto(int tipoAdjunto) {
        this.tipoAdjunto = tipoAdjunto;
    }

    public String getAdjunto() {
        return adjunto;
    }

    public void setAdjunto(String adjunto) {
        this.adjunto = adjunto;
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

    public PcContratos getPcContratosId() {
        return pcContratosId;
    }

    public void setPcContratosId(PcContratos pcContratosId) {
        this.pcContratosId = pcContratosId;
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
        if (!(object instanceof PcContratoAdjuntos)) {
            return false;
        }
        PcContratoAdjuntos other = (PcContratoAdjuntos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.PcContratoAdjuntos[ id=" + id + " ]";
    }
    
}
