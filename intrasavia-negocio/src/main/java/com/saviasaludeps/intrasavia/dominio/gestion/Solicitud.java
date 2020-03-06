/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

public class Solicitud extends Auditoria implements Serializable  {

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String nombre;
    private int tipo;
    private String que;
    private String para;
    private String como;
    private String procesosAfectados;
    private int prioridad;
    private int maeEstado;
    private int orden;
    private String usuarioCrear;
    private String terminalCrea;
    private Date fechaHoraCrea;
    private String usuarioModifica;
    private String terminalModifica;
    private Date fechaHoraModifica;
    private Persona personaAsignada;
    private Persona personaSolicitante;
    private Persona personaSistema;
    private Persona personaDirectivo;
    private Sistema sistemasId;
    private String criteriosAceptacion;
    private List<SolicitudAdjuntos> listaSolicitudAdjuntos;
    private List<SolicitudHistoricos> listaSolicitudHistoricos;

    public Solicitud() {
    }

    public Solicitud(Integer id) {
        this.id = id;
    }

    public Solicitud(Integer id, String nombre, int tipo, String que, String para, String como, int prioridad, int maeEstado, int orden, String usuarioCrear, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.que = que;
        this.para = para;
        this.como = como;
        this.prioridad = prioridad;
        this.maeEstado = maeEstado;
        this.orden = orden;
        this.usuarioCrear = usuarioCrear;
        this.terminalCrea = terminalCrea;
        this.fechaHoraCrea = fechaHoraCrea;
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

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public String getQue() {
        return que;
    }

    public void setQue(String que) {
        this.que = que;
    }

    public String getPara() {
        return para;
    }

    public void setPara(String para) {
        this.para = para;
    }

    public String getComo() {
        return como;
    }

    public void setComo(String como) {
        this.como = como;
    }

    public String getCriteriosAceptacion() {
        return criteriosAceptacion;
    }

    public void setCriteriosAceptacion(String criteriosAceptacion) {
        this.criteriosAceptacion = criteriosAceptacion;
    }

    public String getProcesosAfectados() {
        return procesosAfectados;
    }

    public void setProcesosAfectados(String procesosAfectados) {
        this.procesosAfectados = procesosAfectados;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    public int getMaeEstado() {
        return maeEstado;
    }

    public void setMaeEstado(int maeEstado) {
        this.maeEstado = maeEstado;
    }

    public int getOrden() {
        return orden;
    }

    public void setOrden(int orden) {
        this.orden = orden;
    }

    public String getUsuarioCrear() {
        return usuarioCrear;
    }

    public void setUsuarioCrear(String usuarioCrear) {
        this.usuarioCrear = usuarioCrear;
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

    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    public String getTerminalModifica() {
        return terminalModifica;
    }

    public void setTerminalModifica(String terminalModifica) {
        this.terminalModifica = terminalModifica;
    }

    public Date getFechaHoraModifica() {
        return fechaHoraModifica;
    }

    public void setFechaHoraModifica(Date fechaHoraModifica) {
        this.fechaHoraModifica = fechaHoraModifica;
    }

    public Persona getPersonaAsignada() {
        return personaAsignada;
    }

    public void setPersonaAsignada(Persona personaAsignada) {
        this.personaAsignada = personaAsignada;
    }

    public Persona getPersonaSolicitante() {
        return personaSolicitante;
    }

    public void setPersonaSolicitante(Persona personaSolicitante) {
        this.personaSolicitante = personaSolicitante;
    }

    public Persona getPersonaSistema() {
        return personaSistema;
    }

    public void setPersonaSistema(Persona personaSistema) {
        this.personaSistema = personaSistema;
    }

    public Persona getPersonaDirectivo() {
        return personaDirectivo;
    }

    public void setPersonaDirectivo(Persona personaDirectivo) {
        this.personaDirectivo = personaDirectivo;
    }

    public Sistema getSistemasId() {
        return sistemasId;
    }

    public void setSistemasId(Sistema sistemasId) {
        this.sistemasId = sistemasId;
    }

    public List<SolicitudAdjuntos> getListaSolicitudAdjuntos() {
        return listaSolicitudAdjuntos;
    }

    public void setListaSolicitudAdjuntos(List<SolicitudAdjuntos> listaSolicitudAdjuntos) {
        this.listaSolicitudAdjuntos = listaSolicitudAdjuntos;
    }

    public List<SolicitudHistoricos> getListaSolicitudHistoricos() {
        return listaSolicitudHistoricos;
    }

    public void setListaSolicitudHistoricos(List<SolicitudHistoricos> listaSolicitudHistoricos) {
        this.listaSolicitudHistoricos = listaSolicitudHistoricos;
    }  

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Solicitud)) {
            return false;
        }
        Solicitud other = (Solicitud) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Solicitud{" + "id=" + id + ", nombre=" + nombre + ", tipo=" + tipo + ", que=" + que + ", para=" + para + ", como=" + como + ", procesosAfectados=" + procesosAfectados + ", prioridad=" + prioridad + ", maeEstado=" + maeEstado + ", orden=" + orden + ", usuarioCrear=" + usuarioCrear + ", terminalCrea=" + terminalCrea + ", fechaHoraCrea=" + fechaHoraCrea + ", usuarioModifica=" + usuarioModifica + ", terminalModifica=" + terminalModifica + ", fechaHoraModifica=" + fechaHoraModifica + ", personaAsignada=" + personaAsignada + ", personaSolicitante=" + personaSolicitante + ", personaSistema=" + personaSistema + ", personaDirectivo=" + personaDirectivo + ", sistemasId=" + sistemasId + ", criteriosAceptacion=" + criteriosAceptacion + ", listaSolicitudAdjuntos=" + listaSolicitudAdjuntos + ", listaSolicitudHistoricos=" + listaSolicitudHistoricos + '}';
    }

}
