/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "somos_operaciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "SomosOperaciones.findAll", query = "SELECT s FROM SomosOperaciones s"),
    @NamedQuery(name = "SomosOperaciones.findById", query = "SELECT s FROM SomosOperaciones s WHERE s.id = :id"),
    @NamedQuery(name = "SomosOperaciones.findByOperacion", query = "SELECT s FROM SomosOperaciones s WHERE s.operacion = :operacion"),
    @NamedQuery(name = "SomosOperaciones.findByRol", query = "SELECT s FROM SomosOperaciones s WHERE s.rol = :rol"),
    @NamedQuery(name = "SomosOperaciones.findByMenu", query = "SELECT s FROM SomosOperaciones s WHERE s.menu = :menu"),
    @NamedQuery(name = "SomosOperaciones.findByPadre", query = "SELECT s FROM SomosOperaciones s WHERE s.padre = :padre"),
    @NamedQuery(name = "SomosOperaciones.findByFechaHoraCrea", query = "SELECT s FROM SomosOperaciones s WHERE s.fechaHoraCrea = :fechaHoraCrea")})
public class SomosOperaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 512)
    @Column(name = "operacion")
    private String operacion;
    @Size(max = 256)
    @Column(name = "rol")
    private String rol;
    @Size(max = 256)
    @Column(name = "menu")
    private String menu;
    @Size(max = 128)
    @Column(name = "padre")
    private String padre;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "somosOperacionesId", fetch = FetchType.LAZY)
    private List<SomosUsuariosOperaciones> somosUsuariosOperacionesList;

    public SomosOperaciones() {
    }

    public SomosOperaciones(Integer id) {
        this.id = id;
    }

    public SomosOperaciones(Integer id, String operacion, Date fechaHoraCrea) {
        this.id = id;
        this.operacion = operacion;
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getOperacion() {
        return operacion;
    }

    public void setOperacion(String operacion) {
        this.operacion = operacion;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getMenu() {
        return menu;
    }

    public void setMenu(String menu) {
        this.menu = menu;
    }

    public String getPadre() {
        return padre;
    }

    public void setPadre(String padre) {
        this.padre = padre;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    @XmlTransient
    public List<SomosUsuariosOperaciones> getSomosUsuariosOperacionesList() {
        return somosUsuariosOperacionesList;
    }

    public void setSomosUsuariosOperacionesList(List<SomosUsuariosOperaciones> somosUsuariosOperacionesList) {
        this.somosUsuariosOperacionesList = somosUsuariosOperacionesList;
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
        if (!(object instanceof SomosOperaciones)) {
            return false;
        }
        SomosOperaciones other = (SomosOperaciones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.SomosOperaciones[ id=" + id + " ]";
    }
    
}
