/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.interno;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author rpalacios
 */
public class SomosOperacion implements Serializable {

    private Integer id;
    private String operacion;
    private String rol;
    private String menu;
    private String padre;
    private Date fechaHoraCrea;
    private Date fechaHoraActivo;
    private Date fechaHoraInactivo;
    private boolean activo;

    public SomosOperacion() {
    }

    public SomosOperacion(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getOperacion() {
        return operacion;
    }

    public void setOperacion(String operacion) {
        this.operacion = operacion;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getMenu() {
        return menu;
    }

    public void setMenu(String menu) {
        this.menu = menu;
    }

    public String getPadre() {
        return padre;
    }

    public void setPadre(String padre) {
        this.padre = padre;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public Date getFechaHoraActivo() {
        return fechaHoraActivo;
    }

    public void setFechaHoraActivo(Date fechaHoraActivo) {
        this.fechaHoraActivo = fechaHoraActivo;
    }

    public Date getFechaHoraInactivo() {
        return fechaHoraInactivo;
    }

    public void setFechaHoraInactivo(Date fechaHoraInactivo) {
        this.fechaHoraInactivo = fechaHoraInactivo;
    }

    public boolean isActivo() {
        return activo;
    }
    
    public String getActivoStr() {
        return (activo)?"SI":"NO";
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "SomosOperacion{" + "id=" + id + ", operacion=" + operacion + ", rol=" + rol + ", menu=" + menu + ", padre=" + padre + ", fechaHoraCrea=" + fechaHoraCrea + ", fechaHoraActivo=" + fechaHoraActivo + ", fechaHoraInactivo=" + fechaHoraInactivo + ", activo=" + activo + '}';
    }
    
}
