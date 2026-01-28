/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.validation.constraints.NotNull;

/**
 *
 * @author sgiraldov
 */
@Embeddable
public class PermisosPK implements Serializable {

    @Basic(optional = false)
    @NotNull
    @Column(name = "perfiles_id")
    private int perfilesId;
    @Basic(optional = false)
    @NotNull
    @Column(name = "modulos_id")
    private int modulosId;

    public PermisosPK() {
    }

    public PermisosPK(int perfilesId, int modulosId) {
        this.perfilesId = perfilesId;
        this.modulosId = modulosId;
    }

    public int getPerfilesId() {
        return perfilesId;
    }

    public void setPerfilesId(int perfilesId) {
        this.perfilesId = perfilesId;
    }

    public int getModulosId() {
        return modulosId;
    }

    public void setModulosId(int modulosId) {
        this.modulosId = modulosId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) perfilesId;
        hash += (int) modulosId;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PermisosPK)) {
            return false;
        }
        PermisosPK other = (PermisosPK) object;
        if (this.perfilesId != other.perfilesId) {
            return false;
        }
        if (this.modulosId != other.modulosId) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.PermisosPK[ perfilesId=" + perfilesId + ", modulosId=" + modulosId + " ]";
    }
    
}
