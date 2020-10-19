package com.saviasaludeps.intrasavia.dominio.gestion;

import java.io.Serializable;
import java.util.Date;

public class GpReporteTarea implements Serializable{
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
    public static final int TIPO_SEMANAL = 0;
    public static final int TIPO_MENSUAL = 0;
    public static final int TIPO_ANUAL = 0;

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
    
}
