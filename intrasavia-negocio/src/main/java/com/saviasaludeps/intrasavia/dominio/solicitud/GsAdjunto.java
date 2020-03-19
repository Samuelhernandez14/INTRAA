/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.solicitud;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

public class GsAdjunto extends Auditoria{

    private Integer id;
    private int tipo;
    private String nombre;
    private String ruta;
    private String archivo;
    private GsSolicitud gsSolicitud;

    public GsAdjunto() {
    }

    public GsAdjunto(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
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
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }

    public GsSolicitud getGsSolicitud() {
        return gsSolicitud;
    }

    public void setGsSolicitud(GsSolicitud gsSolicitud) {
        this.gsSolicitud = gsSolicitud;
    }

    @Override
    public String toString() {
        return "GsAdjunto{" + "id=" + id + ", tipo=" + tipo + ", nombre=" + nombre + ", ruta=" + ruta + ", archivo=" + archivo + ", gsSolicitud=" + gsSolicitud + '}';
    }
    
}
