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
@Table(name = "ma_grupos_etnicos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaGruposEtnicos.findAll", query = "SELECT m FROM MaGruposEtnicos m"),
    @NamedQuery(name = "MaGruposEtnicos.findByIdGrupoEtnico", query = "SELECT m FROM MaGruposEtnicos m WHERE m.idGrupoEtnico = :idGrupoEtnico"),
    @NamedQuery(name = "MaGruposEtnicos.findByCodGrupoEtnico", query = "SELECT m FROM MaGruposEtnicos m WHERE m.codGrupoEtnico = :codGrupoEtnico"),
    @NamedQuery(name = "MaGruposEtnicos.findByNomGrupoEtnico", query = "SELECT m FROM MaGruposEtnicos m WHERE m.nomGrupoEtnico = :nomGrupoEtnico")})
public class MaGruposEtnicos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_grupo_etnico")
    private Integer idGrupoEtnico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "cod_grupo_etnico")
    private String codGrupoEtnico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_grupo_etnico")
    private String nomGrupoEtnico;
    @OneToMany(mappedBy = "idGrupoEtnico", fetch = FetchType.LAZY)
    private List<AfAfiliados> afAfiliadosList;

    public MaGruposEtnicos() {
    }

    public MaGruposEtnicos(Integer idGrupoEtnico) {
        this.idGrupoEtnico = idGrupoEtnico;
    }

    public MaGruposEtnicos(Integer idGrupoEtnico, String codGrupoEtnico, String nomGrupoEtnico) {
        this.idGrupoEtnico = idGrupoEtnico;
        this.codGrupoEtnico = codGrupoEtnico;
        this.nomGrupoEtnico = nomGrupoEtnico;
    }

    public Integer getIdGrupoEtnico() {
        return idGrupoEtnico;
    }

    public void setIdGrupoEtnico(Integer idGrupoEtnico) {
        this.idGrupoEtnico = idGrupoEtnico;
    }

    public String getCodGrupoEtnico() {
        return codGrupoEtnico;
    }

    public void setCodGrupoEtnico(String codGrupoEtnico) {
        this.codGrupoEtnico = codGrupoEtnico;
    }

    public String getNomGrupoEtnico() {
        return nomGrupoEtnico;
    }

    public void setNomGrupoEtnico(String nomGrupoEtnico) {
        this.nomGrupoEtnico = nomGrupoEtnico;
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
        hash += (idGrupoEtnico != null ? idGrupoEtnico.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaGruposEtnicos)) {
            return false;
        }
        MaGruposEtnicos other = (MaGruposEtnicos) object;
        if ((this.idGrupoEtnico == null && other.idGrupoEtnico != null) || (this.idGrupoEtnico != null && !this.idGrupoEtnico.equals(other.idGrupoEtnico))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaGruposEtnicos[ idGrupoEtnico=" + idGrupoEtnico + " ]";
    }
    
}
