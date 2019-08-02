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
public class WsConexion extends Auditoria{

    private Integer id;
    private String nombre;
    private int tipoAutenticacion;
    private String usuario;
    private String contrasena;
    private String llave;
    private String ip;
    private boolean activo;
    private String usuarioCrea;
    private String terminalCrea;
    private Date fechaHoraCrea;
    private String usuarioModifica;
    private String terminalModifica;
    private Date fechaHoraModifica;
    private WsServicio servicio;
    private List<WsConexionServicio> wsConexionesServiciosList;
    private List<WsTransaccion> wsTransaccionesList;
    private List<WsToken> wsTokensList;
    
    public WsConexion() {
    }

    public WsConexion(Integer id) {
        this.id = id;
    }

    public WsConexion(Integer id, String nombre, int tipoAutenticacion, String usuario, String contrasena, String llave, String ip, boolean activo, String usuarioCrea, String terminalCrea, Date fechaHoraCrea, String usuarioModifica, String terminalModifica, Date fechaHoraModifica) {
        this.id = id;
        this.nombre = nombre;
        this.tipoAutenticacion = tipoAutenticacion;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.llave = llave;
        this.ip = ip;
        this.activo = activo;
        this.usuarioCrea = usuarioCrea;
        this.terminalCrea = terminalCrea;
        this.fechaHoraCrea = fechaHoraCrea;
        this.usuarioModifica = usuarioModifica;
        this.terminalModifica = terminalModifica;
        this.fechaHoraModifica = fechaHoraModifica;
    }

    public WsConexion(Integer id, String nombre, int tipoAutenticacion, String usuario, String contrasena, String llave, String ip, boolean activo, List<WsConexionServicio> wsConexionesServiciosList) {
        this.id = id;
        this.nombre = nombre;
        this.tipoAutenticacion = tipoAutenticacion;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.llave = llave;
        this.ip = ip;
        this.activo = activo;
        this.wsConexionesServiciosList = wsConexionesServiciosList;
    }

    public WsConexion(Integer id, String nombre, int tipoAutenticacion, String usuario, String contrasena, String llave, String ip, boolean activo, WsServicio servicio) {
        this.id = id;
        this.nombre = nombre;
        this.tipoAutenticacion = tipoAutenticacion;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.llave = llave;
        this.ip = ip;
        this.activo = activo;
        this.servicio = servicio;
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

    public int getTipoAutenticacion() {
        return tipoAutenticacion;
    }

    public void setTipoAutenticacion(int tipoAutenticacion) {
        this.tipoAutenticacion = tipoAutenticacion;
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

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public String getTerminalCrea() {
        return terminalCrea;
    }

    public void setTerminalCrea(String terminalCrea) {
        this.terminalCrea = terminalCrea;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    public String getTerminalModifica() {
        return terminalModifica;
    }

    public void setTerminalModifica(String terminalModifica) {
        this.terminalModifica = terminalModifica;
    }

    public Date getFechaHoraModifica() {
        return fechaHoraModifica;
    }

    public void setFechaHoraModifica(Date fechaHoraModifica) {
        this.fechaHoraModifica = fechaHoraModifica;
    }

    public List<WsConexionServicio> getWsConexionesServiciosList() {
        return wsConexionesServiciosList;
    }

    public void setWsConexionesServiciosList(List<WsConexionServicio> wsConexionesServiciosList) {
        this.wsConexionesServiciosList = wsConexionesServiciosList;
    }

    public List<WsTransaccion> getWsTransaccionesList() {
        return wsTransaccionesList;
    }

    public void setWsTransaccionesList(List<WsTransaccion> wsTransaccionesList) {
        this.wsTransaccionesList = wsTransaccionesList;
    }

    public List<WsToken> getWsTokensList() {
        return wsTokensList;
    }

    public void setWsTokensList(List<WsToken> wsTokensList) {
        this.wsTokensList = wsTokensList;
    }

    public WsServicio getServicio() {
        return servicio;
    }

    public void setServicio(WsServicio servicio) {
        this.servicio = servicio;
    }
    
    

    @Override
    public String toString() {
        return "WsConexiones{" + "id=" + id + ", nombre=" + nombre + ", tipoAutenticacion=" + tipoAutenticacion + ", usuario=" + usuario + ", contrasena=" + contrasena + ", llave=" + llave + ", ip=" + ip + ", activo=" + activo + ", usuarioCrea=" + usuarioCrea + ", terminalCrea=" + terminalCrea + ", fechaHoraCrea=" + fechaHoraCrea + ", usuarioModifica=" + usuarioModifica + ", terminalModifica=" + terminalModifica + ", fechaHoraModifica=" + fechaHoraModifica + ", wsConexionesServiciosList=" + wsConexionesServiciosList + ", wsTransaccionesList=" + wsTransaccionesList + ", wsTokensList=" + wsTokensList + '}';
    }
    
    
    
}
