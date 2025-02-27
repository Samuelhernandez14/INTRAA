/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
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
@Table(name = "ma_conceptos_rips")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaConceptosRips.findAll", query = "SELECT m FROM MaConceptosRips m"),
    @NamedQuery(name = "MaConceptosRips.findByIdConceptoRips", query = "SELECT m FROM MaConceptosRips m WHERE m.idConceptoRips = :idConceptoRips"),
    @NamedQuery(name = "MaConceptosRips.findByCodConceptoRips", query = "SELECT m FROM MaConceptosRips m WHERE m.codConceptoRips = :codConceptoRips"),
    @NamedQuery(name = "MaConceptosRips.findByNomConceptoRips", query = "SELECT m FROM MaConceptosRips m WHERE m.nomConceptoRips = :nomConceptoRips")})
public class MaConceptosRips implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_concepto_rips")
    private Integer idConceptoRips;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "cod_concepto_rips")
    private String codConceptoRips;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_concepto_rips")
    private String nomConceptoRips;
    @OneToMany(mappedBy = "idConceptoRips", fetch = FetchType.LAZY)
    private List<CmRipsServiciosAgrupados> cmRipsServiciosAgrupadosList;

    public MaConceptosRips() {
    }

    public MaConceptosRips(Integer idConceptoRips) {
        this.idConceptoRips = idConceptoRips;
    }

    public MaConceptosRips(Integer idConceptoRips, String codConceptoRips, String nomConceptoRips) {
        this.idConceptoRips = idConceptoRips;
        this.codConceptoRips = codConceptoRips;
        this.nomConceptoRips = nomConceptoRips;
    }

    public Integer getIdConceptoRips() {
        return idConceptoRips;
    }

    public void setIdConceptoRips(Integer idConceptoRips) {
        this.idConceptoRips = idConceptoRips;
    }

    public String getCodConceptoRips() {
        return codConceptoRips;
    }

    public void setCodConceptoRips(String codConceptoRips) {
        this.codConceptoRips = codConceptoRips;
    }

    public String getNomConceptoRips() {
        return nomConceptoRips;
    }

    public void setNomConceptoRips(String nomConceptoRips) {
        this.nomConceptoRips = nomConceptoRips;
    }

    @XmlTransient
    public List<CmRipsServiciosAgrupados> getCmRipsServiciosAgrupadosList() {
        return cmRipsServiciosAgrupadosList;
    }

    public void setCmRipsServiciosAgrupadosList(List<CmRipsServiciosAgrupados> cmRipsServiciosAgrupadosList) {
        this.cmRipsServiciosAgrupadosList = cmRipsServiciosAgrupadosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idConceptoRips != null ? idConceptoRips.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaConceptosRips)) {
            return false;
        }
        MaConceptosRips other = (MaConceptosRips) object;
        if ((this.idConceptoRips == null && other.idConceptoRips != null) || (this.idConceptoRips != null && !this.idConceptoRips.equals(other.idConceptoRips))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaConceptosRips[ idConceptoRips=" + idConceptoRips + " ]";
    }
    
}
