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
@Table(name = "ma_clases_comunicaciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaClasesComunicaciones.findAll", query = "SELECT m FROM MaClasesComunicaciones m"),
    @NamedQuery(name = "MaClasesComunicaciones.findByIdClaseComunicacion", query = "SELECT m FROM MaClasesComunicaciones m WHERE m.idClaseComunicacion = :idClaseComunicacion"),
    @NamedQuery(name = "MaClasesComunicaciones.findByNomClaseComunicacion", query = "SELECT m FROM MaClasesComunicaciones m WHERE m.nomClaseComunicacion = :nomClaseComunicacion")})
public class MaClasesComunicaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_clase_comunicacion")
    private Integer idClaseComunicacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_clase_comunicacion")
    private String nomClaseComunicacion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idClaseComunicacion", fetch = FetchType.LAZY)
    private List<PqeCasos> pqeCasosList;

    public MaClasesComunicaciones() {
    }

    public MaClasesComunicaciones(Integer idClaseComunicacion) {
        this.idClaseComunicacion = idClaseComunicacion;
    }

    public MaClasesComunicaciones(Integer idClaseComunicacion, String nomClaseComunicacion) {
        this.idClaseComunicacion = idClaseComunicacion;
        this.nomClaseComunicacion = nomClaseComunicacion;
    }

    public Integer getIdClaseComunicacion() {
        return idClaseComunicacion;
    }

    public void setIdClaseComunicacion(Integer idClaseComunicacion) {
        this.idClaseComunicacion = idClaseComunicacion;
    }

    public String getNomClaseComunicacion() {
        return nomClaseComunicacion;
    }

    public void setNomClaseComunicacion(String nomClaseComunicacion) {
        this.nomClaseComunicacion = nomClaseComunicacion;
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
        hash += (idClaseComunicacion != null ? idClaseComunicacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaClasesComunicaciones)) {
            return false;
        }
        MaClasesComunicaciones other = (MaClasesComunicaciones) object;
        if ((this.idClaseComunicacion == null && other.idClaseComunicacion != null) || (this.idClaseComunicacion != null && !this.idClaseComunicacion.equals(other.idClaseComunicacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaClasesComunicaciones[ idClaseComunicacion=" + idClaseComunicacion + " ]";
    }
    
}
