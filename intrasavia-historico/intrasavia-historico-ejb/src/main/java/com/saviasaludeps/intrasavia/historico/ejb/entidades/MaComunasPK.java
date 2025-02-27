/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 *
 * @author sgiraldov
 */
@Embeddable
public class MaComunasPK implements Serializable {

    @Basic(optional = false)
    @NotNull
    @Column(name = "id_comuna")
    private int idComuna;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "cod_municipio")
    private String codMunicipio;

    public MaComunasPK() {
    }

    public MaComunasPK(int idComuna, String codMunicipio) {
        this.idComuna = idComuna;
        this.codMunicipio = codMunicipio;
    }

    public int getIdComuna() {
        return idComuna;
    }

    public void setIdComuna(int idComuna) {
        this.idComuna = idComuna;
    }

    public String getCodMunicipio() {
        return codMunicipio;
    }

    public void setCodMunicipio(String codMunicipio) {
        this.codMunicipio = codMunicipio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idComuna;
        hash += (codMunicipio != null ? codMunicipio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaComunasPK)) {
            return false;
        }
        MaComunasPK other = (MaComunasPK) object;
        if (this.idComuna != other.idComuna) {
            return false;
        }
        if ((this.codMunicipio == null && other.codMunicipio != null) || (this.codMunicipio != null && !this.codMunicipio.equals(other.codMunicipio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaComunasPK[ idComuna=" + idComuna + ", codMunicipio=" + codMunicipio + " ]";
    }
    
}
