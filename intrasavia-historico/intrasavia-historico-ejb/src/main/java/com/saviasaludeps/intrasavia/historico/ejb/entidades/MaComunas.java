/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "ma_comunas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaComunas.findAll", query = "SELECT m FROM MaComunas m"),
    @NamedQuery(name = "MaComunas.findByIdComuna", query = "SELECT m FROM MaComunas m WHERE m.maComunasPK.idComuna = :idComuna"),
    @NamedQuery(name = "MaComunas.findByCodComuna", query = "SELECT m FROM MaComunas m WHERE m.codComuna = :codComuna"),
    @NamedQuery(name = "MaComunas.findByNomComuna", query = "SELECT m FROM MaComunas m WHERE m.nomComuna = :nomComuna"),
    @NamedQuery(name = "MaComunas.findByCodMunicipio", query = "SELECT m FROM MaComunas m WHERE m.maComunasPK.codMunicipio = :codMunicipio")})
public class MaComunas implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected MaComunasPK maComunasPK;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "cod_comuna")
    private String codComuna;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_comuna")
    private String nomComuna;

    public MaComunas() {
    }

    public MaComunas(MaComunasPK maComunasPK) {
        this.maComunasPK = maComunasPK;
    }

    public MaComunas(MaComunasPK maComunasPK, String codComuna, String nomComuna) {
        this.maComunasPK = maComunasPK;
        this.codComuna = codComuna;
        this.nomComuna = nomComuna;
    }

    public MaComunas(int idComuna, String codMunicipio) {
        this.maComunasPK = new MaComunasPK(idComuna, codMunicipio);
    }

    public MaComunasPK getMaComunasPK() {
        return maComunasPK;
    }

    public void setMaComunasPK(MaComunasPK maComunasPK) {
        this.maComunasPK = maComunasPK;
    }

    public String getCodComuna() {
        return codComuna;
    }

    public void setCodComuna(String codComuna) {
        this.codComuna = codComuna;
    }

    public String getNomComuna() {
        return nomComuna;
    }

    public void setNomComuna(String nomComuna) {
        this.nomComuna = nomComuna;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (maComunasPK != null ? maComunasPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaComunas)) {
            return false;
        }
        MaComunas other = (MaComunas) object;
        if ((this.maComunasPK == null && other.maComunasPK != null) || (this.maComunasPK != null && !this.maComunasPK.equals(other.maComunasPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaComunas[ maComunasPK=" + maComunasPK + " ]";
    }
    
}
