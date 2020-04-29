/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.InputStream;
import java.util.Date;

/**
 *
 * @author jyperez
 */
public class AsegAdjuntos extends Auditoria {

    private Integer id;
    private int tipoArchivo;
    private String nombreArchivo;
    private String ruta;
    private String observacion;
    // campos adicionados para gestión del archivo en la ruta
    private transient InputStream adjuntoStream;
    private String extensionAdjunto;
    private String usuarioCrea;
    private Date fechaHoraCrea;
    private String terminalCrea;
    private AsegRadicadoNovedades radicadoNovedadesId;

    public AsegAdjuntos() {
    }

    public AsegAdjuntos(Integer id) {
        this.id = id;
    }

    public AsegAdjuntos(Integer id, int tipoArchivo, String nombreArchivo, String ruta, String usuarioCrea, Date fechaHoraCrea, String terminalCrea) {
        this.id = id;
        this.tipoArchivo = tipoArchivo;
        this.nombreArchivo = nombreArchivo;
        this.ruta = ruta;
        this.usuarioCrea = usuarioCrea;
        this.fechaHoraCrea = fechaHoraCrea;
        this.terminalCrea = terminalCrea;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getTipoArchivo() {
        return tipoArchivo;
    }

    public void setTipoArchivo(int tipoArchivo) {
        this.tipoArchivo = tipoArchivo;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    @Override
    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    @Override
    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    @Override
    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    @Override
    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    @Override
    public String getTerminalCrea() {
        return terminalCrea;
    }

    @Override
    public void setTerminalCrea(String terminalCrea) {
        this.terminalCrea = terminalCrea;
    }

    public AsegRadicadoNovedades getRadicadoNovedadesId() {
        return radicadoNovedadesId;
    }

    public void setRadicadoNovedadesId(AsegRadicadoNovedades radicadoNovedadesId) {
        this.radicadoNovedadesId = radicadoNovedadesId;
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
        if (!(object instanceof AsegAdjuntos)) {
            return false;
        }
        AsegAdjuntos other = (AsegAdjuntos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.AsegAdjuntos[ id=" + id + " ]";
    }

    /**
     * @return the observacion
     */
    public String getObservacion() {
        return observacion;
    }

    /**
     * @param observacion the observacion to set
     */
    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    /**
     * @return the adjuntoStream
     */
    public InputStream getAdjuntoStream() {
        return adjuntoStream;
    }

    /**
     * @param adjuntoStream the adjuntoStream to set
     */
    public void setAdjuntoStream(InputStream adjuntoStream) {
        this.adjuntoStream = adjuntoStream;
    }

    /**
     * @return the extensionAdjunto
     */
    public String getExtensionAdjunto() {
        return extensionAdjunto;
    }

    /**
     * @param extensionAdjunto the extensionAdjunto to set
     */
    public void setExtensionAdjunto(String extensionAdjunto) {
        this.extensionAdjunto = extensionAdjunto;
    }
    
}
