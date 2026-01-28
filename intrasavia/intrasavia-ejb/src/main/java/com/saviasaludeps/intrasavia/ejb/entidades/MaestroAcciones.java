/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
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
@Table(name = "maestro_acciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaestroAcciones.findAll", query = "SELECT m FROM MaestroAcciones m"),
    @NamedQuery(name = "MaestroAcciones.findById", query = "SELECT m FROM MaestroAcciones m WHERE m.id = :id"),
    @NamedQuery(name = "MaestroAcciones.findByMaestrosTipo", query = "SELECT m FROM MaestroAcciones m WHERE m.maestrosTipo = :maestrosTipo"),
    @NamedQuery(name = "MaestroAcciones.findByGrupoId", query = "SELECT m FROM MaestroAcciones m WHERE m.grupoId = :grupoId"),
    @NamedQuery(name = "MaestroAcciones.findByNombre", query = "SELECT m FROM MaestroAcciones m WHERE m.nombre = :nombre"),
    @NamedQuery(name = "MaestroAcciones.findByDescripcion", query = "SELECT m FROM MaestroAcciones m WHERE m.descripcion = :descripcion")})
public class MaestroAcciones implements Serializable {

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
    @OneToMany(mappedBy = "maestroAccionesId", fetch = FetchType.LAZY)
    private List<Maestros> maestrosList;

    public MaestroAcciones() {
    }

    public MaestroAcciones(Integer id) {
        this.id = id;
    }

    public MaestroAcciones(Integer id, String maestrosTipo, String nombre) {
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
    public List<Maestros> getMaestrosList() {
        return maestrosList;
    }

    public void setMaestrosList(List<Maestros> maestrosList) {
        this.maestrosList = maestrosList;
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
        if (!(object instanceof MaestroAcciones)) {
            return false;
        }
        MaestroAcciones other = (MaestroAcciones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MaestroAcciones[ id=" + id + " ]";
    }
    
}
