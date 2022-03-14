/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 *
 * @author sgiraldov
 */
public class GpSprint extends Auditoria implements Serializable {
    
    public static final int ESTADO_PLANEADO = 0;
    public static final int ESTADO_EN_EJECUCION = 1;
    public static final int ESTADO_FINALIZADO = 2;
    
    public static final String PLANEADO = "Planeado";
    public static final String EN_EJECUCION = "En ejecución";
    public static final String FINALIZADO = "Finalizado";
    
    private Integer id;
    private String nombre;
    private String descripcion;
    private int estado;
    private Date fechaInicio;
    private Date fechaFinal;
    private Date fechaInicioReal;
    private Date fechaFinReal;
    private Date fechaDespliegue;
    private String versionDespliegue;
    private List<Solicitud> gpSolicitudesList;

    public GpSprint(Integer id) {
        this.id = id;
    }

    public GpSprint() {
    }
    
    public GpSprint(Integer id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFinal() {
        return fechaFinal;
    }

    public void setFechaFinal(Date fechaFinal) {
        this.fechaFinal = fechaFinal;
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

    public Date getFechaDespliegue() {
        return fechaDespliegue;
    }

    public void setFechaDespliegue(Date fechaDespliegue) {
        this.fechaDespliegue = fechaDespliegue;
    }

    public String getVersionDespliegue() {
        return versionDespliegue;
    }

    public void setVersionDespliegue(String versionDespliegue) {
        this.versionDespliegue = versionDespliegue;
    }

    public List<Solicitud> getGpSolicitudesList() {
        return gpSolicitudesList;
    }

    public void setGpSolicitudesList(List<Solicitud> gpSolicitudesList) {
        this.gpSolicitudesList = gpSolicitudesList;
    }
    
    public String getEstadoStr() {
        String texto = "";
        switch(estado) {
            case ESTADO_PLANEADO:
              texto = PLANEADO;
              break;
            case ESTADO_EN_EJECUCION:
                texto = EN_EJECUCION;
                break;
            case ESTADO_FINALIZADO:
                texto = FINALIZADO;
                break;
            default:
                break;
        }
        return texto;
    }

    @Override
    public String toString() {
        return "GpSprint{" + "id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", estado=" + estado + ", fechaInicio=" + fechaInicio + ", fechaFinal=" + fechaFinal + ", fechaInicioReal=" + fechaInicioReal + ", fechaFinReal=" + fechaFinReal + ", fechaDespliegue=" + fechaDespliegue + ", versionDespliegue=" + versionDespliegue + ", gpSolicitudesList=" + gpSolicitudesList + '}';
    }
    
}
