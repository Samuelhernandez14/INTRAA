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
public class WsExternoServicio extends Auditoria{

    private Integer id;
    private String nombre;
    private String url;
    private WsExternoUsuario wsExternoUsuario;

    public WsExternoServicio() {
    }

    public WsExternoServicio(Integer id) {
        this.id = id;
    }

    public WsExternoServicio(Integer id, String nombre, String url) {
        this.id = id;
        this.nombre = nombre;
        this.url = url;
    }

    public WsExternoServicio(Integer id, String nombre, String url, WsExternoUsuario wsExternoUsuario) {
        this.id = id;
        this.nombre = nombre;
        this.url = url;
        this.wsExternoUsuario = wsExternoUsuario;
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

    public WsExternoUsuario getWsExternoUsuario() {
        return wsExternoUsuario;
    }

    public void setWsExternoUsuario(WsExternoUsuario wsExternoUsuario) {
        this.wsExternoUsuario = wsExternoUsuario;
    }

    @Override
    public String toString() {
        return "WsExternoServicio{" + "id=" + id + ", nombre=" + nombre + ", url=" + url + ", wsExternoUsuario=" + wsExternoUsuario + '}';
    }
    
}
