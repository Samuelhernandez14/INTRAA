/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

/**
 *
 * @author Admin}
 */
public class CmSincronizacion extends Auditoria {

    private Integer id;
    private String jsonEnvio;
    private Date fechaHoraEnvio;
    private String jsonRespuesta;
    private int codigoRetorno;
    private int codigoRespuesta;
    private String mensajeRespuesta;
    private Date fechaHoraRespuesta;
    private CmGlosaRespuesta cmGlosaRespuesta;
    private CmRadicado cmRadicado;
    private CmConciliacion cmConciliacion;
    private byte[] jsonEnvioByte;
    private byte[] jsonRespuestaByte;

    public CmSincronizacion() {
    }

    public CmSincronizacion(Integer id) {
        this.id = id;
    }

    public CmSincronizacion(Integer id, String jsonEnvio, Date fechaHoraEnvio, int codigoRetorno, int codigoRespuesta, String mensajeRespuesta) {
        this.id = id;
        this.jsonEnvio = jsonEnvio;
        this.fechaHoraEnvio = fechaHoraEnvio;
        this.codigoRetorno = codigoRetorno;
        this.codigoRespuesta = codigoRespuesta;
        this.mensajeRespuesta = mensajeRespuesta;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getJsonEnvio() {
        return jsonEnvio;
    }

    public void setJsonEnvio(String jsonEnvio) {
        this.jsonEnvio = jsonEnvio;
    }

    public Date getFechaHoraEnvio() {
        return fechaHoraEnvio;
    }

    public void setFechaHoraEnvio(Date fechaHoraEnvio) {
        this.fechaHoraEnvio = fechaHoraEnvio;
    }

    public String getJsonRespuesta() {
        return jsonRespuesta;
    }

    public void setJsonRespuesta(String jsonRespuesta) {
        this.jsonRespuesta = jsonRespuesta;
    }

    public int getCodigoRetorno() {
        return codigoRetorno;
    }

    public void setCodigoRetorno(int codigoRetorno) {
        this.codigoRetorno = codigoRetorno;
    }

    public int getCodigoRespuesta() {
        return codigoRespuesta;
    }

    public void setCodigoRespuesta(int codigoRespuesta) {
        this.codigoRespuesta = codigoRespuesta;
    }

    public String getMensajeRespuesta() {
        return mensajeRespuesta;
    }

    public void setMensajeRespuesta(String mensajeRespuesta) {
        this.mensajeRespuesta = mensajeRespuesta;
    }

    public Date getFechaHoraRespuesta() {
        return fechaHoraRespuesta;
    }

    public void setFechaHoraRespuesta(Date fechaHoraRespuesta) {
        this.fechaHoraRespuesta = fechaHoraRespuesta;
    }

    public CmGlosaRespuesta getCmGlosaRespuesta() {
        return cmGlosaRespuesta;
    }

    public void setCmGlosaRespuesta(CmGlosaRespuesta cmGlosaRespuesta) {
        this.cmGlosaRespuesta = cmGlosaRespuesta;
    }

    public CmRadicado getCmRadicado() {
        return cmRadicado;
    }

    public void setCmRadicado(CmRadicado cmRadicado) {
        this.cmRadicado = cmRadicado;
    }

    public CmConciliacion getCmConciliacion() {
        return cmConciliacion;
    }

    public void setCmConciliacion(CmConciliacion cmConciliacion) {
        this.cmConciliacion = cmConciliacion;
    }

    public byte[] getJsonEnvioByte() {
        return jsonEnvioByte;
    }

    public void setJsonEnvioByte(byte[] jsonEnvioByte) {
        this.jsonEnvioByte = jsonEnvioByte;
    }

    public byte[] getJsonRespuestaByte() {
        return jsonRespuestaByte;
    }

    public void setJsonRespuestaByte(byte[] jsonRespuestaByte) {
        this.jsonRespuestaByte = jsonRespuestaByte;
    }
    
    public String getJsonEnvioStr() {
        if (jsonEnvioByte != null) {
            return new String(jsonEnvioByte);
        } else {
            return "";
        }
    }
     
    public String getJsonRespuestaStr() {
        if (jsonRespuestaByte != null) {
            return new String(jsonRespuestaByte);
        } else {
            return "";
        }
    }

    @Override
    public String toString() {
        return "CmSincronizacion{" + "id=" + id + ", jsonEnvio=" + jsonEnvio + ", fechaHoraEnvio=" + fechaHoraEnvio + ", jsonRespuesta=" + jsonRespuesta + ", codigoRetorno=" + codigoRetorno + ", codigoRespuesta=" + codigoRespuesta + ", mensajeRespuesta=" + mensajeRespuesta + ", fechaHoraRespuesta=" + fechaHoraRespuesta + ", cmGlosaRespuesta=" + cmGlosaRespuesta + ", cmRadicado=" + cmRadicado + ", cmConciliacion=" + cmConciliacion + '}';
    }

}
