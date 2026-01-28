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
@Table(name = "fe_facturas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "FeFacturas.findAll", query = "SELECT f FROM FeFacturas f"),
    @NamedQuery(name = "FeFacturas.findById", query = "SELECT f FROM FeFacturas f WHERE f.id = :id"),
    @NamedQuery(name = "FeFacturas.findByCt", query = "SELECT f FROM FeFacturas f WHERE f.ct = :ct"),
    @NamedQuery(name = "FeFacturas.findByFactura", query = "SELECT f FROM FeFacturas f WHERE f.factura = :factura"),
    @NamedQuery(name = "FeFacturas.findByTipo", query = "SELECT f FROM FeFacturas f WHERE f.tipo = :tipo"),
    @NamedQuery(name = "FeFacturas.findByFechaFactura", query = "SELECT f FROM FeFacturas f WHERE f.fechaFactura = :fechaFactura"),
    @NamedQuery(name = "FeFacturas.findByFechaInicio", query = "SELECT f FROM FeFacturas f WHERE f.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "FeFacturas.findByFechaFinal", query = "SELECT f FROM FeFacturas f WHERE f.fechaFinal = :fechaFinal"),
    @NamedQuery(name = "FeFacturas.findByValorBruto", query = "SELECT f FROM FeFacturas f WHERE f.valorBruto = :valorBruto"),
    @NamedQuery(name = "FeFacturas.findByValorCopago", query = "SELECT f FROM FeFacturas f WHERE f.valorCopago = :valorCopago"),
    @NamedQuery(name = "FeFacturas.findByValorComision", query = "SELECT f FROM FeFacturas f WHERE f.valorComision = :valorComision"),
    @NamedQuery(name = "FeFacturas.findByValorImpuesto", query = "SELECT f FROM FeFacturas f WHERE f.valorImpuesto = :valorImpuesto"),
    @NamedQuery(name = "FeFacturas.findByValorDescuento", query = "SELECT f FROM FeFacturas f WHERE f.valorDescuento = :valorDescuento"),
    @NamedQuery(name = "FeFacturas.findByValorNeto", query = "SELECT f FROM FeFacturas f WHERE f.valorNeto = :valorNeto"),
    @NamedQuery(name = "FeFacturas.findByDian", query = "SELECT f FROM FeFacturas f WHERE f.dian = :dian"),
    @NamedQuery(name = "FeFacturas.findByRips", query = "SELECT f FROM FeFacturas f WHERE f.rips = :rips"),
    @NamedQuery(name = "FeFacturas.findByFechaHoraDian", query = "SELECT f FROM FeFacturas f WHERE f.fechaHoraDian = :fechaHoraDian"),
    @NamedQuery(name = "FeFacturas.findByFechaHoraRips", query = "SELECT f FROM FeFacturas f WHERE f.fechaHoraRips = :fechaHoraRips"),
    @NamedQuery(name = "FeFacturas.findByFechaHoraCrea", query = "SELECT f FROM FeFacturas f WHERE f.fechaHoraCrea = :fechaHoraCrea")})
public class FeFacturas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(max = 32)
    @Column(name = "ct")
    private String ct;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "factura")
    private String factura;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo")
    private int tipo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_factura")
    @Temporal(TemporalType.DATE)
    private Date fechaFactura;
    @Column(name = "fecha_inicio")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Column(name = "fecha_final")
    @Temporal(TemporalType.DATE)
    private Date fechaFinal;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_bruto")
    private BigDecimal valorBruto;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_copago")
    private BigDecimal valorCopago;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_comision")
    private BigDecimal valorComision;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_impuesto")
    private BigDecimal valorImpuesto;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_descuento")
    private BigDecimal valorDescuento;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_neto")
    private BigDecimal valorNeto;
    @Basic(optional = false)
    @NotNull
    @Column(name = "dian")
    private boolean dian;
    @Basic(optional = false)
    @NotNull
    @Column(name = "rips")
    private boolean rips;
    @Column(name = "fecha_hora_dian")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraDian;
    @Column(name = "fecha_hora_rips")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraRips;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @JoinColumn(name = "empresas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Empresas empresasId;
    @JoinColumn(name = "fe_proveedores_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private FeProveedores feProveedoresId;

    public FeFacturas() {
    }

    public FeFacturas(Integer id) {
        this.id = id;
    }

    public FeFacturas(Integer id, String factura, int tipo, Date fechaFactura, BigDecimal valorBruto, BigDecimal valorCopago, BigDecimal valorComision, BigDecimal valorImpuesto, BigDecimal valorDescuento, BigDecimal valorNeto, boolean dian, boolean rips, Date fechaHoraCrea) {
        this.id = id;
        this.factura = factura;
        this.tipo = tipo;
        this.fechaFactura = fechaFactura;
        this.valorBruto = valorBruto;
        this.valorCopago = valorCopago;
        this.valorComision = valorComision;
        this.valorImpuesto = valorImpuesto;
        this.valorDescuento = valorDescuento;
        this.valorNeto = valorNeto;
        this.dian = dian;
        this.rips = rips;
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCt() {
        return ct;
    }

    public void setCt(String ct) {
        this.ct = ct;
    }

    public String getFactura() {
        return factura;
    }

    public void setFactura(String factura) {
        this.factura = factura;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public Date getFechaFactura() {
        return fechaFactura;
    }

    public void setFechaFactura(Date fechaFactura) {
        this.fechaFactura = fechaFactura;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFinal() {
        return fechaFinal;
    }

    public void setFechaFinal(Date fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public BigDecimal getValorBruto() {
        return valorBruto;
    }

    public void setValorBruto(BigDecimal valorBruto) {
        this.valorBruto = valorBruto;
    }

    public BigDecimal getValorCopago() {
        return valorCopago;
    }

    public void setValorCopago(BigDecimal valorCopago) {
        this.valorCopago = valorCopago;
    }

    public BigDecimal getValorComision() {
        return valorComision;
    }

    public void setValorComision(BigDecimal valorComision) {
        this.valorComision = valorComision;
    }

    public BigDecimal getValorImpuesto() {
        return valorImpuesto;
    }

    public void setValorImpuesto(BigDecimal valorImpuesto) {
        this.valorImpuesto = valorImpuesto;
    }

    public BigDecimal getValorDescuento() {
        return valorDescuento;
    }

    public void setValorDescuento(BigDecimal valorDescuento) {
        this.valorDescuento = valorDescuento;
    }

    public BigDecimal getValorNeto() {
        return valorNeto;
    }

    public void setValorNeto(BigDecimal valorNeto) {
        this.valorNeto = valorNeto;
    }

    public boolean getDian() {
        return dian;
    }

    public void setDian(boolean dian) {
        this.dian = dian;
    }

    public boolean getRips() {
        return rips;
    }

    public void setRips(boolean rips) {
        this.rips = rips;
    }

    public Date getFechaHoraDian() {
        return fechaHoraDian;
    }

    public void setFechaHoraDian(Date fechaHoraDian) {
        this.fechaHoraDian = fechaHoraDian;
    }

    public Date getFechaHoraRips() {
        return fechaHoraRips;
    }

    public void setFechaHoraRips(Date fechaHoraRips) {
        this.fechaHoraRips = fechaHoraRips;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public Empresas getEmpresasId() {
        return empresasId;
    }

    public void setEmpresasId(Empresas empresasId) {
        this.empresasId = empresasId;
    }

    public FeProveedores getFeProveedoresId() {
        return feProveedoresId;
    }

    public void setFeProveedoresId(FeProveedores feProveedoresId) {
        this.feProveedoresId = feProveedoresId;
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
        if (!(object instanceof FeFacturas)) {
            return false;
        }
        FeFacturas other = (FeFacturas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.FeFacturas[ id=" + id + " ]";
    }
    
}
