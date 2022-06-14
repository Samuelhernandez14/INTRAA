/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.mesa;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

/**
 *
 * @author sgiraldov
 */
public class MsHistorico extends Auditoria {
    
    private Integer id;
    private String descripcion;
    private MsSolicitud msSolicitudId;
    private MsTiket msTiketId;

    public MsHistorico() {
    }

    public MsHistorico(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public MsSolicitud getMsSolicitudId() {
        return msSolicitudId;
    }

    public void setMsSolicitudId(MsSolicitud msSolicitudId) {
        this.msSolicitudId = msSolicitudId;
    }

    public MsTiket getMsTiketId() {
        return msTiketId;
    }

    public void setMsTiketId(MsTiket msTiketId) {
        this.msTiketId = msTiketId;
    }

    @Override
    public String toString() {
        return "MsHistorico{" + "id=" + id + ", descripcion=" + descripcion + ", msSolicitudId=" + msSolicitudId + ", msTiketId=" + msTiketId + '}';
    }
    
}
