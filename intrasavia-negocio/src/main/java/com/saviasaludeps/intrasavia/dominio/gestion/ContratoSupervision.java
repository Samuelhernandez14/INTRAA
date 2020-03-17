/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.gestion;

import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import java.util.Date;
import java.util.List;

public class ContratoSupervision extends Auditoria{

    private Integer id;
    private Date periodo;
    private String descripcion;
    private String adjunto;
    
    private Contrato contrato;
    private Persona persona;
    private List<ContratoSeguimientoObligacion> ListaContratoSeguimientoObligaciones;

    public ContratoSupervision() {
    }

    public ContratoSupervision(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getPeriodo() {
        return periodo;
    }

    public void setPeriodo(Date periodo) {
        this.periodo = periodo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAdjunto() {
        return adjunto;
    }

    public void setAdjunto(String adjunto) {
        this.adjunto = adjunto;
    }

    public Contrato getContrato() {
        return contrato;
    }

    public void setContrato(Contrato contrato) {
        this.contrato = contrato;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public List<ContratoSeguimientoObligacion> getListaContratoSeguimientoObligaciones() {
        return ListaContratoSeguimientoObligaciones;
    }

    public void setListaContratoSeguimientoObligaciones(List<ContratoSeguimientoObligacion> ListaContratoSeguimientoObligaciones) {
        this.ListaContratoSeguimientoObligaciones = ListaContratoSeguimientoObligaciones;
    }

    @Override
    public String toString() {
        return "ContratoSeguimiento{" + "id=" + id + ", periodo=" + periodo + ", descripcion=" + descripcion + ", adjunto=" + adjunto + ", contrato=" + contrato + ", persona=" + persona + '}';
    }

    
}
