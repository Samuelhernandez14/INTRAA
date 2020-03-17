/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.gestion;

import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

public class ContratoPago extends Auditoria{

    private Integer id;
    private double valor;
    private Date fechaEsperada;
    private String condicion;
    private Date fechaReal;
    private String descripcion;
    private Contrato contrato;

    public ContratoPago() {
    }

    public ContratoPago(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Date getFechaEsperada() {
        return fechaEsperada;
    }

    public void setFechaEsperada(Date fechaEsperada) {
        this.fechaEsperada = fechaEsperada;
    }

    public String getCondicion() {
        return condicion;
    }

    public void setCondicion(String condicion) {
        this.condicion = condicion;
    }

    public Date getFechaReal() {
        return fechaReal;
    }

    public void setFechaReal(Date fechaReal) {
        this.fechaReal = fechaReal;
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

    @Override
    public String toString() {
        return "ContratoPago{" + "id=" + id + ", valor=" + valor + ", fechaEsperada=" + fechaEsperada + ", condicion=" + condicion + ", fechaReal=" + fechaReal + ", descripcion=" + descripcion + ", contrato=" + contrato + '}';
    }
    
}
