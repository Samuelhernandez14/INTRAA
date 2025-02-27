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
@Table(name = "ma_novedades_afiliaciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaNovedadesAfiliaciones.findAll", query = "SELECT m FROM MaNovedadesAfiliaciones m"),
    @NamedQuery(name = "MaNovedadesAfiliaciones.findByIdMaNovedadesAfiliaciones", query = "SELECT m FROM MaNovedadesAfiliaciones m WHERE m.idMaNovedadesAfiliaciones = :idMaNovedadesAfiliaciones"),
    @NamedQuery(name = "MaNovedadesAfiliaciones.findByNomNovedad", query = "SELECT m FROM MaNovedadesAfiliaciones m WHERE m.nomNovedad = :nomNovedad"),
    @NamedQuery(name = "MaNovedadesAfiliaciones.findByHom890", query = "SELECT m FROM MaNovedadesAfiliaciones m WHERE m.hom890 = :hom890"),
    @NamedQuery(name = "MaNovedadesAfiliaciones.findByHom195", query = "SELECT m FROM MaNovedadesAfiliaciones m WHERE m.hom195 = :hom195"),
    @NamedQuery(name = "MaNovedadesAfiliaciones.findByHom1149", query = "SELECT m FROM MaNovedadesAfiliaciones m WHERE m.hom1149 = :hom1149"),
    @NamedQuery(name = "MaNovedadesAfiliaciones.findByMigSomos", query = "SELECT m FROM MaNovedadesAfiliaciones m WHERE m.migSomos = :migSomos")})
public class MaNovedadesAfiliaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_ma_novedades_afiliaciones")
    private Integer idMaNovedadesAfiliaciones;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_novedad")
    private String nomNovedad;
    @Size(max = 5)
    @Column(name = "hom_890")
    private String hom890;
    @Size(max = 5)
    @Column(name = "hom_195")
    private String hom195;
    @Size(max = 10)
    @Column(name = "hom_1149")
    private String hom1149;
    @Size(max = 2)
    @Column(name = "mig_somos")
    private String migSomos;
    @OneToMany(mappedBy = "idMaNovedadesAfiliaciones", fetch = FetchType.LAZY)
    private List<AfAfiliadosNovedades> afAfiliadosNovedadesList;

    public MaNovedadesAfiliaciones() {
    }

    public MaNovedadesAfiliaciones(Integer idMaNovedadesAfiliaciones) {
        this.idMaNovedadesAfiliaciones = idMaNovedadesAfiliaciones;
    }

    public MaNovedadesAfiliaciones(Integer idMaNovedadesAfiliaciones, String nomNovedad) {
        this.idMaNovedadesAfiliaciones = idMaNovedadesAfiliaciones;
        this.nomNovedad = nomNovedad;
    }

    public Integer getIdMaNovedadesAfiliaciones() {
        return idMaNovedadesAfiliaciones;
    }

    public void setIdMaNovedadesAfiliaciones(Integer idMaNovedadesAfiliaciones) {
        this.idMaNovedadesAfiliaciones = idMaNovedadesAfiliaciones;
    }

    public String getNomNovedad() {
        return nomNovedad;
    }

    public void setNomNovedad(String nomNovedad) {
        this.nomNovedad = nomNovedad;
    }

    public String getHom890() {
        return hom890;
    }

    public void setHom890(String hom890) {
        this.hom890 = hom890;
    }

    public String getHom195() {
        return hom195;
    }

    public void setHom195(String hom195) {
        this.hom195 = hom195;
    }

    public String getHom1149() {
        return hom1149;
    }

    public void setHom1149(String hom1149) {
        this.hom1149 = hom1149;
    }

    public String getMigSomos() {
        return migSomos;
    }

    public void setMigSomos(String migSomos) {
        this.migSomos = migSomos;
    }

    @XmlTransient
    public List<AfAfiliadosNovedades> getAfAfiliadosNovedadesList() {
        return afAfiliadosNovedadesList;
    }

    public void setAfAfiliadosNovedadesList(List<AfAfiliadosNovedades> afAfiliadosNovedadesList) {
        this.afAfiliadosNovedadesList = afAfiliadosNovedadesList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMaNovedadesAfiliaciones != null ? idMaNovedadesAfiliaciones.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaNovedadesAfiliaciones)) {
            return false;
        }
        MaNovedadesAfiliaciones other = (MaNovedadesAfiliaciones) object;
        if ((this.idMaNovedadesAfiliaciones == null && other.idMaNovedadesAfiliaciones != null) || (this.idMaNovedadesAfiliaciones != null && !this.idMaNovedadesAfiliaciones.equals(other.idMaNovedadesAfiliaciones))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaNovedadesAfiliaciones[ idMaNovedadesAfiliaciones=" + idMaNovedadesAfiliaciones + " ]";
    }
    
}
