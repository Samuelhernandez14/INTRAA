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
 * @author drgiraldo
 */
@Entity
@Table(name = "roles_perfiles", catalog = "intra_savia", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "RolesPerfiles.findAll", query = "SELECT r FROM RolesPerfiles r")
    , @NamedQuery(name = "RolesPerfiles.findById", query = "SELECT r FROM RolesPerfiles r WHERE r.id = :id")})
public class RolesPerfiles implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @JoinColumn(name = "perfiles_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Perfiles perfilesId;
    @JoinColumn(name = "roles_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Roles rolesId;

    public RolesPerfiles() {
    }

    public RolesPerfiles(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Perfiles getPerfilesId() {
        return perfilesId;
    }

    public void setPerfilesId(Perfiles perfilesId) {
        this.perfilesId = perfilesId;
    }

    public Roles getRolesId() {
        return rolesId;
    }

    public void setRolesId(Roles rolesId) {
        this.rolesId = rolesId;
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
        if (!(object instanceof RolesPerfiles)) {
            return false;
        }
        RolesPerfiles other = (RolesPerfiles) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.RolesPerfiles[ id=" + id + " ]";
    }
    
}
