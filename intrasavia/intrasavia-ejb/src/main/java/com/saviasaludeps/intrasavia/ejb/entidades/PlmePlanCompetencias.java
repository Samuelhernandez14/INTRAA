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
@Table(name = "plme_plan_competencias")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PlmePlanCompetencias.findAll", query = "SELECT p FROM PlmePlanCompetencias p"),
    @NamedQuery(name = "PlmePlanCompetencias.findById", query = "SELECT p FROM PlmePlanCompetencias p WHERE p.id = :id")})
public class PlmePlanCompetencias implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @OneToMany(mappedBy = "plmePlanCompetenciasId", fetch = FetchType.LAZY)
    private List<PlmeActividades> plmeActividadesList;
    @JoinColumn(name = "evde_formularios_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private EvdeFormularios evdeFormulariosId;
    @JoinColumn(name = "plme_planes_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private PlmePlanes plmePlanesId;

    public PlmePlanCompetencias() {
    }

    public PlmePlanCompetencias(Integer id) {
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

    public EvdeFormularios getEvdeFormulariosId() {
        return evdeFormulariosId;
    }

    public void setEvdeFormulariosId(EvdeFormularios evdeFormulariosId) {
        this.evdeFormulariosId = evdeFormulariosId;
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
        if (!(object instanceof PlmePlanCompetencias)) {
            return false;
        }
        PlmePlanCompetencias other = (PlmePlanCompetencias) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.PlmePlanCompetencias[ id=" + id + " ]";
    }
    
}
