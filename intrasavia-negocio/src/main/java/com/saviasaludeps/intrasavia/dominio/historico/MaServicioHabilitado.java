/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class MaServicioHabilitado implements Serializable {

    private Integer id;
    private String nomServicioHabilitado;
    private List<CoContratoIpsServicioHabilitado> coContratoIpsServicioHabilitadoList;

    public MaServicioHabilitado() {
    }

    public MaServicioHabilitado(Integer id) {
        this.id = id;
    }

    public MaServicioHabilitado(Integer id, String nomServicioHabilitado) {
        this.id = id;
        this.nomServicioHabilitado = nomServicioHabilitado;
    }
    
    public MaServicioHabilitado(Integer id, String nomServicioHabilitado, List<CoContratoIpsServicioHabilitado> coContratoIpsServicioHabilitadoList) {
        this.id = id;
        this.nomServicioHabilitado = nomServicioHabilitado;
        this.coContratoIpsServicioHabilitadoList = coContratoIpsServicioHabilitadoList;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNomServicioHabilitado() {
        return nomServicioHabilitado;
    }

    public void setNomServicioHabilitado(String nomServicioHabilitado) {
        this.nomServicioHabilitado = nomServicioHabilitado;
    }

    public List<CoContratoIpsServicioHabilitado> getCoContratoIpsServicioHabilitadoList() {
        return coContratoIpsServicioHabilitadoList;
    }

    public void setCoContratoIpsServicioHabilitadoList(List<CoContratoIpsServicioHabilitado> coContratoIpsServicioHabilitadoList) {
        this.coContratoIpsServicioHabilitadoList = coContratoIpsServicioHabilitadoList;
    }

    @Override
    public String toString() {
        return "MaServicioHabilitado{" + "id=" + id + ", nomServicioHabilitado=" + nomServicioHabilitado + ", coContratoIpsServicioHabilitadoList=" + coContratoIpsServicioHabilitadoList + '}';
    }
  
}
