/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.pqrsf;

import com.saviasaludeps.intrasavia.dominio.tutela.*;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author jgramirez
 */
public class Anexo implements Serializable{

    public Anexo() {
    }
    
    private int id;
    private String ruta;
    private String nombre;
    private Date fechaHora;
    private int estadoId;
    private String estadoNombre;
    private Date estadoFechaHora;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getArchivo() {
        return ruta + nombre;
    }

    public Date getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(Date fechaHora) {
        this.fechaHora = fechaHora;
    }

    public int getEstadoId() {
        return estadoId;
    }

    public void setEstadoId(int estadoId) {
        this.estadoId = estadoId;
    }

    public String getEstadoNombre() {
        return estadoNombre;
    }

    public void setEstadoNombre(String estadoNombre) {
        this.estadoNombre = estadoNombre;
    }

    public Date getEstadoFechaHora() {
        return estadoFechaHora;
    }

    public void setEstadoFechaHora(Date estadoFechaHora) {
        this.estadoFechaHora = estadoFechaHora;
    }

    @Override
    public String toString() {
        return "Anexo{" + "id=" + id + ", nombre=" + nombre + ", ruta=" + ruta + ", fechaHora=" + fechaHora + ", estadoId=" + estadoId + ", estadoNombre=" + estadoNombre + ", estadoFechaHora=" + estadoFechaHora + '}';
    }
    
}
