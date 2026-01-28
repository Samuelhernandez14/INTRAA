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
@Table(name = "fi_orden_detalles")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "FiOrdenDetalles.findAll", query = "SELECT f FROM FiOrdenDetalles f"),
    @NamedQuery(name = "FiOrdenDetalles.findById", query = "SELECT f FROM FiOrdenDetalles f WHERE f.id = :id"),
    @NamedQuery(name = "FiOrdenDetalles.findByDescripcion", query = "SELECT f FROM FiOrdenDetalles f WHERE f.descripcion = :descripcion"),
    @NamedQuery(name = "FiOrdenDetalles.findByMaeUnidadMedida", query = "SELECT f FROM FiOrdenDetalles f WHERE f.maeUnidadMedida = :maeUnidadMedida"),
    @NamedQuery(name = "FiOrdenDetalles.findByCantidad", query = "SELECT f FROM FiOrdenDetalles f WHERE f.cantidad = :cantidad"),
    @NamedQuery(name = "FiOrdenDetalles.findByValorUnitario", query = "SELECT f FROM FiOrdenDetalles f WHERE f.valorUnitario = :valorUnitario"),
    @NamedQuery(name = "FiOrdenDetalles.findBySubTotal", query = "SELECT f FROM FiOrdenDetalles f WHERE f.subTotal = :subTotal"),
    @NamedQuery(name = "FiOrdenDetalles.findByPorcentajeIva", query = "SELECT f FROM FiOrdenDetalles f WHERE f.porcentajeIva = :porcentajeIva"),
    @NamedQuery(name = "FiOrdenDetalles.findByValorIva", query = "SELECT f FROM FiOrdenDetalles f WHERE f.valorIva = :valorIva"),
    @NamedQuery(name = "FiOrdenDetalles.findByTotal", query = "SELECT f FROM FiOrdenDetalles f WHERE f.total = :total"),
    @NamedQuery(name = "FiOrdenDetalles.findByUsuarioCrea", query = "SELECT f FROM FiOrdenDetalles f WHERE f.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "FiOrdenDetalles.findByTerminalCrea", query = "SELECT f FROM FiOrdenDetalles f WHERE f.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "FiOrdenDetalles.findByFechaHoraCrea", query = "SELECT f FROM FiOrdenDetalles f WHERE f.fechaHoraCrea = :fechaHoraCrea")})
public class FiOrdenDetalles implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_unidad_medida")
    private int maeUnidadMedida;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cantidad")
    private int cantidad;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_unitario")
    private BigDecimal valorUnitario;
    @Basic(optional = false)
    @NotNull
    @Column(name = "sub_total")
    private BigDecimal subTotal;
    @Basic(optional = false)
    @NotNull
    @Column(name = "porcentaje_iva")
    private int porcentajeIva;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_iva")
    private BigDecimal valorIva;
    @Basic(optional = false)
    @NotNull
    @Column(name = "total")
    private BigDecimal total;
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
    @JoinColumn(name = "fi_ordenes_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private FiOrdenes fiOrdenesId;

    public FiOrdenDetalles() {
    }

    public FiOrdenDetalles(Integer id) {
        this.id = id;
    }

    public FiOrdenDetalles(Integer id, String descripcion, int maeUnidadMedida, int cantidad, BigDecimal valorUnitario, BigDecimal subTotal, int porcentajeIva, BigDecimal valorIva, BigDecimal total, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.descripcion = descripcion;
        this.maeUnidadMedida = maeUnidadMedida;
        this.cantidad = cantidad;
        this.valorUnitario = valorUnitario;
        this.subTotal = subTotal;
        this.porcentajeIva = porcentajeIva;
        this.valorIva = valorIva;
        this.total = total;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getMaeUnidadMedida() {
        return maeUnidadMedida;
    }

    public void setMaeUnidadMedida(int maeUnidadMedida) {
        this.maeUnidadMedida = maeUnidadMedida;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(BigDecimal valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public BigDecimal getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(BigDecimal subTotal) {
        this.subTotal = subTotal;
    }

    public int getPorcentajeIva() {
        return porcentajeIva;
    }

    public void setPorcentajeIva(int porcentajeIva) {
        this.porcentajeIva = porcentajeIva;
    }

    public BigDecimal getValorIva() {
        return valorIva;
    }

    public void setValorIva(BigDecimal valorIva) {
        this.valorIva = valorIva;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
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

    public FiOrdenes getFiOrdenesId() {
        return fiOrdenesId;
    }

    public void setFiOrdenesId(FiOrdenes fiOrdenesId) {
        this.fiOrdenesId = fiOrdenesId;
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
        if (!(object instanceof FiOrdenDetalles)) {
            return false;
        }
        FiOrdenDetalles other = (FiOrdenDetalles) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.FiOrdenDetalles[ id=" + id + " ]";
    }
    
}
