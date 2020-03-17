/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.gestion;

import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.List;

public class ContratoObligacion extends Auditoria{

    private Integer id;
    private String nombre;
    private String descripcion;
    private Contrato contrato;
    private List<ContratoSeguimientoObligacion> ListaContratoSeguimientoObligaciones;

    public ContratoObligacion() {
    }

    public ContratoObligacion(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Contrato getContrato() {
        return contrato;
    }

    public void setContrato(Contrato contrato) {
        this.contrato = contrato;
    }

    public List<ContratoSeguimientoObligacion> getListaContratoSeguimientoObligaciones() {
        return ListaContratoSeguimientoObligaciones;
    }

    public void setListaContratoSeguimientoObligaciones(List<ContratoSeguimientoObligacion> ListaContratoSeguimientoObligaciones) {
        this.ListaContratoSeguimientoObligaciones = ListaContratoSeguimientoObligaciones;
    }

    @Override
    public String toString() {
        return "ContratoObligacion{" + "id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", contrato=" + contrato + '}';
    }
    
}
