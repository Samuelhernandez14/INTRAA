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
@Table(name = "ma_control_prenatal")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaControlPrenatal.findAll", query = "SELECT m FROM MaControlPrenatal m"),
    @NamedQuery(name = "MaControlPrenatal.findByIdControlPrenatal", query = "SELECT m FROM MaControlPrenatal m WHERE m.idControlPrenatal = :idControlPrenatal"),
    @NamedQuery(name = "MaControlPrenatal.findByCodControlPrenatal", query = "SELECT m FROM MaControlPrenatal m WHERE m.codControlPrenatal = :codControlPrenatal"),
    @NamedQuery(name = "MaControlPrenatal.findByNomControlPrenatal", query = "SELECT m FROM MaControlPrenatal m WHERE m.nomControlPrenatal = :nomControlPrenatal")})
public class MaControlPrenatal implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_control_prenatal")
    private Integer idControlPrenatal;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cod_control_prenatal")
    private int codControlPrenatal;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_control_prenatal")
    private String nomControlPrenatal;

    public MaControlPrenatal() {
    }

    public MaControlPrenatal(Integer idControlPrenatal) {
        this.idControlPrenatal = idControlPrenatal;
    }

    public MaControlPrenatal(Integer idControlPrenatal, int codControlPrenatal, String nomControlPrenatal) {
        this.idControlPrenatal = idControlPrenatal;
        this.codControlPrenatal = codControlPrenatal;
        this.nomControlPrenatal = nomControlPrenatal;
    }

    public Integer getIdControlPrenatal() {
        return idControlPrenatal;
    }

    public void setIdControlPrenatal(Integer idControlPrenatal) {
        this.idControlPrenatal = idControlPrenatal;
    }

    public int getCodControlPrenatal() {
        return codControlPrenatal;
    }

    public void setCodControlPrenatal(int codControlPrenatal) {
        this.codControlPrenatal = codControlPrenatal;
    }

    public String getNomControlPrenatal() {
        return nomControlPrenatal;
    }

    public void setNomControlPrenatal(String nomControlPrenatal) {
        this.nomControlPrenatal = nomControlPrenatal;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idControlPrenatal != null ? idControlPrenatal.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaControlPrenatal)) {
            return false;
        }
        MaControlPrenatal other = (MaControlPrenatal) object;
        if ((this.idControlPrenatal == null && other.idControlPrenatal != null) || (this.idControlPrenatal != null && !this.idControlPrenatal.equals(other.idControlPrenatal))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaControlPrenatal[ idControlPrenatal=" + idControlPrenatal + " ]";
    }
    
}
