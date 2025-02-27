/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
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
@Table(name = "ma_conceptos_contables")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaConceptosContables.findAll", query = "SELECT m FROM MaConceptosContables m"),
    @NamedQuery(name = "MaConceptosContables.findByIdConceptoContable", query = "SELECT m FROM MaConceptosContables m WHERE m.idConceptoContable = :idConceptoContable"),
    @NamedQuery(name = "MaConceptosContables.findByCodConceptoContable", query = "SELECT m FROM MaConceptosContables m WHERE m.codConceptoContable = :codConceptoContable"),
    @NamedQuery(name = "MaConceptosContables.findByNomConceptoContable", query = "SELECT m FROM MaConceptosContables m WHERE m.nomConceptoContable = :nomConceptoContable"),
    @NamedQuery(name = "MaConceptosContables.findByRes019A1", query = "SELECT m FROM MaConceptosContables m WHERE m.res019A1 = :res019A1")})
public class MaConceptosContables implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_concepto_contable")
    private Integer idConceptoContable;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cod_concepto_contable")
    private int codConceptoContable;
    @Size(max = 50)
    @Column(name = "nom_concepto_contable")
    private String nomConceptoContable;
    @Column(name = "res019_a1")
    private Integer res019A1;
    @OneToMany(mappedBy = "idMaConceptoContable", fetch = FetchType.LAZY)
    private List<CmConceptosContables> cmConceptosContablesList;
    @OneToMany(mappedBy = "idConceptoContableEvento", fetch = FetchType.LAZY)
    private List<MaServicios> maServiciosList;
    @OneToMany(mappedBy = "idConceptoContableCapita", fetch = FetchType.LAZY)
    private List<MaServicios> maServiciosList1;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idConceptoContable", fetch = FetchType.LAZY)
    private List<ReConciliacionRecobrosDetalles> reConciliacionRecobrosDetallesList;

    public MaConceptosContables() {
    }

    public MaConceptosContables(Integer idConceptoContable) {
        this.idConceptoContable = idConceptoContable;
    }

    public MaConceptosContables(Integer idConceptoContable, int codConceptoContable) {
        this.idConceptoContable = idConceptoContable;
        this.codConceptoContable = codConceptoContable;
    }

    public Integer getIdConceptoContable() {
        return idConceptoContable;
    }

    public void setIdConceptoContable(Integer idConceptoContable) {
        this.idConceptoContable = idConceptoContable;
    }

    public int getCodConceptoContable() {
        return codConceptoContable;
    }

    public void setCodConceptoContable(int codConceptoContable) {
        this.codConceptoContable = codConceptoContable;
    }

    public String getNomConceptoContable() {
        return nomConceptoContable;
    }

    public void setNomConceptoContable(String nomConceptoContable) {
        this.nomConceptoContable = nomConceptoContable;
    }

    public Integer getRes019A1() {
        return res019A1;
    }

    public void setRes019A1(Integer res019A1) {
        this.res019A1 = res019A1;
    }

    @XmlTransient
    public List<CmConceptosContables> getCmConceptosContablesList() {
        return cmConceptosContablesList;
    }

    public void setCmConceptosContablesList(List<CmConceptosContables> cmConceptosContablesList) {
        this.cmConceptosContablesList = cmConceptosContablesList;
    }

    @XmlTransient
    public List<MaServicios> getMaServiciosList() {
        return maServiciosList;
    }

    public void setMaServiciosList(List<MaServicios> maServiciosList) {
        this.maServiciosList = maServiciosList;
    }

    @XmlTransient
    public List<MaServicios> getMaServiciosList1() {
        return maServiciosList1;
    }

    public void setMaServiciosList1(List<MaServicios> maServiciosList1) {
        this.maServiciosList1 = maServiciosList1;
    }

    @XmlTransient
    public List<ReConciliacionRecobrosDetalles> getReConciliacionRecobrosDetallesList() {
        return reConciliacionRecobrosDetallesList;
    }

    public void setReConciliacionRecobrosDetallesList(List<ReConciliacionRecobrosDetalles> reConciliacionRecobrosDetallesList) {
        this.reConciliacionRecobrosDetallesList = reConciliacionRecobrosDetallesList;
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
        if (!(object instanceof MaConceptosContables)) {
            return false;
        }
        MaConceptosContables other = (MaConceptosContables) object;
        if ((this.idConceptoContable == null && other.idConceptoContable != null) || (this.idConceptoContable != null && !this.idConceptoContable.equals(other.idConceptoContable))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaConceptosContables[ idConceptoContable=" + idConceptoContable + " ]";
    }
    
}
