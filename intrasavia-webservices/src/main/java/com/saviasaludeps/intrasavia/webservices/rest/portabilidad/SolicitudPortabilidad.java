/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.webservices.rest.portabilidad;

/**
 *
 * @author yjimeneh
 */
public class SolicitudPortabilidad {

    public static final int CODIGO_RESPUESTA_PORTABILIDAD_NO_ENCONTRADO = 0;
    public static final int CODIGO_RESPUESTA_PORTABILIDAD_ENCONTRADO = 1;
    public static final int CODIGO_RESPUESTA_ERROR_AUTENTICACION = 2;
    public static final int CODIGO_RESPUESTA_ERROR_COMUNICACION = 3;

    private String tipoDocumento = "";
    private String documento = "";
    private String periodoInicial = "";
    private String periodoFinal = "";
    private String origenSolicitud = "";
    private String municipioPortabilidad = "";
    private String direccionContacto = "";
    private String telefonoContacto = "";
    private String telefonoContacto2 = "";
    private String correoContacto = "";
    private String observacionPortabilidad = "";

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getPeriodoInicial() {
        return periodoInicial;
    }

    public void setPeriodoInicial(String periodoInicial) {
        this.periodoInicial = periodoInicial;
    }

    public String getPeriodoFinal() {
        return periodoFinal;
    }

    public void setPeriodoFinal(String periodoFinal) {
        this.periodoFinal = periodoFinal;
    }

    public String getOrigenSolicitud() {
        return origenSolicitud;
    }

    public void setOrigenSolicitud(String origenSolicitud) {
        this.origenSolicitud = origenSolicitud;
    }

    public String getMunicipioPortabilidad() {
        return municipioPortabilidad;
    }

    public void setMunicipioPortabilidad(String municipioPortabilidad) {
        this.municipioPortabilidad = municipioPortabilidad;
    }

    public String getDireccionContacto() {
        return direccionContacto;
    }

    public void setDireccionContacto(String direccionContacto) {
        this.direccionContacto = direccionContacto;
    }

    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    public String getTelefonoContacto2() {
        return telefonoContacto2;
    }

    public void setTelefonoContacto2(String telefonoContacto2) {
        this.telefonoContacto2 = telefonoContacto2;
    }

    public String getCorreoContacto() {
        return correoContacto;
    }

    public void setCorreoContacto(String correoContacto) {
        this.correoContacto = correoContacto;
    }

    public String getObservacionPortabilidad() {
        return observacionPortabilidad;
    }

    public void setObservacionPortabilidad(String observacionPortabilidad) {
        this.observacionPortabilidad = observacionPortabilidad;
    }

    
}
