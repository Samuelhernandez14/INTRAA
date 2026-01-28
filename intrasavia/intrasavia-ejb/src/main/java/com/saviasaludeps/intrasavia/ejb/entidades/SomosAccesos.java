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
@Table(name = "somos_accesos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "SomosAccesos.findAll", query = "SELECT s FROM SomosAccesos s"),
    @NamedQuery(name = "SomosAccesos.findById", query = "SELECT s FROM SomosAccesos s WHERE s.id = :id"),
    @NamedQuery(name = "SomosAccesos.findByFechaHoraAcceso", query = "SELECT s FROM SomosAccesos s WHERE s.fechaHoraAcceso = :fechaHoraAcceso"),
    @NamedQuery(name = "SomosAccesos.findByTipo", query = "SELECT s FROM SomosAccesos s WHERE s.tipo = :tipo")})
public class SomosAccesos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_acceso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraAcceso;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo")
    private int tipo;
    @JoinColumn(name = "somos_usuarios_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private SomosUsuarios somosUsuariosId;

    public SomosAccesos() {
    }

    public SomosAccesos(Integer id) {
        this.id = id;
    }

    public SomosAccesos(Integer id, Date fechaHoraAcceso, int tipo) {
        this.id = id;
        this.fechaHoraAcceso = fechaHoraAcceso;
        this.tipo = tipo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getFechaHoraAcceso() {
        return fechaHoraAcceso;
    }

    public void setFechaHoraAcceso(Date fechaHoraAcceso) {
        this.fechaHoraAcceso = fechaHoraAcceso;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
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
        if (!(object instanceof SomosAccesos)) {
            return false;
        }
        SomosAccesos other = (SomosAccesos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.SomosAccesos[ id=" + id + " ]";
    }
    
}
