/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "ms_categorias")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MsCategorias.findAll", query = "SELECT m FROM MsCategorias m"),
    @NamedQuery(name = "MsCategorias.findById", query = "SELECT m FROM MsCategorias m WHERE m.id = :id")})
public class MsCategorias implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "msCategoriasId")
    private List<MsRequerimientos> msRequerimientosList;
    @OneToMany(mappedBy = "msCategoriasId")
    private List<MsUsuarioGrupos> msUsuarioGruposList;
    @JoinColumn(name = "ms_servicios_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private MsServicios msServiciosId;

    public MsCategorias() {
    }

    public MsCategorias(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @XmlTransient
    public List<MsRequerimientos> getMsRequerimientosList() {
        return msRequerimientosList;
    }

    public void setMsRequerimientosList(List<MsRequerimientos> msRequerimientosList) {
        this.msRequerimientosList = msRequerimientosList;
    }

    @XmlTransient
    public List<MsUsuarioGrupos> getMsUsuarioGruposList() {
        return msUsuarioGruposList;
    }

    public void setMsUsuarioGruposList(List<MsUsuarioGrupos> msUsuarioGruposList) {
        this.msUsuarioGruposList = msUsuarioGruposList;
    }

    public MsServicios getMsServiciosId() {
        return msServiciosId;
    }

    public void setMsServiciosId(MsServicios msServiciosId) {
        this.msServiciosId = msServiciosId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MsCategorias)) {
            return false;
        }
        MsCategorias other = (MsCategorias) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MsCategorias[ id=" + id + " ]";
    }
    
}
