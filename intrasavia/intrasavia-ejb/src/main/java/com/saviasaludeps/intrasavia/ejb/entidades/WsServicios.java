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
@Table(name = "ws_servicios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "WsServicios.findAll", query = "SELECT w FROM WsServicios w"),
    @NamedQuery(name = "WsServicios.findById", query = "SELECT w FROM WsServicios w WHERE w.id = :id"),
    @NamedQuery(name = "WsServicios.findByNombre", query = "SELECT w FROM WsServicios w WHERE w.nombre = :nombre"),
    @NamedQuery(name = "WsServicios.findByDescripcion", query = "SELECT w FROM WsServicios w WHERE w.descripcion = :descripcion"),
    @NamedQuery(name = "WsServicios.findByTiempoCont", query = "SELECT w FROM WsServicios w WHERE w.tiempoCont = :tiempoCont"),
    @NamedQuery(name = "WsServicios.findByCont", query = "SELECT w FROM WsServicios w WHERE w.cont = :cont"),
    @NamedQuery(name = "WsServicios.findByActivo", query = "SELECT w FROM WsServicios w WHERE w.activo = :activo")})
public class WsServicios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "nombre")
    private String nombre;
    @Size(max = 512)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tiempo_cont")
    private int tiempoCont;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cont")
    private boolean cont;
    @Basic(optional = false)
    @NotNull
    @Column(name = "activo")
    private boolean activo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "wsServiciosId", fetch = FetchType.LAZY)
    private List<WsTransacciones> wsTransaccionesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "wsServiciosId", fetch = FetchType.LAZY)
    private List<WsConexionesServicios> wsConexionesServiciosList;
    @JoinColumn(name = "ws_externo_servicios_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private WsExternoServicios wsExternoServiciosId;
    @JoinColumn(name = "ws_externo_servicios_id_cont", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private WsExternoServicios wsExternoServiciosIdCont;

    public WsServicios() {
    }

    public WsServicios(Integer id) {
        this.id = id;
    }

    public WsServicios(Integer id, String nombre, int tiempoCont, boolean cont, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.tiempoCont = tiempoCont;
        this.cont = cont;
        this.activo = activo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public int getTiempoCont() {
        return tiempoCont;
    }

    public void setTiempoCont(int tiempoCont) {
        this.tiempoCont = tiempoCont;
    }

    public boolean getCont() {
        return cont;
    }

    public void setCont(boolean cont) {
        this.cont = cont;
    }

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @XmlTransient
    public List<WsTransacciones> getWsTransaccionesList() {
        return wsTransaccionesList;
    }

    public void setWsTransaccionesList(List<WsTransacciones> wsTransaccionesList) {
        this.wsTransaccionesList = wsTransaccionesList;
    }

    @XmlTransient
    public List<WsConexionesServicios> getWsConexionesServiciosList() {
        return wsConexionesServiciosList;
    }

    public void setWsConexionesServiciosList(List<WsConexionesServicios> wsConexionesServiciosList) {
        this.wsConexionesServiciosList = wsConexionesServiciosList;
    }

    public WsExternoServicios getWsExternoServiciosId() {
        return wsExternoServiciosId;
    }

    public void setWsExternoServiciosId(WsExternoServicios wsExternoServiciosId) {
        this.wsExternoServiciosId = wsExternoServiciosId;
    }

    public WsExternoServicios getWsExternoServiciosIdCont() {
        return wsExternoServiciosIdCont;
    }

    public void setWsExternoServiciosIdCont(WsExternoServicios wsExternoServiciosIdCont) {
        this.wsExternoServiciosIdCont = wsExternoServiciosIdCont;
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
        if (!(object instanceof WsServicios)) {
            return false;
        }
        WsServicios other = (WsServicios) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.WsServicios[ id=" + id + " ]";
    }
    
}
