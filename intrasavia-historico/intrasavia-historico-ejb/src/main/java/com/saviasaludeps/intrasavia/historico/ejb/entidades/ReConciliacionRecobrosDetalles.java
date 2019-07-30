/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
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
 * @author Fabian Coronel
 */
@Entity
@Table(name = "re_conciliacion_recobros_detalles")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findAll", query = "SELECT r FROM ReConciliacionRecobrosDetalles r"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByIdReConciliacionRecobroDetalle", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.idReConciliacionRecobroDetalle = :idReConciliacionRecobroDetalle"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByNumConciliacion", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.numConciliacion = :numConciliacion"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByTipoRecobro", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.tipoRecobro = :tipoRecobro"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByItem", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.item = :item"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByNumRadica", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.numRadica = :numRadica"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByNumFactura", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.numFactura = :numFactura"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByContratoAfil", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByCrefi", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.crefi = :crefi"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByValorRecobro", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.valorRecobro = :valorRecobro"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByValorAPagar", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.valorAPagar = :valorAPagar"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByValorConcepto", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.valorConcepto = :valorConcepto"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByNotaDebito", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.notaDebito = :notaDebito"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByObservacion", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.observacion = :observacion"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByContratoMunicipio", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.contratoMunicipio = :contratoMunicipio"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByEnviadoRecobro", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.enviadoRecobro = :enviadoRecobro"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByConciliado", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.conciliado = :conciliado"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByGruServicio", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.gruServicio = :gruServicio"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByCodServicio", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.codServicio = :codServicio"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByNomServicio", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.nomServicio = :nomServicio"),
    @NamedQuery(name = "ReConciliacionRecobrosDetalles.findByFecServicio", query = "SELECT r FROM ReConciliacionRecobrosDetalles r WHERE r.fecServicio = :fecServicio")})
public class ReConciliacionRecobrosDetalles implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_re_conciliacion_recobro_detalle")
    private Integer idReConciliacionRecobroDetalle;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_conciliacion")
    private long numConciliacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "tipo_recobro")
    private String tipoRecobro;
    @Basic(optional = false)
    @NotNull
    @Column(name = "item")
    private int item;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_radica")
    private long numRadica;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "num_factura")
    private String numFactura;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 6)
    @Column(name = "crefi")
    private String crefi;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_recobro")
    private BigDecimal valorRecobro;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_a_pagar")
    private BigDecimal valorAPagar;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_concepto")
    private BigDecimal valorConcepto;
    @Column(name = "nota_debito")
    private Long notaDebito;
    @Size(max = 512)
    @Column(name = "observacion")
    private String observacion;
    @Size(max = 20)
    @Column(name = "contrato_municipio")
    private String contratoMunicipio;
    @Size(max = 2)
    @Column(name = "enviado_recobro")
    private String enviadoRecobro;
    @Size(max = 2)
    @Column(name = "conciliado")
    private String conciliado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 18)
    @Column(name = "gru_servicio")
    private String gruServicio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 18)
    @Column(name = "cod_servicio")
    private String codServicio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "nom_servicio")
    private String nomServicio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_servicio")
    @Temporal(TemporalType.DATE)
    private Date fecServicio;
    @JoinColumn(name = "id_concepto_contable", referencedColumnName = "id_concepto_contable")
    @ManyToOne(optional = false)
    private MaConceptosContables idConceptoContable;
    @JoinColumn(name = "id_re_conciliacion_recobro", referencedColumnName = "id_re_conciliacion_recobros")
    @ManyToOne
    private ReConciliacionRecobros idReConciliacionRecobro;

    public ReConciliacionRecobrosDetalles() {
    }

    public ReConciliacionRecobrosDetalles(Integer idReConciliacionRecobroDetalle) {
        this.idReConciliacionRecobroDetalle = idReConciliacionRecobroDetalle;
    }

    public ReConciliacionRecobrosDetalles(Integer idReConciliacionRecobroDetalle, long numConciliacion, String tipoRecobro, int item, long numRadica, String numFactura, String contratoAfil, String crefi, BigDecimal valorRecobro, BigDecimal valorAPagar, BigDecimal valorConcepto, String gruServicio, String codServicio, String nomServicio, Date fecServicio) {
        this.idReConciliacionRecobroDetalle = idReConciliacionRecobroDetalle;
        this.numConciliacion = numConciliacion;
        this.tipoRecobro = tipoRecobro;
        this.item = item;
        this.numRadica = numRadica;
        this.numFactura = numFactura;
        this.contratoAfil = contratoAfil;
        this.crefi = crefi;
        this.valorRecobro = valorRecobro;
        this.valorAPagar = valorAPagar;
        this.valorConcepto = valorConcepto;
        this.gruServicio = gruServicio;
        this.codServicio = codServicio;
        this.nomServicio = nomServicio;
        this.fecServicio = fecServicio;
    }

    public Integer getIdReConciliacionRecobroDetalle() {
        return idReConciliacionRecobroDetalle;
    }

    public void setIdReConciliacionRecobroDetalle(Integer idReConciliacionRecobroDetalle) {
        this.idReConciliacionRecobroDetalle = idReConciliacionRecobroDetalle;
    }

    public long getNumConciliacion() {
        return numConciliacion;
    }

    public void setNumConciliacion(long numConciliacion) {
        this.numConciliacion = numConciliacion;
    }

    public String getTipoRecobro() {
        return tipoRecobro;
    }

    public void setTipoRecobro(String tipoRecobro) {
        this.tipoRecobro = tipoRecobro;
    }

    public int getItem() {
        return item;
    }

    public void setItem(int item) {
        this.item = item;
    }

    public long getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(long numRadica) {
        this.numRadica = numRadica;
    }

    public String getNumFactura() {
        return numFactura;
    }

    public void setNumFactura(String numFactura) {
        this.numFactura = numFactura;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getCrefi() {
        return crefi;
    }

    public void setCrefi(String crefi) {
        this.crefi = crefi;
    }

    public BigDecimal getValorRecobro() {
        return valorRecobro;
    }

    public void setValorRecobro(BigDecimal valorRecobro) {
        this.valorRecobro = valorRecobro;
    }

    public BigDecimal getValorAPagar() {
        return valorAPagar;
    }

    public void setValorAPagar(BigDecimal valorAPagar) {
        this.valorAPagar = valorAPagar;
    }

    public BigDecimal getValorConcepto() {
        return valorConcepto;
    }

    public void setValorConcepto(BigDecimal valorConcepto) {
        this.valorConcepto = valorConcepto;
    }

    public Long getNotaDebito() {
        return notaDebito;
    }

    public void setNotaDebito(Long notaDebito) {
        this.notaDebito = notaDebito;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getContratoMunicipio() {
        return contratoMunicipio;
    }

    public void setContratoMunicipio(String contratoMunicipio) {
        this.contratoMunicipio = contratoMunicipio;
    }

    public String getEnviadoRecobro() {
        return enviadoRecobro;
    }

    public void setEnviadoRecobro(String enviadoRecobro) {
        this.enviadoRecobro = enviadoRecobro;
    }

    public String getConciliado() {
        return conciliado;
    }

    public void setConciliado(String conciliado) {
        this.conciliado = conciliado;
    }

    public String getGruServicio() {
        return gruServicio;
    }

    public void setGruServicio(String gruServicio) {
        this.gruServicio = gruServicio;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getNomServicio() {
        return nomServicio;
    }

    public void setNomServicio(String nomServicio) {
        this.nomServicio = nomServicio;
    }

    public Date getFecServicio() {
        return fecServicio;
    }

    public void setFecServicio(Date fecServicio) {
        this.fecServicio = fecServicio;
    }

    public MaConceptosContables getIdConceptoContable() {
        return idConceptoContable;
    }

    public void setIdConceptoContable(MaConceptosContables idConceptoContable) {
        this.idConceptoContable = idConceptoContable;
    }

    public ReConciliacionRecobros getIdReConciliacionRecobro() {
        return idReConciliacionRecobro;
    }

    public void setIdReConciliacionRecobro(ReConciliacionRecobros idReConciliacionRecobro) {
        this.idReConciliacionRecobro = idReConciliacionRecobro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idReConciliacionRecobroDetalle != null ? idReConciliacionRecobroDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ReConciliacionRecobrosDetalles)) {
            return false;
        }
        ReConciliacionRecobrosDetalles other = (ReConciliacionRecobrosDetalles) object;
        if ((this.idReConciliacionRecobroDetalle == null && other.idReConciliacionRecobroDetalle != null) || (this.idReConciliacionRecobroDetalle != null && !this.idReConciliacionRecobroDetalle.equals(other.idReConciliacionRecobroDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.ReConciliacionRecobrosDetalles[ idReConciliacionRecobroDetalle=" + idReConciliacionRecobroDetalle + " ]";
    }
    
}
