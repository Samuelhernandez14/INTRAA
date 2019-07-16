/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author rpalacios
 */
@Entity
@Table(name = "ws_tokens")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "WsTokens.findAll", query = "SELECT w FROM WsTokens w")
    , @NamedQuery(name = "WsTokens.findById", query = "SELECT w FROM WsTokens w WHERE w.id = :id")
    , @NamedQuery(name = "WsTokens.findByToken", query = "SELECT w FROM WsTokens w WHERE w.token = :token")
    , @NamedQuery(name = "WsTokens.findByTiempo", query = "SELECT w FROM WsTokens w WHERE w.tiempo = :tiempo")
    , @NamedQuery(name = "WsTokens.findByFechaHoraCrea", query = "SELECT w FROM WsTokens w WHERE w.fechaHoraCrea = :fechaHoraCrea")})
public class WsTokens implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 512)
    @Column(name = "token")
    private String token;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tiempo")
    private int tiempo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @JoinColumn(name = "ws_conexiones_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private WsConexiones wsConexionesId;
    @JoinColumn(name = "ws_servicios_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private WsServicios wsServiciosId;

    public WsTokens() {
    }

    public WsTokens(Integer id) {
        this.id = id;
    }

    public WsTokens(Integer id, String token, int tiempo, Date fechaHoraCrea) {
        this.id = id;
        this.token = token;
        this.tiempo = tiempo;
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public int getTiempo() {
        return tiempo;
    }

    public void setTiempo(int tiempo) {
        this.tiempo = tiempo;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public WsConexiones getWsConexionesId() {
        return wsConexionesId;
    }

    public void setWsConexionesId(WsConexiones wsConexionesId) {
        this.wsConexionesId = wsConexionesId;
    }

    public WsServicios getWsServiciosId() {
        return wsServiciosId;
    }

    public void setWsServiciosId(WsServicios wsServiciosId) {
        this.wsServiciosId = wsServiciosId;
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
        if (!(object instanceof WsTokens)) {
            return false;
        }
        WsTokens other = (WsTokens) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.WsTokens[ id=" + id + " ]";
    }
    
}
