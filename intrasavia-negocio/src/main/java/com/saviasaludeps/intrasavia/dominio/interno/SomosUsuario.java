/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.interno;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 *
 * @author rpalacios
 */
public class SomosUsuario implements Serializable {

    private Integer id;
    private String usuario;
    private String nombre;
    private String tipoUsuario;
    private String tipoDocumento;
    private String documento;
    private boolean activo;
    private Date fechaHoraRegistro;
    private Date fechaHoraUltimoAcceso;
    private List<SomosAcceso> listaAccesos;
    private List<SomosOperacion> listaOperaciones;

    public SomosUsuario() {
    }

    public SomosUsuario(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public boolean isActivo() {
        return activo;
    }

    public String getActivoStr() {
        return (activo) ? "SI" : "NO";
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Date getFechaHoraRegistro() {
        return fechaHoraRegistro;
    }

    public void setFechaHoraRegistro(Date fechaHoraRegistro) {
        this.fechaHoraRegistro = fechaHoraRegistro;
    }

    public Date getFechaHoraUltimoAcceso() {
        return fechaHoraUltimoAcceso;
    }

    public void setFechaHoraUltimoAcceso(Date fechaHoraUltimoAcceso) {
        this.fechaHoraUltimoAcceso = fechaHoraUltimoAcceso;
    }

    public List<SomosAcceso> getListaAccesos() {
        return listaAccesos;
    }

    public void setListaAccesos(List<SomosAcceso> listaAccesos) {
        this.listaAccesos = listaAccesos;
    }

    public List<SomosOperacion> getListaOperaciones() {
        return listaOperaciones;
    }

    public void setListaOperaciones(List<SomosOperacion> listaOperaciones) {
        this.listaOperaciones = listaOperaciones;
    }

    @Override
    public String toString() {
        return "SomosUsuario{" + "id=" + id + ", usuario=" + usuario + ", nombre=" + nombre + ", tipoDocumento=" + tipoDocumento + ", documento=" + documento + ", fechaHoraRegistro=" + fechaHoraRegistro + ", fechaHoraUltimoAcceso=" + fechaHoraUltimoAcceso + '}';
    }

}
