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
 * @author drgiraldo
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
    , @NamedQuery(name = "CmDetalles.findByConsecutivoItem", query = "SELECT c FROM CmDetalles c WHERE c.consecutivoItem = :consecutivoItem")
    , @NamedQuery(name = "CmDetalles.findByCodigoServicio", query = "SELECT c FROM CmDetalles c WHERE c.codigoServicio = :codigoServicio")
    , @NamedQuery(name = "CmDetalles.findByNombreServicio", query = "SELECT c FROM CmDetalles c WHERE c.nombreServicio = :nombreServicio")
    , @NamedQuery(name = "CmDetalles.findByRadicadoGlosa", query = "SELECT c FROM CmDetalles c WHERE c.radicadoGlosa = :radicadoGlosa")
    , @NamedQuery(name = "CmDetalles.findByMotivoGlosa", query = "SELECT c FROM CmDetalles c WHERE c.motivoGlosa = :motivoGlosa")
    , @NamedQuery(name = "CmDetalles.findByValorTotalDetalle", query = "SELECT c FROM CmDetalles c WHERE c.valorTotalDetalle = :valorTotalDetalle")
    , @NamedQuery(name = "CmDetalles.findByValorCopago", query = "SELECT c FROM CmDetalles c WHERE c.valorCopago = :valorCopago")
    , @NamedQuery(name = "CmDetalles.findByValorFacturado", query = "SELECT c FROM CmDetalles c WHERE c.valorFacturado = :valorFacturado")
    , @NamedQuery(name = "CmDetalles.findByValorPagado", query = "SELECT c FROM CmDetalles c WHERE c.valorPagado = :valorPagado")
    , @NamedQuery(name = "CmDetalles.findByValorPendiente", query = "SELECT c FROM CmDetalles c WHERE c.valorPendiente = :valorPendiente")
    , @NamedQuery(name = "CmDetalles.findByValorPendienteActual", query = "SELECT c FROM CmDetalles c WHERE c.valorPendienteActual = :valorPendienteActual")
    , @NamedQuery(name = "CmDetalles.findByValorAceptadoIps", query = "SELECT c FROM CmDetalles c WHERE c.valorAceptadoIps = :valorAceptadoIps")
    , @NamedQuery(name = "CmDetalles.findByValorPagadoEps", query = "SELECT c FROM CmDetalles c WHERE c.valorPagadoEps = :valorPagadoEps")
    , @NamedQuery(name = "CmDetalles.findByPorcentajePagadoEps", query = "SELECT c FROM CmDetalles c WHERE c.porcentajePagadoEps = :porcentajePagadoEps")
    , @NamedQuery(name = "CmDetalles.findByPorcentajeAceptadoIps", query = "SELECT c FROM CmDetalles c WHERE c.porcentajeAceptadoIps = :porcentajeAceptadoIps")
    , @NamedQuery(name = "CmDetalles.findByUsuarioCrea", query = "SELECT c FROM CmDetalles c WHERE c.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "CmDetalles.findByTerminalCrea", query = "SELECT c FROM CmDetalles c WHERE c.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "CmDetalles.findByFechaHoraCrea", query = "SELECT c FROM CmDetalles c WHERE c.fechaHoraCrea = :fechaHoraCrea")
    , @NamedQuery(name = "CmDetalles.findByUsuarioModifica", query = "SELECT c FROM CmDetalles c WHERE c.usuarioModifica = :usuarioModifica")
    , @NamedQuery(name = "CmDetalles.findByTerminalModifica", query = "SELECT c FROM CmDetalles c WHERE c.terminalModifica = :terminalModifica")
    , @NamedQuery(name = "CmDetalles.findByFechaHoraModifica", query = "SELECT c FROM CmDetalles c WHERE c.fechaHoraModifica = :fechaHoraModifica")})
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
    @Column(name = "consecutivo_item")
    private int consecutivoItem;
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
    @Column(name = "radicado_glosa")
    private Integer radicadoGlosa;
    @Size(max = 512)
    @Column(name = "motivo_glosa")
    private String motivoGlosa;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_total_detalle")
    private BigDecimal valorTotalDetalle;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_copago")
    private BigDecimal valorCopago;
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
    @Column(name = "valor_pendiente")
    private BigDecimal valorPendiente;
    @Column(name = "valor_pendiente_actual")
    private BigDecimal valorPendienteActual;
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
    @Column(name = "valor_pagado_eps")
    private BigDecimal valorPagadoEps;
    @Column(name = "porcentaje_pagado_eps")
    private BigDecimal porcentajePagadoEps;
    @Column(name = "porcentaje_aceptado _ips")
    private BigDecimal porcentajeAceptadoIps;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "observacion_respuesta_detalles")
    private String observacionRespuestaDetalles;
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
    @Size(max = 45)
    @Column(name = "usuario_modifica")
    private String usuarioModifica;
    @Size(max = 45)
    @Column(name = "terminal_modifica")
    private String terminalModifica;
    @Column(name = "fecha_hora_modifica")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraModifica;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cmDetallesId")
    private List<CmConceptosContables> cmConceptosContablesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cmDetallesId")
    private List<CmGlosaRespuestaDetalles> cmGlosaRespuestaDetallesList;
    @JoinColumn(name = "cm_facturas_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private CmFacturas cmFacturasId;

    public CmDetalles() {
    }

    public CmDetalles(Integer id) {
        this.id = id;
    }

    public CmDetalles(Integer id, String tipoDocumento, String documento, String nombreCompletoAfiliado, int consecutivoItem, String codigoServicio, String nombreServicio, BigDecimal valorTotalDetalle, BigDecimal valorCopago, BigDecimal valorFacturado, BigDecimal valorPagado, BigDecimal valorPendiente, BigDecimal valorAceptadoIps, String observacion, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.tipoDocumento = tipoDocumento;
        this.documento = documento;
        this.nombreCompletoAfiliado = nombreCompletoAfiliado;
        this.consecutivoItem = consecutivoItem;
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

    public int getConsecutivoItem() {
        return consecutivoItem;
    }

    public void setConsecutivoItem(int consecutivoItem) {
        this.consecutivoItem = consecutivoItem;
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

    public Integer getRadicadoGlosa() {
        return radicadoGlosa;
    }

    public void setRadicadoGlosa(Integer radicadoGlosa) {
        this.radicadoGlosa = radicadoGlosa;
    }

    public String getMotivoGlosa() {
        return motivoGlosa;
    }

    public void setMotivoGlosa(String motivoGlosa) {
        this.motivoGlosa = motivoGlosa;
    }

    public BigDecimal getValorTotalDetalle() {
        return valorTotalDetalle;
    }

    public void setValorTotalDetalle(BigDecimal valorTotalDetalle) {
        this.valorTotalDetalle = valorTotalDetalle;
    }

    public BigDecimal getValorCopago() {
        return valorCopago;
    }

    public void setValorCopago(BigDecimal valorCopago) {
        this.valorCopago = valorCopago;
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

    public BigDecimal getValorPendiente() {
        return valorPendiente;
    }

    public void setValorPendiente(BigDecimal valorPendiente) {
        this.valorPendiente = valorPendiente;
    }

    public BigDecimal getValorPendienteActual() {
        return valorPendienteActual;
    }

    public void setValorPendienteActual(BigDecimal valorPendienteActual) {
        this.valorPendienteActual = valorPendienteActual;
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

    public BigDecimal getValorPagadoEps() {
        return valorPagadoEps;
    }

    public void setValorPagadoEps(BigDecimal valorPagadoEps) {
        this.valorPagadoEps = valorPagadoEps;
    }

    public BigDecimal getPorcentajePagadoEps() {
        return porcentajePagadoEps;
    }

    public void setPorcentajePagadoEps(BigDecimal porcentajePagadoEps) {
        this.porcentajePagadoEps = porcentajePagadoEps;
    }

    public BigDecimal getPorcentajeAceptadoIps() {
        return porcentajeAceptadoIps;
    }

    public void setPorcentajeAceptadoIps(BigDecimal porcentajeAceptadoIps) {
        this.porcentajeAceptadoIps = porcentajeAceptadoIps;
    }

    public String getObservacionRespuestaDetalles() {
        return observacionRespuestaDetalles;
    }

    public void setObservacionRespuestaDetalles(String observacionRespuestaDetalles) {
        this.observacionRespuestaDetalles = observacionRespuestaDetalles;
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

    @XmlTransient
    public List<CmConceptosContables> getCmConceptosContablesList() {
        return cmConceptosContablesList;
    }

    public void setCmConceptosContablesList(List<CmConceptosContables> cmConceptosContablesList) {
        this.cmConceptosContablesList = cmConceptosContablesList;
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
