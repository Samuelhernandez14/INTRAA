/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.webservice;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;

/**
 *
 * @author rpalacic
 */
public class WsConexion extends Auditoria{
    
    private Integer id;
    private String nombre;
    private String usuario;
    private String contrasena;
    private String ip;
    private boolean activo;
    private BaseDatos baseDatos;
    private WsServicio wsServicio;

    public WsConexion() {
    }

    public WsConexion(Integer id, String nombre, String usuario, String contrasena, String ip, boolean activo, WsServicio wsServicio) {
        this.id = id;
        this.nombre = nombre;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.ip = ip;
        this.activo = activo;
        this.wsServicio = wsServicio;
    }

    public WsConexion(Integer id) {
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

    public BaseDatos getBaseDatos() {
        return baseDatos;
    }

    public void setBaseDatos(BaseDatos baseDatos) {
        this.baseDatos = baseDatos;
    }

    public WsServicio getWsServicio() {
        return wsServicio;
    }

    public void setWsServicio(WsServicio wsServicio) {
        this.wsServicio = wsServicio;
    }

    @Override
    public String toString() {
        return "WsConexion{" + "id=" + id + ", nombre=" + nombre + ", usuario=" + usuario + ", contrasena=" + contrasena + ", ip=" + ip + ", activo=" + activo + ", baseDatos=" + baseDatos + ", wsServicio=" + wsServicio + '}';
    }
    
}
