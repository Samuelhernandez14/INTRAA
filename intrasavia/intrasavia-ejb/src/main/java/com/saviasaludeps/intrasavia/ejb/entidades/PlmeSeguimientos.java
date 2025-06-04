/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "plme_seguimientos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PlmeSeguimientos.findAll", query = "SELECT p FROM PlmeSeguimientos p"),
    @NamedQuery(name = "PlmeSeguimientos.findById", query = "SELECT p FROM PlmeSeguimientos p WHERE p.id = :id")})
public class PlmeSeguimientos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @JoinColumn(name = "plme_actividades_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private PlmeActividades plmeActividadesId;
    @JoinColumn(name = "plme_planes_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private PlmePlanes plmePlanesId;

    public PlmeSeguimientos() {
    }

    public PlmeSeguimientos(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public PlmeActividades getPlmeActividadesId() {
        return plmeActividadesId;
    }

    public void setPlmeActividadesId(PlmeActividades plmeActividadesId) {
        this.plmeActividadesId = plmeActividadesId;
    }

    public PlmePlanes getPlmePlanesId() {
        return plmePlanesId;
    }

    public void setPlmePlanesId(PlmePlanes plmePlanesId) {
        this.plmePlanesId = plmePlanesId;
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
        if (!(object instanceof PlmeSeguimientos)) {
            return false;
        }
        PlmeSeguimientos other = (PlmeSeguimientos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.PlmeSeguimientos[ id=" + id + " ]";
    }
    
}
