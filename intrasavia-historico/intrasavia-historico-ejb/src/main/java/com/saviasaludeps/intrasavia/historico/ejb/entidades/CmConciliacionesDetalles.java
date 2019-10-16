/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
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
 * @author Fabian Coronel
 */
@Entity
@Table(name = "cm_conciliaciones_detalles")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmConciliacionesDetalles.findAll", query = "SELECT c FROM CmConciliacionesDetalles c"),
    @NamedQuery(name = "CmConciliacionesDetalles.findByIdCmConciliacionDetalle", query = "SELECT c FROM CmConciliacionesDetalles c WHERE c.idCmConciliacionDetalle = :idCmConciliacionDetalle"),
    @NamedQuery(name = "CmConciliacionesDetalles.findByNumConciliacion", query = "SELECT c FROM CmConciliacionesDetalles c WHERE c.numConciliacion = :numConciliacion"),
    @NamedQuery(name = "CmConciliacionesDetalles.findByNumRadica", query = "SELECT c FROM CmConciliacionesDetalles c WHERE c.numRadica = :numRadica"),
    @NamedQuery(name = "CmConciliacionesDetalles.findByValorConciliar", query = "SELECT c FROM CmConciliacionesDetalles c WHERE c.valorConciliar = :valorConciliar"),
    @NamedQuery(name = "CmConciliacionesDetalles.findByValorAceptadaIps", query = "SELECT c FROM CmConciliacionesDetalles c WHERE c.valorAceptadaIps = :valorAceptadaIps"),
    @NamedQuery(name = "CmConciliacionesDetalles.findByValorAFavorEps", query = "SELECT c FROM CmConciliacionesDetalles c WHERE c.valorAFavorEps = :valorAFavorEps"),
    @NamedQuery(name = "CmConciliacionesDetalles.findByNotaCredito", query = "SELECT c FROM CmConciliacionesDetalles c WHERE c.notaCredito = :notaCredito"),
    @NamedQuery(name = "CmConciliacionesDetalles.findByEstadoFacturaConciliacion", query = "SELECT c FROM CmConciliacionesDetalles c WHERE c.estadoFacturaConciliacion = :estadoFacturaConciliacion"),
    @NamedQuery(name = "CmConciliacionesDetalles.findByFecContable", query = "SELECT c FROM CmConciliacionesDetalles c WHERE c.fecContable = :fecContable"),
    @NamedQuery(name = "CmConciliacionesDetalles.findByObsFactura", query = "SELECT c FROM CmConciliacionesDetalles c WHERE c.obsFactura = :obsFactura")})
public class CmConciliacionesDetalles implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_cm_conciliacion_detalle")
    private Integer idCmConciliacionDetalle;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_conciliacion")
    private long numConciliacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_radica")
    private long numRadica;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_conciliar")
    private BigDecimal valorConciliar;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_aceptada_ips")
    private BigDecimal valorAceptadaIps;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_a_favor_eps")
    private BigDecimal valorAFavorEps;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nota_credito")
    private String notaCredito;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "estado_factura_conciliacion")
    private String estadoFacturaConciliacion;
    @Column(name = "fec_contable")
    @Temporal(TemporalType.DATE)
    private Date fecContable;
    @Size(max = 5000)
    @Column(name = "obs_factura")
    private String obsFactura;
    @OneToMany(mappedBy = "idConciliacionDetalle")
    private List<CmConciliacionesDetallesItem> cmConciliacionesDetallesItemList;
    @JoinColumn(name = "id_cm_conciliacion", referencedColumnName = "id_cm_conciliacion")
    @ManyToOne
    private CmConciliaciones idCmConciliacion;

    public CmConciliacionesDetalles() {
    }

    public CmConciliacionesDetalles(Integer idCmConciliacionDetalle) {
        this.idCmConciliacionDetalle = idCmConciliacionDetalle;
    }

    public CmConciliacionesDetalles(Integer idCmConciliacionDetalle, long numConciliacion, long numRadica, BigDecimal valorConciliar, BigDecimal valorAceptadaIps, BigDecimal valorAFavorEps, String notaCredito, String estadoFacturaConciliacion) {
        this.idCmConciliacionDetalle = idCmConciliacionDetalle;
        this.numConciliacion = numConciliacion;
        this.numRadica = numRadica;
        this.valorConciliar = valorConciliar;
        this.valorAceptadaIps = valorAceptadaIps;
        this.valorAFavorEps = valorAFavorEps;
        this.notaCredito = notaCredito;
        this.estadoFacturaConciliacion = estadoFacturaConciliacion;
    }

    public Integer getIdCmConciliacionDetalle() {
        return idCmConciliacionDetalle;
    }

    public void setIdCmConciliacionDetalle(Integer idCmConciliacionDetalle) {
        this.idCmConciliacionDetalle = idCmConciliacionDetalle;
    }

    public long getNumConciliacion() {
        return numConciliacion;
    }

    public void setNumConciliacion(long numConciliacion) {
        this.numConciliacion = numConciliacion;
    }

    public long getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(long numRadica) {
        this.numRadica = numRadica;
    }

    public BigDecimal getValorConciliar() {
        return valorConciliar;
    }

    public void setValorConciliar(BigDecimal valorConciliar) {
        this.valorConciliar = valorConciliar;
    }

    public BigDecimal getValorAceptadaIps() {
        return valorAceptadaIps;
    }

    public void setValorAceptadaIps(BigDecimal valorAceptadaIps) {
        this.valorAceptadaIps = valorAceptadaIps;
    }

    public BigDecimal getValorAFavorEps() {
        return valorAFavorEps;
    }

    public void setValorAFavorEps(BigDecimal valorAFavorEps) {
        this.valorAFavorEps = valorAFavorEps;
    }

    public String getNotaCredito() {
        return notaCredito;
    }

    public void setNotaCredito(String notaCredito) {
        this.notaCredito = notaCredito;
    }

    public String getEstadoFacturaConciliacion() {
        return estadoFacturaConciliacion;
    }

    public void setEstadoFacturaConciliacion(String estadoFacturaConciliacion) {
        this.estadoFacturaConciliacion = estadoFacturaConciliacion;
    }

    public Date getFecContable() {
        return fecContable;
    }

    public void setFecContable(Date fecContable) {
        this.fecContable = fecContable;
    }

    public String getObsFactura() {
        return obsFactura;
    }

    public void setObsFactura(String obsFactura) {
        this.obsFactura = obsFactura;
    }

    @XmlTransient
    public List<CmConciliacionesDetallesItem> getCmConciliacionesDetallesItemList() {
        return cmConciliacionesDetallesItemList;
    }

    public void setCmConciliacionesDetallesItemList(List<CmConciliacionesDetallesItem> cmConciliacionesDetallesItemList) {
        this.cmConciliacionesDetallesItemList = cmConciliacionesDetallesItemList;
    }

    public CmConciliaciones getIdCmConciliacion() {
        return idCmConciliacion;
    }

    public void setIdCmConciliacion(CmConciliaciones idCmConciliacion) {
        this.idCmConciliacion = idCmConciliacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCmConciliacionDetalle != null ? idCmConciliacionDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmConciliacionesDetalles)) {
            return false;
        }
        CmConciliacionesDetalles other = (CmConciliacionesDetalles) object;
        if ((this.idCmConciliacionDetalle == null && other.idCmConciliacionDetalle != null) || (this.idCmConciliacionDetalle != null && !this.idCmConciliacionDetalle.equals(other.idCmConciliacionDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmConciliacionesDetalles[ idCmConciliacionDetalle=" + idCmConciliacionDetalle + " ]";
    }
    
}
