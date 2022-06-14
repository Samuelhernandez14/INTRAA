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
public class MsAdjunto extends Auditoria {
    
    private MsAdjuntoPK msAdjuntosPK;
    private String nombreArchivo;
    private String ruta;
    private String archivo;
    private MsGestion msGestionId;
    private MsSolicitud msSolicitudId;
    private MsTiket msTiketId;

    public MsAdjuntoPK getMsAdjuntosPK() {
        return msAdjuntosPK;
    }

    public void setMsAdjuntosPK(MsAdjuntoPK msAdjuntosPK) {
        this.msAdjuntosPK = msAdjuntosPK;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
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

    public MsGestion getMsGestionId() {
        return msGestionId;
    }

    public void setMsGestionId(MsGestion msGestionId) {
        this.msGestionId = msGestionId;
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
        return "MsAdjunto{" + "msAdjuntosPK=" + msAdjuntosPK + ", nombreArchivo=" + nombreArchivo + ", ruta=" + ruta + ", archivo=" + archivo + ", msGestionId=" + msGestionId + ", msSolicitudId=" + msSolicitudId + ", msTiketId=" + msTiketId + '}';
    }
    
}
