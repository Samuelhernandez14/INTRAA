/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.registro;

import com.saviasaludeps.intrasavia.dominio.administracion.GnEmpresa;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.interno.Recurso;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public class Sistema extends Auditoria{
    
    private Integer id;
    private GnEmpresa empresa;
    private Persona persona;
    private String nombre;
    private String descripcion;
    private int maeTipoSistema;
    private List<Proyecto> listaProyectos;
    private List<Recurso> listaRecursos;

    public Sistema() {
    }

    public Sistema(Integer id) {
        this.id = id;
    }

    public Sistema(Integer id, String nombre, String descripcion, int maeTipoSistema) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.maeTipoSistema = maeTipoSistema;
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

    public int getMaeTipoSistema() {
        return maeTipoSistema;
    }

    public void setMaeTipoSistema(int maeTipoSistema) {
        this.maeTipoSistema = maeTipoSistema;
    }

    public List<Proyecto> getListaProyectos() {
        return listaProyectos;
    }

    public void setListaProyectos(List<Proyecto> listaProyectos) {
        this.listaProyectos = listaProyectos;
    }

    public List<Recurso> getListaRecursos() {
        return listaRecursos;
    }

    public void setListaRecursos(List<Recurso> listaRecursos) {
        this.listaRecursos = listaRecursos;
    }

    @Override
    public String toString() {
        return "Sistema{" + "id=" + id + ", empresa=" + empresa + ", persona=" + persona + ", nombre=" + nombre + ", descripcion=" + descripcion + ", maeTipoSistema=" + maeTipoSistema + ", listaRecursos=" + listaRecursos + '}';
    }
    
}
