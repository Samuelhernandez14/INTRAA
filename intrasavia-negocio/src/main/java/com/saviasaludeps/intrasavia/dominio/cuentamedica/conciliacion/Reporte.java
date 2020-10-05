/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Admin
 */
public class Reporte implements Serializable{
    
    public static final int REPORTE_MOTIVOS = 1;
    public static final int REPORTE_RESPUESTA_DETALLES = 2;
    public static final int REPORTE_DETALLES_SIN_RESPUESTA = 3;
    public static final int REPORTE_RESPUESTAS_POR_DETALLE = 4;
    private Integer tipoReporte;
    private byte[] contenidoEnBytes;
    private String nombreReporte;
    private boolean reporteMotivos;
    private boolean reporteEps;
    private boolean reporteDetalleSinRespuesta;
    private Date fechaInicioRadicacion;
    private Date fechaFinRadicacion;
    private String nit;
    private String ips;
    private boolean mostrarfiltrosBusqueda = true;
    
    public Integer getTipoReporte() {
        return tipoReporte;
    }

    public void setTipoReporte(Integer tipoReporte) {
        this.tipoReporte = tipoReporte;
    }

    public byte[] getContenidoEnBytes() {
        return contenidoEnBytes;
    }

    public void setContenidoEnBytes(byte[] contenidoEnBytes) {
        this.contenidoEnBytes = contenidoEnBytes;
    }

    public String getNombreReporte() {
        return nombreReporte;
    }

    public void setNombreReporte(String nombreReporte) {
        this.nombreReporte = nombreReporte;
    }

    public boolean isReporteMotivos() {
        reporteMotivos = false;
        if(getTipoReporte()!= null && getTipoReporte() == REPORTE_MOTIVOS){
          reporteMotivos = true;
        }
        return reporteMotivos;
    }

    public void setReporteMotivos(boolean reporteMotivos) {
        this.reporteMotivos = reporteMotivos;
    }

    public boolean isReporteEps() {
        reporteEps = false;
        if(getTipoReporte()!= null && getTipoReporte() == REPORTE_RESPUESTA_DETALLES){
          reporteEps = true;
        }
        return reporteEps;
    }
    
    public boolean isReporteDetalleSinRespuesta() {
        reporteDetalleSinRespuesta = false;
        if(getTipoReporte()!= null && getTipoReporte() == REPORTE_DETALLES_SIN_RESPUESTA){
          reporteDetalleSinRespuesta = true;
        }
        return reporteDetalleSinRespuesta;
    }


    public void setReporteDetalleSinRespuesta(boolean reporteDetalleSinRespuesta) {
        this.reporteDetalleSinRespuesta = reporteDetalleSinRespuesta;
    }

    public boolean isMostrarfiltrosBusqueda() {
        return mostrarfiltrosBusqueda;
    }

    public void setMostrarfiltrosBusqueda(boolean mostrarfiltrosBusqueda) {
        this.mostrarfiltrosBusqueda = mostrarfiltrosBusqueda;
    }
    
    
    
    public void setReporteEps(boolean reporteEps) {
        this.reporteEps = reporteEps;
    }   

    public Date getFechaInicioRadicacion() {
        return fechaInicioRadicacion;
    }

    public void setFechaInicioRadicacion(Date fechaInicioRadicacion) {
        this.fechaInicioRadicacion = fechaInicioRadicacion;
    }

    public Date getFechaFinRadicacion() {
        return fechaFinRadicacion;
    }

    public void setFechaFinRadicacion(Date fechaFinRadicacion) {
        this.fechaFinRadicacion = fechaFinRadicacion;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getIps() {
        return ips;
    }

    public void setIps(String ips) {
        this.ips = ips;
    }

    @Override
    public String toString() {
        return "Reporte{" + "tipoReporte=" + tipoReporte + ", nombreReporte=" + nombreReporte + ", reporteEps=" + reporteEps + ", fechaInicioRadicacion=" + fechaInicioRadicacion + ", fechaFinRadicacion=" + fechaFinRadicacion + ", nit=" + nit + ", ips=" + ips + '}';
    }
    
}
