/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.webservice;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;
import java.util.Date;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Fabian Coronel
 */
public class WsToken extends Auditoria{

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String token;
    private Date fechaHoraInicio;
    private int tiempo;
    private Date fechaHoraFin;
    private String ipSolicita;
    private int transacciones;
    private WsConexion wsConexiones;

    public WsToken() {
    }

    public WsToken(Integer id) {
        this.id = id;
    }

    public WsToken(Integer id, String token, Date fechaHoraInicio, int tiempo, Date fechaHoraFin, String ipSolicita, int transacciones) {
        this.id = id;
        this.token = token;
        this.fechaHoraInicio = fechaHoraInicio;
        this.tiempo = tiempo;
        this.fechaHoraFin = fechaHoraFin;
        this.ipSolicita = ipSolicita;
        this.transacciones = transacciones;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Date getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public void setFechaHoraInicio(Date fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public int getTiempo() {
        return tiempo;
    }

    public void setTiempo(int tiempo) {
        this.tiempo = tiempo;
    }

    public Date getFechaHoraFin() {
        return fechaHoraFin;
    }

    public void setFechaHoraFin(Date fechaHoraFin) {
        this.fechaHoraFin = fechaHoraFin;
    }

    public String getIpSolicita() {
        return ipSolicita;
    }

    public void setIpSolicita(String ipSolicita) {
        this.ipSolicita = ipSolicita;
    }

    public int getTransacciones() {
        return transacciones;
    }

    public void setTransacciones(int transacciones) {
        this.transacciones = transacciones;
    }

    public WsConexion getWsConexiones() {
        return wsConexiones;
    }

    public void setWsConexiones(WsConexion wsConexiones) {
        this.wsConexiones = wsConexiones;
    }

    @Override
    public String toString() {
        return "WsTokens{" + "id=" + id + ", token=" + token + ", fechaHoraInicio=" + fechaHoraInicio + ", tiempo=" + tiempo + ", fechaHoraFin=" + fechaHoraFin + ", ipSolicita=" + ipSolicita + ", transacciones=" + transacciones + ", wsConexiones=" + wsConexiones + '}';
    }
  
}
