/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "somos_usuarios_operaciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "SomosUsuariosOperaciones.findAll", query = "SELECT s FROM SomosUsuariosOperaciones s"),
    @NamedQuery(name = "SomosUsuariosOperaciones.findById", query = "SELECT s FROM SomosUsuariosOperaciones s WHERE s.id = :id"),
    @NamedQuery(name = "SomosUsuariosOperaciones.findByActivo", query = "SELECT s FROM SomosUsuariosOperaciones s WHERE s.activo = :activo"),
    @NamedQuery(name = "SomosUsuariosOperaciones.findByFechaHoraActivo", query = "SELECT s FROM SomosUsuariosOperaciones s WHERE s.fechaHoraActivo = :fechaHoraActivo"),
    @NamedQuery(name = "SomosUsuariosOperaciones.findByFechaHoraInactivo", query = "SELECT s FROM SomosUsuariosOperaciones s WHERE s.fechaHoraInactivo = :fechaHoraInactivo")})
public class SomosUsuariosOperaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "activo")
    private boolean activo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_activo")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraActivo;
    @Column(name = "fecha_hora_inactivo")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraInactivo;
    @JoinColumn(name = "somos_operaciones_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private SomosOperaciones somosOperacionesId;
    @JoinColumn(name = "somos_usuarios_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private SomosUsuarios somosUsuariosId;

    public SomosUsuariosOperaciones() {
    }

    public SomosUsuariosOperaciones(Integer id) {
        this.id = id;
    }

    public SomosUsuariosOperaciones(Integer id, boolean activo, Date fechaHoraActivo) {
        this.id = id;
        this.activo = activo;
        this.fechaHoraActivo = fechaHoraActivo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Date getFechaHoraActivo() {
        return fechaHoraActivo;
    }

    public void setFechaHoraActivo(Date fechaHoraActivo) {
        this.fechaHoraActivo = fechaHoraActivo;
    }

    public Date getFechaHoraInactivo() {
        return fechaHoraInactivo;
    }

    public void setFechaHoraInactivo(Date fechaHoraInactivo) {
        this.fechaHoraInactivo = fechaHoraInactivo;
    }

    public SomosOperaciones getSomosOperacionesId() {
        return somosOperacionesId;
    }

    public void setSomosOperacionesId(SomosOperaciones somosOperacionesId) {
        this.somosOperacionesId = somosOperacionesId;
    }

    public SomosUsuarios getSomosUsuariosId() {
        return somosUsuariosId;
    }

    public void setSomosUsuariosId(SomosUsuarios somosUsuariosId) {
        this.somosUsuariosId = somosUsuariosId;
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
        if (!(object instanceof SomosUsuariosOperaciones)) {
            return false;
        }
        SomosUsuariosOperaciones other = (SomosUsuariosOperaciones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.SomosUsuariosOperaciones[ id=" + id + " ]";
    }
    
}
