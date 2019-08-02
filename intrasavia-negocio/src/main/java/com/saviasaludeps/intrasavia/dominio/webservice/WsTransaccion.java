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
import javax.persistence.Lob;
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
public class WsTransaccion extends Auditoria{
    
    public static final int ESTADO_SOLICITUD = 1;
    public static final int ESTADO_RESPUESTA = 2;

    private Integer id;
    private int estado;
    private String ipSolicitud;
    private String usuario;
    private String token;
    private Date fechaHoraSolicitud;
    private Date fechaHoraRespuesta;
    private Boolean contingencia;
    private byte[] jsonSolicitud;
    private byte[] jsonRespuesta;
    private WsConexion wsConexion;
    private WsServicio wsServicio;

    public WsTransaccion() {
    }

    public WsTransaccion(Integer id) {
        this.id = id;
    }

    public WsTransaccion(Integer id, int estado, String ipSolicitud, Date fechaHoraSolicitud) {
        this.id = id;
        this.estado = estado;
        this.ipSolicitud = ipSolicitud;
        this.fechaHoraSolicitud = fechaHoraSolicitud;
    }

   
    public WsTransaccion(Integer id, int estado, String ipSolicitud, String usuario, String token, Date fechaHoraSolicitud, Date fechaHoraRespuesta, Boolean contingencia, WsConexion wsConexion, WsServicio wsServicio) {
        this.id = id;
        this.estado = estado;
        this.ipSolicitud = ipSolicitud;
        this.usuario = usuario;
        this.token = token;
        this.fechaHoraSolicitud = fechaHoraSolicitud;
        this.fechaHoraRespuesta = fechaHoraRespuesta;
        this.contingencia = contingencia;
        this.wsConexion = wsConexion;
        this.wsServicio = wsServicio;
    }
    
    public WsTransaccion(int idServicio, int idConexion, int estado, String ipSolicitud, String usuario, String token, Date fechaHoraSolicitud, String jsonSolicitud) {
        this.wsServicio = new WsServicio(idServicio);
        this.wsConexion = new WsConexion(idConexion);
        this.estado = estado;
        this.ipSolicitud = ipSolicitud;
        this.usuario = usuario;
        this.token = token;
        this.fechaHoraSolicitud = fechaHoraSolicitud;
        this.jsonSolicitud = jsonSolicitud.getBytes();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public String getIpSolicitud() {
        return ipSolicitud;
    }

    public void setIpSolicitud(String ipSolicitud) {
        this.ipSolicitud = ipSolicitud;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Date getFechaHoraSolicitud() {
        return fechaHoraSolicitud;
    }

    public void setFechaHoraSolicitud(Date fechaHoraSolicitud) {
        this.fechaHoraSolicitud = fechaHoraSolicitud;
    }

    public Date getFechaHoraRespuesta() {
        return fechaHoraRespuesta;
    }

    public void setFechaHoraRespuesta(Date fechaHoraRespuesta) {
        this.fechaHoraRespuesta = fechaHoraRespuesta;
    }

    public Boolean getContingencia() {
        return contingencia;
    }

    public void setContingencia(Boolean contingencia) {
        this.contingencia = contingencia;
    }

    public byte[] getJsonSolicitud() {
        return jsonSolicitud;
    }

    public void setJsonSolicitud(byte[] jsonSolicitud) {
        this.jsonSolicitud = jsonSolicitud;
    }

    public byte[] getJsonRespuesta() {
        return jsonRespuesta;
    }

    public void setJsonRespuesta(byte[] jsonRespuesta) {
        this.jsonRespuesta = jsonRespuesta;
    }

    public WsConexion getWsConexion() {
        return wsConexion;
    }

    public void setWsConexiones(WsConexion wsConexion) {
        this.wsConexion = wsConexion;
    }

    public WsServicio getWsServicio() {
        return wsServicio;
    }

    public void setWsServicio(WsServicio wsServicio) {
        this.wsServicio = wsServicio;
    }

    @Override
    public String toString() {
        return "WsTransacciones{" + "id=" + id + ", estado=" + estado + ", ipSolicitud=" + ipSolicitud + ", usuario=" + usuario + ", token=" + token + ", fechaHoraSolicitud=" + fechaHoraSolicitud + ", fechaHoraRespuesta=" + fechaHoraRespuesta + ", contingencia=" + contingencia + ", jsonSolicitud=" + jsonSolicitud + ", jsonRespuesta=" + jsonRespuesta + ", wsConexion=" + wsConexion + ", wsServicio=" + wsServicio + '}';
    }

    
}
