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
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
@Table(name = "gn_maestro_tipos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GnMaestroTipos.findAll", query = "SELECT g FROM GnMaestroTipos g"),
    @NamedQuery(name = "GnMaestroTipos.findByTipo", query = "SELECT g FROM GnMaestroTipos g WHERE g.tipo = :tipo"),
    @NamedQuery(name = "GnMaestroTipos.findByNombre", query = "SELECT g FROM GnMaestroTipos g WHERE g.nombre = :nombre"),
    @NamedQuery(name = "GnMaestroTipos.findByActivo", query = "SELECT g FROM GnMaestroTipos g WHERE g.activo = :activo")})
public class GnMaestroTipos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "tipo")
    private String tipo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "activo")
    private Boolean activo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "gnMaestroTiposTipoPadre")
    private List<GnMaestroTipoRelaciones> gnMaestroTipoRelacionesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "gnMaestroTiposTipoHijo")
    private List<GnMaestroTipoRelaciones> gnMaestroTipoRelacionesList1;
    @JoinColumn(name = "gn_perfiles_id", referencedColumnName = "id")
    @ManyToOne
    private GnPerfiles gnPerfilesId;

    public GnMaestroTipos() {
    }

    public GnMaestroTipos(String tipo) {
        this.tipo = tipo;
    }

    public GnMaestroTipos(String tipo, String nombre) {
        this.tipo = tipo;
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    @XmlTransient
    public List<GnMaestroTipoRelaciones> getGnMaestroTipoRelacionesList() {
        return gnMaestroTipoRelacionesList;
    }

    public void setGnMaestroTipoRelacionesList(List<GnMaestroTipoRelaciones> gnMaestroTipoRelacionesList) {
        this.gnMaestroTipoRelacionesList = gnMaestroTipoRelacionesList;
    }

    @XmlTransient
    public List<GnMaestroTipoRelaciones> getGnMaestroTipoRelacionesList1() {
        return gnMaestroTipoRelacionesList1;
    }

    public void setGnMaestroTipoRelacionesList1(List<GnMaestroTipoRelaciones> gnMaestroTipoRelacionesList1) {
        this.gnMaestroTipoRelacionesList1 = gnMaestroTipoRelacionesList1;
    }

    public GnPerfiles getGnPerfilesId() {
        return gnPerfilesId;
    }

    public void setGnPerfilesId(GnPerfiles gnPerfilesId) {
        this.gnPerfilesId = gnPerfilesId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tipo != null ? tipo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof GnMaestroTipos)) {
            return false;
        }
        GnMaestroTipos other = (GnMaestroTipos) object;
        if ((this.tipo == null && other.tipo != null) || (this.tipo != null && !this.tipo.equals(other.tipo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.GnMaestroTipos[ tipo=" + tipo + " ]";
    }
    
}
