/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.integra.funcion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

/**
 *
 * @author Jaime Andres Alberto Olarte Fuentes
 */
public class Diagnostico extends Auditoria {
    private Integer id;
    private Integer capitulo;
    private String nombreCapitulo;
    private String codigoCIE3;
    private String descripcionCIE3;
    private String codigoCIE4;
    private String descripcionCIE4;
    private String sexo;
    private String edadInferior;
    private String edadSuperior;
    private boolean altoCosto;
    private String altoCostoString;
    private boolean saludOral;
    private boolean oncologico;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getCapitulo() {
        return capitulo;
    }

    public void setCapitulo(Integer capitulo) {
        this.capitulo = capitulo;
    }

    public String getNombreCapitulo() {
        return nombreCapitulo;
    }

    public void setNombreCapitulo(String nombreCapitulo) {
        this.nombreCapitulo = nombreCapitulo;
    }

    public String getCodigoCIE3() {
        return codigoCIE3;
    }

    public void setCodigoCIE3(String codigoCIE3) {
        this.codigoCIE3 = codigoCIE3;
    }

    public String getDescripcionCIE3() {
        return descripcionCIE3;
    }

    public void setDescripcionCIE3(String descripcionCIE3) {
        this.descripcionCIE3 = descripcionCIE3;
    }

    public String getCodigoCIE4() {
        return codigoCIE4;
    }

    public void setCodigoCIE4(String codigoCIE4) {
        this.codigoCIE4 = codigoCIE4;
    }

    public String getDescripcionCIE4() {
        return descripcionCIE4;
    }

    public void setDescripcionCIE4(String descripcionCIE4) {
        this.descripcionCIE4 = descripcionCIE4;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getEdadInferior() {
        return edadInferior;
    }

    public void setEdadInferior(String edadInferior) {
        this.edadInferior = edadInferior;
    }

    public String getEdadSuperior() {
        return edadSuperior;
    }

    public void setEdadSuperior(String edadSuperior) {
        this.edadSuperior = edadSuperior;
    }

    public boolean getAltoCosto() {
        return altoCosto;
    }

    public void setAltoCosto(boolean altoCosto) {
        this.altoCosto = altoCosto;
    }

    public String getAltoCostoString() {
        return altoCostoString;
    }

    public void setAltoCostoString(String altoCostoString) {
        this.altoCostoString = altoCostoString;
    }

    public boolean getSaludOral() {
        return saludOral;
    }

    public void setSaludOral(boolean saludOral) {
        this.saludOral = saludOral;
    }

    public boolean getOncologico() {
        return oncologico;
    }

    public void setOncologico(boolean oncologico) {
        this.oncologico = oncologico;
    }

    @Override
    public String toString() {
        return "db_savia.intercambio.fn_actualizacion_diagnosticos{" + "capitulo=" + capitulo + ", nombreCapitulo=" + nombreCapitulo + ", codigoCIE3=" + codigoCIE3 + ", descripcionCIE3=" + descripcionCIE3 + ", codigoCIE4=" + codigoCIE4 + ", descripcionCIE4=" + descripcionCIE4 + ", sexo=" + sexo + ", edadInferior=" + edadInferior + ", edadSuperior=" + edadSuperior + ", altoCosto=" + altoCosto + ", altoCostoString=" + altoCostoString + ", saludOral=" + saludOral + ", oncologico=" + oncologico + '}';

    }
    
}
