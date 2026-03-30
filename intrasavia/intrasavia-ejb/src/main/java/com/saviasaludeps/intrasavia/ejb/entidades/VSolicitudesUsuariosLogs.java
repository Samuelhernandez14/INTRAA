/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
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
 * @author ccmartinez
 */
@Entity
@Table(name = "v_solicitudes_usuarios_logs")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "VSolicitudesUsuariosLogs.findAll", query = "SELECT v FROM VSolicitudesUsuariosLogs v"),
    @NamedQuery(name = "VSolicitudesUsuariosLogs.findByUsuarioUsuario", query = "SELECT v FROM VSolicitudesUsuariosLogs v WHERE v.usuarioUsuario = :usuarioUsuario"),
    @NamedQuery(name = "VSolicitudesUsuariosLogs.findByUsuarioNomre", query = "SELECT v FROM VSolicitudesUsuariosLogs v WHERE v.usuarioNomre = :usuarioNomre"),
    @NamedQuery(name = "VSolicitudesUsuariosLogs.findByUsuarioCorreo", query = "SELECT v FROM VSolicitudesUsuariosLogs v WHERE v.usuarioCorreo = :usuarioCorreo"),
    @NamedQuery(name = "VSolicitudesUsuariosLogs.findByUsuarioZona", query = "SELECT v FROM VSolicitudesUsuariosLogs v WHERE v.usuarioZona = :usuarioZona"),
    @NamedQuery(name = "VSolicitudesUsuariosLogs.findByTransaccionModulo", query = "SELECT v FROM VSolicitudesUsuariosLogs v WHERE v.transaccionModulo = :transaccionModulo"),
    @NamedQuery(name = "VSolicitudesUsuariosLogs.findByTransaccionAccion", query = "SELECT v FROM VSolicitudesUsuariosLogs v WHERE v.transaccionAccion = :transaccionAccion"),
    @NamedQuery(name = "VSolicitudesUsuariosLogs.findByTransaccionFechaHora", query = "SELECT v FROM VSolicitudesUsuariosLogs v WHERE v.transaccionFechaHora = :transaccionFechaHora")})
public class VSolicitudesUsuariosLogs implements Serializable {

    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 12)
    @Column(name = "usuario_usuario")
    private String usuarioUsuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "usuario_nomre")
    private String usuarioNomre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "usuario_correo")
    private String usuarioCorreo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "usuario_zona")
    private String usuarioZona;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 32)
    @Column(name = "transaccion_modulo")
    private String transaccionModulo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 32)
    @Column(name = "transaccion_accion")
    private String transaccionAccion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "transaccion_fecha_hora")
    @Temporal(TemporalType.TIMESTAMP)
    private Date transaccionFechaHora;

    public VSolicitudesUsuariosLogs() {
    }

    public String getUsuarioUsuario() {
        return usuarioUsuario;
    }

    public void setUsuarioUsuario(String usuarioUsuario) {
        this.usuarioUsuario = usuarioUsuario;
    }

    public String getUsuarioNomre() {
        return usuarioNomre;
    }

    public void setUsuarioNomre(String usuarioNomre) {
        this.usuarioNomre = usuarioNomre;
    }

    public String getUsuarioCorreo() {
        return usuarioCorreo;
    }

    public void setUsuarioCorreo(String usuarioCorreo) {
        this.usuarioCorreo = usuarioCorreo;
    }

    public String getUsuarioZona() {
        return usuarioZona;
    }

    public void setUsuarioZona(String usuarioZona) {
        this.usuarioZona = usuarioZona;
    }

    public String getTransaccionModulo() {
        return transaccionModulo;
    }

    public void setTransaccionModulo(String transaccionModulo) {
        this.transaccionModulo = transaccionModulo;
    }

    public String getTransaccionAccion() {
        return transaccionAccion;
    }

    public void setTransaccionAccion(String transaccionAccion) {
        this.transaccionAccion = transaccionAccion;
    }

    public Date getTransaccionFechaHora() {
        return transaccionFechaHora;
    }

    public void setTransaccionFechaHora(Date transaccionFechaHora) {
        this.transaccionFechaHora = transaccionFechaHora;
    }
    
}
