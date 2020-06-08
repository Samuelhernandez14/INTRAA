/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

/**
 *
 * @author José Pérez
 */
public class AsegDetalleCarga extends Auditoria {

    private Integer id;
    private byte[] data;
    private int estado;
    private String detalleFallo;
    private Date fechaHoraProceso;
    private AsegCarga asegCarga;

    public AsegDetalleCarga() {
    }

    public AsegDetalleCarga(Integer id) {
        this.id = id;
    }

    public AsegDetalleCarga(Integer id, byte[] data, int estado, Date fechaHoraProceso) {
        this.id = id;
        this.data = data;
        this.estado = estado;
        this.fechaHoraProceso = fechaHoraProceso;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public byte[] getData() {
        return data;
    }

    public void setData(byte[] data) {
        this.data = data;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public String getDetalleFallo() {
        return detalleFallo;
    }

    public void setDetalleFallo(String detalleFallo) {
        this.detalleFallo = detalleFallo;
    }

    public Date getFechaHoraProceso() {
        return fechaHoraProceso;
    }

    public void setFechaHoraProceso(Date fechaHoraProceso) {
        this.fechaHoraProceso = fechaHoraProceso;
    }

    @Override
    public String toString() {
        return id + "," + (new String(data)) + "," + estado + "," + detalleFallo + "," + fechaHoraProceso.toString() + "\n";
    }

    /**
     * @return the asegCarga
     */
    public AsegCarga getAsegCarga() {
        return asegCarga;
    }

    /**
     * @param asegCarga the asegCarga to set
     */
    public void setAsegCarga(AsegCarga asegCarga) {
        this.asegCarga = asegCarga;
    }
    
}
