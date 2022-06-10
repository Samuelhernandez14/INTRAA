/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.registro;

import com.saviasaludeps.intrasavia.dominio.administracion.GnEmpresa;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

/**
 *
 * @author rpalacic
 */
public class Zona extends Auditoria {
    
    private Sede sede;
    private Integer id;
    private GnEmpresa empresa;
    private String nombre;
    private String descripcion;

    public Zona() {
        sede = new Sede();
    }

    public Zona(Integer id) {
        this.id = id;
        sede = new Sede();
    }

    public Zona(Integer id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public Sede getSede() {
        return sede;
    }

    public void setSede(Sede sede) {
        this.sede = sede;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public GnEmpresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(GnEmpresa empresa) {
        this.empresa = empresa;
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

    @Override
    public String toString() {
        return "Zona{" + "sede=" + sede + ", id=" + id + ", empresa=" + empresa + ", nombre=" + nombre + ", descripcion=" + descripcion + '}';
    }
    
}
