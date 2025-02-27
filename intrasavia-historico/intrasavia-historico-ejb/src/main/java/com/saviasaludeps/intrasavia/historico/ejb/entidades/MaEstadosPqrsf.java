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
@Table(name = "ma_estados_pqrsf")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaEstadosPqrsf.findAll", query = "SELECT m FROM MaEstadosPqrsf m"),
    @NamedQuery(name = "MaEstadosPqrsf.findByIdEstadoPqrsf", query = "SELECT m FROM MaEstadosPqrsf m WHERE m.idEstadoPqrsf = :idEstadoPqrsf"),
    @NamedQuery(name = "MaEstadosPqrsf.findByNomEstadoPqrsf", query = "SELECT m FROM MaEstadosPqrsf m WHERE m.nomEstadoPqrsf = :nomEstadoPqrsf")})
public class MaEstadosPqrsf implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_estado_pqrsf")
    private Integer idEstadoPqrsf;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "nom_estado_pqrsf")
    private String nomEstadoPqrsf;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEstadoPqrsf", fetch = FetchType.LAZY)
    private List<PqeCasosSeguimiento> pqeCasosSeguimientoList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEstadoPqrsf", fetch = FetchType.LAZY)
    private List<PqeCasos> pqeCasosList;

    public MaEstadosPqrsf() {
    }

    public MaEstadosPqrsf(Integer idEstadoPqrsf) {
        this.idEstadoPqrsf = idEstadoPqrsf;
    }

    public MaEstadosPqrsf(Integer idEstadoPqrsf, String nomEstadoPqrsf) {
        this.idEstadoPqrsf = idEstadoPqrsf;
        this.nomEstadoPqrsf = nomEstadoPqrsf;
    }

    public Integer getIdEstadoPqrsf() {
        return idEstadoPqrsf;
    }

    public void setIdEstadoPqrsf(Integer idEstadoPqrsf) {
        this.idEstadoPqrsf = idEstadoPqrsf;
    }

    public String getNomEstadoPqrsf() {
        return nomEstadoPqrsf;
    }

    public void setNomEstadoPqrsf(String nomEstadoPqrsf) {
        this.nomEstadoPqrsf = nomEstadoPqrsf;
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
        hash += (idEstadoPqrsf != null ? idEstadoPqrsf.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaEstadosPqrsf)) {
            return false;
        }
        MaEstadosPqrsf other = (MaEstadosPqrsf) object;
        if ((this.idEstadoPqrsf == null && other.idEstadoPqrsf != null) || (this.idEstadoPqrsf != null && !this.idEstadoPqrsf.equals(other.idEstadoPqrsf))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaEstadosPqrsf[ idEstadoPqrsf=" + idEstadoPqrsf + " ]";
    }
    
}
