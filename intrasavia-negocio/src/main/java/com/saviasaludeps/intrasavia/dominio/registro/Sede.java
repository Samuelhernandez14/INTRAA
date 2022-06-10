/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.registro;

import com.saviasaludeps.intrasavia.dominio.administracion.GnEmpresa;
import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

/**
 *
 * @author ripalacios
 */

public class Sede extends Auditoria {
    
    private Integer id;
    private GnEmpresa empresa;
    private Ubicacion ubicacion;
    private String nombre;
    private String descripcion;
    private boolean principal;
    private int paramOrigen;
    private String direccion;
    private String telefono;

    public Sede() {
    }

    public Sede(Integer id) {
        this.id = id;
    }

    public Sede(Integer id, String nombre, String descripcion) {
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

    public GnEmpresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(GnEmpresa empresa) {
        this.empresa = empresa;
    }

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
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

    public boolean isPrincipal() {
        return principal;
    }
    
    public String getTipoStr() {
        String tipo;
        if(principal){
            tipo = "Administrativa";
        }else{
            tipo = "Planta";
        }
        return tipo;
    }

    public void setPrincipal(boolean principal) {
        this.principal = principal;
    }

    public int getParamOrigen() {
        return paramOrigen;
    }

    public void setParamOrigen(int paramOrigen) {
        this.paramOrigen = paramOrigen;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    @Override
    public String toString() {
        return "Sede{" + "id=" + id + ", nombre=" + nombre + ", principal=" + principal + ", paramOrigen=" + paramOrigen + ", direccion=" + direccion + ", telefono=" + telefono + '}';
    }
    
}
