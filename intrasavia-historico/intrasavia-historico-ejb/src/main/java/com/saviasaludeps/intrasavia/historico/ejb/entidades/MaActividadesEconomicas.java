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
@Table(name = "ma_actividades_economicas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaActividadesEconomicas.findAll", query = "SELECT m FROM MaActividadesEconomicas m"),
    @NamedQuery(name = "MaActividadesEconomicas.findByIdActividadEconomica", query = "SELECT m FROM MaActividadesEconomicas m WHERE m.idActividadEconomica = :idActividadEconomica"),
    @NamedQuery(name = "MaActividadesEconomicas.findByCodActividadEconomica", query = "SELECT m FROM MaActividadesEconomicas m WHERE m.codActividadEconomica = :codActividadEconomica"),
    @NamedQuery(name = "MaActividadesEconomicas.findByNomActividadEconomica", query = "SELECT m FROM MaActividadesEconomicas m WHERE m.nomActividadEconomica = :nomActividadEconomica")})
public class MaActividadesEconomicas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_actividad_economica")
    private Integer idActividadEconomica;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 4)
    @Column(name = "cod_actividad_economica")
    private String codActividadEconomica;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "nom_actividad_economica")
    private String nomActividadEconomica;
    @OneToMany(mappedBy = "idActividadEconomica", fetch = FetchType.LAZY)
    private List<CoIps> coIpsList;

    public MaActividadesEconomicas() {
    }

    public MaActividadesEconomicas(Integer idActividadEconomica) {
        this.idActividadEconomica = idActividadEconomica;
    }

    public MaActividadesEconomicas(Integer idActividadEconomica, String codActividadEconomica, String nomActividadEconomica) {
        this.idActividadEconomica = idActividadEconomica;
        this.codActividadEconomica = codActividadEconomica;
        this.nomActividadEconomica = nomActividadEconomica;
    }

    public Integer getIdActividadEconomica() {
        return idActividadEconomica;
    }

    public void setIdActividadEconomica(Integer idActividadEconomica) {
        this.idActividadEconomica = idActividadEconomica;
    }

    public String getCodActividadEconomica() {
        return codActividadEconomica;
    }

    public void setCodActividadEconomica(String codActividadEconomica) {
        this.codActividadEconomica = codActividadEconomica;
    }

    public String getNomActividadEconomica() {
        return nomActividadEconomica;
    }

    public void setNomActividadEconomica(String nomActividadEconomica) {
        this.nomActividadEconomica = nomActividadEconomica;
    }

    @XmlTransient
    public List<CoIps> getCoIpsList() {
        return coIpsList;
    }

    public void setCoIpsList(List<CoIps> coIpsList) {
        this.coIpsList = coIpsList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idActividadEconomica != null ? idActividadEconomica.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaActividadesEconomicas)) {
            return false;
        }
        MaActividadesEconomicas other = (MaActividadesEconomicas) object;
        if ((this.idActividadEconomica == null && other.idActividadEconomica != null) || (this.idActividadEconomica != null && !this.idActividadEconomica.equals(other.idActividadEconomica))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaActividadesEconomicas[ idActividadEconomica=" + idActividadEconomica + " ]";
    }
    
}
