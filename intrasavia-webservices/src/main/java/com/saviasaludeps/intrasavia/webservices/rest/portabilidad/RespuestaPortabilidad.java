/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.webservices.rest.portabilidad;

/**
 *
 * @author yjimenez
 */
public class RespuestaPortabilidad {

    private String rc;
    private String msg;
    private String fechaTransaccion;
    private DetalleRespuestaPortabilidad respuesta;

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

    public DetalleRespuestaPortabilidad getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(DetalleRespuestaPortabilidad respuesta) {
        this.respuesta = respuesta;
    }

}
