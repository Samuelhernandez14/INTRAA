/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.administracion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public class Perfil extends Auditoria {

    public Perfil() {
    }

    public Perfil(Integer id) {
        this.id = id;
    }
    
    public Perfil(Perfil p) {
        this.id = p.id;
        this.nombre = p.nombre;
        this.descripcion = p.descripcion;
        this.activo = p.activo;
        this.modulos = p.modulos;
    }
    
    private Integer id;
    private String nombre = "";
    private String descripcion = "";
    private boolean activo = true;
    private List<Modulo> modulos = new ArrayList();
    private List<RolPerfil> rolesPerfilesList;
    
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
    public String getDescripcionCorta() {
        if(descripcion!=null && descripcion.length()>32){
            return descripcion.substring(0, 32);
        }else{
            return descripcion;
        }
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isActivo() {
        return activo;
    }
    
    public String getActivoStr() {
        if(activo) return "SI";
            else return "NO";
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public List<Modulo> getModulos() {
        return modulos;
    }
    
    public void setModulos(List<Modulo> modulos) {
        this.modulos = modulos;
    }

    public List<RolPerfil> getRolesPerfilesList() {
        return rolesPerfilesList;
    }

    public void setRolesPerfilesList(List<RolPerfil> rolesPerfilesList) {
        this.rolesPerfilesList = rolesPerfilesList;
    }
    
    @Override
    public String toString() {
        return "Perfil{" + "id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", activo=" + getActivoStr() + '}';
    }
    
}
