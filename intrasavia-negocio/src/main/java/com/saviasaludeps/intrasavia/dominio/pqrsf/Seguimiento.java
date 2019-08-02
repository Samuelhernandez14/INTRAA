/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.pqrsf;

import com.saviasaludeps.intrasavia.dominio.tutela.*;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author jgramirez
 */
public class Seguimiento implements Serializable {

    public Seguimiento() {
    }

    private int id;
    private String tipoSeguimiento;
    private String fechaSseguimiento;
    private String observacion;
    private int estadoId;
    private String estadoNombre;
    private Date estadoFechaHora;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipoSeguimiento() {
        return tipoSeguimiento;
    }

    public void setTipoSeguimiento(String tipoSeguimiento) {
        this.tipoSeguimiento = tipoSeguimiento;
    }

    public String getFechaSseguimiento() {
        return fechaSseguimiento;
    }

    public void setFechaSseguimiento(String fechaSseguimiento) {
        this.fechaSseguimiento = fechaSseguimiento;
    }

    public String getObservacionCorto() {
        if (observacion != null && observacion.length() >= 60) {
            return observacion.substring(0, 60) + "...   ";
        } else {
            return observacion;
        }
        
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public int getEstadoId() {
        return estadoId;
    }

    public void setEstadoId(int estadoId) {
        this.estadoId = estadoId;
    }

    public String getEstadoNombre() {
        return estadoNombre;
    }

    public void setEstadoNombre(String estadoNombre) {
        this.estadoNombre = estadoNombre;
    }

    public Date getEstadoFechaHora() {
        return estadoFechaHora;
    }

    public void setEstadoFechaHora(Date estadoFechaHora) {
        this.estadoFechaHora = estadoFechaHora;
    }

    @Override
    public String toString() {
        return "Seguimiento{" + "id=" + id + ", tipoSeguimiento=" + tipoSeguimiento + ", fechaSseguimiento=" + fechaSseguimiento + ", observacion=" + observacion + ", estadoId=" + estadoId + ", estadoNombre=" + estadoNombre + ", estadoFechaHora=" + estadoFechaHora + '}';
    }

}
