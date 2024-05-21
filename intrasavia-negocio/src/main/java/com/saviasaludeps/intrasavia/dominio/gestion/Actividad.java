/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import java.util.Date;
import java.util.List;

public class Actividad extends Auditoria {

    public static final int TIPO_TIEMPOS = 0;
    public static final int TIPO_REASIGNACION = 1;
    public static final int TIPO_COMENTARIO = 2;
    public static final int TIPO_ESTADO = 3;
    public static final int TIPO_REGISTRO = 4;
    public static final int TIPO_INICIAL = 5;
    public static final int TIPO_AVANCE = 6;
    public static final int TIEMPO_MINIMO = 30;

    private Integer id;
    private Integer idInsertar;
    private Proyecto proyecto;
    private Agrupador agrupador;
    private Tarea tarea;
    private Persona persona;
    private Date fechaHora;
    private int tiempo;
    private int tipo;
    private String descripcion;

    public Actividad() {
    }

    public Actividad(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdInsertar() {
        return idInsertar;
    }

    public void setIdInsertar(Integer idInsertar) {
        this.idInsertar = idInsertar;
    }

    public Proyecto getProyecto() {
        return proyecto;
    }

    public void setProyecto(Proyecto proyecto) {
        this.proyecto = proyecto;
    }

    public Tarea getTarea() {
        return tarea;
    }

    public void setTarea(Tarea tarea) {
        this.tarea = tarea;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public Date getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(Date fechaHora) {
        this.fechaHora = fechaHora;
    }

    public int getTiempo() {
        return tiempo;
    }

    public void setTiempo(int tiempo) {
        this.tiempo = tiempo;
    }

    public int getTipo() {
        return tipo;
    }

    public String getTipoStr() {
        switch (tipo) {
            case TIPO_TIEMPOS:
                return "Tiempo";
            case TIPO_REASIGNACION:
                return "Reasignación";
            case TIPO_COMENTARIO:
                return "Comentario";
            case TIPO_ESTADO:
                return "Cambio de estado";
            case TIPO_REGISTRO:
                return "Registro";
            case TIPO_INICIAL:
                return "Inicial";
            case TIPO_AVANCE:
                return "Avance";
            default:
                return "N/A";
        }
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Agrupador getAgrupador() {
        return agrupador;
    }

    public void setAgrupador(Agrupador agrupador) {
        this.agrupador = agrupador;
    }

    @Override
    public String toString() {
        return "Actividad{" + "id=" + id + ", tarea=" + tarea + ", persona=" + persona + ", fechaHora=" + fechaHora + ", tiempo=" + tiempo + ", descripcion=" + descripcion + '}';
    }

}
