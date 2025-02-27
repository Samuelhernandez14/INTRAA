/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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
@Table(name = "rex_conciliaciones_recobros_detalles")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findAll", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByIdConciliacionRecobroDetalle", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.idConciliacionRecobroDetalle = :idConciliacionRecobroDetalle"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByIdAfiliado", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.idAfiliado = :idAfiliado"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByIdConceptoContable", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.idConceptoContable = :idConceptoContable"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByNumConciliacion", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.numConciliacion = :numConciliacion"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByTipoRecobro", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.tipoRecobro = :tipoRecobro"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByItem", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.item = :item"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByNumRadica", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.numRadica = :numRadica"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByNumFactura", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.numFactura = :numFactura"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByContratoAfil", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByCrefi", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.crefi = :crefi"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByValorRecobro", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.valorRecobro = :valorRecobro"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByValorAPagar", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.valorAPagar = :valorAPagar"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByValorConcepto", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.valorConcepto = :valorConcepto"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByNotaDebito", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.notaDebito = :notaDebito"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByObservacion", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.observacion = :observacion"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByContratoMunicipio", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.contratoMunicipio = :contratoMunicipio"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByEnviadoRecobro", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.enviadoRecobro = :enviadoRecobro"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByConciliado", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.conciliado = :conciliado"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByGruServicio", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.gruServicio = :gruServicio"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByCodServicio", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.codServicio = :codServicio"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByNomServicio", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.nomServicio = :nomServicio"),
    @NamedQuery(name = "RexConciliacionesRecobrosDetalles.findByFecServicio", query = "SELECT r FROM RexConciliacionesRecobrosDetalles r WHERE r.fecServicio = :fecServicio")})
public class RexConciliacionesRecobrosDetalles implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_conciliacion_recobro_detalle")
    private Integer idConciliacionRecobroDetalle;
    @Column(name = "id_afiliado")
    private Integer idAfiliado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_concepto_contable")
    private int idConceptoContable;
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
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_recobro")
    private double valorRecobro;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_a_pagar")
    private double valorAPagar;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_concepto")
    private double valorConcepto;
    @Column(name = "nota_debito")
    private Long notaDebito;
    @Size(max = 1000)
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
    @JoinColumn(name = "id_municipio", referencedColumnName = "id_municipio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaMunicipios idMunicipio;
    @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaServicios idServicio;
    @JoinColumn(name = "id_conciliacion_recobro", referencedColumnName = "id_conciliacion_recobro")
    @ManyToOne(fetch = FetchType.LAZY)
    private RexConciliacionesRecobros idConciliacionRecobro;

    public RexConciliacionesRecobrosDetalles() {
    }

    public RexConciliacionesRecobrosDetalles(Integer idConciliacionRecobroDetalle) {
        this.idConciliacionRecobroDetalle = idConciliacionRecobroDetalle;
    }

    public RexConciliacionesRecobrosDetalles(Integer idConciliacionRecobroDetalle, int idConceptoContable, long numConciliacion, String tipoRecobro, int item, long numRadica, String numFactura, String contratoAfil, String crefi, double valorRecobro, double valorAPagar, double valorConcepto, String gruServicio, String codServicio, String nomServicio, Date fecServicio) {
        this.idConciliacionRecobroDetalle = idConciliacionRecobroDetalle;
        this.idConceptoContable = idConceptoContable;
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

    public Integer getIdConciliacionRecobroDetalle() {
        return idConciliacionRecobroDetalle;
    }

    public void setIdConciliacionRecobroDetalle(Integer idConciliacionRecobroDetalle) {
        this.idConciliacionRecobroDetalle = idConciliacionRecobroDetalle;
    }

    public Integer getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(Integer idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public int getIdConceptoContable() {
        return idConceptoContable;
    }

    public void setIdConceptoContable(int idConceptoContable) {
        this.idConceptoContable = idConceptoContable;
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

    public double getValorRecobro() {
        return valorRecobro;
    }

    public void setValorRecobro(double valorRecobro) {
        this.valorRecobro = valorRecobro;
    }

    public double getValorAPagar() {
        return valorAPagar;
    }

    public void setValorAPagar(double valorAPagar) {
        this.valorAPagar = valorAPagar;
    }

    public double getValorConcepto() {
        return valorConcepto;
    }

    public void setValorConcepto(double valorConcepto) {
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

    public MaMunicipios getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(MaMunicipios idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public MaServicios getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(MaServicios idServicio) {
        this.idServicio = idServicio;
    }

    public RexConciliacionesRecobros getIdConciliacionRecobro() {
        return idConciliacionRecobro;
    }

    public void setIdConciliacionRecobro(RexConciliacionesRecobros idConciliacionRecobro) {
        this.idConciliacionRecobro = idConciliacionRecobro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idConciliacionRecobroDetalle != null ? idConciliacionRecobroDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof RexConciliacionesRecobrosDetalles)) {
            return false;
        }
        RexConciliacionesRecobrosDetalles other = (RexConciliacionesRecobrosDetalles) object;
        if ((this.idConciliacionRecobroDetalle == null && other.idConciliacionRecobroDetalle != null) || (this.idConciliacionRecobroDetalle != null && !this.idConciliacionRecobroDetalle.equals(other.idConciliacionRecobroDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.RexConciliacionesRecobrosDetalles[ idConciliacionRecobroDetalle=" + idConciliacionRecobroDetalle + " ]";
    }
    
}
