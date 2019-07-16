/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.reporteador;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author rpalacic
 */
public class ArchivoInforme implements Serializable {

    private Integer id;
    private HistoricoInforme historicoInforme;
    private int tipo;
    private String ruta;
    private String archivo;
    private Date fechaHoraCrea;

    public ArchivoInforme() {
    }

    public ArchivoInforme(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public HistoricoInforme getHistoricoInforme() {
        return historicoInforme;
    }

    public void setHistoricoInforme(HistoricoInforme historicoInforme) {
        this.historicoInforme = historicoInforme;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    @Override
    public String toString() {
        return "ArchivoInforme{" + "id=" + id + ", historicoInforme=" + historicoInforme + ", tipo=" + tipo + ", ruta=" + ruta + ", archivo=" + archivo + ", fechaHoraCrea=" + fechaHoraCrea + '}';
    }
    
}
