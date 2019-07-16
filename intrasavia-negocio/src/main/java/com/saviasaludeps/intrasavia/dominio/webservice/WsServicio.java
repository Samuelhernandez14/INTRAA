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
public class WsServicio extends Auditoria{

    private Integer id;
    private String nombre;
    private String url;
    private WsExternoServicio wsExternoServicio;

    public WsServicio() {
    }

    public WsServicio(Integer id) {
        this.id = id;
    }

    public WsServicio(Integer id, String nombre, String url) {
        this.id = id;
        this.nombre = nombre;
        this.url = url;
    }

    public WsServicio(Integer id, String nombre, String url, WsExternoServicio wsExternoServicio) {
        this.id = id;
        this.nombre = nombre;
        this.url = url;
        this.wsExternoServicio = wsExternoServicio;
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

    public WsExternoServicio getWsExternoServicio() {
        return wsExternoServicio;
    }

    public void setWsExternoServicio(WsExternoServicio wsExternoServicio) {
        this.wsExternoServicio = wsExternoServicio;
    }

    @Override
    public String toString() {
        return "WsServicio{" + "id=" + id + ", nombre=" + nombre + ", url=" + url + ", wsExternoServicio=" + wsExternoServicio + '}';
    }
    
}
