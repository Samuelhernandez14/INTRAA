/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.administracion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.List;

/**
 *
 * @author sgiraldov
 */
public class MaestroTipo extends Auditoria {
    
    private String tipo;
    private String nombre;
    private boolean activo;
    List<MaestroTipo> maestroTipo;
    private Perfil perfil;

    public MaestroTipo() {
    }

    public MaestroTipo(String tipo) {
        this.tipo = tipo;
    }

    public MaestroTipo(String tipo, String nombre, boolean activo) {
        this.tipo = tipo;
        this.nombre = nombre;
        this.activo = activo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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

    public List<MaestroTipo> getMaestroTipo() {
        return maestroTipo;
    }

    public void setMaestroTipo(List<MaestroTipo> maestroTipo) {
        this.maestroTipo = maestroTipo;
    }

    public Perfil getPerfil() {
        if (perfil == null) {
            perfil = new Perfil();
        }
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }

    @Override
    public String toString() {
        return "MaestroTipo{" + "tipo=" + tipo + ", nombre=" + nombre + ", activo=" + activo + ", maestroTipo=" + maestroTipo + ", perfil=" + perfil + '}';
    }
    
}
