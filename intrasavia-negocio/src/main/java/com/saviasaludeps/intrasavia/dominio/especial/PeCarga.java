/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.especial;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.InputStream;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Jaime Andres Olarte
 */
public class PeCarga extends Auditoria implements Serializable {
    
    private Integer id;
    private String nombre;
    private String ruta;
    private String archivo;
    private int estado;
    private Integer registros;
    private Integer exitosos;
    private Integer fallidos;
    private String detalle;
    private Date fechaHoraInicio;
    private Date fechaHoraFin;
    private String usuarioCrea;
    private String terminalCrea;
    private Date fechaHoraCrea;
    private PeIpsPrograma peIpsPrograma;    
    // variables para carga de adjunto
    private transient InputStream adjuntoStream;

    public PeCarga(Integer id) {
        this.id = id;
    }

    public PeCarga() {
    }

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

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public Integer getRegistros() {
        return registros;
    }

    public void setRegistros(Integer registros) {
        this.registros = registros;
    }

    public Integer getExitosos() {
        return exitosos;
    }

    public void setExitosos(Integer exitosos) {
        this.exitosos = exitosos;
    }

    public Integer getFallidos() {
        return fallidos;
    }

    public void setFallidos(Integer fallidos) {
        this.fallidos = fallidos;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public Date getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public void setFechaHoraInicio(Date fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public Date getFechaHoraFin() {
        return fechaHoraFin;
    }

    public void setFechaHoraFin(Date fechaHoraFin) {
        this.fechaHoraFin = fechaHoraFin;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public String getTerminalCrea() {
        return terminalCrea;
    }

    public void setTerminalCrea(String terminalCrea) {
        this.terminalCrea = terminalCrea;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public PeIpsPrograma getPeIpsPrograma() {
        return peIpsPrograma;
    }

    public void setPeIpsPrograma(PeIpsPrograma peIpsPrograma) {
        this.peIpsPrograma = peIpsPrograma;
    }

    public InputStream getAdjuntoStream() {
        return adjuntoStream;
    }

    public void setAdjuntoStream(InputStream adjuntoStream) {
        this.adjuntoStream = adjuntoStream;
    }
    
    @Override
    public String toString() {
        return "PeAdjunto{" + "id=" + id + ", Nombre=" + nombre + ", Ruta=" + ruta + ", Archivo=" + archivo + ", Estado=" + estado + ", Registros=" + registros + ", Exitosos=" + exitosos +
                ", Fallidos=" + fallidos + ", Detalle=" + detalle + ", FechaHoraInicio=" + fechaHoraInicio + ", FechaHoraFin=" + fechaHoraFin + ", UsuarioCrea=" + usuarioCrea +
                ", TerminalCrea=" + terminalCrea + ", FechaHoraCrea=" + fechaHoraCrea + ", PeIpsPrograma=" + peIpsPrograma + '}';
    }
}
