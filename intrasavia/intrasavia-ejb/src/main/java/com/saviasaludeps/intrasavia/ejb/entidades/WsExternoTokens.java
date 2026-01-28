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
@Table(name = "ws_externo_tokens")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "WsExternoTokens.findAll", query = "SELECT w FROM WsExternoTokens w"),
    @NamedQuery(name = "WsExternoTokens.findById", query = "SELECT w FROM WsExternoTokens w WHERE w.id = :id"),
    @NamedQuery(name = "WsExternoTokens.findByNombre", query = "SELECT w FROM WsExternoTokens w WHERE w.nombre = :nombre"),
    @NamedQuery(name = "WsExternoTokens.findByDescripcion", query = "SELECT w FROM WsExternoTokens w WHERE w.descripcion = :descripcion"),
    @NamedQuery(name = "WsExternoTokens.findByUrl", query = "SELECT w FROM WsExternoTokens w WHERE w.url = :url"),
    @NamedQuery(name = "WsExternoTokens.findByUsuario", query = "SELECT w FROM WsExternoTokens w WHERE w.usuario = :usuario"),
    @NamedQuery(name = "WsExternoTokens.findByContrasena", query = "SELECT w FROM WsExternoTokens w WHERE w.contrasena = :contrasena"),
    @NamedQuery(name = "WsExternoTokens.findByLlave", query = "SELECT w FROM WsExternoTokens w WHERE w.llave = :llave"),
    @NamedQuery(name = "WsExternoTokens.findByIp", query = "SELECT w FROM WsExternoTokens w WHERE w.ip = :ip"),
    @NamedQuery(name = "WsExternoTokens.findByToken", query = "SELECT w FROM WsExternoTokens w WHERE w.token = :token"),
    @NamedQuery(name = "WsExternoTokens.findByFechaHoraInicio", query = "SELECT w FROM WsExternoTokens w WHERE w.fechaHoraInicio = :fechaHoraInicio"),
    @NamedQuery(name = "WsExternoTokens.findByTiempo", query = "SELECT w FROM WsExternoTokens w WHERE w.tiempo = :tiempo"),
    @NamedQuery(name = "WsExternoTokens.findByFechaHoraFin", query = "SELECT w FROM WsExternoTokens w WHERE w.fechaHoraFin = :fechaHoraFin")})
public class WsExternoTokens implements Serializable {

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
    @Size(min = 1, max = 128)
    @Column(name = "url")
    private String url;
    @Size(max = 64)
    @Column(name = "usuario")
    private String usuario;
    @Size(max = 64)
    @Column(name = "contrasena")
    private String contrasena;
    @Size(max = 512)
    @Column(name = "llave")
    private String llave;
    @Size(max = 16)
    @Column(name = "ip")
    private String ip;
    @Size(max = 512)
    @Column(name = "token")
    private String token;
    @Column(name = "fecha_hora_inicio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraInicio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tiempo")
    private int tiempo;
    @Column(name = "fecha_hora_fin")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraFin;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "wsExternoTokensId", fetch = FetchType.LAZY)
    private List<WsExternoUsuarios> wsExternoUsuariosList;

    public WsExternoTokens() {
    }

    public WsExternoTokens(Integer id) {
        this.id = id;
    }

    public WsExternoTokens(Integer id, String nombre, String url, int tiempo) {
        this.id = id;
        this.nombre = nombre;
        this.url = url;
        this.tiempo = tiempo;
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

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getLlave() {
        return llave;
    }

    public void setLlave(String llave) {
        this.llave = llave;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Date getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public void setFechaHoraInicio(Date fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public int getTiempo() {
        return tiempo;
    }

    public void setTiempo(int tiempo) {
        this.tiempo = tiempo;
    }

    public Date getFechaHoraFin() {
        return fechaHoraFin;
    }

    public void setFechaHoraFin(Date fechaHoraFin) {
        this.fechaHoraFin = fechaHoraFin;
    }

    @XmlTransient
    public List<WsExternoUsuarios> getWsExternoUsuariosList() {
        return wsExternoUsuariosList;
    }

    public void setWsExternoUsuariosList(List<WsExternoUsuarios> wsExternoUsuariosList) {
        this.wsExternoUsuariosList = wsExternoUsuariosList;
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
        if (!(object instanceof WsExternoTokens)) {
            return false;
        }
        WsExternoTokens other = (WsExternoTokens) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.WsExternoTokens[ id=" + id + " ]";
    }
    
}
