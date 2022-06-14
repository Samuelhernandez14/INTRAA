/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.mesa;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.List;

/**
 *
 * @author sgiraldov
 */
public class MsGestion extends Auditoria {
    
    private Integer id;
    private boolean publica;
    private String descripcion;
    private MsSolicitud msSolicitudId;
    private MsTiket msTiketId;
    private List<MsAdjunto> msAdjuntoList;

    public MsGestion() {
    }

    public MsGestion(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public boolean isPublica() {
        return publica;
    }

    public void setPublica(boolean publica) {
        this.publica = publica;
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

    public List<MsAdjunto> getMsAdjuntoList() {
        return msAdjuntoList;
    }

    public void setMsAdjuntoList(List<MsAdjunto> msAdjuntoList) {
        this.msAdjuntoList = msAdjuntoList;
    }

    @Override
    public String toString() {
        return "MsGestion{" + "id=" + id + ", publica=" + publica + ", descripcion=" + descripcion + ", msSolicitudId=" + msSolicitudId + ", msTiketId=" + msTiketId + '}';
    }
    
}
