/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.webservice;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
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
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author Fabian Coronel
 */
public class WsExternoUsuario extends Auditoria{

    private Integer id;
    private String nombre;
    private String descripcion;
    private String url;
    private String usuarioCrea;
    private String terminalCrea;
    private Date fechaHoraCrea;
    private String usuarioModifica;
    private String terminalModdifica;
    private Date fechaHoraModifica;
    private List<WsExternoServicio> wsExternoServiciosList;
    private WsExternoToken wsExternoToken;

    public WsExternoUsuario() {
    }

    public WsExternoUsuario(Integer id) {
        this.id = id;
    }

    public WsExternoUsuario(Integer id, String nombre, String descripcion, String url, WsExternoToken wsExternoToken) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.url = url;
        this.wsExternoToken = wsExternoToken;
    }
    

    public WsExternoUsuario(Integer id, String nombre, String descripcion, String url, String usuarioCrea, String terminalCrea, Date fechaHoraCrea, String usuarioModifica, String terminalModdifica, Date fechaHoraModifica) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.url = url;
        this.usuarioCrea = usuarioCrea;
        this.terminalCrea = terminalCrea;
        this.fechaHoraCrea = fechaHoraCrea;
        this.usuarioModifica = usuarioModifica;
        this.terminalModdifica = terminalModdifica;
        this.fechaHoraModifica = fechaHoraModifica;
    }
    
    

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public String getTerminalCrea() {
        return terminalCrea;
    }

    public void setTerminalCrea(String terminalCrea) {
        this.terminalCrea = terminalCrea;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    public String getTerminalModdifica() {
        return terminalModdifica;
    }

    public void setTerminalModdifica(String terminalModdifica) {
        this.terminalModdifica = terminalModdifica;
    }

    public Date getFechaHoraModifica() {
        return fechaHoraModifica;
    }

    public void setFechaHoraModifica(Date fechaHoraModifica) {
        this.fechaHoraModifica = fechaHoraModifica;
    }

    public List<WsExternoServicio> getWsExternoServiciosList() {
        return wsExternoServiciosList;
    }

    public void setWsExternoServiciosList(List<WsExternoServicio> wsExternoServiciosList) {
        this.wsExternoServiciosList = wsExternoServiciosList;
    }

    public WsExternoToken getWsExternoToken() {
        return wsExternoToken;
    }

    public void setWsExternoToken(WsExternoToken wsExternoToken) {
        this.wsExternoToken = wsExternoToken;
    }

    @Override
    public String toString() {
        return "WsExternoUsuarios{" + "id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", url=" + url + ", usuarioCrea=" + usuarioCrea + ", terminalCrea=" + terminalCrea + ", fechaHoraCrea=" + fechaHoraCrea + ", usuarioModifica=" + usuarioModifica + ", terminalModdifica=" + terminalModdifica + ", fechaHoraModifica=" + fechaHoraModifica + ", wsExternoServiciosList=" + wsExternoServiciosList + ", wsExternoToken=" + wsExternoToken + '}';
    }

}
