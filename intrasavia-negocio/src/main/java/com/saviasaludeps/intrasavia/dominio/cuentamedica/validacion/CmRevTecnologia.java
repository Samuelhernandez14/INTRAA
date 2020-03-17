/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.cuentamedica.validacion;

import java.io.Serializable;

public class CmRevTecnologia implements Serializable {

    private Integer id;
    private String ambito;
    private String tecnologiaCodigo;
    private String tecnologiaNombre;
    private String servicioCodigo;
    private String serviciosNombre;
    private int cantidadSolicitada;
    private int cantidadAprobada;
    private int duracionTratamiento;
    private CmRevAutorizacion cmRevAutorizacion;

    public CmRevTecnologia() {
    }

    public CmRevTecnologia(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAmbito() {
        return ambito;
    }

    public void setAmbito(String ambito) {
        this.ambito = ambito;
    }

    public String getTecnologiaCodigo() {
        return tecnologiaCodigo;
    }

    public void setTecnologiaCodigo(String tecnologiaCodigo) {
        this.tecnologiaCodigo = tecnologiaCodigo;
    }

    public String getTecnologiaNombre() {
        return tecnologiaNombre;
    }

    public void setTecnologiaNombre(String tecnologiaNombre) {
        this.tecnologiaNombre = tecnologiaNombre;
    }

    public String getServicioCodigo() {
        return servicioCodigo;
    }

    public void setServicioCodigo(String servicioCodigo) {
        this.servicioCodigo = servicioCodigo;
    }

    public String getServiciosNombre() {
        return serviciosNombre;
    }

    public void setServiciosNombre(String serviciosNombre) {
        this.serviciosNombre = serviciosNombre;
    }

    public int getCantidadSolicitada() {
        return cantidadSolicitada;
    }

    public void setCantidadSolicitada(int cantidadSolicitada) {
        this.cantidadSolicitada = cantidadSolicitada;
    }

    public int getCantidadAprobada() {
        return cantidadAprobada;
    }

    public void setCantidadAprobada(int cantidadAprobada) {
        this.cantidadAprobada = cantidadAprobada;
    }

    public int getDuracionTratamiento() {
        return duracionTratamiento;
    }

    public void setDuracionTratamiento(int duracionTratamiento) {
        this.duracionTratamiento = duracionTratamiento;
    }

    public CmRevAutorizacion getCmRevAutorizacion() {
        return cmRevAutorizacion;
    }

    public void setCmRevAutorizacion(CmRevAutorizacion cmRevAutorizacion) {
        this.cmRevAutorizacion = cmRevAutorizacion;
    }

    @Override
    public String toString() {
        return "CmRevTecnologia{" + "id=" + id + ", ambito=" + ambito + ", tecnologiaCodigo=" + tecnologiaCodigo + ", tecnologiaNombre=" + tecnologiaNombre + ", servicioCodigo=" + servicioCodigo + ", serviciosNombre=" + serviciosNombre + ", cantidadSolicitada=" + cantidadSolicitada + ", cantidadAprobada=" + cantidadAprobada + ", duracionTratamiento=" + duracionTratamiento + ", cmRevAutorizacion=" + cmRevAutorizacion + '}';
    }
    
}
