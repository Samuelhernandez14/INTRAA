/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "ma_medios_contacto")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaMediosContacto.findAll", query = "SELECT m FROM MaMediosContacto m"),
    @NamedQuery(name = "MaMediosContacto.findByIdMedioContacto", query = "SELECT m FROM MaMediosContacto m WHERE m.idMedioContacto = :idMedioContacto"),
    @NamedQuery(name = "MaMediosContacto.findByNomMedioContacto", query = "SELECT m FROM MaMediosContacto m WHERE m.nomMedioContacto = :nomMedioContacto")})
public class MaMediosContacto implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_medio_contacto")
    private Integer idMedioContacto;
    @Size(max = 50)
    @Column(name = "nom_medio_contacto")
    private String nomMedioContacto;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idMedioContacto", fetch = FetchType.LAZY)
    private List<PqeCasos> pqeCasosList;

    public MaMediosContacto() {
    }

    public MaMediosContacto(Integer idMedioContacto) {
        this.idMedioContacto = idMedioContacto;
    }

    public Integer getIdMedioContacto() {
        return idMedioContacto;
    }

    public void setIdMedioContacto(Integer idMedioContacto) {
        this.idMedioContacto = idMedioContacto;
    }

    public String getNomMedioContacto() {
        return nomMedioContacto;
    }

    public void setNomMedioContacto(String nomMedioContacto) {
        this.nomMedioContacto = nomMedioContacto;
    }

    @XmlTransient
    public List<PqeCasos> getPqeCasosList() {
        return pqeCasosList;
    }

    public void setPqeCasosList(List<PqeCasos> pqeCasosList) {
        this.pqeCasosList = pqeCasosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMedioContacto != null ? idMedioContacto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaMediosContacto)) {
            return false;
        }
        MaMediosContacto other = (MaMediosContacto) object;
        if ((this.idMedioContacto == null && other.idMedioContacto != null) || (this.idMedioContacto != null && !this.idMedioContacto.equals(other.idMedioContacto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaMediosContacto[ idMedioContacto=" + idMedioContacto + " ]";
    }
    
}
