/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.DTO;

/**
 *
 * @author yjimenez
 */
public class SincronizacionNotificacionFactura {

    private Integer radicadoId;
    private Integer glosaRespuestaId;
    private Integer conciliacionId;

    public Integer getRadicadoId() {
        return radicadoId;
    }

    public void setRadicadoId(Integer radicadoId) {
        this.radicadoId = radicadoId;
    }

    public Integer getGlosaRespuestaId() {
        return glosaRespuestaId;
    }

    public void setGlosaRespuestaId(Integer glosaRespuestaId) {
        this.glosaRespuestaId = glosaRespuestaId;
    }

    public Integer getConciliacionId() {
        return conciliacionId;
    }

    public void setConciliacionId(Integer conciliacionId) {
        this.conciliacionId = conciliacionId;
    }

}
