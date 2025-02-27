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
@Table(name = "ma_origen_caso")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaOrigenCaso.findAll", query = "SELECT m FROM MaOrigenCaso m"),
    @NamedQuery(name = "MaOrigenCaso.findByIdOrigenCaso", query = "SELECT m FROM MaOrigenCaso m WHERE m.idOrigenCaso = :idOrigenCaso"),
    @NamedQuery(name = "MaOrigenCaso.findByNomOrigenCaso", query = "SELECT m FROM MaOrigenCaso m WHERE m.nomOrigenCaso = :nomOrigenCaso")})
public class MaOrigenCaso implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_origen_caso")
    private Integer idOrigenCaso;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_origen_caso")
    private String nomOrigenCaso;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idOrigenCaso", fetch = FetchType.LAZY)
    private List<PqeCasos> pqeCasosList;

    public MaOrigenCaso() {
    }

    public MaOrigenCaso(Integer idOrigenCaso) {
        this.idOrigenCaso = idOrigenCaso;
    }

    public MaOrigenCaso(Integer idOrigenCaso, String nomOrigenCaso) {
        this.idOrigenCaso = idOrigenCaso;
        this.nomOrigenCaso = nomOrigenCaso;
    }

    public Integer getIdOrigenCaso() {
        return idOrigenCaso;
    }

    public void setIdOrigenCaso(Integer idOrigenCaso) {
        this.idOrigenCaso = idOrigenCaso;
    }

    public String getNomOrigenCaso() {
        return nomOrigenCaso;
    }

    public void setNomOrigenCaso(String nomOrigenCaso) {
        this.nomOrigenCaso = nomOrigenCaso;
    }

    @XmlTransient
    public List<PqeCasos> getPqeCasosList() {
        return pqeCasosList;
    }

    public void setPqeCasosList(List<PqeCasos> pqeCasosList) {
        this.pqeCasosList = pqeCasosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idOrigenCaso != null ? idOrigenCaso.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaOrigenCaso)) {
            return false;
        }
        MaOrigenCaso other = (MaOrigenCaso) object;
        if ((this.idOrigenCaso == null && other.idOrigenCaso != null) || (this.idOrigenCaso != null && !this.idOrigenCaso.equals(other.idOrigenCaso))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaOrigenCaso[ idOrigenCaso=" + idOrigenCaso + " ]";
    }
    
}
