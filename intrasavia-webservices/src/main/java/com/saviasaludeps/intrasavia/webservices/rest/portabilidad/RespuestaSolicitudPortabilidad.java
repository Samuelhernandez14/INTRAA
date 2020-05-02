/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.webservices.rest.portabilidad;

import java.util.List;

/**
 *
 * @author yjimenez
 */
public class RespuestaSolicitudPortabilidad {

    private String rc;
    private String msg;
    private String fechaTransaccion;
    private List<DetalleRespuestaSolicitudPortabilidad> respuesta;

    public String getRc() {
        return rc;
    }

    public void setRc(String rc) {
        this.rc = rc;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getFechaTransaccion() {
        return fechaTransaccion;
    }

    public void setFechaTransaccion(String fechaTransaccion) {
        this.fechaTransaccion = fechaTransaccion;
    }

    public List<DetalleRespuestaSolicitudPortabilidad> getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(List<DetalleRespuestaSolicitudPortabilidad> respuesta) {
        this.respuesta = respuesta;
    }

}
