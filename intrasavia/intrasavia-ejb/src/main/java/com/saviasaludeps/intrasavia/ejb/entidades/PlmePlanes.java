/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "plme_planes")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PlmePlanes.findAll", query = "SELECT p FROM PlmePlanes p"),
    @NamedQuery(name = "PlmePlanes.findById", query = "SELECT p FROM PlmePlanes p WHERE p.id = :id")})
public class PlmePlanes implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "plmePlanesId", fetch = FetchType.LAZY)
    private List<PlmeActividades> plmeActividadesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "plmePlanesId", fetch = FetchType.LAZY)
    private List<PlmeSeguimientos> plmeSeguimientosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "plmePlanesId", fetch = FetchType.LAZY)
    private List<PlmeAdjuntos> plmeAdjuntosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "plmePlanesId", fetch = FetchType.LAZY)
    private List<PlmePlanCompetencias> plmePlanCompetenciasList;

    public PlmePlanes() {
    }

    public PlmePlanes(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @XmlTransient
    public List<PlmeActividades> getPlmeActividadesList() {
        return plmeActividadesList;
    }

    public void setPlmeActividadesList(List<PlmeActividades> plmeActividadesList) {
        this.plmeActividadesList = plmeActividadesList;
    }

    @XmlTransient
    public List<PlmeSeguimientos> getPlmeSeguimientosList() {
        return plmeSeguimientosList;
    }

    public void setPlmeSeguimientosList(List<PlmeSeguimientos> plmeSeguimientosList) {
        this.plmeSeguimientosList = plmeSeguimientosList;
    }

    @XmlTransient
    public List<PlmeAdjuntos> getPlmeAdjuntosList() {
        return plmeAdjuntosList;
    }

    public void setPlmeAdjuntosList(List<PlmeAdjuntos> plmeAdjuntosList) {
        this.plmeAdjuntosList = plmeAdjuntosList;
    }

    @XmlTransient
    public List<PlmePlanCompetencias> getPlmePlanCompetenciasList() {
        return plmePlanCompetenciasList;
    }

    public void setPlmePlanCompetenciasList(List<PlmePlanCompetencias> plmePlanCompetenciasList) {
        this.plmePlanCompetenciasList = plmePlanCompetenciasList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PlmePlanes)) {
            return false;
        }
        PlmePlanes other = (PlmePlanes) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.PlmePlanes[ id=" + id + " ]";
    }
    
}
