/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.integra.funcion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

/**
 *
 * @author Jaime Olarte
 */
public class Tecnologia extends Auditoria {
    private String codigoPropio;
    private String descripcion;
    private String nivelComplejidadServicio;
    private String codigoServicio;
    private String ambitoModalidad;
    private Integer nivelComplejidadCups;
    private Integer edadInferior;
    private String edadDadaInf;
    private Integer edadSuperior;
    private String edadDadaSup;
    private String genero;
    private String topePeriodo;
    private Integer cantidadMaximaTope;
    private String esAltoCosto;
    private String esPrequirurgico;
    private String esQuirurgico;
    private String esInternacion;
    private String eventoUnico;
    private String autorizacionAutomatica;

    public String getCodigoPropio() {
        return codigoPropio;
    }

    public void setCodigoPropio(String codigoPropio) {
        this.codigoPropio = codigoPropio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getNivelComplejidadServicio() {
        return nivelComplejidadServicio;
    }

    public void setNivelComplejidadServicio(String nivelComplejidadServicio) {
        this.nivelComplejidadServicio = nivelComplejidadServicio;
    }

    public String getCodigoServicio() {
        return codigoServicio;
    }

    public void setCodigoServicio(String codigoServicio) {
        this.codigoServicio = codigoServicio;
    }

    public String getAmbitoModalidad() {
        return ambitoModalidad;
    }

    public void setAmbitoModalidad(String ambitoModalidad) {
        this.ambitoModalidad = ambitoModalidad;
    }

    public Integer getNivelComplejidadCups() {
        return nivelComplejidadCups;
    }

    public void setNivelComplejidadCups(Integer nivelComplejidadCups) {
        this.nivelComplejidadCups = nivelComplejidadCups;
    }

    public Integer getEdadInferior() {
        return edadInferior;
    }

    public void setEdadInferior(Integer edadInferior) {
        this.edadInferior = edadInferior;
    }

    public Integer getEdadSuperior() {
        return edadSuperior;
    }

    public void setEdadSuperior(Integer edadSuperior) {
        this.edadSuperior = edadSuperior;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getTopePeriodo() {
        return topePeriodo;
    }

    public void setTopePeriodo(String topePeriodo) {
        this.topePeriodo = topePeriodo;
    }

    public Integer getCantidadMaximaTope() {
        return cantidadMaximaTope;
    }

    public void setCantidadMaximaTope(Integer cantidadMaximaTope) {
        this.cantidadMaximaTope = cantidadMaximaTope;
    }

    public String getEsAltoCosto() {
        return esAltoCosto;
    }

    public void setEsAltoCosto(String esAltoCosto) {
        this.esAltoCosto = esAltoCosto;
    }

    public String getEsPrequirurgico() {
        return esPrequirurgico;
    }

    public void setEsPrequirurgico(String esPrequirurgico) {
        this.esPrequirurgico = esPrequirurgico;
    }

    public String getEsQuirurgico() {
        return esQuirurgico;
    }

    public void setEsQuirurgico(String esQuirurgico) {
        this.esQuirurgico = esQuirurgico;
    }

    public String getEsInternacion() {
        return esInternacion;
    }

    public void setEsInternacion(String esInternacion) {
        this.esInternacion = esInternacion;
    }

    public String getEventoUnico() {
        return eventoUnico;
    }

    public void setEventoUnico(String eventoUnico) {
        this.eventoUnico = eventoUnico;
    }

    public String getAutorizacionAutomatica() {
        return autorizacionAutomatica;
    }

    public void setAutorizacionAutomatica(String autorizacionAutomatica) {
        this.autorizacionAutomatica = autorizacionAutomatica;
    }

    public String getEdadDadaInf() {
        return edadDadaInf;
    }

    public void setEdadDadaInf(String edadDadaInf) {
        this.edadDadaInf = edadDadaInf;
    }

    public String getEdadDadaSup() {
        return edadDadaSup;
    }

    public void setEdadDadaSup(String edadDadaSup) {
        this.edadDadaSup = edadDadaSup;
    }    
    
    @Override
    public String toString() {
        return "db_savia.intercambio.fn_actualizacion_procedimientos{" + "codigoPropio=" + codigoPropio + ", descripcion=" + descripcion + ", nivelComplejidadServicio=" + nivelComplejidadServicio + ", codigoServicio=" + codigoServicio + ", ambitoModalidad=" + ambitoModalidad + ", nivelComplejidadCups=" + nivelComplejidadCups + ", edadInferior=" + edadInferior + ", edadDadaInf=" + edadDadaInf + ", edadSuperior=" + edadSuperior + ", edadDadaSup=" + edadDadaSup + ", genero=" + genero + ", topePeriodo=" + topePeriodo + ", cantidadMaximaTope=" + cantidadMaximaTope + ", esAltoCosto=" + esAltoCosto + ", esPrequirurgico=" + esPrequirurgico + ", esQuirurgico=" + esQuirurgico + ", esInternacion=" + esInternacion + ", eventoUnico=" + eventoUnico + ", eventoUnico=" + eventoUnico + ", autorizacionAutomatica=" + autorizacionAutomatica + '}';
    }
    
}
