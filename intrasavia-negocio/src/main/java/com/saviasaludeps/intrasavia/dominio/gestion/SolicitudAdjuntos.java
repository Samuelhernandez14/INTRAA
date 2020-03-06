/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;
import java.util.Date;


public class SolicitudAdjuntos extends Auditoria implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer id;
    private int maeTipoAdjunto;
    private String archivo;
    private String ruta;
    private String usuarioCrea;
    private String terminalCrea;
    private Date fechaHoraCrea;
    private SolicitudHistoricos solicitudHistoricos;
    private Solicitud solicitud;

    public SolicitudAdjuntos() {
    }

    public SolicitudAdjuntos(Integer id) {
        this.id = id;
    }

    public SolicitudAdjuntos(Integer id, int maeTipoAdjunto, String archivo, String ruta, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.maeTipoAdjunto = maeTipoAdjunto;
        this.archivo = archivo;
        this.ruta = ruta;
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

    public int getMaeTipoAdjunto() {
        return maeTipoAdjunto;
    }

    public void setMaeTipoAdjunto(int maeTipoAdjunto) {
        this.maeTipoAdjunto = maeTipoAdjunto;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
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

    public SolicitudHistoricos getSolicitudHistoricos() {
        return solicitudHistoricos;
    }

    public void setSolicitudHistoricos(SolicitudHistoricos solicitudHistoricos) {
        this.solicitudHistoricos = solicitudHistoricos;
    }

    public Solicitud getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(Solicitud solicitud) {
        this.solicitud = solicitud;
    }


    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof SolicitudAdjuntos)) {
            return false;
        }
        SolicitudAdjuntos other = (SolicitudAdjuntos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "SolicitudAdjuntos{" + "id=" + id + ", maeTipoAdjunto=" + maeTipoAdjunto + ", archivo=" + archivo + ", ruta=" + ruta + ", usuarioCrea=" + usuarioCrea + ", terminalCrea=" + terminalCrea + ", fechaHoraCrea=" + fechaHoraCrea + ", solicitudHistoricos=" + solicitudHistoricos + ", solicitud=" + solicitud + '}';
    }

}
