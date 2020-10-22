package com.saviasaludeps.intrasavia.dominio.gestion;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

public class GpReporteTarea implements Serializable {

    private Date fechaInicio;
    private int idProyecto;
    private String nombreProyecto;
    private int idPersona;
    private String nombrePersona;
    private String idPersonaCrea;
    private String nombrePersonaCrea;
    private int idSede;
    private String nombreSede;
    private int idAreaResponsable;
    private String nombreAreaResponsable;
    private int idAreaCreadora;
    private String nombreAreaCreadora;
    private int cantidad;

    public static final int TIPO_DIARIO = 0;
    public static final int TIPO_SEMANAL = 1;
    public static final int TIPO_MENSUAL = 2;
    public static final int TIPO_ANUAL = 3;
    public final static int MES = 30;
    public final static int ANIO = 30;

    public GpReporteTarea() {

    }

    public GpReporteTarea(Date fechaInicio, int Cantidad) {
        this.fechaInicio = fechaInicio;
        this.cantidad = cantidad;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public int getIdProyecto() {
        return idProyecto;
    }

    public void setIdProyecto(int idProyecto) {
        this.idProyecto = idProyecto;
    }

    public String getNombreProyecto() {
        return nombreProyecto;
    }

    public void setNombreProyecto(String nombreProyecto) {
        this.nombreProyecto = nombreProyecto;
    }

    public int getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
    }

    public String getNombrePersona() {
        return nombrePersona;
    }

    public void setNombrePersona(String nombrePersona) {
        this.nombrePersona = nombrePersona;
    }

    public String getIdPersonaCrea() {
        return idPersonaCrea;
    }

    public void setIdPersonaCrea(String idPersonaCrea) {
        this.idPersonaCrea = idPersonaCrea;
    }

    public String getNombrePersonaCrea() {
        return nombrePersonaCrea;
    }

    public void setNombrePersonaCrea(String nombrePersonaCrea) {
        this.nombrePersonaCrea = nombrePersonaCrea;
    }

    public int getIdSede() {
        return idSede;
    }

    public void setIdSede(int idSede) {
        this.idSede = idSede;
    }

    public String getNombreSede() {
        return nombreSede;
    }

    public void setNombreSede(String nombreSede) {
        this.nombreSede = nombreSede;
    }

    public int getIdAreaResponsable() {
        return idAreaResponsable;
    }

    public void setIdAreaResponsable(int idAreaResponsable) {
        this.idAreaResponsable = idAreaResponsable;
    }

    public String getNombreAreaResponsable() {
        return nombreAreaResponsable;
    }

    public void setNombreAreaResponsable(String nombreAreaResponsable) {
        this.nombreAreaResponsable = nombreAreaResponsable;
    }

    public int getIdAreaCreadora() {
        return idAreaCreadora;
    }

    public void setIdAreaCreadora(int idAreaCreadora) {
        this.idAreaCreadora = idAreaCreadora;
    }

    public String getNombreAreaCreadora() {
        return nombreAreaCreadora;
    }

    public void setNombreAreaCreadora(String nombreAreaCreadora) {
        this.nombreAreaCreadora = nombreAreaCreadora;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 37 * hash + Objects.hashCode(this.fechaInicio);
        hash = 37 * hash + this.idProyecto;
        hash = 37 * hash + Objects.hashCode(this.nombreProyecto);
        hash = 37 * hash + this.idPersona;
        hash = 37 * hash + Objects.hashCode(this.nombrePersona);
        hash = 37 * hash + Objects.hashCode(this.idPersonaCrea);
        hash = 37 * hash + Objects.hashCode(this.nombrePersonaCrea);
        hash = 37 * hash + this.idSede;
        hash = 37 * hash + Objects.hashCode(this.nombreSede);
        hash = 37 * hash + this.idAreaResponsable;
        hash = 37 * hash + Objects.hashCode(this.nombreAreaResponsable);
        hash = 37 * hash + this.idAreaCreadora;
        hash = 37 * hash + Objects.hashCode(this.nombreAreaCreadora);
        hash = 37 * hash + this.cantidad;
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
        final GpReporteTarea other = (GpReporteTarea) obj;
        if (this.idProyecto != other.idProyecto) {
            return false;
        }
        if (this.idPersona != other.idPersona) {
            return false;
        }
        if (this.idSede != other.idSede) {
            return false;
        }
        if (this.idAreaResponsable != other.idAreaResponsable) {
            return false;
        }
        if (this.idAreaCreadora != other.idAreaCreadora) {
            return false;
        }
        if (this.cantidad != other.cantidad) {
            return false;
        }
        if (!Objects.equals(this.nombreProyecto, other.nombreProyecto)) {
            return false;
        }
        if (!Objects.equals(this.nombrePersona, other.nombrePersona)) {
            return false;
        }
        if (!Objects.equals(this.idPersonaCrea, other.idPersonaCrea)) {
            return false;
        }
        if (!Objects.equals(this.nombrePersonaCrea, other.nombrePersonaCrea)) {
            return false;
        }
        if (!Objects.equals(this.nombreSede, other.nombreSede)) {
            return false;
        }
        if (!Objects.equals(this.nombreAreaResponsable, other.nombreAreaResponsable)) {
            return false;
        }
        if (!Objects.equals(this.nombreAreaCreadora, other.nombreAreaCreadora)) {
            return false;
        }
        if (!Objects.equals(this.fechaInicio, other.fechaInicio)) {
            return false;
        }
        return true;
    }

}
