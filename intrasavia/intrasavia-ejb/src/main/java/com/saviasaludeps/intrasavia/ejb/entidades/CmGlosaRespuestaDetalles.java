/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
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
 * @author rpalacios
 */
@Entity
@Table(name = "cm_glosa_respuesta_detalles")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmGlosaRespuestaDetalles.findAll", query = "SELECT c FROM CmGlosaRespuestaDetalles c")
    , @NamedQuery(name = "CmGlosaRespuestaDetalles.findById", query = "SELECT c FROM CmGlosaRespuestaDetalles c WHERE c.id = :id")
    , @NamedQuery(name = "CmGlosaRespuestaDetalles.findByDocumento", query = "SELECT c FROM CmGlosaRespuestaDetalles c WHERE c.documento = :documento")
    , @NamedQuery(name = "CmGlosaRespuestaDetalles.findByValorCobroDetalle", query = "SELECT c FROM CmGlosaRespuestaDetalles c WHERE c.valorCobroDetalle = :valorCobroDetalle")
    , @NamedQuery(name = "CmGlosaRespuestaDetalles.findByValorFacturado", query = "SELECT c FROM CmGlosaRespuestaDetalles c WHERE c.valorFacturado = :valorFacturado")
    , @NamedQuery(name = "CmGlosaRespuestaDetalles.findByValorPagado", query = "SELECT c FROM CmGlosaRespuestaDetalles c WHERE c.valorPagado = :valorPagado")
    , @NamedQuery(name = "CmGlosaRespuestaDetalles.findByValorPagadoEps", query = "SELECT c FROM CmGlosaRespuestaDetalles c WHERE c.valorPagadoEps = :valorPagadoEps")
    , @NamedQuery(name = "CmGlosaRespuestaDetalles.findByValorPendiente", query = "SELECT c FROM CmGlosaRespuestaDetalles c WHERE c.valorPendiente = :valorPendiente")
    , @NamedQuery(name = "CmGlosaRespuestaDetalles.findByValorAceptadoIps", query = "SELECT c FROM CmGlosaRespuestaDetalles c WHERE c.valorAceptadoIps = :valorAceptadoIps")
    , @NamedQuery(name = "CmGlosaRespuestaDetalles.findByUsuarioCrea", query = "SELECT c FROM CmGlosaRespuestaDetalles c WHERE c.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "CmGlosaRespuestaDetalles.findByTerminalCrea", query = "SELECT c FROM CmGlosaRespuestaDetalles c WHERE c.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "CmGlosaRespuestaDetalles.findByFechaHoraCrea", query = "SELECT c FROM CmGlosaRespuestaDetalles c WHERE c.fechaHoraCrea = :fechaHoraCrea")})
public class CmGlosaRespuestaDetalles implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "documento")
    private String documento;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_cobro_detalle")
    private short valorCobroDetalle;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_facturado")
    private short valorFacturado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_pagado")
    private short valorPagado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_pagado_eps")
    private short valorPagadoEps;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_pendiente")
    private short valorPendiente;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_aceptado_ips")
    private short valorAceptadoIps;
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
    @Column(name = "terminal_crea")
    private String terminalCrea;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @JoinColumn(name = "cm_glosa_respuestas_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private CmGlosaRespuestas cmGlosaRespuestasId;
    @JoinColumn(name = "cm_glosas_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private CmGlosas cmGlosasId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cmGlosaRespuestaDetallesId")
    private List<CmSeguimientoTransaccion> cmSeguimientoTransaccionList;

    public CmGlosaRespuestaDetalles() {
    }

    public CmGlosaRespuestaDetalles(Integer id) {
        this.id = id;
    }

    public CmGlosaRespuestaDetalles(Integer id, String documento, short valorCobroDetalle, short valorFacturado, short valorPagado, short valorPagadoEps, short valorPendiente, short valorAceptadoIps, String observacion, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.documento = documento;
        this.valorCobroDetalle = valorCobroDetalle;
        this.valorFacturado = valorFacturado;
        this.valorPagado = valorPagado;
        this.valorPagadoEps = valorPagadoEps;
        this.valorPendiente = valorPendiente;
        this.valorAceptadoIps = valorAceptadoIps;
        this.observacion = observacion;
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

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public short getValorCobroDetalle() {
        return valorCobroDetalle;
    }

    public void setValorCobroDetalle(short valorCobroDetalle) {
        this.valorCobroDetalle = valorCobroDetalle;
    }

    public short getValorFacturado() {
        return valorFacturado;
    }

    public void setValorFacturado(short valorFacturado) {
        this.valorFacturado = valorFacturado;
    }

    public short getValorPagado() {
        return valorPagado;
    }

    public void setValorPagado(short valorPagado) {
        this.valorPagado = valorPagado;
    }

    public short getValorPagadoEps() {
        return valorPagadoEps;
    }

    public void setValorPagadoEps(short valorPagadoEps) {
        this.valorPagadoEps = valorPagadoEps;
    }

    public short getValorPendiente() {
        return valorPendiente;
    }

    public void setValorPendiente(short valorPendiente) {
        this.valorPendiente = valorPendiente;
    }

    public short getValorAceptadoIps() {
        return valorAceptadoIps;
    }

    public void setValorAceptadoIps(short valorAceptadoIps) {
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

    public CmGlosaRespuestas getCmGlosaRespuestasId() {
        return cmGlosaRespuestasId;
    }

    public void setCmGlosaRespuestasId(CmGlosaRespuestas cmGlosaRespuestasId) {
        this.cmGlosaRespuestasId = cmGlosaRespuestasId;
    }

    public CmGlosas getCmGlosasId() {
        return cmGlosasId;
    }

    public void setCmGlosasId(CmGlosas cmGlosasId) {
        this.cmGlosasId = cmGlosasId;
    }

    @XmlTransient
    public List<CmSeguimientoTransaccion> getCmSeguimientoTransaccionList() {
        return cmSeguimientoTransaccionList;
    }

    public void setCmSeguimientoTransaccionList(List<CmSeguimientoTransaccion> cmSeguimientoTransaccionList) {
        this.cmSeguimientoTransaccionList = cmSeguimientoTransaccionList;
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
        if (!(object instanceof CmGlosaRespuestaDetalles)) {
            return false;
        }
        CmGlosaRespuestaDetalles other = (CmGlosaRespuestaDetalles) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.CmGlosaRespuestaDetalles[ id=" + id + " ]";
    }
    
}
