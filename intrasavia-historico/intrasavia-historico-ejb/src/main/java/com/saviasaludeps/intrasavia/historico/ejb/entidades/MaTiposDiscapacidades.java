/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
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
 * @author Fabian Coronel
 */
@Entity
@Table(name = "ma_tipos_discapacidades")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaTiposDiscapacidades.findAll", query = "SELECT m FROM MaTiposDiscapacidades m"),
    @NamedQuery(name = "MaTiposDiscapacidades.findByIdTipoDiscapacidad", query = "SELECT m FROM MaTiposDiscapacidades m WHERE m.idTipoDiscapacidad = :idTipoDiscapacidad"),
    @NamedQuery(name = "MaTiposDiscapacidades.findByCodTipoDiscapacidad", query = "SELECT m FROM MaTiposDiscapacidades m WHERE m.codTipoDiscapacidad = :codTipoDiscapacidad"),
    @NamedQuery(name = "MaTiposDiscapacidades.findByNomTipoDiscapacidad", query = "SELECT m FROM MaTiposDiscapacidades m WHERE m.nomTipoDiscapacidad = :nomTipoDiscapacidad")})
public class MaTiposDiscapacidades implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_tipo_discapacidad")
    private Integer idTipoDiscapacidad;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cod_tipo_discapacidad")
    private int codTipoDiscapacidad;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "nom_tipo_discapacidad")
    private String nomTipoDiscapacidad;
    @OneToMany(mappedBy = "idTipoDiscapacidad")
    private List<AfAfiliados> afAfiliadosList;
    @OneToMany(mappedBy = "idTipoDiscapacidad")
    private List<AfAfiliadosContributivo> afAfiliadosContributivoList;

    public MaTiposDiscapacidades() {
    }

    public MaTiposDiscapacidades(Integer idTipoDiscapacidad) {
        this.idTipoDiscapacidad = idTipoDiscapacidad;
    }

    public MaTiposDiscapacidades(Integer idTipoDiscapacidad, int codTipoDiscapacidad, String nomTipoDiscapacidad) {
        this.idTipoDiscapacidad = idTipoDiscapacidad;
        this.codTipoDiscapacidad = codTipoDiscapacidad;
        this.nomTipoDiscapacidad = nomTipoDiscapacidad;
    }

    public Integer getIdTipoDiscapacidad() {
        return idTipoDiscapacidad;
    }

    public void setIdTipoDiscapacidad(Integer idTipoDiscapacidad) {
        this.idTipoDiscapacidad = idTipoDiscapacidad;
    }

    public int getCodTipoDiscapacidad() {
        return codTipoDiscapacidad;
    }

    public void setCodTipoDiscapacidad(int codTipoDiscapacidad) {
        this.codTipoDiscapacidad = codTipoDiscapacidad;
    }

    public String getNomTipoDiscapacidad() {
        return nomTipoDiscapacidad;
    }

    public void setNomTipoDiscapacidad(String nomTipoDiscapacidad) {
        this.nomTipoDiscapacidad = nomTipoDiscapacidad;
    }

    @XmlTransient
    public List<AfAfiliados> getAfAfiliadosList() {
        return afAfiliadosList;
    }

    public void setAfAfiliadosList(List<AfAfiliados> afAfiliadosList) {
        this.afAfiliadosList = afAfiliadosList;
    }

    @XmlTransient
    public List<AfAfiliadosContributivo> getAfAfiliadosContributivoList() {
        return afAfiliadosContributivoList;
    }

    public void setAfAfiliadosContributivoList(List<AfAfiliadosContributivo> afAfiliadosContributivoList) {
        this.afAfiliadosContributivoList = afAfiliadosContributivoList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoDiscapacidad != null ? idTipoDiscapacidad.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaTiposDiscapacidades)) {
            return false;
        }
        MaTiposDiscapacidades other = (MaTiposDiscapacidades) object;
        if ((this.idTipoDiscapacidad == null && other.idTipoDiscapacidad != null) || (this.idTipoDiscapacidad != null && !this.idTipoDiscapacidad.equals(other.idTipoDiscapacidad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaTiposDiscapacidades[ idTipoDiscapacidad=" + idTipoDiscapacidad + " ]";
    }
    
}
