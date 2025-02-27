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
@Table(name = "ma_motivos_pqrsf")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaMotivosPqrsf.findAll", query = "SELECT m FROM MaMotivosPqrsf m"),
    @NamedQuery(name = "MaMotivosPqrsf.findByIdMotivoPqrsf", query = "SELECT m FROM MaMotivosPqrsf m WHERE m.idMotivoPqrsf = :idMotivoPqrsf"),
    @NamedQuery(name = "MaMotivosPqrsf.findByNomMotivoPqrsf", query = "SELECT m FROM MaMotivosPqrsf m WHERE m.nomMotivoPqrsf = :nomMotivoPqrsf")})
public class MaMotivosPqrsf implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_motivo_pqrsf")
    private Integer idMotivoPqrsf;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "nom_motivo_pqrsf")
    private String nomMotivoPqrsf;
    @OneToMany(mappedBy = "idRespuestaPqrsf", fetch = FetchType.LAZY)
    private List<PqeCasosSeguimiento> pqeCasosSeguimientoList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idMotivoPqrsf", fetch = FetchType.LAZY)
    private List<PqeCasos> pqeCasosList;

    public MaMotivosPqrsf() {
    }

    public MaMotivosPqrsf(Integer idMotivoPqrsf) {
        this.idMotivoPqrsf = idMotivoPqrsf;
    }

    public MaMotivosPqrsf(Integer idMotivoPqrsf, String nomMotivoPqrsf) {
        this.idMotivoPqrsf = idMotivoPqrsf;
        this.nomMotivoPqrsf = nomMotivoPqrsf;
    }

    public Integer getIdMotivoPqrsf() {
        return idMotivoPqrsf;
    }

    public void setIdMotivoPqrsf(Integer idMotivoPqrsf) {
        this.idMotivoPqrsf = idMotivoPqrsf;
    }

    public String getNomMotivoPqrsf() {
        return nomMotivoPqrsf;
    }

    public void setNomMotivoPqrsf(String nomMotivoPqrsf) {
        this.nomMotivoPqrsf = nomMotivoPqrsf;
    }

    @XmlTransient
    public List<PqeCasosSeguimiento> getPqeCasosSeguimientoList() {
        return pqeCasosSeguimientoList;
    }

    public void setPqeCasosSeguimientoList(List<PqeCasosSeguimiento> pqeCasosSeguimientoList) {
        this.pqeCasosSeguimientoList = pqeCasosSeguimientoList;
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
        hash += (idMotivoPqrsf != null ? idMotivoPqrsf.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaMotivosPqrsf)) {
            return false;
        }
        MaMotivosPqrsf other = (MaMotivosPqrsf) object;
        if ((this.idMotivoPqrsf == null && other.idMotivoPqrsf != null) || (this.idMotivoPqrsf != null && !this.idMotivoPqrsf.equals(other.idMotivoPqrsf))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaMotivosPqrsf[ idMotivoPqrsf=" + idMotivoPqrsf + " ]";
    }
    
}
