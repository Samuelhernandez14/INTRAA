/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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
@Table(name = "cm_cuentas_medicas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmCuentasMedicas.findAll", query = "SELECT c FROM CmCuentasMedicas c"),
    @NamedQuery(name = "CmCuentasMedicas.findByIdCuentaMedica", query = "SELECT c FROM CmCuentasMedicas c WHERE c.idCuentaMedica = :idCuentaMedica"),
    @NamedQuery(name = "CmCuentasMedicas.findByNumRadica", query = "SELECT c FROM CmCuentasMedicas c WHERE c.numRadica = :numRadica"),
    @NamedQuery(name = "CmCuentasMedicas.findByNumFactura", query = "SELECT c FROM CmCuentasMedicas c WHERE c.numFactura = :numFactura"),
    @NamedQuery(name = "CmCuentasMedicas.findByNit", query = "SELECT c FROM CmCuentasMedicas c WHERE c.nit = :nit"),
    @NamedQuery(name = "CmCuentasMedicas.findByCodHabilitacionIps", query = "SELECT c FROM CmCuentasMedicas c WHERE c.codHabilitacionIps = :codHabilitacionIps"),
    @NamedQuery(name = "CmCuentasMedicas.findByFecFactura", query = "SELECT c FROM CmCuentasMedicas c WHERE c.fecFactura = :fecFactura"),
    @NamedQuery(name = "CmCuentasMedicas.findByValorFactura", query = "SELECT c FROM CmCuentasMedicas c WHERE c.valorFactura = :valorFactura"),
    @NamedQuery(name = "CmCuentasMedicas.findByValorPagado", query = "SELECT c FROM CmCuentasMedicas c WHERE c.valorPagado = :valorPagado"),
    @NamedQuery(name = "CmCuentasMedicas.findByValorGlosa", query = "SELECT c FROM CmCuentasMedicas c WHERE c.valorGlosa = :valorGlosa"),
    @NamedQuery(name = "CmCuentasMedicas.findByValorRegistrado", query = "SELECT c FROM CmCuentasMedicas c WHERE c.valorRegistrado = :valorRegistrado"),
    @NamedQuery(name = "CmCuentasMedicas.findByValorCopago", query = "SELECT c FROM CmCuentasMedicas c WHERE c.valorCopago = :valorCopago"),
    @NamedQuery(name = "CmCuentasMedicas.findByValorDescuento", query = "SELECT c FROM CmCuentasMedicas c WHERE c.valorDescuento = :valorDescuento"),
    @NamedQuery(name = "CmCuentasMedicas.findByObservacionRadicacion", query = "SELECT c FROM CmCuentasMedicas c WHERE c.observacionRadicacion = :observacionRadicacion"),
    @NamedQuery(name = "CmCuentasMedicas.findByTipoCuenta", query = "SELECT c FROM CmCuentasMedicas c WHERE c.tipoCuenta = :tipoCuenta"),
    @NamedQuery(name = "CmCuentasMedicas.findByFecRadicacion", query = "SELECT c FROM CmCuentasMedicas c WHERE c.fecRadicacion = :fecRadicacion"),
    @NamedQuery(name = "CmCuentasMedicas.findByFecProcesoRadica", query = "SELECT c FROM CmCuentasMedicas c WHERE c.fecProcesoRadica = :fecProcesoRadica"),
    @NamedQuery(name = "CmCuentasMedicas.findByFecContable", query = "SELECT c FROM CmCuentasMedicas c WHERE c.fecContable = :fecContable"),
    @NamedQuery(name = "CmCuentasMedicas.findByValorIva", query = "SELECT c FROM CmCuentasMedicas c WHERE c.valorIva = :valorIva"),
    @NamedQuery(name = "CmCuentasMedicas.findByValorRetefuente", query = "SELECT c FROM CmCuentasMedicas c WHERE c.valorRetefuente = :valorRetefuente"),
    @NamedQuery(name = "CmCuentasMedicas.findByPeriodoCobro", query = "SELECT c FROM CmCuentasMedicas c WHERE c.periodoCobro = :periodoCobro"),
    @NamedQuery(name = "CmCuentasMedicas.findByEstadoFactura", query = "SELECT c FROM CmCuentasMedicas c WHERE c.estadoFactura = :estadoFactura"),
    @NamedQuery(name = "CmCuentasMedicas.findByValorGlosaAceptadaEps", query = "SELECT c FROM CmCuentasMedicas c WHERE c.valorGlosaAceptadaEps = :valorGlosaAceptadaEps"),
    @NamedQuery(name = "CmCuentasMedicas.findByValorGlosaAceptadaIps", query = "SELECT c FROM CmCuentasMedicas c WHERE c.valorGlosaAceptadaIps = :valorGlosaAceptadaIps"),
    @NamedQuery(name = "CmCuentasMedicas.findByDocumentoSigic", query = "SELECT c FROM CmCuentasMedicas c WHERE c.documentoSigic = :documentoSigic"),
    @NamedQuery(name = "CmCuentasMedicas.findByMotivoDevolucion", query = "SELECT c FROM CmCuentasMedicas c WHERE c.motivoDevolucion = :motivoDevolucion"),
    @NamedQuery(name = "CmCuentasMedicas.findByValorBaseGravable", query = "SELECT c FROM CmCuentasMedicas c WHERE c.valorBaseGravable = :valorBaseGravable"),
    @NamedQuery(name = "CmCuentasMedicas.findByCodEps", query = "SELECT c FROM CmCuentasMedicas c WHERE c.codEps = :codEps"),
    @NamedQuery(name = "CmCuentasMedicas.findByRegimen", query = "SELECT c FROM CmCuentasMedicas c WHERE c.regimen = :regimen"),
    @NamedQuery(name = "CmCuentasMedicas.findByRegional", query = "SELECT c FROM CmCuentasMedicas c WHERE c.regional = :regional"),
    @NamedQuery(name = "CmCuentasMedicas.findByContratoIps", query = "SELECT c FROM CmCuentasMedicas c WHERE c.contratoIps = :contratoIps"),
    @NamedQuery(name = "CmCuentasMedicas.findByValorNotaDebito", query = "SELECT c FROM CmCuentasMedicas c WHERE c.valorNotaDebito = :valorNotaDebito"),
    @NamedQuery(name = "CmCuentasMedicas.findByValorNotaCredito", query = "SELECT c FROM CmCuentasMedicas c WHERE c.valorNotaCredito = :valorNotaCredito"),
    @NamedQuery(name = "CmCuentasMedicas.findByTipoContrato", query = "SELECT c FROM CmCuentasMedicas c WHERE c.tipoContrato = :tipoContrato"),
    @NamedQuery(name = "CmCuentasMedicas.findByNumFactura2", query = "SELECT c FROM CmCuentasMedicas c WHERE c.numFactura2 = :numFactura2"),
    @NamedQuery(name = "CmCuentasMedicas.findByCodHabilitacionIps2", query = "SELECT c FROM CmCuentasMedicas c WHERE c.codHabilitacionIps2 = :codHabilitacionIps2")})
public class CmCuentasMedicas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_cuenta_medica")
    private Integer idCuentaMedica;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_radica")
    private BigInteger numRadica;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "num_factura")
    private String numFactura;
    @Size(max = 20)
    @Column(name = "nit")
    private String nit;
    @Size(max = 13)
    @Column(name = "cod_habilitacion_ips")
    private String codHabilitacionIps;
    @Column(name = "fec_factura")
    @Temporal(TemporalType.DATE)
    private Date fecFactura;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "valor_factura")
    private BigDecimal valorFactura;
    @Column(name = "valor_pagado")
    private BigDecimal valorPagado;
    @Column(name = "valor_glosa")
    private BigDecimal valorGlosa;
    @Column(name = "valor_registrado")
    private BigDecimal valorRegistrado;
    @Column(name = "valor_copago")
    private BigDecimal valorCopago;
    @Column(name = "valor_descuento")
    private BigDecimal valorDescuento;
    @Size(max = 2000)
    @Column(name = "observacion_radicacion")
    private String observacionRadicacion;
    @Size(max = 50)
    @Column(name = "tipo_cuenta")
    private String tipoCuenta;
    @Column(name = "fec_radicacion")
    @Temporal(TemporalType.DATE)
    private Date fecRadicacion;
    @Column(name = "fec_proceso_radica")
    @Temporal(TemporalType.DATE)
    private Date fecProcesoRadica;
    @Column(name = "fec_contable")
    @Temporal(TemporalType.DATE)
    private Date fecContable;
    @Column(name = "valor_iva")
    private BigDecimal valorIva;
    @Column(name = "valor_retefuente")
    private BigDecimal valorRetefuente;
    @Column(name = "periodo_cobro")
    private BigInteger periodoCobro;
    @Size(max = 50)
    @Column(name = "estado_factura")
    private String estadoFactura;
    @Column(name = "valor_glosa_aceptada_eps")
    private BigDecimal valorGlosaAceptadaEps;
    @Column(name = "valor_glosa_aceptada_ips")
    private BigDecimal valorGlosaAceptadaIps;
    @Size(max = 20)
    @Column(name = "documento_sigic")
    private String documentoSigic;
    @Size(max = 100)
    @Column(name = "motivo_devolucion")
    private String motivoDevolucion;
    @Column(name = "valor_base_gravable")
    private BigDecimal valorBaseGravable;
    @Size(max = 10)
    @Column(name = "cod_eps")
    private String codEps;
    @Size(max = 50)
    @Column(name = "regimen")
    private String regimen;
    @Size(max = 50)
    @Column(name = "regional")
    private String regional;
    @Size(max = 20)
    @Column(name = "contrato_ips")
    private String contratoIps;
    @Column(name = "valor_nota_debito")
    private BigDecimal valorNotaDebito;
    @Column(name = "valor_nota_credito")
    private BigDecimal valorNotaCredito;
    @Size(max = 50)
    @Column(name = "tipo_contrato")
    private String tipoContrato;
    @Size(max = 20)
    @Column(name = "num_factura2")
    private String numFactura2;
    @Size(max = 20)
    @Column(name = "cod_habilitacion_ips2")
    private String codHabilitacionIps2;
    @OneToMany(mappedBy = "idCuentaMedica", fetch = FetchType.LAZY)
    private List<CmRipsFacturas> cmRipsFacturasList;
    @OneToMany(mappedBy = "idCuentaMedica", fetch = FetchType.LAZY)
    private List<CmCuentasMedicasLog> cmCuentasMedicasLogList;
    @JoinColumn(name = "id_ips", referencedColumnName = "id_ips")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIps idIps;
    @OneToMany(mappedBy = "idCuentaMedica", fetch = FetchType.LAZY)
    private List<CmCuentasMedicasDetalles> cmCuentasMedicasDetallesList;
    @OneToMany(mappedBy = "idCuentaMedica", fetch = FetchType.LAZY)
    private List<CmRespuestasGlosas> cmRespuestasGlosasList;

    public CmCuentasMedicas() {
    }

    public CmCuentasMedicas(Integer idCuentaMedica) {
        this.idCuentaMedica = idCuentaMedica;
    }

    public CmCuentasMedicas(Integer idCuentaMedica, BigInteger numRadica, String numFactura) {
        this.idCuentaMedica = idCuentaMedica;
        this.numRadica = numRadica;
        this.numFactura = numFactura;
    }

    public Integer getIdCuentaMedica() {
        return idCuentaMedica;
    }

    public void setIdCuentaMedica(Integer idCuentaMedica) {
        this.idCuentaMedica = idCuentaMedica;
    }

    public BigInteger getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(BigInteger numRadica) {
        this.numRadica = numRadica;
    }

    public String getNumFactura() {
        return numFactura;
    }

    public void setNumFactura(String numFactura) {
        this.numFactura = numFactura;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getCodHabilitacionIps() {
        return codHabilitacionIps;
    }

    public void setCodHabilitacionIps(String codHabilitacionIps) {
        this.codHabilitacionIps = codHabilitacionIps;
    }

    public Date getFecFactura() {
        return fecFactura;
    }

    public void setFecFactura(Date fecFactura) {
        this.fecFactura = fecFactura;
    }

    public BigDecimal getValorFactura() {
        return valorFactura;
    }

    public void setValorFactura(BigDecimal valorFactura) {
        this.valorFactura = valorFactura;
    }

    public BigDecimal getValorPagado() {
        return valorPagado;
    }

    public void setValorPagado(BigDecimal valorPagado) {
        this.valorPagado = valorPagado;
    }

    public BigDecimal getValorGlosa() {
        return valorGlosa;
    }

    public void setValorGlosa(BigDecimal valorGlosa) {
        this.valorGlosa = valorGlosa;
    }

    public BigDecimal getValorRegistrado() {
        return valorRegistrado;
    }

    public void setValorRegistrado(BigDecimal valorRegistrado) {
        this.valorRegistrado = valorRegistrado;
    }

    public BigDecimal getValorCopago() {
        return valorCopago;
    }

    public void setValorCopago(BigDecimal valorCopago) {
        this.valorCopago = valorCopago;
    }

    public BigDecimal getValorDescuento() {
        return valorDescuento;
    }

    public void setValorDescuento(BigDecimal valorDescuento) {
        this.valorDescuento = valorDescuento;
    }

    public String getObservacionRadicacion() {
        return observacionRadicacion;
    }

    public void setObservacionRadicacion(String observacionRadicacion) {
        this.observacionRadicacion = observacionRadicacion;
    }

    public String getTipoCuenta() {
        return tipoCuenta;
    }

    public void setTipoCuenta(String tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public Date getFecRadicacion() {
        return fecRadicacion;
    }

    public void setFecRadicacion(Date fecRadicacion) {
        this.fecRadicacion = fecRadicacion;
    }

    public Date getFecProcesoRadica() {
        return fecProcesoRadica;
    }

    public void setFecProcesoRadica(Date fecProcesoRadica) {
        this.fecProcesoRadica = fecProcesoRadica;
    }

    public Date getFecContable() {
        return fecContable;
    }

    public void setFecContable(Date fecContable) {
        this.fecContable = fecContable;
    }

    public BigDecimal getValorIva() {
        return valorIva;
    }

    public void setValorIva(BigDecimal valorIva) {
        this.valorIva = valorIva;
    }

    public BigDecimal getValorRetefuente() {
        return valorRetefuente;
    }

    public void setValorRetefuente(BigDecimal valorRetefuente) {
        this.valorRetefuente = valorRetefuente;
    }

    public BigInteger getPeriodoCobro() {
        return periodoCobro;
    }

    public void setPeriodoCobro(BigInteger periodoCobro) {
        this.periodoCobro = periodoCobro;
    }

    public String getEstadoFactura() {
        return estadoFactura;
    }

    public void setEstadoFactura(String estadoFactura) {
        this.estadoFactura = estadoFactura;
    }

    public BigDecimal getValorGlosaAceptadaEps() {
        return valorGlosaAceptadaEps;
    }

    public void setValorGlosaAceptadaEps(BigDecimal valorGlosaAceptadaEps) {
        this.valorGlosaAceptadaEps = valorGlosaAceptadaEps;
    }

    public BigDecimal getValorGlosaAceptadaIps() {
        return valorGlosaAceptadaIps;
    }

    public void setValorGlosaAceptadaIps(BigDecimal valorGlosaAceptadaIps) {
        this.valorGlosaAceptadaIps = valorGlosaAceptadaIps;
    }

    public String getDocumentoSigic() {
        return documentoSigic;
    }

    public void setDocumentoSigic(String documentoSigic) {
        this.documentoSigic = documentoSigic;
    }

    public String getMotivoDevolucion() {
        return motivoDevolucion;
    }

    public void setMotivoDevolucion(String motivoDevolucion) {
        this.motivoDevolucion = motivoDevolucion;
    }

    public BigDecimal getValorBaseGravable() {
        return valorBaseGravable;
    }

    public void setValorBaseGravable(BigDecimal valorBaseGravable) {
        this.valorBaseGravable = valorBaseGravable;
    }

    public String getCodEps() {
        return codEps;
    }

    public void setCodEps(String codEps) {
        this.codEps = codEps;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public String getRegional() {
        return regional;
    }

    public void setRegional(String regional) {
        this.regional = regional;
    }

    public String getContratoIps() {
        return contratoIps;
    }

    public void setContratoIps(String contratoIps) {
        this.contratoIps = contratoIps;
    }

    public BigDecimal getValorNotaDebito() {
        return valorNotaDebito;
    }

    public void setValorNotaDebito(BigDecimal valorNotaDebito) {
        this.valorNotaDebito = valorNotaDebito;
    }

    public BigDecimal getValorNotaCredito() {
        return valorNotaCredito;
    }

    public void setValorNotaCredito(BigDecimal valorNotaCredito) {
        this.valorNotaCredito = valorNotaCredito;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public String getNumFactura2() {
        return numFactura2;
    }

    public void setNumFactura2(String numFactura2) {
        this.numFactura2 = numFactura2;
    }

    public String getCodHabilitacionIps2() {
        return codHabilitacionIps2;
    }

    public void setCodHabilitacionIps2(String codHabilitacionIps2) {
        this.codHabilitacionIps2 = codHabilitacionIps2;
    }

    @XmlTransient
    public List<CmRipsFacturas> getCmRipsFacturasList() {
        return cmRipsFacturasList;
    }

    public void setCmRipsFacturasList(List<CmRipsFacturas> cmRipsFacturasList) {
        this.cmRipsFacturasList = cmRipsFacturasList;
    }

    @XmlTransient
    public List<CmCuentasMedicasLog> getCmCuentasMedicasLogList() {
        return cmCuentasMedicasLogList;
    }

    public void setCmCuentasMedicasLogList(List<CmCuentasMedicasLog> cmCuentasMedicasLogList) {
        this.cmCuentasMedicasLogList = cmCuentasMedicasLogList;
    }

    public CoIps getIdIps() {
        return idIps;
    }

    public void setIdIps(CoIps idIps) {
        this.idIps = idIps;
    }

    @XmlTransient
    public List<CmCuentasMedicasDetalles> getCmCuentasMedicasDetallesList() {
        return cmCuentasMedicasDetallesList;
    }

    public void setCmCuentasMedicasDetallesList(List<CmCuentasMedicasDetalles> cmCuentasMedicasDetallesList) {
        this.cmCuentasMedicasDetallesList = cmCuentasMedicasDetallesList;
    }

    @XmlTransient
    public List<CmRespuestasGlosas> getCmRespuestasGlosasList() {
        return cmRespuestasGlosasList;
    }

    public void setCmRespuestasGlosasList(List<CmRespuestasGlosas> cmRespuestasGlosasList) {
        this.cmRespuestasGlosasList = cmRespuestasGlosasList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCuentaMedica != null ? idCuentaMedica.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmCuentasMedicas)) {
            return false;
        }
        CmCuentasMedicas other = (CmCuentasMedicas) object;
        if ((this.idCuentaMedica == null && other.idCuentaMedica != null) || (this.idCuentaMedica != null && !this.idCuentaMedica.equals(other.idCuentaMedica))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmCuentasMedicas[ idCuentaMedica=" + idCuentaMedica + " ]";
    }
    
}
