/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

/**
 *
 * @author Fabian Coronel
 */
public class CoContratoIpsServicioHabilitado extends Auditoria{

    private Integer id;
    private String codServicio;
    private String servHabilitadoContratado;
    private String numContrato;
    private String regional;
    private Integer modeloContratado;
    private String complejidad;
    private CoContratoIps contratoIps;
    private MaServicioHabilitado idMaServicioHabilitado;

    public CoContratoIpsServicioHabilitado() {
    }

    public CoContratoIpsServicioHabilitado(Integer id) {
        this.id = id;
    }

    public CoContratoIpsServicioHabilitado(Integer id, String codServicio, String servHabilitadoContratado, String numContrato, String regional, Integer modeloContratado, String complejidad) {
        this.id = id;
        this.codServicio = codServicio;
        this.servHabilitadoContratado = servHabilitadoContratado;
        this.numContrato = numContrato;
        this.regional = regional;
        this.modeloContratado = modeloContratado;
        this.complejidad = complejidad;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getServHabilitadoContratado() {
        return servHabilitadoContratado;
    }

    public void setServHabilitadoContratado(String servHabilitadoContratado) {
        this.servHabilitadoContratado = servHabilitadoContratado;
    }

    public String getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(String numContrato) {
        this.numContrato = numContrato;
    }

    public String getRegional() {
        return regional;
    }

    public void setRegional(String regional) {
        this.regional = regional;
    }

    public Integer getModeloContratado() {
        return modeloContratado;
    }

    public void setModeloContratado(Integer modeloContratado) {
        this.modeloContratado = modeloContratado;
    }

    public String getComplejidad() {
        return complejidad;
    }

    public void setComplejidad(String complejidad) {
        this.complejidad = complejidad;
    }

    public CoContratoIps getIdContratoIps() {
        return contratoIps;
    }

    public void setIdContratoIps(CoContratoIps contratoIps) {
        this.contratoIps = contratoIps;
    }

    public MaServicioHabilitado getIdMaServicioHabilitado() {
        return idMaServicioHabilitado;
    }

    public void setIdMaServicioHabilitado(MaServicioHabilitado idMaServicioHabilitado) {
        this.idMaServicioHabilitado = idMaServicioHabilitado;
    }

    @Override
    public String toString() {
        return "CoContratoIpsServicioHabilitado{" + "id=" + id + ", codServicio=" + codServicio + ", servHabilitadoContratado=" + servHabilitadoContratado + ", numContrato=" + numContrato + ", regional=" + regional + ", modeloContratado=" + modeloContratado + ", complejidad=" + complejidad + ", contratoIps=" + contratoIps + ", idMaServicioHabilitado=" + idMaServicioHabilitado + '}';
    }
    
}
