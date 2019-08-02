/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.pqrsf;

import com.saviasaludeps.intrasavia.dominio.tutela.*;
import java.io.Serializable;

/**
 *
 * @author jgramirez
 */
public class Afiliado implements Serializable {

    public Afiliado() {
    }

    private int tipDocumentoId;
    private String tipDocumentoNombre;
    private String documento;
    private String primerNombre;
    private String seguindoNombre;
    private String primerApellido;
    private String seguindoApellido;
    private String direccion;

    public int getTipDocumentoId() {
        return tipDocumentoId;
    }

    public void setTipDocumentoId(int tipDocumentoId) {
        this.tipDocumentoId = tipDocumentoId;
    }

    public String getTipDocumentoNombre() {
        return tipDocumentoNombre;
    }

    public void setTipDocumentoNombre(String tipDocumentoNombre) {
        this.tipDocumentoNombre = tipDocumentoNombre;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSeguindoNombre() {
        return seguindoNombre;
    }

    public void setSeguindoNombre(String seguindoNombre) {
        this.seguindoNombre = seguindoNombre;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSeguindoApellido() {
        return seguindoApellido;
    }

    public void setSeguindoApellido(String seguindoApellido) {
        this.seguindoApellido = seguindoApellido;
    }

    public String getNombre() {
        String nombre = primerNombre;
        nombre += (seguindoNombre == null || seguindoNombre.equals("") || seguindoNombre.equals("null") || seguindoNombre.equals("NULL")) ? "" : " " + seguindoNombre;
        nombre += (primerApellido == null || primerApellido.equals("") || primerApellido.equals("null") || primerApellido.equals("NULL")) ? "" : " " + primerApellido;
        nombre += (seguindoApellido == null || seguindoApellido.equals("") || seguindoApellido.equals("null") || seguindoApellido.equals("NULL")) ? "" : " " + seguindoApellido;
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "Afiliado{" + "tipDocumentoId=" + tipDocumentoId + ", tipDocumentoNombre=" + tipDocumentoNombre + ", documento=" + documento + ", primerNombre=" + primerNombre + ", seguindoNombre=" + seguindoNombre + ", primerApellido=" + primerApellido + ", seguindoApellido=" + seguindoApellido + ", direccion=" + direccion + '}';
    }

}
