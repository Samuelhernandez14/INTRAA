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
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author rpalacios
 */
@Entity
@Table(name = "ws_servicios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "WsServicios.findAll", query = "SELECT w FROM WsServicios w")
    , @NamedQuery(name = "WsServicios.findById", query = "SELECT w FROM WsServicios w WHERE w.id = :id")
    , @NamedQuery(name = "WsServicios.findByNombre", query = "SELECT w FROM WsServicios w WHERE w.nombre = :nombre")
    , @NamedQuery(name = "WsServicios.findByUrl", query = "SELECT w FROM WsServicios w WHERE w.url = :url")})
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
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "url")
    private String url;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "wsServiciosId")
    private List<WsConexionesServicios> wsConexionesServiciosList;
    @JoinColumn(name = "ws_externo_servicios_id", referencedColumnName = "id")
    @ManyToOne
    private WsExternoServicios wsExternoServiciosId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "wsServiciosId")
    private List<WsTokens> wsTokensList;

    public WsServicios() {
    }

    public WsServicios(Integer id) {
        this.id = id;
    }

    public WsServicios(Integer id, String nombre, String url) {
        this.id = id;
        this.nombre = nombre;
        this.url = url;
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

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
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

    @XmlTransient
    public List<WsTokens> getWsTokensList() {
        return wsTokensList;
    }

    public void setWsTokensList(List<WsTokens> wsTokensList) {
        this.wsTokensList = wsTokensList;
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
