/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.webservice;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class WsServicio extends Auditoria{

    private Integer id;
    private String nombre;
    private String descripcion;
    private int tiempoCont;
    private boolean cont;
    private boolean activo;
    private List<WsConexionServicio> wsConexionesServiciosList;
    private List<WsTransaccion> wsTransaccionesList;
    private WsExternoServicio wsExternoServicio;
    private WsExternoServicio wsExternoServicioCont;

    public WsServicio() {
    }

    public WsServicio(Integer id) {
        this.id = id;
    }

    public WsServicio(Integer id, String nombre, int tiempoCont, boolean cont, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.tiempoCont = tiempoCont;
        this.cont = cont;
        this.activo = activo;
    }

    public WsServicio(Integer id, String nombre, String descripcion, int tiempoCont, boolean cont, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tiempoCont = tiempoCont;
        this.cont = cont;
        this.activo = activo;
    }

    public WsServicio(Integer id, String nombre, String descripcion, int tiempoCont, boolean cont, boolean activo, WsExternoServicio wsExternoServicio, WsExternoServicio wsExternoServicioCont) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tiempoCont = tiempoCont;
        this.cont = cont;
        this.activo = activo;
        this.wsExternoServicio = wsExternoServicio;
        this.wsExternoServicioCont = wsExternoServicioCont;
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

    public boolean isCont() {
        return cont;
    }

    public void setCont(boolean cont) {
        this.cont = cont;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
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

    public WsExternoServicio getWsExternoServicio() {
        return wsExternoServicio;
    }

    public void setWsExternoServicio(WsExternoServicio wsExternoServicio) {
        this.wsExternoServicio = wsExternoServicio;
    }

    public WsExternoServicio getWsExternoServiciosCont() {
        return wsExternoServicioCont;
    }

    public void setWsExternoServicioCont(WsExternoServicio wsExternoServicioCont) {
        this.wsExternoServicioCont = wsExternoServicioCont;
    }

    @Override
    public String toString() {
        return "WsServicios{" + "id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", tiempoCont=" + tiempoCont + ", cont=" + cont + ", activo=" + activo + ", wsConexionesServiciosList=" + wsConexionesServiciosList + ", wsTransaccionesList=" + wsTransaccionesList + ", wsExternoServicio=" + wsExternoServicio + ", wsExternoServicioCont=" + wsExternoServicioCont + '}';
    }
}
