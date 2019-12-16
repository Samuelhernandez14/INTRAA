/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class HistDescarga implements Serializable {
    
    private Integer id;
    private int tipo;
    private int estado;
    private String estadoStr;
    private String fechaHoraSolicitud;
    private Date fechaHoraInicio;
    private int resgistrosTotal;
    private int registrosProceso;
    private String mensaje;
    private Usuario usuariosId;
    private String ruta;
    private String nombre;
    private String filtros;

    public HistDescarga() {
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

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public String getEstadoStr() {
        return estadoStr;
    }

    public void setEstadoStr(String estadoStr) {
        this.estadoStr = estadoStr;
    }

    public String getFechaHoraSolicitud() {
        return fechaHoraSolicitud;
    }

    public void setFechaHoraSolicitud(String fechaHoraSolicitud) {
        this.fechaHoraSolicitud = fechaHoraSolicitud;
    }

    public Date getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public void setFechaHoraInicio(Date fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public int getResgistrosTotal() {
        return resgistrosTotal;
    }

    public void setResgistrosTotal(int resgistrosTotal) {
        this.resgistrosTotal = resgistrosTotal;
    }

    public int getRegistrosProceso() {
        return registrosProceso;
    }

    public void setRegistrosProceso(int registrosProceso) {
        this.registrosProceso = registrosProceso;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Usuario getUsuariosId() {
        return usuariosId;
    }

    public void setUsuariosId(Usuario usuariosId) {
        this.usuariosId = usuariosId;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getFiltros() {
        return filtros;
    }

    public void setFiltros(String filtros) {
        this.filtros = filtros;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "HistDescarga{" + "id=" + id + ", tipo=" + tipo + ", estado=" + estado + ", estadoStr=" + estadoStr + ", fechaHoraSolicitud=" + fechaHoraSolicitud + ", fechaHoraInicio=" + fechaHoraInicio + ", resgistrosTotal=" + resgistrosTotal + ", registrosProceso=" + registrosProceso + ", mensaje=" + mensaje + ", usuariosId=" + usuariosId + ", ruta=" + ruta + ", nombre=" + nombre + ", filtros=" + filtros + '}';
    }
    
}
