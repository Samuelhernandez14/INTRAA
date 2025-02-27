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
@Table(name = "ma_areas_causantes")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaAreasCausantes.findAll", query = "SELECT m FROM MaAreasCausantes m"),
    @NamedQuery(name = "MaAreasCausantes.findByIdAreaCausante", query = "SELECT m FROM MaAreasCausantes m WHERE m.idAreaCausante = :idAreaCausante"),
    @NamedQuery(name = "MaAreasCausantes.findByNomAreaCausante", query = "SELECT m FROM MaAreasCausantes m WHERE m.nomAreaCausante = :nomAreaCausante")})
public class MaAreasCausantes implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_area_causante")
    private Integer idAreaCausante;
    @Size(max = 50)
    @Column(name = "nom_area_causante")
    private String nomAreaCausante;
    @OneToMany(mappedBy = "idAreaCausante", fetch = FetchType.LAZY)
    private List<PqeCasos> pqeCasosList;

    public MaAreasCausantes() {
    }

    public MaAreasCausantes(Integer idAreaCausante) {
        this.idAreaCausante = idAreaCausante;
    }

    public Integer getIdAreaCausante() {
        return idAreaCausante;
    }

    public void setIdAreaCausante(Integer idAreaCausante) {
        this.idAreaCausante = idAreaCausante;
    }

    public String getNomAreaCausante() {
        return nomAreaCausante;
    }

    public void setNomAreaCausante(String nomAreaCausante) {
        this.nomAreaCausante = nomAreaCausante;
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
        hash += (idAreaCausante != null ? idAreaCausante.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaAreasCausantes)) {
            return false;
        }
        MaAreasCausantes other = (MaAreasCausantes) object;
        if ((this.idAreaCausante == null && other.idAreaCausante != null) || (this.idAreaCausante != null && !this.idAreaCausante.equals(other.idAreaCausante))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaAreasCausantes[ idAreaCausante=" + idAreaCausante + " ]";
    }
    
}
