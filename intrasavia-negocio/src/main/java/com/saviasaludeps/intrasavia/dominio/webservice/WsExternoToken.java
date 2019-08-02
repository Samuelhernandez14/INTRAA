/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.webservice;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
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
 * @author Fabian Coronel
 */
public class WsExternoToken extends Auditoria{

    private Integer id;
    private String nombre;
    private String descripcion;
    private String url;
    private String usuario;
    private String contrasena;
    private String llave;
    private String ip;
    private String token;
    private Date fechaHoraInicio;
    private int tiempo;
    private Date fechaHoraFin;
    private List<WsExternoUsuario> wsExternoUsuariosList;

    public WsExternoToken() {
    }

    public WsExternoToken(Integer id, String nombre, String descripcion, String url, String usuario, String contrasena, String llave, String ip, String token, Date fechaHoraInicio, int tiempo, Date fechaHoraFin) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.url = url;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.llave = llave;
        this.ip = ip;
        this.token = token;
        this.fechaHoraInicio = fechaHoraInicio;
        this.tiempo = tiempo;
        this.fechaHoraFin = fechaHoraFin;
    }
    
    

    public WsExternoToken(Integer id) {
        this.id = id;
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

    public List<WsExternoUsuario> getWsExternoUsuariosList() {
        return wsExternoUsuariosList;
    }

    public void setWsExternoUsuariosList(List<WsExternoUsuario> wsExternoUsuariosList) {
        this.wsExternoUsuariosList = wsExternoUsuariosList;
    }

    @Override
    public String toString() {
        return "WsExternoTokens{" + "id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", url=" + url + ", usuario=" + usuario + ", contrasena=" + contrasena + ", llave=" + llave + ", ip=" + ip + ", token=" + token + ", fechaHoraInicio=" + fechaHoraInicio + ", tiempo=" + tiempo + ", fechaHoraFin=" + fechaHoraFin + ", wsExternoUsuariosList=" + wsExternoUsuariosList + '}';
    }

    
}
