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
import javax.persistence.Lob;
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
 * @author rpalacios
 */
@Entity
@Table(name = "cm_detalles")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmDetalles.findAll", query = "SELECT c FROM CmDetalles c")
    , @NamedQuery(name = "CmDetalles.findById", query = "SELECT c FROM CmDetalles c WHERE c.id = :id")
    , @NamedQuery(name = "CmDetalles.findByTipoDocumento", query = "SELECT c FROM CmDetalles c WHERE c.tipoDocumento = :tipoDocumento")
    , @NamedQuery(name = "CmDetalles.findByDocumento", query = "SELECT c FROM CmDetalles c WHERE c.documento = :documento")
    , @NamedQuery(name = "CmDetalles.findByNombreCompletoAfiliado", query = "SELECT c FROM CmDetalles c WHERE c.nombreCompletoAfiliado = :nombreCompletoAfiliado")
    , @NamedQuery(name = "CmDetalles.findByCodigoServicio", query = "SELECT c FROM CmDetalles c WHERE c.codigoServicio = :codigoServicio")
    , @NamedQuery(name = "CmDetalles.findByNombreServicio", query = "SELECT c FROM CmDetalles c WHERE c.nombreServicio = :nombreServicio")
    , @NamedQuery(name = "CmDetalles.findByValorTotalDetalle", query = "SELECT c FROM CmDetalles c WHERE c.valorTotalDetalle = :valorTotalDetalle")
    , @NamedQuery(name = "CmDetalles.findByValorCopago", query = "SELECT c FROM CmDetalles c WHERE c.valorCopago = :valorCopago")
    , @NamedQuery(name = "CmDetalles.findByValorFacturado", query = "SELECT c FROM CmDetalles c WHERE c.valorFacturado = :valorFacturado")
    , @NamedQuery(name = "CmDetalles.findByValorPagado", query = "SELECT c FROM CmDetalles c WHERE c.valorPagado = :valorPagado")
    , @NamedQuery(name = "CmDetalles.findByValorPendiente", query = "SELECT c FROM CmDetalles c WHERE c.valorPendiente = :valorPendiente")
    , @NamedQuery(name = "CmDetalles.findByValorAceptadoIps", query = "SELECT c FROM CmDetalles c WHERE c.valorAceptadoIps = :valorAceptadoIps")
    , @NamedQuery(name = "CmDetalles.findByUsuarioCrea", query = "SELECT c FROM CmDetalles c WHERE c.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "CmDetalles.findByTerminalCrea", query = "SELECT c FROM CmDetalles c WHERE c.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "CmDetalles.findByFechaHoraCrea", query = "SELECT c FROM CmDetalles c WHERE c.fechaHoraCrea = :fechaHoraCrea")
    , @NamedQuery(name = "CmDetalles.findByUsuarioModifica", query = "SELECT c FROM CmDetalles c WHERE c.usuarioModifica = :usuarioModifica")
    , @NamedQuery(name = "CmDetalles.findByTerminalModifica", query = "SELECT c FROM CmDetalles c WHERE c.terminalModifica = :terminalModifica")
    , @NamedQuery(name = "CmDetalles.findByFechaHoraModifica", query = "SELECT c FROM CmDetalles c WHERE c.fechaHoraModifica = :fechaHoraModifica")
    , @NamedQuery(name = "CmDetalles.findByCmDetallescol", query = "SELECT c FROM CmDetalles c WHERE c.cmDetallescol = :cmDetallescol")})
public class CmDetalles implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "tipo_documento")
    private String tipoDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "documento")
    private String documento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nombre_completo_afiliado")
    private String nombreCompletoAfiliado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "codigo_servicio")
    private String codigoServicio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 300)
    @Column(name = "nombre_servicio")
    private String nombreServicio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_total_detalle")
    private short valorTotalDetalle;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_copago")
    private short valorCopago;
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
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "usuario_modifica")
    private String usuarioModifica;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "terminal_modifica")
    private String terminalModifica;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_modifica")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraModifica;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "cm_detallescol")
    private String cmDetallescol;
    @JoinColumn(name = "cm_facturas_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private CmFacturas cmFacturasId;
    @JoinColumn(name = "cm_glosas_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private CmGlosas cmGlosasId;

    public CmDetalles() {
    }

    public CmDetalles(Integer id) {
        this.id = id;
    }

    public CmDetalles(Integer id, String tipoDocumento, String documento, String nombreCompletoAfiliado, String codigoServicio, String nombreServicio, short valorTotalDetalle, short valorCopago, short valorFacturado, short valorPagado, short valorPendiente, short valorAceptadoIps, String observacion, String usuarioCrea, String terminalCrea, Date fechaHoraCrea, String usuarioModifica, String terminalModifica, Date fechaHoraModifica, String cmDetallescol) {
        this.id = id;
        this.tipoDocumento = tipoDocumento;
        this.documento = documento;
        this.nombreCompletoAfiliado = nombreCompletoAfiliado;
        this.codigoServicio = codigoServicio;
        this.nombreServicio = nombreServicio;
        this.valorTotalDetalle = valorTotalDetalle;
        this.valorCopago = valorCopago;
        this.valorFacturado = valorFacturado;
        this.valorPagado = valorPagado;
        this.valorPendiente = valorPendiente;
        this.valorAceptadoIps = valorAceptadoIps;
        this.observacion = observacion;
        this.usuarioCrea = usuarioCrea;
        this.terminalCrea = terminalCrea;
        this.fechaHoraCrea = fechaHoraCrea;
        this.usuarioModifica = usuarioModifica;
        this.terminalModifica = terminalModifica;
        this.fechaHoraModifica = fechaHoraModifica;
        this.cmDetallescol = cmDetallescol;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombreCompletoAfiliado() {
        return nombreCompletoAfiliado;
    }

    public void setNombreCompletoAfiliado(String nombreCompletoAfiliado) {
        this.nombreCompletoAfiliado = nombreCompletoAfiliado;
    }

    public String getCodigoServicio() {
        return codigoServicio;
    }

    public void setCodigoServicio(String codigoServicio) {
        this.codigoServicio = codigoServicio;
    }

    public String getNombreServicio() {
        return nombreServicio;
    }

    public void setNombreServicio(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    public short getValorTotalDetalle() {
        return valorTotalDetalle;
    }

    public void setValorTotalDetalle(short valorTotalDetalle) {
        this.valorTotalDetalle = valorTotalDetalle;
    }

    public short getValorCopago() {
        return valorCopago;
    }

    public void setValorCopago(short valorCopago) {
        this.valorCopago = valorCopago;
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

    public String getCmDetallescol() {
        return cmDetallescol;
    }

    public void setCmDetallescol(String cmDetallescol) {
        this.cmDetallescol = cmDetallescol;
    }

    public CmFacturas getCmFacturasId() {
        return cmFacturasId;
    }

    public void setCmFacturasId(CmFacturas cmFacturasId) {
        this.cmFacturasId = cmFacturasId;
    }

    public CmGlosas getCmGlosasId() {
        return cmGlosasId;
    }

    public void setCmGlosasId(CmGlosas cmGlosasId) {
        this.cmGlosasId = cmGlosasId;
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
        if (!(object instanceof CmDetalles)) {
            return false;
        }
        CmDetalles other = (CmDetalles) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.CmDetalles[ id=" + id + " ]";
    }
    
}
