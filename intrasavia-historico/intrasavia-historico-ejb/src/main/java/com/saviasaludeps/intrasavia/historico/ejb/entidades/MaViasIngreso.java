/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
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
@Table(name = "ma_vias_ingreso")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaViasIngreso.findAll", query = "SELECT m FROM MaViasIngreso m"),
    @NamedQuery(name = "MaViasIngreso.findByIdViaIngreso", query = "SELECT m FROM MaViasIngreso m WHERE m.idViaIngreso = :idViaIngreso"),
    @NamedQuery(name = "MaViasIngreso.findByCodViaIngreso", query = "SELECT m FROM MaViasIngreso m WHERE m.codViaIngreso = :codViaIngreso"),
    @NamedQuery(name = "MaViasIngreso.findByNomViaIngreso", query = "SELECT m FROM MaViasIngreso m WHERE m.nomViaIngreso = :nomViaIngreso")})
public class MaViasIngreso implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_via_ingreso")
    private Integer idViaIngreso;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cod_via_ingreso")
    private int codViaIngreso;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_via_ingreso")
    private String nomViaIngreso;

    public MaViasIngreso() {
    }

    public MaViasIngreso(Integer idViaIngreso) {
        this.idViaIngreso = idViaIngreso;
    }

    public MaViasIngreso(Integer idViaIngreso, int codViaIngreso, String nomViaIngreso) {
        this.idViaIngreso = idViaIngreso;
        this.codViaIngreso = codViaIngreso;
        this.nomViaIngreso = nomViaIngreso;
    }

    public Integer getIdViaIngreso() {
        return idViaIngreso;
    }

    public void setIdViaIngreso(Integer idViaIngreso) {
        this.idViaIngreso = idViaIngreso;
    }

    public int getCodViaIngreso() {
        return codViaIngreso;
    }

    public void setCodViaIngreso(int codViaIngreso) {
        this.codViaIngreso = codViaIngreso;
    }

    public String getNomViaIngreso() {
        return nomViaIngreso;
    }

    public void setNomViaIngreso(String nomViaIngreso) {
        this.nomViaIngreso = nomViaIngreso;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idViaIngreso != null ? idViaIngreso.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaViasIngreso)) {
            return false;
        }
        MaViasIngreso other = (MaViasIngreso) object;
        if ((this.idViaIngreso == null && other.idViaIngreso != null) || (this.idViaIngreso != null && !this.idViaIngreso.equals(other.idViaIngreso))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaViasIngreso[ idViaIngreso=" + idViaIngreso + " ]";
    }
    
}
