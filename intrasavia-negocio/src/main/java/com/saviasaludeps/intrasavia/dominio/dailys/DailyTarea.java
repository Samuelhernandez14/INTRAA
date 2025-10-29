/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.dominio.dailys;

import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import java.util.Date;

/**
 *
 * @author AYPUERTA03-0347
 */
public class DailyTarea {
    private Integer id;
    private Persona persona;
    private Persona personaCrea;
    private Integer estado;
    private String nombre;
    private Integer recurrencia;
    private Integer recurrenciaDuracion;
    private String descripcion;
    private Date fechaInicio;
    private Date fechaFin;
    private Date fechaInicioReal;
    private Date fechaFinReal;
    private Integer avance;
    private Integer priorizacion;

    public DailyTarea() {
    }

    public DailyTarea(Integer id, Persona persona, Persona personaCrea, Integer estado, String nombre, Integer recurrencia, Integer recurrenciaDuracion, String descripcion, Date fechaInicio, Date fechaFin, Date fechaInicioReal, Date fechaFinReal, Integer avance, Integer priorizacion) {
        this.id = id;
        this.persona = persona;
        this.personaCrea = personaCrea;
        this.estado = estado;
        this.nombre = nombre;
        this.recurrencia = recurrencia;
        this.recurrenciaDuracion = recurrenciaDuracion;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.fechaInicioReal = fechaInicioReal;
        this.fechaFinReal = fechaFinReal;
        this.avance = avance;
        this.priorizacion = priorizacion;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public Persona getPersonaCrea() {
        return personaCrea;
    }

    public void setPersonaCrea(Persona personaCrea) {
        this.personaCrea = personaCrea;
    }

    public Integer getEstado() {
        return estado;
    }

    public void setEstado(Integer estado) {
        this.estado = estado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getRecurrencia() {
        return recurrencia;
    }

    public void setRecurrencia(Integer recurrencia) {
        this.recurrencia = recurrencia;
    }

    public Integer getRecurrenciaDuracion() {
        return recurrenciaDuracion;
    }

    public void setRecurrenciaDuracion(Integer recurrenciaDuracion) {
        this.recurrenciaDuracion = recurrenciaDuracion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Date getFechaInicioReal() {
        return fechaInicioReal;
    }

    public void setFechaInicioReal(Date fechaInicioReal) {
        this.fechaInicioReal = fechaInicioReal;
    }

    public Date getFechaFinReal() {
        return fechaFinReal;
    }

    public void setFechaFinReal(Date fechaFinReal) {
        this.fechaFinReal = fechaFinReal;
    }

    public Integer getAvance() {
        return avance;
    }

    public void setAvance(Integer avance) {
        this.avance = avance;
    }

    public Integer getPriorizacion() {
        return priorizacion;
    }

    public void setPriorizacion(Integer priorizacion) {
        this.priorizacion = priorizacion;
    }

    @Override
    public String toString() {
        return "DailyTarea{" + "id=" + id + ", persona=" + persona + ", personaCrea=" + personaCrea + ", estado=" + estado + ", nombre=" + nombre + ", recurrencia=" + recurrencia + ", recurrenciaDuracion=" + recurrenciaDuracion + ", descripcion=" + descripcion + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", fechaInicioReal=" + fechaInicioReal + ", fechaFinReal=" + fechaFinReal + ", avance=" + avance + ", priorizacion=" + priorizacion + '}';
    }
    
    
    
}
