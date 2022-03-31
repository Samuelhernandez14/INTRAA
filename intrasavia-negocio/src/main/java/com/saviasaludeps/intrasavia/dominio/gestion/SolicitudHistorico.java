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
    private int tipo;
    private int maeEstado;
    private String descripcion;
    private Solicitud solicitud;
    private Persona persona;

    public static final int TIPO_HISTORICO_CREACION = 1;
    public static final int TIPO_HISTORICO_ACTUALIZACION = 2;
    public static final int TIPO_HISTORICO_COMENTARIO = 3;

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
        if (getDescripcion() == null || getDescripcion().equals("")) {
            switch(tipo) {
                case TIPO_HISTORICO_CREACION:
                    this.descripcion = "Se creo la solicitud";
                    break;
                case TIPO_HISTORICO_ACTUALIZACION:
                    this.descripcion = "Se actualizo la solicitud";
                    break;            
            }
        }            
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
    
    public String getTipoStr() {
        String texto = "";
        switch(tipo) {
            case TIPO_HISTORICO_CREACION:
                texto = "Creación";
                break;
            case TIPO_HISTORICO_ACTUALIZACION:
                texto = "Actualización";
                break;
            case TIPO_HISTORICO_COMENTARIO:
                texto = "Comentario";
                break;
            default:
                break;
        }
        return texto;
    }

    @Override
    public String toString() {
        return "SolicitudHistorico{" + "id=" + id + ", tipo=" + tipo + ", maeEstado=" + maeEstado + ", descripcion=" + descripcion + ", solicitud=" + solicitud + '}';
    }

}
