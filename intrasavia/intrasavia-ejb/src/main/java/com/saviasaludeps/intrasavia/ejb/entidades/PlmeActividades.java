/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.List;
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
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "plme_actividades")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PlmeActividades.findAll", query = "SELECT p FROM PlmeActividades p"),
    @NamedQuery(name = "PlmeActividades.findById", query = "SELECT p FROM PlmeActividades p WHERE p.id = :id")})
public class PlmeActividades implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @JoinColumn(name = "plme_plan_competencias_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private PlmePlanCompetencias plmePlanCompetenciasId;
    @JoinColumn(name = "plme_planes_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private PlmePlanes plmePlanesId;
    @OneToMany(mappedBy = "plmeActividadesId", fetch = FetchType.LAZY)
    private List<PlmeSeguimientos> plmeSeguimientosList;
    @OneToMany(mappedBy = "plmeActividadesId", fetch = FetchType.LAZY)
    private List<PlmeAdjuntos> plmeAdjuntosList;

    public PlmeActividades() {
    }

    public PlmeActividades(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public PlmePlanCompetencias getPlmePlanCompetenciasId() {
        return plmePlanCompetenciasId;
    }

    public void setPlmePlanCompetenciasId(PlmePlanCompetencias plmePlanCompetenciasId) {
        this.plmePlanCompetenciasId = plmePlanCompetenciasId;
    }

    public PlmePlanes getPlmePlanesId() {
        return plmePlanesId;
    }

    public void setPlmePlanesId(PlmePlanes plmePlanesId) {
        this.plmePlanesId = plmePlanesId;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PlmeActividades)) {
            return false;
        }
        PlmeActividades other = (PlmeActividades) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.PlmeActividades[ id=" + id + " ]";
    }
    
}
