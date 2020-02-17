/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import java.io.Serializable;

/**
 *
 * @author Admin}
 */
public class Contrato implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String nitPrestador;
    private String nombrePrestador;
    private String codigoHabilitacion;
    private String codigoServicio;
    private String servicioHabilitado;
    private String tecnologia;
    private String nombreTecnologia;
    private String numeroContrato;

    public Contrato() {
    }

    public Contrato(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNitPrestador() {
        return nitPrestador;
    }

    public void setNitPrestador(String nitPrestador) {
        this.nitPrestador = nitPrestador;
    }

    public String getNombrePrestador() {
        return nombrePrestador;
    }

    public void setNombrePrestador(String nombrePrestador) {
        this.nombrePrestador = nombrePrestador;
    }

    public String getCodigoHabilitacion() {
        return codigoHabilitacion;
    }

    public void setCodigoHabilitacion(String codigoHabilitacion) {
        this.codigoHabilitacion = codigoHabilitacion;
    }

    public String getCodigoServicio() {
        return codigoServicio;
    }

    public void setCodigoServicio(String codigoServicio) {
        this.codigoServicio = codigoServicio;
    }

    public String getServicioHabilitado() {
        return servicioHabilitado;
    }

    public void setServicioHabilitado(String servicioHabilitado) {
        this.servicioHabilitado = servicioHabilitado;
    }

    public String getTecnologia() {
        return tecnologia;
    }

    public void setTecnologia(String tecnologia) {
        this.tecnologia = tecnologia;
    }

    public String getNombreTecnologia() {
        return nombreTecnologia;
    }

    public void setNombreTecnologia(String nombreTecnologia) {
        this.nombreTecnologia = nombreTecnologia;
    }

    public String getNumeroContrato() {
        return numeroContrato;
    }

    public void setNumeroContrato(String numeroContrato) {
        this.numeroContrato = numeroContrato;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Contrato)) {
            return false;
        }
        Contrato other = (Contrato) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Contrato{" + "id=" + id + ", nitPrestador=" + nitPrestador + ", nombrePrestador=" + nombrePrestador + ", codigoHabilitacion=" + codigoHabilitacion + ", codigoServicio=" + codigoServicio + ", servicioHabilitado=" + servicioHabilitado + ", tecnologia=" + tecnologia + ", nombreTecnologia=" + nombreTecnologia + ", numeroContrato=" + numeroContrato + '}';
    }

   
    
}
