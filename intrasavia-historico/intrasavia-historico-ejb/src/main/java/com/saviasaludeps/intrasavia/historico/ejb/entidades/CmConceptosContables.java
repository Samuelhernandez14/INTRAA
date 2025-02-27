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
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "cm_conceptos_contables")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmConceptosContables.findAll", query = "SELECT c FROM CmConceptosContables c"),
    @NamedQuery(name = "CmConceptosContables.findByIdConceptoContable", query = "SELECT c FROM CmConceptosContables c WHERE c.idConceptoContable = :idConceptoContable"),
    @NamedQuery(name = "CmConceptosContables.findByCodConcepto", query = "SELECT c FROM CmConceptosContables c WHERE c.codConcepto = :codConcepto"),
    @NamedQuery(name = "CmConceptosContables.findByNumRadica", query = "SELECT c FROM CmConceptosContables c WHERE c.numRadica = :numRadica"),
    @NamedQuery(name = "CmConceptosContables.findByItem", query = "SELECT c FROM CmConceptosContables c WHERE c.item = :item"),
    @NamedQuery(name = "CmConceptosContables.findByPorcentaje", query = "SELECT c FROM CmConceptosContables c WHERE c.porcentaje = :porcentaje")})
public class CmConceptosContables implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_concepto_contable")
    private Integer idConceptoContable;
    @Column(name = "cod_concepto")
    private Integer codConcepto;
    @Column(name = "num_radica")
    private BigInteger numRadica;
    @Column(name = "item")
    private Integer item;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "porcentaje")
    private BigDecimal porcentaje;
    @JoinColumn(name = "id_ma_concepto_contable", referencedColumnName = "id_concepto_contable")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaConceptosContables idMaConceptoContable;
    @OneToMany(mappedBy = "idConceptoContable", fetch = FetchType.LAZY)
    private List<CmCuentasMedicasDetalles> cmCuentasMedicasDetallesList;

    public CmConceptosContables() {
    }

    public CmConceptosContables(Integer idConceptoContable) {
        this.idConceptoContable = idConceptoContable;
    }

    public Integer getIdConceptoContable() {
        return idConceptoContable;
    }

    public void setIdConceptoContable(Integer idConceptoContable) {
        this.idConceptoContable = idConceptoContable;
    }

    public Integer getCodConcepto() {
        return codConcepto;
    }

    public void setCodConcepto(Integer codConcepto) {
        this.codConcepto = codConcepto;
    }

    public BigInteger getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(BigInteger numRadica) {
        this.numRadica = numRadica;
    }

    public Integer getItem() {
        return item;
    }

    public void setItem(Integer item) {
        this.item = item;
    }

    public BigDecimal getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(BigDecimal porcentaje) {
        this.porcentaje = porcentaje;
    }

    public MaConceptosContables getIdMaConceptoContable() {
        return idMaConceptoContable;
    }

    public void setIdMaConceptoContable(MaConceptosContables idMaConceptoContable) {
        this.idMaConceptoContable = idMaConceptoContable;
    }

    @XmlTransient
    public List<CmCuentasMedicasDetalles> getCmCuentasMedicasDetallesList() {
        return cmCuentasMedicasDetallesList;
    }

    public void setCmCuentasMedicasDetallesList(List<CmCuentasMedicasDetalles> cmCuentasMedicasDetallesList) {
        this.cmCuentasMedicasDetallesList = cmCuentasMedicasDetallesList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idConceptoContable != null ? idConceptoContable.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmConceptosContables)) {
            return false;
        }
        CmConceptosContables other = (CmConceptosContables) object;
        if ((this.idConceptoContable == null && other.idConceptoContable != null) || (this.idConceptoContable != null && !this.idConceptoContable.equals(other.idConceptoContable))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmConceptosContables[ idConceptoContable=" + idConceptoContable + " ]";
    }
    
}
