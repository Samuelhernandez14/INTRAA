/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Fabian Coronel
 */
@Entity
@Table(name = "gn_municipios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GnMunicipios.findAll", query = "SELECT g FROM GnMunicipios g"),
    @NamedQuery(name = "GnMunicipios.findByIdMunicipio", query = "SELECT g FROM GnMunicipios g WHERE g.idMunicipio = :idMunicipio"),
    @NamedQuery(name = "GnMunicipios.findByCodMunicipio", query = "SELECT g FROM GnMunicipios g WHERE g.codMunicipio = :codMunicipio"),
    @NamedQuery(name = "GnMunicipios.findByNomMunicipio", query = "SELECT g FROM GnMunicipios g WHERE g.nomMunicipio = :nomMunicipio"),
    @NamedQuery(name = "GnMunicipios.findByDescRegion", query = "SELECT g FROM GnMunicipios g WHERE g.descRegion = :descRegion"),
    @NamedQuery(name = "GnMunicipios.findByCodDepartamento", query = "SELECT g FROM GnMunicipios g WHERE g.codDepartamento = :codDepartamento")})
public class GnMunicipios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_municipio")
    private Integer idMunicipio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "cod_municipio")
    private String codMunicipio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_municipio")
    private String nomMunicipio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "desc_region")
    private String descRegion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "cod_departamento")
    private String codDepartamento;

    public GnMunicipios() {
    }

    public GnMunicipios(Integer idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public GnMunicipios(Integer idMunicipio, String codMunicipio, String nomMunicipio, String descRegion, String codDepartamento) {
        this.idMunicipio = idMunicipio;
        this.codMunicipio = codMunicipio;
        this.nomMunicipio = nomMunicipio;
        this.descRegion = descRegion;
        this.codDepartamento = codDepartamento;
    }

    public Integer getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(Integer idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public String getCodMunicipio() {
        return codMunicipio;
    }

    public void setCodMunicipio(String codMunicipio) {
        this.codMunicipio = codMunicipio;
    }

    public String getNomMunicipio() {
        return nomMunicipio;
    }

    public void setNomMunicipio(String nomMunicipio) {
        this.nomMunicipio = nomMunicipio;
    }

    public String getDescRegion() {
        return descRegion;
    }

    public void setDescRegion(String descRegion) {
        this.descRegion = descRegion;
    }

    public String getCodDepartamento() {
        return codDepartamento;
    }

    public void setCodDepartamento(String codDepartamento) {
        this.codDepartamento = codDepartamento;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMunicipio != null ? idMunicipio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof GnMunicipios)) {
            return false;
        }
        GnMunicipios other = (GnMunicipios) object;
        if ((this.idMunicipio == null && other.idMunicipio != null) || (this.idMunicipio != null && !this.idMunicipio.equals(other.idMunicipio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.GnMunicipios[ idMunicipio=" + idMunicipio + " ]";
    }
    
}
