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
@Table(name = "ma_personal_atiende")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaPersonalAtiende.findAll", query = "SELECT m FROM MaPersonalAtiende m"),
    @NamedQuery(name = "MaPersonalAtiende.findByIdPersonalAtiende", query = "SELECT m FROM MaPersonalAtiende m WHERE m.idPersonalAtiende = :idPersonalAtiende"),
    @NamedQuery(name = "MaPersonalAtiende.findByCodPersonalAtiende", query = "SELECT m FROM MaPersonalAtiende m WHERE m.codPersonalAtiende = :codPersonalAtiende"),
    @NamedQuery(name = "MaPersonalAtiende.findByNomPersonalAtiende", query = "SELECT m FROM MaPersonalAtiende m WHERE m.nomPersonalAtiende = :nomPersonalAtiende")})
public class MaPersonalAtiende implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_personal_atiende")
    private Integer idPersonalAtiende;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cod_personal_atiende")
    private int codPersonalAtiende;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_personal_atiende")
    private String nomPersonalAtiende;

    public MaPersonalAtiende() {
    }

    public MaPersonalAtiende(Integer idPersonalAtiende) {
        this.idPersonalAtiende = idPersonalAtiende;
    }

    public MaPersonalAtiende(Integer idPersonalAtiende, int codPersonalAtiende, String nomPersonalAtiende) {
        this.idPersonalAtiende = idPersonalAtiende;
        this.codPersonalAtiende = codPersonalAtiende;
        this.nomPersonalAtiende = nomPersonalAtiende;
    }

    public Integer getIdPersonalAtiende() {
        return idPersonalAtiende;
    }

    public void setIdPersonalAtiende(Integer idPersonalAtiende) {
        this.idPersonalAtiende = idPersonalAtiende;
    }

    public int getCodPersonalAtiende() {
        return codPersonalAtiende;
    }

    public void setCodPersonalAtiende(int codPersonalAtiende) {
        this.codPersonalAtiende = codPersonalAtiende;
    }

    public String getNomPersonalAtiende() {
        return nomPersonalAtiende;
    }

    public void setNomPersonalAtiende(String nomPersonalAtiende) {
        this.nomPersonalAtiende = nomPersonalAtiende;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPersonalAtiende != null ? idPersonalAtiende.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaPersonalAtiende)) {
            return false;
        }
        MaPersonalAtiende other = (MaPersonalAtiende) object;
        if ((this.idPersonalAtiende == null && other.idPersonalAtiende != null) || (this.idPersonalAtiende != null && !this.idPersonalAtiende.equals(other.idPersonalAtiende))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaPersonalAtiende[ idPersonalAtiende=" + idPersonalAtiende + " ]";
    }
    
}
