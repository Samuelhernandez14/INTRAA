package com.saviasaludeps.intrasavia.dominio.gestion;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

public class GpReporteActividad implements Serializable {

    private Date fechaInicio;
    private String nombreCompleto;
    private Double totalHoras;

    public static final int TIPO_DIARIO = 0;
    public static final int TIPO_SEMANAL = 1;
    public static final int TIPO_MENSUAL = 2;
    public static final int TIPO_ANUAL = 3;
    public final static int MES = 30;
    public final static int ANIO = 30;

    public GpReporteActividad() {

    }

    public GpReporteActividad(Date fechaInicio, double cantidad) {
        this.fechaInicio = fechaInicio;
        this.totalHoras = cantidad;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public Double getTotalHoras() {
        return totalHoras;
    }

    public void setTotalHoras(double totalHoras) {
        this.totalHoras = totalHoras;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final GpReporteActividad other = (GpReporteActividad) obj;
        if (this.totalHoras != other.totalHoras) {
            return false;
        }
        if (!Objects.equals(this.nombreCompleto, other.nombreCompleto)) {
            return false;
        }
        if (!Objects.equals(this.fechaInicio, other.fechaInicio)) {
            return false;
        }
        return true;
    }
    
}
