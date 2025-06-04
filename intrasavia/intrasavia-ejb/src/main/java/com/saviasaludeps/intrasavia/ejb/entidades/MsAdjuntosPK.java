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
public class MsAdjuntosPK implements Serializable {

    @Basic(optional = false)
    @Column(name = "id")
    private int id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "existe")
    private boolean existe;

    public MsAdjuntosPK() {
    }

    public MsAdjuntosPK(int id, boolean existe) {
        this.id = id;
        this.existe = existe;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean getExiste() {
        return existe;
    }

    public void setExiste(boolean existe) {
        this.existe = existe;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) id;
        hash += (existe ? 1 : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MsAdjuntosPK)) {
            return false;
        }
        MsAdjuntosPK other = (MsAdjuntosPK) object;
        if (this.id != other.id) {
            return false;
        }
        if (this.existe != other.existe) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MsAdjuntosPK[ id=" + id + ", existe=" + existe + " ]";
    }
    
}
