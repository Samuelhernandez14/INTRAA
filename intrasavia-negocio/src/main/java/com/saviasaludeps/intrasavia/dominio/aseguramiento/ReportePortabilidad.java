/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.aseguramiento;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Stiven Giraldo
 */
public class ReportePortabilidad implements Serializable{
    
    private String id;
    private String strAfiliado;
    private String strIdentificacion;
    private String strGenero;
    private Date dtmFechaNacimiento;
    private Date dtmFechaSisben;
    private String strMunicipioAfiliacion;
    private String strEstadoAfiliacion;
    private String strIpsPortabilidad;
    private String strSedeIpsPortabilidad;
    private Date dtmFechaInicial;
    private Date dtmFechaFinal;
    private String strUsuarioImprime;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStrAfiliado() {
        return strAfiliado;
    }

    public void setStrAfiliado(String strAfiliado) {
        this.strAfiliado = strAfiliado;
    }

    public String getStrIdentificacion() {
        return strIdentificacion;
    }

    public void setStrIdentificacion(String strIdentificacion) {
        this.strIdentificacion = strIdentificacion;
    }

    public String getStrGenero() {
        return strGenero;
    }

    public void setStrGenero(String strGenero) {
        this.strGenero = strGenero;
    }

    public Date getDtmFechaNacimiento() {
        return dtmFechaNacimiento;
    }

    public void setDtmFechaNacimiento(Date dtmFechaNacimiento) {
        this.dtmFechaNacimiento = dtmFechaNacimiento;
    }

    public Date getDtmFechaSisben() {
        return dtmFechaSisben;
    }

    public void setDtmFechaSisben(Date dtmFechaSisben) {
        this.dtmFechaSisben = dtmFechaSisben;
    }

    public String getStrMunicipioAfiliacion() {
        return strMunicipioAfiliacion;
    }

    public void setStrMunicipioAfiliacion(String strMunicipioAfiliacion) {
        this.strMunicipioAfiliacion = strMunicipioAfiliacion;
    }

    public String getStrEstadoAfiliacion() {
        return strEstadoAfiliacion;
    }

    public void setStrEstadoAfiliacion(String strEstadoAfiliacion) {
        if(strEstadoAfiliacion.equals("1")){
            strEstadoAfiliacion = "En trámite";
        }
        if(strEstadoAfiliacion.equals("2")){
            strEstadoAfiliacion = "Aprobada";
        }
        if(strEstadoAfiliacion.equals("3")){
            strEstadoAfiliacion = "Rechazada";
        }
        if(strEstadoAfiliacion.equals("4")){
            strEstadoAfiliacion = "Cancelada x usuario";
        }
        if(strEstadoAfiliacion.equals("5")){
            strEstadoAfiliacion = "Finalizada";
        }
        this.strEstadoAfiliacion = strEstadoAfiliacion;
    }

    public String getStrIpsPortabilidad() {
        return strIpsPortabilidad;
    }

    public void setStrIpsPortabilidad(String strIpsPortabilidad) {
        this.strIpsPortabilidad = strIpsPortabilidad;
    }

    public String getStrSedeIpsPortabilidad() {
        return strSedeIpsPortabilidad;
    }

    public void setStrSedeIpsPortabilidad(String strSedeIpsPortabilidad) {
        this.strSedeIpsPortabilidad = strSedeIpsPortabilidad;
    }

    public Date getDtmFechaInicial() {
        return dtmFechaInicial;
    }

    public void setDtmFechaInicial(Date dtmFechaInicial) {
        this.dtmFechaInicial = dtmFechaInicial;
    }

    public Date getDtmFechaFinal() {
        return dtmFechaFinal;
    }

    public void setDtmFechaFinal(Date dtmFechaFinal) {
        this.dtmFechaFinal = dtmFechaFinal;
    }

    public String getStrUsuarioImprime() {
        return strUsuarioImprime;
    }

    public void setStrUsuarioImprime(String strUsuarioImprime) {
        this.strUsuarioImprime = strUsuarioImprime;
    }

    @Override
    public String toString() {
        return "ReportePortabilidad{" + "id=" + id + ", strAfiliado=" + strAfiliado + ", strIdentificacion=" + strIdentificacion + ", strGenero=" + strGenero + ", dtmFechaNacimiento=" + dtmFechaNacimiento + ", dtmFechaSisben=" + dtmFechaSisben + ", strMunicipioAfiliacion=" + strMunicipioAfiliacion + ", strEstadoAfiliacion=" + strEstadoAfiliacion + ", strIpsPortabilidad=" + strIpsPortabilidad + ", strSedeIpsPortabilidad=" + strSedeIpsPortabilidad + ", dtmFechaInicial=" + dtmFechaInicial + ", dtmFechaFinal=" + dtmFechaFinal + ", UsuarioImprime=" + strUsuarioImprime + '}';
    }
    
    
    
}
