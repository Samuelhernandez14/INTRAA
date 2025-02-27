/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "cm_detalles_glosas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmDetallesGlosas.findAll", query = "SELECT c FROM CmDetallesGlosas c"),
    @NamedQuery(name = "CmDetallesGlosas.findByIdDetalleGlosa", query = "SELECT c FROM CmDetallesGlosas c WHERE c.idDetalleGlosa = :idDetalleGlosa"),
    @NamedQuery(name = "CmDetallesGlosas.findByNumRadica", query = "SELECT c FROM CmDetallesGlosas c WHERE c.numRadica = :numRadica"),
    @NamedQuery(name = "CmDetallesGlosas.findByItem", query = "SELECT c FROM CmDetallesGlosas c WHERE c.item = :item"),
    @NamedQuery(name = "CmDetallesGlosas.findByGlosa", query = "SELECT c FROM CmDetallesGlosas c WHERE c.glosa = :glosa"),
    @NamedQuery(name = "CmDetallesGlosas.findByCodGlosa", query = "SELECT c FROM CmDetallesGlosas c WHERE c.codGlosa = :codGlosa"),
    @NamedQuery(name = "CmDetallesGlosas.findByClaseGlosa", query = "SELECT c FROM CmDetallesGlosas c WHERE c.claseGlosa = :claseGlosa"),
    @NamedQuery(name = "CmDetallesGlosas.findByValorGlosa", query = "SELECT c FROM CmDetallesGlosas c WHERE c.valorGlosa = :valorGlosa"),
    @NamedQuery(name = "CmDetallesGlosas.findByValorPorcentajeGlosa", query = "SELECT c FROM CmDetallesGlosas c WHERE c.valorPorcentajeGlosa = :valorPorcentajeGlosa"),
    @NamedQuery(name = "CmDetallesGlosas.findByObsGlosaParcial", query = "SELECT c FROM CmDetallesGlosas c WHERE c.obsGlosaParcial = :obsGlosaParcial"),
    @NamedQuery(name = "CmDetallesGlosas.findByObsGlosaTotal", query = "SELECT c FROM CmDetallesGlosas c WHERE c.obsGlosaTotal = :obsGlosaTotal")})
public class CmDetallesGlosas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_detalle_glosa")
    private Integer idDetalleGlosa;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_radica")
    private BigInteger numRadica;
    @Basic(optional = false)
    @NotNull
    @Column(name = "item")
    private int item;
    @Size(max = 200)
    @Column(name = "glosa")
    private String glosa;
    @Column(name = "cod_glosa")
    private Short codGlosa;
    @Size(max = 20)
    @Column(name = "clase_glosa")
    private String claseGlosa;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "valor_glosa")
    private BigDecimal valorGlosa;
    @Column(name = "valor_porcentaje_glosa")
    private BigDecimal valorPorcentajeGlosa;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "obs_glosa")
    private String obsGlosa;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "obs_glosa_1")
    private String obsGlosa1;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "obs_glosa_2")
    private String obsGlosa2;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "obs_glosa_3")
    private String obsGlosa3;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "obs_glosa_4")
    private String obsGlosa4;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "obs_glosa_5")
    private String obsGlosa5;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "obs_glosa_6")
    private String obsGlosa6;
    @Size(max = 2000)
    @Column(name = "obs_glosa_parcial")
    private String obsGlosaParcial;
    @Size(max = 2000)
    @Column(name = "obs_glosa_total")
    private String obsGlosaTotal;
    @OneToMany(mappedBy = "idDetalleGlosa", fetch = FetchType.LAZY)
    private List<CmConciliacionesDetallesItem> cmConciliacionesDetallesItemList;
    @JoinColumn(name = "id_cuenta_medica_detalle", referencedColumnName = "id_cuenta_medica_detalle")
    @ManyToOne(fetch = FetchType.LAZY)
    private CmCuentasMedicasDetalles idCuentaMedicaDetalle;

    public CmDetallesGlosas() {
    }

    public CmDetallesGlosas(Integer idDetalleGlosa) {
        this.idDetalleGlosa = idDetalleGlosa;
    }

    public CmDetallesGlosas(Integer idDetalleGlosa, BigInteger numRadica, int item) {
        this.idDetalleGlosa = idDetalleGlosa;
        this.numRadica = numRadica;
        this.item = item;
    }

    public Integer getIdDetalleGlosa() {
        return idDetalleGlosa;
    }

    public void setIdDetalleGlosa(Integer idDetalleGlosa) {
        this.idDetalleGlosa = idDetalleGlosa;
    }

    public BigInteger getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(BigInteger numRadica) {
        this.numRadica = numRadica;
    }

    public int getItem() {
        return item;
    }

    public void setItem(int item) {
        this.item = item;
    }

    public String getGlosa() {
        return glosa;
    }

    public void setGlosa(String glosa) {
        this.glosa = glosa;
    }

    public Short getCodGlosa() {
        return codGlosa;
    }

    public void setCodGlosa(Short codGlosa) {
        this.codGlosa = codGlosa;
    }

    public String getClaseGlosa() {
        return claseGlosa;
    }

    public void setClaseGlosa(String claseGlosa) {
        this.claseGlosa = claseGlosa;
    }

    public BigDecimal getValorGlosa() {
        return valorGlosa;
    }

    public void setValorGlosa(BigDecimal valorGlosa) {
        this.valorGlosa = valorGlosa;
    }

    public BigDecimal getValorPorcentajeGlosa() {
        return valorPorcentajeGlosa;
    }

    public void setValorPorcentajeGlosa(BigDecimal valorPorcentajeGlosa) {
        this.valorPorcentajeGlosa = valorPorcentajeGlosa;
    }

    public String getObsGlosa() {
        return obsGlosa;
    }

    public void setObsGlosa(String obsGlosa) {
        this.obsGlosa = obsGlosa;
    }

    public String getObsGlosa1() {
        return obsGlosa1;
    }

    public void setObsGlosa1(String obsGlosa1) {
        this.obsGlosa1 = obsGlosa1;
    }

    public String getObsGlosa2() {
        return obsGlosa2;
    }

    public void setObsGlosa2(String obsGlosa2) {
        this.obsGlosa2 = obsGlosa2;
    }

    public String getObsGlosa3() {
        return obsGlosa3;
    }

    public void setObsGlosa3(String obsGlosa3) {
        this.obsGlosa3 = obsGlosa3;
    }

    public String getObsGlosa4() {
        return obsGlosa4;
    }

    public void setObsGlosa4(String obsGlosa4) {
        this.obsGlosa4 = obsGlosa4;
    }

    public String getObsGlosa5() {
        return obsGlosa5;
    }

    public void setObsGlosa5(String obsGlosa5) {
        this.obsGlosa5 = obsGlosa5;
    }

    public String getObsGlosa6() {
        return obsGlosa6;
    }

    public void setObsGlosa6(String obsGlosa6) {
        this.obsGlosa6 = obsGlosa6;
    }

    public String getObsGlosaParcial() {
        return obsGlosaParcial;
    }

    public void setObsGlosaParcial(String obsGlosaParcial) {
        this.obsGlosaParcial = obsGlosaParcial;
    }

    public String getObsGlosaTotal() {
        return obsGlosaTotal;
    }

    public void setObsGlosaTotal(String obsGlosaTotal) {
        this.obsGlosaTotal = obsGlosaTotal;
    }

    @XmlTransient
    public List<CmConciliacionesDetallesItem> getCmConciliacionesDetallesItemList() {
        return cmConciliacionesDetallesItemList;
    }

    public void setCmConciliacionesDetallesItemList(List<CmConciliacionesDetallesItem> cmConciliacionesDetallesItemList) {
        this.cmConciliacionesDetallesItemList = cmConciliacionesDetallesItemList;
    }

    public CmCuentasMedicasDetalles getIdCuentaMedicaDetalle() {
        return idCuentaMedicaDetalle;
    }

    public void setIdCuentaMedicaDetalle(CmCuentasMedicasDetalles idCuentaMedicaDetalle) {
        this.idCuentaMedicaDetalle = idCuentaMedicaDetalle;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDetalleGlosa != null ? idDetalleGlosa.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmDetallesGlosas)) {
            return false;
        }
        CmDetallesGlosas other = (CmDetallesGlosas) object;
        if ((this.idDetalleGlosa == null && other.idDetalleGlosa != null) || (this.idDetalleGlosa != null && !this.idDetalleGlosa.equals(other.idDetalleGlosa))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmDetallesGlosas[ idDetalleGlosa=" + idDetalleGlosa + " ]";
    }
    
}
