/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.webservice;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

/**
 *
 * @author rpalacic
 */
public class WsConexionServicio extends Auditoria{

    private Integer id;
    private WsConexion wsConexionesId;
    private WsServicio wsServiciosId;

    public WsConexionServicio() {
    }

    public WsConexionServicio(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public WsConexion getWsConexionesId() {
        return wsConexionesId;
    }

    public void setWsConexionesId(WsConexion wsConexionesId) {
        this.wsConexionesId = wsConexionesId;
    }

    public WsServicio getWsServiciosId() {
        return wsServiciosId;
    }

    public void setWsServiciosId(WsServicio wsServiciosId) {
        this.wsServiciosId = wsServiciosId;
    }

    @Override
    public String toString() {
        return "WsConexionServicio{" + "id=" + id + ", wsConexionesId=" + wsConexionesId + ", wsServiciosId=" + wsServiciosId + '}';
    }
    
}
