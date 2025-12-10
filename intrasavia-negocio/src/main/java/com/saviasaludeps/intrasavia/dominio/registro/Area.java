/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.registro;

import com.saviasaludeps.intrasavia.dominio.administracion.GnEmpresa;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public class Area extends Auditoria implements Serializable{

    private Integer id;
    private Integer maeTipoArea;
    private GnEmpresa empresa;
    private Area area;
    private Persona persona;
    private String nombre;
    private String descripcion;
    private List<Proyecto> listaProyectos;
    private List<Persona> listaPersonas;
    private List<Area> listaAreas;
    public static final int LONGITUD_CAMPO_CORTO = 80;
    public Area() {
    }

    public Area(Integer id) {
        this.id = id;
    }

    public Area(Integer id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getMaeTipoArea() {
        return maeTipoArea;
    }

    public void setMaeTipoArea(Integer maeTipoArea) {
        this.maeTipoArea = maeTipoArea;
    }

    public GnEmpresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(GnEmpresa empresa) {
        this.empresa = empresa;
    }

    public Area getArea() {
        return area;
    }

    public void setArea(Area area) {
        this.area = area;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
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

    public List<Proyecto> getListaProyectos() {
        return listaProyectos;
    }

    public void setListaProyectos(List<Proyecto> listaProyectos) {
        this.listaProyectos = listaProyectos;
    }

    public List<Persona> getListaPersonas() {
        return listaPersonas;
    }

    public void setListaPersonas(List<Persona> listaPersonas) {
        this.listaPersonas = listaPersonas;
    }

    public List<Area> getListaAreas() {
        return listaAreas;
    }

    public void setListaAreas(List<Area> listaAreas) {
        this.listaAreas = listaAreas;
    }
  public String getDescripcionCorto() {
        String descripcionCorto = "";
        if (getDescripcion() != null) {
            descripcionCorto = getDescripcion();
            if (getDescripcion().length() >= LONGITUD_CAMPO_CORTO) {
                return descripcionCorto.substring(0, LONGITUD_CAMPO_CORTO) + "...";
            }
        }
        return descripcionCorto;
    }
    @Override
    public String toString() {
        return "Area{" + "id=" + id + ", maeTipoArea=" + maeTipoArea + ", empresa=" + empresa + ", area=" + area + ", persona=" + persona + ", nombre=" + nombre + ", descripcion=" + descripcion + ", listaProyectos=" + listaProyectos + ", listaPersonas=" + listaPersonas + ", listaAreas=" + listaAreas + '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Area other = (Area) obj;
        return id != null && id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

}
