/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.webservice;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Fabian Coronel
 */
public class WsConexionServicio extends Auditoria{

    private Integer id;
    private WsConexion wsConexiones;
    private WsServicio wsServicios;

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

    public WsConexion getWsConexiones() {
        return wsConexiones;
    }

    public void setWsConexiones(WsConexion wsConexiones) {
        this.wsConexiones = wsConexiones;
    }

    public WsServicio getWsServicios() {
        return wsServicios;
    }

    public void setWsServicios(WsServicio wsServicios) {
        this.wsServicios = wsServicios;
    }

    @Override
    public String toString() {
        return "WsConexionesServicios{" + "id=" + id + ", wsConexiones=" + wsConexiones + ", wsServicios=" + wsServicios + '}';
    }
    
}
