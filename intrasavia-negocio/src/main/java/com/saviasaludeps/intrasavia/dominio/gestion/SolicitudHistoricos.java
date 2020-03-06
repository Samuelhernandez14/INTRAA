/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class SolicitudHistoricos extends Auditoria implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String tipo;
    private String descripcion;
    private String usuarioCrea;
    private String terminalCrea;
    private Date fechaHoraCrea;
    private List<SolicitudAdjuntos> listaSolicitudAdjuntos;
    private Solicitud solicitud;
    private Persona persona;

    public SolicitudHistoricos() {
    }

    public SolicitudHistoricos(Integer id) {
        this.id = id;
    }

    public SolicitudHistoricos(Integer id, String tipo, String descripcion, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.usuarioCrea = usuarioCrea;
        this.terminalCrea = terminalCrea;
        this.fechaHoraCrea = fechaHoraCrea;
    }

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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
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

    public List<SolicitudAdjuntos> getListaSolicitudAdjuntos() {
        if (listaSolicitudAdjuntos == null) {
            listaSolicitudAdjuntos = new ArrayList<>();
        }
        return listaSolicitudAdjuntos;
    }

    public void setListaSolicitudAdjuntos(List<SolicitudAdjuntos> listaSolicitudAdjuntos) {
        this.listaSolicitudAdjuntos = listaSolicitudAdjuntos;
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
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof SolicitudHistoricos)) {
            return false;
        }
        SolicitudHistoricos other = (SolicitudHistoricos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "SolicitudHistoricos{" + "id=" + id + ", tipo=" + tipo + ", descripcion=" + descripcion + ", usuarioCrea=" + usuarioCrea + ", terminalCrea=" + terminalCrea + ", fechaHoraCrea=" + fechaHoraCrea + ", listaSolicitudAdjuntos=" + listaSolicitudAdjuntos + ", solicitud=" + solicitud + ", persona=" + persona + '}';
    }

   
    
}
