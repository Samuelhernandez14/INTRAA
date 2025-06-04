/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name = "pc_contrato_pagos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PcContratoPagos.findAll", query = "SELECT p FROM PcContratoPagos p"),
    @NamedQuery(name = "PcContratoPagos.findById", query = "SELECT p FROM PcContratoPagos p WHERE p.id = :id"),
    @NamedQuery(name = "PcContratoPagos.findByValorAcordado", query = "SELECT p FROM PcContratoPagos p WHERE p.valorAcordado = :valorAcordado"),
    @NamedQuery(name = "PcContratoPagos.findByFechaAcordada", query = "SELECT p FROM PcContratoPagos p WHERE p.fechaAcordada = :fechaAcordada"),
    @NamedQuery(name = "PcContratoPagos.findByCondicion", query = "SELECT p FROM PcContratoPagos p WHERE p.condicion = :condicion"),
    @NamedQuery(name = "PcContratoPagos.findByFechaPagado", query = "SELECT p FROM PcContratoPagos p WHERE p.fechaPagado = :fechaPagado"),
    @NamedQuery(name = "PcContratoPagos.findByValorPagado", query = "SELECT p FROM PcContratoPagos p WHERE p.valorPagado = :valorPagado"),
    @NamedQuery(name = "PcContratoPagos.findByDescripcion", query = "SELECT p FROM PcContratoPagos p WHERE p.descripcion = :descripcion"),
    @NamedQuery(name = "PcContratoPagos.findByAdjunto", query = "SELECT p FROM PcContratoPagos p WHERE p.adjunto = :adjunto"),
    @NamedQuery(name = "PcContratoPagos.findByUsuarioCrea", query = "SELECT p FROM PcContratoPagos p WHERE p.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "PcContratoPagos.findByTerminalCrea", query = "SELECT p FROM PcContratoPagos p WHERE p.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "PcContratoPagos.findByFechaHoraCrea", query = "SELECT p FROM PcContratoPagos p WHERE p.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "PcContratoPagos.findByUsuarioModifica", query = "SELECT p FROM PcContratoPagos p WHERE p.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "PcContratoPagos.findByTerminalModifica", query = "SELECT p FROM PcContratoPagos p WHERE p.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "PcContratoPagos.findByFechaHoraModifica", query = "SELECT p FROM PcContratoPagos p WHERE p.fechaHoraModifica = :fechaHoraModifica")})
public class PcContratoPagos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "valor_acordado")
    private BigDecimal valorAcordado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_acordada")
    @Temporal(TemporalType.DATE)
    private Date fechaAcordada;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2048)
    @Column(name = "condicion")
    private String condicion;
    @Column(name = "fecha_pagado")
    @Temporal(TemporalType.DATE)
    private Date fechaPagado;
    @Column(name = "valor_pagado")
    private BigDecimal valorPagado;
    @Size(max = 2048)
    @Column(name = "descripcion")
    private String descripcion;
    @Size(max = 256)
    @Column(name = "adjunto")
    private String adjunto;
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
    @Size(max = 128)
    @Column(name = "usuario_modifica")
    private String usuarioModifica;
    @Size(max = 16)
    @Column(name = "terminal_modifica")
    private String terminalModifica;
    @Column(name = "fecha_hora_modifica")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraModifica;
    @JoinColumn(name = "pc_contratos_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private PcContratos pcContratosId;

    public PcContratoPagos() {
    }

    public PcContratoPagos(Integer id) {
        this.id = id;
    }

    public PcContratoPagos(Integer id, Date fechaAcordada, String condicion, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.fechaAcordada = fechaAcordada;
        this.condicion = condicion;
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

    public BigDecimal getValorAcordado() {
        return valorAcordado;
    }

    public void setValorAcordado(BigDecimal valorAcordado) {
        this.valorAcordado = valorAcordado;
    }

    public Date getFechaAcordada() {
        return fechaAcordada;
    }

    public void setFechaAcordada(Date fechaAcordada) {
        this.fechaAcordada = fechaAcordada;
    }

    public String getCondicion() {
        return condicion;
    }

    public void setCondicion(String condicion) {
        this.condicion = condicion;
    }

    public Date getFechaPagado() {
        return fechaPagado;
    }

    public void setFechaPagado(Date fechaPagado) {
        this.fechaPagado = fechaPagado;
    }

    public BigDecimal getValorPagado() {
        return valorPagado;
    }

    public void setValorPagado(BigDecimal valorPagado) {
        this.valorPagado = valorPagado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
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

    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    public String getTerminalModifica() {
        return terminalModifica;
    }

    public void setTerminalModifica(String terminalModifica) {
        this.terminalModifica = terminalModifica;
    }

    public Date getFechaHoraModifica() {
        return fechaHoraModifica;
    }

    public void setFechaHoraModifica(Date fechaHoraModifica) {
        this.fechaHoraModifica = fechaHoraModifica;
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
        if (!(object instanceof PcContratoPagos)) {
            return false;
        }
        PcContratoPagos other = (PcContratoPagos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.PcContratoPagos[ id=" + id + " ]";
    }
    
}
