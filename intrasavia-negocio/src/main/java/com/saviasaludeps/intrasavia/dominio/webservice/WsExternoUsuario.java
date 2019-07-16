/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.webservice;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

/**
 *
 * @author rpalacic
 */
public class WsExternoUsuario extends Auditoria{

    private Integer id;
    private String nombre;
    private String usuario;
    private String contrasena;
    private String url;

    public WsExternoUsuario() {
    }

    public WsExternoUsuario(Integer id) {
        this.id = id;
    }

    public WsExternoUsuario(Integer id, String nombre, String usuario, String contrasena, String url) {
        this.id = id;
        this.nombre = nombre;
        this.usuario = usuario;
        this.contrasena = contrasena;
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

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override
    public String toString() {
        return "WsExternoUsuario{" + "id=" + id + ", nombre=" + nombre + ", usuario=" + usuario + ", contrasena=" + contrasena + ", url=" + url + '}';
    }
    
}
