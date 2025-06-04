/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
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
@Table(name = "gn_maestro_acciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GnMaestroAcciones.findAll", query = "SELECT g FROM GnMaestroAcciones g"),
    @NamedQuery(name = "GnMaestroAcciones.findById", query = "SELECT g FROM GnMaestroAcciones g WHERE g.id = :id"),
    @NamedQuery(name = "GnMaestroAcciones.findByMaestrosTipo", query = "SELECT g FROM GnMaestroAcciones g WHERE g.maestrosTipo = :maestrosTipo"),
    @NamedQuery(name = "GnMaestroAcciones.findByGrupoId", query = "SELECT g FROM GnMaestroAcciones g WHERE g.grupoId = :grupoId"),
    @NamedQuery(name = "GnMaestroAcciones.findByNombre", query = "SELECT g FROM GnMaestroAcciones g WHERE g.nombre = :nombre"),
    @NamedQuery(name = "GnMaestroAcciones.findByDescripcion", query = "SELECT g FROM GnMaestroAcciones g WHERE g.descripcion = :descripcion")})
public class GnMaestroAcciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 4)
    @Column(name = "maestros_tipo")
    private String maestrosTipo;
    @Column(name = "grupo_id")
    private Integer grupoId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "nombre")
    private String nombre;
    @Size(max = 512)
    @Column(name = "descripcion")
    private String descripcion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "gnMaestroAccionesId", fetch = FetchType.LAZY)
    private List<GnMaestroAccionRelaciones> gnMaestroAccionRelacionesList;

    public GnMaestroAcciones() {
    }

    public GnMaestroAcciones(Integer id) {
        this.id = id;
    }

    public GnMaestroAcciones(Integer id, String maestrosTipo, String nombre) {
        this.id = id;
        this.maestrosTipo = maestrosTipo;
        this.nombre = nombre;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMaestrosTipo() {
        return maestrosTipo;
    }

    public void setMaestrosTipo(String maestrosTipo) {
        this.maestrosTipo = maestrosTipo;
    }

    public Integer getGrupoId() {
        return grupoId;
    }

    public void setGrupoId(Integer grupoId) {
        this.grupoId = grupoId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @XmlTransient
    public List<GnMaestroAccionRelaciones> getGnMaestroAccionRelacionesList() {
        return gnMaestroAccionRelacionesList;
    }

    public void setGnMaestroAccionRelacionesList(List<GnMaestroAccionRelaciones> gnMaestroAccionRelacionesList) {
        this.gnMaestroAccionRelacionesList = gnMaestroAccionRelacionesList;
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
        if (!(object instanceof GnMaestroAcciones)) {
            return false;
        }
        GnMaestroAcciones other = (GnMaestroAcciones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.GnMaestroAcciones[ id=" + id + " ]";
    }
    
}
