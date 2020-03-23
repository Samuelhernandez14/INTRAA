/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.solicitud;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

public class GsZonaUsuario extends Auditoria {

    private Integer id;
    private int maeSala;
    private String gestiones;
    private GsZona gsZona;
    private Usuario usuario;
    private boolean activo;

    public GsZonaUsuario() {
    }

    public GsZonaUsuario(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getMaeSala() {
        return maeSala;
    }

    public void setMaeSala(int maeSala) {
        this.maeSala = maeSala;
    }

    public String getGestiones() {
        return gestiones;
    }

    public void setGestiones(String gestiones) {
        this.gestiones = gestiones;
    }

    public GsZona getGsZona() {
        return gsZona;
    }

    public void setGsZona(GsZona gsZona) {
        this.gsZona = gsZona;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getActivoStr() {
        return (activo) ? "Activo" : "Inactivo";
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "GsZonaUsuario{" + "id=" + id + ", maeSala=" + maeSala + ", gestiones=" + gestiones + ", gsZona=" + gsZona + ", usuario=" + usuario + ", activo=" + activo + '}';
    }

}
