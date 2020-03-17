/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import java.io.Serializable;


public class SolicitudHistorico extends Auditoria implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String tipo;
    private int maeEstado;
    private String descripcion;
    private Solicitud solicitud;
    private Persona persona;
    
    public static String TIPO_HISTORICO_CREACION      = "1";
    public static String TIPO_HISTORICO_ACTUALIZACION = "2";
 
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getMaeEstado() {
        return maeEstado;
    }

    public void setMaeEstado(int maeEstado) {
        this.maeEstado = maeEstado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Solicitud getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(Solicitud solicitud) {
        this.solicitud = solicitud;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }
    
    @Override
    public String toString() {
        return "SolicitudHistorico{" + "id=" + id + ", tipo=" + tipo + ", maeEstado=" + maeEstado + ", descripcion=" + descripcion + ", solicitud=" + solicitud + '}';
    }
 
}
