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
@Table(name = "ma_tipos_anexos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaTiposAnexos.findAll", query = "SELECT m FROM MaTiposAnexos m"),
    @NamedQuery(name = "MaTiposAnexos.findByIdTipoAnexo", query = "SELECT m FROM MaTiposAnexos m WHERE m.idTipoAnexo = :idTipoAnexo"),
    @NamedQuery(name = "MaTiposAnexos.findByCodTipoAnexo", query = "SELECT m FROM MaTiposAnexos m WHERE m.codTipoAnexo = :codTipoAnexo"),
    @NamedQuery(name = "MaTiposAnexos.findByNomTipoAnexo", query = "SELECT m FROM MaTiposAnexos m WHERE m.nomTipoAnexo = :nomTipoAnexo"),
    @NamedQuery(name = "MaTiposAnexos.findByAltTipoAnexo", query = "SELECT m FROM MaTiposAnexos m WHERE m.altTipoAnexo = :altTipoAnexo")})
public class MaTiposAnexos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_tipo_anexo")
    private Integer idTipoAnexo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cod_tipo_anexo")
    private int codTipoAnexo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_tipo_anexo")
    private String nomTipoAnexo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "alt_tipo_anexo")
    private String altTipoAnexo;
    @OneToMany(mappedBy = "idTipoAnexo", fetch = FetchType.LAZY)
    private List<AfAfiliadosAnexos> afAfiliadosAnexosList;
    @OneToMany(mappedBy = "idTipoAnexo", fetch = FetchType.LAZY)
    private List<CrContactosAnexos> crContactosAnexosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idTipoAnexo", fetch = FetchType.LAZY)
    private List<CoContratosIpsAnexos> coContratosIpsAnexosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idTipoAnexo", fetch = FetchType.LAZY)
    private List<AuAnexo4Anexos> auAnexo4AnexosList;

    public MaTiposAnexos() {
    }

    public MaTiposAnexos(Integer idTipoAnexo) {
        this.idTipoAnexo = idTipoAnexo;
    }

    public MaTiposAnexos(Integer idTipoAnexo, int codTipoAnexo, String nomTipoAnexo, String altTipoAnexo) {
        this.idTipoAnexo = idTipoAnexo;
        this.codTipoAnexo = codTipoAnexo;
        this.nomTipoAnexo = nomTipoAnexo;
        this.altTipoAnexo = altTipoAnexo;
    }

    public Integer getIdTipoAnexo() {
        return idTipoAnexo;
    }

    public void setIdTipoAnexo(Integer idTipoAnexo) {
        this.idTipoAnexo = idTipoAnexo;
    }

    public int getCodTipoAnexo() {
        return codTipoAnexo;
    }

    public void setCodTipoAnexo(int codTipoAnexo) {
        this.codTipoAnexo = codTipoAnexo;
    }

    public String getNomTipoAnexo() {
        return nomTipoAnexo;
    }

    public void setNomTipoAnexo(String nomTipoAnexo) {
        this.nomTipoAnexo = nomTipoAnexo;
    }

    public String getAltTipoAnexo() {
        return altTipoAnexo;
    }

    public void setAltTipoAnexo(String altTipoAnexo) {
        this.altTipoAnexo = altTipoAnexo;
    }

    @XmlTransient
    public List<AfAfiliadosAnexos> getAfAfiliadosAnexosList() {
        return afAfiliadosAnexosList;
    }

    public void setAfAfiliadosAnexosList(List<AfAfiliadosAnexos> afAfiliadosAnexosList) {
        this.afAfiliadosAnexosList = afAfiliadosAnexosList;
    }

    @XmlTransient
    public List<CrContactosAnexos> getCrContactosAnexosList() {
        return crContactosAnexosList;
    }

    public void setCrContactosAnexosList(List<CrContactosAnexos> crContactosAnexosList) {
        this.crContactosAnexosList = crContactosAnexosList;
    }

    @XmlTransient
    public List<CoContratosIpsAnexos> getCoContratosIpsAnexosList() {
        return coContratosIpsAnexosList;
    }

    public void setCoContratosIpsAnexosList(List<CoContratosIpsAnexos> coContratosIpsAnexosList) {
        this.coContratosIpsAnexosList = coContratosIpsAnexosList;
    }

    @XmlTransient
    public List<AuAnexo4Anexos> getAuAnexo4AnexosList() {
        return auAnexo4AnexosList;
    }

    public void setAuAnexo4AnexosList(List<AuAnexo4Anexos> auAnexo4AnexosList) {
        this.auAnexo4AnexosList = auAnexo4AnexosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoAnexo != null ? idTipoAnexo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaTiposAnexos)) {
            return false;
        }
        MaTiposAnexos other = (MaTiposAnexos) object;
        if ((this.idTipoAnexo == null && other.idTipoAnexo != null) || (this.idTipoAnexo != null && !this.idTipoAnexo.equals(other.idTipoAnexo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaTiposAnexos[ idTipoAnexo=" + idTipoAnexo + " ]";
    }
    
}
