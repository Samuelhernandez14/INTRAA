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
@Table(name = "ma_grupos_poblacionales")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaGruposPoblacionales.findAll", query = "SELECT m FROM MaGruposPoblacionales m"),
    @NamedQuery(name = "MaGruposPoblacionales.findByIdGrupoPoblacional", query = "SELECT m FROM MaGruposPoblacionales m WHERE m.idGrupoPoblacional = :idGrupoPoblacional"),
    @NamedQuery(name = "MaGruposPoblacionales.findByCodGrupoPoblacional", query = "SELECT m FROM MaGruposPoblacionales m WHERE m.codGrupoPoblacional = :codGrupoPoblacional"),
    @NamedQuery(name = "MaGruposPoblacionales.findByNomGrupoPoblacional", query = "SELECT m FROM MaGruposPoblacionales m WHERE m.nomGrupoPoblacional = :nomGrupoPoblacional")})
public class MaGruposPoblacionales implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_grupo_poblacional")
    private Integer idGrupoPoblacional;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "cod_grupo_poblacional")
    private String codGrupoPoblacional;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 150)
    @Column(name = "nom_grupo_poblacional")
    private String nomGrupoPoblacional;
    @OneToMany(mappedBy = "idGrupoPoblacional", fetch = FetchType.LAZY)
    private List<AfAfiliados> afAfiliadosList;

    public MaGruposPoblacionales() {
    }

    public MaGruposPoblacionales(Integer idGrupoPoblacional) {
        this.idGrupoPoblacional = idGrupoPoblacional;
    }

    public MaGruposPoblacionales(Integer idGrupoPoblacional, String codGrupoPoblacional, String nomGrupoPoblacional) {
        this.idGrupoPoblacional = idGrupoPoblacional;
        this.codGrupoPoblacional = codGrupoPoblacional;
        this.nomGrupoPoblacional = nomGrupoPoblacional;
    }

    public Integer getIdGrupoPoblacional() {
        return idGrupoPoblacional;
    }

    public void setIdGrupoPoblacional(Integer idGrupoPoblacional) {
        this.idGrupoPoblacional = idGrupoPoblacional;
    }

    public String getCodGrupoPoblacional() {
        return codGrupoPoblacional;
    }

    public void setCodGrupoPoblacional(String codGrupoPoblacional) {
        this.codGrupoPoblacional = codGrupoPoblacional;
    }

    public String getNomGrupoPoblacional() {
        return nomGrupoPoblacional;
    }

    public void setNomGrupoPoblacional(String nomGrupoPoblacional) {
        this.nomGrupoPoblacional = nomGrupoPoblacional;
    }

    @XmlTransient
    public List<AfAfiliados> getAfAfiliadosList() {
        return afAfiliadosList;
    }

    public void setAfAfiliadosList(List<AfAfiliados> afAfiliadosList) {
        this.afAfiliadosList = afAfiliadosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idGrupoPoblacional != null ? idGrupoPoblacional.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaGruposPoblacionales)) {
            return false;
        }
        MaGruposPoblacionales other = (MaGruposPoblacionales) object;
        if ((this.idGrupoPoblacional == null && other.idGrupoPoblacional != null) || (this.idGrupoPoblacional != null && !this.idGrupoPoblacional.equals(other.idGrupoPoblacional))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaGruposPoblacionales[ idGrupoPoblacional=" + idGrupoPoblacional + " ]";
    }
    
}
