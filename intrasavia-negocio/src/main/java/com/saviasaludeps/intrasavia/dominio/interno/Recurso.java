/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.interno;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import java.util.Date;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public class Recurso extends Auditoria {

    private Integer id;
    private String usuario;
    private List<RecursoHistorico> recursoHistoricos;
    private Persona persona;
    private Sistema sistema;
    private Date fechaInicio;
    private boolean activo;

    public Recurso() {
    }

    public Recurso(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public List<RecursoHistorico> getRecursoHistoricos() {
        return recursoHistoricos;
    }

    public void setRecursoHistoricos(List<RecursoHistorico> recursoHistoricos) {
        this.recursoHistoricos = recursoHistoricos;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public Sistema getSistema() {
        return sistema;
    }

    public void setSistema(Sistema sistema) {
        this.sistema = sistema;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getActivoStr() {
        return (activo) ? "SI" : "NO";
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "Recurso{" + "id=" + id + ", usuario=" + usuario + ", recursoHistoricos=" + recursoHistoricos + ", persona=" + persona + ", sistema=" + sistema + ", fechaInicio=" + fechaInicio + ", activo=" + activo + '}';
    }

}
