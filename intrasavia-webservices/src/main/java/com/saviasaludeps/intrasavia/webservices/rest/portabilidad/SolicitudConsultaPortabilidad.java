/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.webservices.rest.portabilidad;

/**
 *
 * @author fabiancoronel
 */
public class SolicitudConsultaPortabilidad {
    
    public static final int CODIGO_RESPUESTA_CONSULTA_PORTABILIDAD_NO_ENCONTRADO = 0;
    public static final int CODIGO_RESPUESTA_CONSULTA_PORTABILIDAD_ENCONTRADO = 1;
    public static final int CODIGO_RESPUESTA_ERROR_AUTENTICACION = 2;
    public static final int CODIGO_RESPUESTA_ERROR_COMUNICACION = 3;
    
    private String tipoDocumento  = "";
    private String documento  = "";
    private String solicitudPortabilidad  = "";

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

    public String getSolicitudPortabilidad() {
        return solicitudPortabilidad;
    }

    public void setSolicitudPortabilidad(String solicitudPortabilidad) {
        this.solicitudPortabilidad = solicitudPortabilidad;
    }

}
