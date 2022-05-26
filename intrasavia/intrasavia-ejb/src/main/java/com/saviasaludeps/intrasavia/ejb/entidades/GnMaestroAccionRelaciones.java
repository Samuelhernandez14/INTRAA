/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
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
@Table(name = "gn_maestro_accion_relaciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GnMaestroAccionRelaciones.findAll", query = "SELECT g FROM GnMaestroAccionRelaciones g"),
    @NamedQuery(name = "GnMaestroAccionRelaciones.findById", query = "SELECT g FROM GnMaestroAccionRelaciones g WHERE g.id = :id")})
public class GnMaestroAccionRelaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @JoinColumn(name = "gn_maestro_acciones_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private GnMaestroAcciones gnMaestroAccionesId;
    @JoinColumn(name = "gn_maestros_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private GnMaestros gnMaestrosId;

    public GnMaestroAccionRelaciones() {
    }

    public GnMaestroAccionRelaciones(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public GnMaestroAcciones getGnMaestroAccionesId() {
        return gnMaestroAccionesId;
    }

    public void setGnMaestroAccionesId(GnMaestroAcciones gnMaestroAccionesId) {
        this.gnMaestroAccionesId = gnMaestroAccionesId;
    }

    public GnMaestros getGnMaestrosId() {
        return gnMaestrosId;
    }

    public void setGnMaestrosId(GnMaestros gnMaestrosId) {
        this.gnMaestrosId = gnMaestrosId;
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
        if (!(object instanceof GnMaestroAccionRelaciones)) {
            return false;
        }
        GnMaestroAccionRelaciones other = (GnMaestroAccionRelaciones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.GnMaestroAccionRelaciones[ id=" + id + " ]";
    }
    
}
