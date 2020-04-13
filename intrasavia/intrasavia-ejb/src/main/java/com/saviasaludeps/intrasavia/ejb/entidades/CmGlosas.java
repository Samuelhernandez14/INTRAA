/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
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
 * @author Admin}
 */
@Entity
@Table(name = "cm_glosas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmGlosas.findAll", query = "SELECT c FROM CmGlosas c")
    , @NamedQuery(name = "CmGlosas.findById", query = "SELECT c FROM CmGlosas c WHERE c.id = :id")
    , @NamedQuery(name = "CmGlosas.findByValorCobroDetalle", query = "SELECT c FROM CmGlosas c WHERE c.valorCobroDetalle = :valorCobroDetalle")
    , @NamedQuery(name = "CmGlosas.findByValorFacturado", query = "SELECT c FROM CmGlosas c WHERE c.valorFacturado = :valorFacturado")
    , @NamedQuery(name = "CmGlosas.findByValorPagado", query = "SELECT c FROM CmGlosas c WHERE c.valorPagado = :valorPagado")
    , @NamedQuery(name = "CmGlosas.findByValorPagadoEps", query = "SELECT c FROM CmGlosas c WHERE c.valorPagadoEps = :valorPagadoEps")
    , @NamedQuery(name = "CmGlosas.findByValorPendiente", query = "SELECT c FROM CmGlosas c WHERE c.valorPendiente = :valorPendiente")
    , @NamedQuery(name = "CmGlosas.findByValorAceptadoIps", query = "SELECT c FROM CmGlosas c WHERE c.valorAceptadoIps = :valorAceptadoIps")
    , @NamedQuery(name = "CmGlosas.findByUsuarioCrea", query = "SELECT c FROM CmGlosas c WHERE c.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "CmGlosas.findByTerminaCrea", query = "SELECT c FROM CmGlosas c WHERE c.terminaCrea = :terminaCrea")
    , @NamedQuery(name = "CmGlosas.findByFechaHoraCrea", query = "SELECT c FROM CmGlosas c WHERE c.fechaHoraCrea = :fechaHoraCrea")})
public class CmGlosas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_cobro_detalle")
    private BigDecimal valorCobroDetalle;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_facturado")
    private BigDecimal valorFacturado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_pagado")
    private BigDecimal valorPagado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_pagado_eps")
    private BigDecimal valorPagadoEps;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_pendiente")
    private BigDecimal valorPendiente;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_aceptado_ips")
    private BigDecimal valorAceptadoIps;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 2147483647)
    @Column(name = "observacion")
    private String observacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "termina_crea")
    private String terminaCrea;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cmGlosasId")
    private List<CmGlosaRespuestaDetalles> cmGlosaRespuestaDetallesList;
    @JoinColumn(name = "cm_facturas_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private CmFacturas cmFacturasId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cmGlosasId")
    private List<CmDetalles> cmDetallesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cmGlosasId")
    private List<CmDetallesConciliacion> cmDetallesConciliacionList;

    public CmGlosas() {
    }

    public CmGlosas(Integer id) {
        this.id = id;
    }

    public CmGlosas(Integer id, BigDecimal valorCobroDetalle, BigDecimal valorFacturado, BigDecimal valorPagado, BigDecimal valorPagadoEps, BigDecimal valorPendiente, BigDecimal valorAceptadoIps, String observacion, String usuarioCrea, String terminaCrea, Date fechaHoraCrea) {
        this.id = id;
        this.valorCobroDetalle = valorCobroDetalle;
        this.valorFacturado = valorFacturado;
        this.valorPagado = valorPagado;
        this.valorPagadoEps = valorPagadoEps;
        this.valorPendiente = valorPendiente;
        this.valorAceptadoIps = valorAceptadoIps;
        this.observacion = observacion;
        this.usuarioCrea = usuarioCrea;
        this.terminaCrea = terminaCrea;
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigDecimal getValorCobroDetalle() {
        return valorCobroDetalle;
    }

    public void setValorCobroDetalle(BigDecimal valorCobroDetalle) {
        this.valorCobroDetalle = valorCobroDetalle;
    }

    public BigDecimal getValorFacturado() {
        return valorFacturado;
    }

    public void setValorFacturado(BigDecimal valorFacturado) {
        this.valorFacturado = valorFacturado;
    }

    public BigDecimal getValorPagado() {
        return valorPagado;
    }

    public void setValorPagado(BigDecimal valorPagado) {
        this.valorPagado = valorPagado;
    }

    public BigDecimal getValorPagadoEps() {
        return valorPagadoEps;
    }

    public void setValorPagadoEps(BigDecimal valorPagadoEps) {
        this.valorPagadoEps = valorPagadoEps;
    }

    public BigDecimal getValorPendiente() {
        return valorPendiente;
    }

    public void setValorPendiente(BigDecimal valorPendiente) {
        this.valorPendiente = valorPendiente;
    }

    public BigDecimal getValorAceptadoIps() {
        return valorAceptadoIps;
    }

    public void setValorAceptadoIps(BigDecimal valorAceptadoIps) {
        this.valorAceptadoIps = valorAceptadoIps;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public String getTerminaCrea() {
        return terminaCrea;
    }

    public void setTerminaCrea(String terminaCrea) {
        this.terminaCrea = terminaCrea;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    @XmlTransient
    public List<CmGlosaRespuestaDetalles> getCmGlosaRespuestaDetallesList() {
        return cmGlosaRespuestaDetallesList;
    }

    public void setCmGlosaRespuestaDetallesList(List<CmGlosaRespuestaDetalles> cmGlosaRespuestaDetallesList) {
        this.cmGlosaRespuestaDetallesList = cmGlosaRespuestaDetallesList;
    }

    public CmFacturas getCmFacturasId() {
        return cmFacturasId;
    }

    public void setCmFacturasId(CmFacturas cmFacturasId) {
        this.cmFacturasId = cmFacturasId;
    }

    @XmlTransient
    public List<CmDetalles> getCmDetallesList() {
        return cmDetallesList;
    }

    public void setCmDetallesList(List<CmDetalles> cmDetallesList) {
        this.cmDetallesList = cmDetallesList;
    }

    @XmlTransient
    public List<CmDetallesConciliacion> getCmDetallesConciliacionList() {
        return cmDetallesConciliacionList;
    }

    public void setCmDetallesConciliacionList(List<CmDetallesConciliacion> cmDetallesConciliacionList) {
        this.cmDetallesConciliacionList = cmDetallesConciliacionList;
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
        if (!(object instanceof CmGlosas)) {
            return false;
        }
        CmGlosas other = (CmGlosas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.CmGlosas[ id=" + id + " ]";
    }
    
}
