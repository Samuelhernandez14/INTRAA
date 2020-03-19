/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author rpalacios
 */
@Entity
@Table(name = "gs_gestiones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GsGestiones.findAll", query = "SELECT g FROM GsGestiones g")
    , @NamedQuery(name = "GsGestiones.findById", query = "SELECT g FROM GsGestiones g WHERE g.id = :id")
    , @NamedQuery(name = "GsGestiones.findByEstado", query = "SELECT g FROM GsGestiones g WHERE g.estado = :estado")
    , @NamedQuery(name = "GsGestiones.findByDescripcion", query = "SELECT g FROM GsGestiones g WHERE g.descripcion = :descripcion")})
public class GsGestiones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "estado")
    private int estado;
    @Size(max = 1024)
    @Column(name = "descripcion")
    private String descripcion;
    @JoinColumn(name = "gs_solicitudes_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private GsSolicitudes gsSolicitudesId;
    @JoinColumn(name = "usuarios_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Usuarios usuariosId;

    public GsGestiones() {
    }

    public GsGestiones(Integer id) {
        this.id = id;
    }

    public GsGestiones(Integer id, int estado) {
        this.id = id;
        this.estado = estado;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public GsSolicitudes getGsSolicitudesId() {
        return gsSolicitudesId;
    }

    public void setGsSolicitudesId(GsSolicitudes gsSolicitudesId) {
        this.gsSolicitudesId = gsSolicitudesId;
    }

    public Usuarios getUsuariosId() {
        return usuariosId;
    }

    public void setUsuariosId(Usuarios usuariosId) {
        this.usuariosId = usuariosId;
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
        if (!(object instanceof GsGestiones)) {
            return false;
        }
        GsGestiones other = (GsGestiones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.GsGestiones[ id=" + id + " ]";
    }
    
}
