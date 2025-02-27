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
@Table(name = "ma_estados_civiles")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaEstadosCiviles.findAll", query = "SELECT m FROM MaEstadosCiviles m"),
    @NamedQuery(name = "MaEstadosCiviles.findByIdEstadoCivil", query = "SELECT m FROM MaEstadosCiviles m WHERE m.idEstadoCivil = :idEstadoCivil"),
    @NamedQuery(name = "MaEstadosCiviles.findByCodEstadoCivil", query = "SELECT m FROM MaEstadosCiviles m WHERE m.codEstadoCivil = :codEstadoCivil"),
    @NamedQuery(name = "MaEstadosCiviles.findByNomEstadoCivil", query = "SELECT m FROM MaEstadosCiviles m WHERE m.nomEstadoCivil = :nomEstadoCivil")})
public class MaEstadosCiviles implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_estado_civil")
    private Integer idEstadoCivil;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cod_estado_civil")
    private int codEstadoCivil;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_estado_civil")
    private String nomEstadoCivil;

    public MaEstadosCiviles() {
    }

    public MaEstadosCiviles(Integer idEstadoCivil) {
        this.idEstadoCivil = idEstadoCivil;
    }

    public MaEstadosCiviles(Integer idEstadoCivil, int codEstadoCivil, String nomEstadoCivil) {
        this.idEstadoCivil = idEstadoCivil;
        this.codEstadoCivil = codEstadoCivil;
        this.nomEstadoCivil = nomEstadoCivil;
    }

    public Integer getIdEstadoCivil() {
        return idEstadoCivil;
    }

    public void setIdEstadoCivil(Integer idEstadoCivil) {
        this.idEstadoCivil = idEstadoCivil;
    }

    public int getCodEstadoCivil() {
        return codEstadoCivil;
    }

    public void setCodEstadoCivil(int codEstadoCivil) {
        this.codEstadoCivil = codEstadoCivil;
    }

    public String getNomEstadoCivil() {
        return nomEstadoCivil;
    }

    public void setNomEstadoCivil(String nomEstadoCivil) {
        this.nomEstadoCivil = nomEstadoCivil;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEstadoCivil != null ? idEstadoCivil.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaEstadosCiviles)) {
            return false;
        }
        MaEstadosCiviles other = (MaEstadosCiviles) object;
        if ((this.idEstadoCivil == null && other.idEstadoCivil != null) || (this.idEstadoCivil != null && !this.idEstadoCivil.equals(other.idEstadoCivil))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaEstadosCiviles[ idEstadoCivil=" + idEstadoCivil + " ]";
    }
    
}
