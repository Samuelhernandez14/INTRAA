/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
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
 * @author rpalacios
 */
@Entity
@Table(name = "ws_externo_usuarios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "WsExternoUsuarios.findAll", query = "SELECT w FROM WsExternoUsuarios w")
    , @NamedQuery(name = "WsExternoUsuarios.findById", query = "SELECT w FROM WsExternoUsuarios w WHERE w.id = :id")
    , @NamedQuery(name = "WsExternoUsuarios.findByNombre", query = "SELECT w FROM WsExternoUsuarios w WHERE w.nombre = :nombre")
    , @NamedQuery(name = "WsExternoUsuarios.findByUsuario", query = "SELECT w FROM WsExternoUsuarios w WHERE w.usuario = :usuario")
    , @NamedQuery(name = "WsExternoUsuarios.findByContrasena", query = "SELECT w FROM WsExternoUsuarios w WHERE w.contrasena = :contrasena")
    , @NamedQuery(name = "WsExternoUsuarios.findByUrl", query = "SELECT w FROM WsExternoUsuarios w WHERE w.url = :url")
    , @NamedQuery(name = "WsExternoUsuarios.findByUsuarioCrea", query = "SELECT w FROM WsExternoUsuarios w WHERE w.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "WsExternoUsuarios.findByTerminalCrea", query = "SELECT w FROM WsExternoUsuarios w WHERE w.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "WsExternoUsuarios.findByFechaHoraCrea", query = "SELECT w FROM WsExternoUsuarios w WHERE w.fechaHoraCrea = :fechaHoraCrea")
    , @NamedQuery(name = "WsExternoUsuarios.findByUsuarioModifica", query = "SELECT w FROM WsExternoUsuarios w WHERE w.usuarioModifica = :usuarioModifica")
    , @NamedQuery(name = "WsExternoUsuarios.findByTerminalModdifica", query = "SELECT w FROM WsExternoUsuarios w WHERE w.terminalModdifica = :terminalModdifica")
    , @NamedQuery(name = "WsExternoUsuarios.findByFechaHoraModifica", query = "SELECT w FROM WsExternoUsuarios w WHERE w.fechaHoraModifica = :fechaHoraModifica")})
public class WsExternoUsuarios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "usuario")
    private String usuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 512)
    @Column(name = "contrasena")
    private String contrasena;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "url")
    private String url;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "terminal_crea")
    private String terminalCrea;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @Size(max = 128)
    @Column(name = "usuario_modifica")
    private String usuarioModifica;
    @Size(max = 16)
    @Column(name = "terminal_moddifica")
    private String terminalModdifica;
    @Column(name = "fecha_hora_modifica")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraModifica;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "wsExternoUsuariosId")
    private List<WsExternoServicios> wsExternoServiciosList;

    public WsExternoUsuarios() {
    }

    public WsExternoUsuarios(Integer id) {
        this.id = id;
    }

    public WsExternoUsuarios(Integer id, String nombre, String usuario, String contrasena, String url, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombre = nombre;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.url = url;
        this.usuarioCrea = usuarioCrea;
        this.terminalCrea = terminalCrea;
        this.fechaHoraCrea = fechaHoraCrea;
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

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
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

    @XmlTransient
    public List<WsExternoServicios> getWsExternoServiciosList() {
        return wsExternoServiciosList;
    }

    public void setWsExternoServiciosList(List<WsExternoServicios> wsExternoServiciosList) {
        this.wsExternoServiciosList = wsExternoServiciosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof WsExternoUsuarios)) {
            return false;
        }
        WsExternoUsuarios other = (WsExternoUsuarios) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.WsExternoUsuarios[ id=" + id + " ]";
    }
    
}
