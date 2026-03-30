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
@Table(name = "v_solicitudes_usuarios_gestiones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "VSolicitudesUsuariosGestiones.findAll", query = "SELECT v FROM VSolicitudesUsuariosGestiones v"),
    @NamedQuery(name = "VSolicitudesUsuariosGestiones.findByUsuarioUsuario", query = "SELECT v FROM VSolicitudesUsuariosGestiones v WHERE v.usuarioUsuario = :usuarioUsuario"),
    @NamedQuery(name = "VSolicitudesUsuariosGestiones.findByUsuarioNomre", query = "SELECT v FROM VSolicitudesUsuariosGestiones v WHERE v.usuarioNomre = :usuarioNomre"),
    @NamedQuery(name = "VSolicitudesUsuariosGestiones.findByUsuarioCorreo", query = "SELECT v FROM VSolicitudesUsuariosGestiones v WHERE v.usuarioCorreo = :usuarioCorreo"),
    @NamedQuery(name = "VSolicitudesUsuariosGestiones.findByUsuarioZona", query = "SELECT v FROM VSolicitudesUsuariosGestiones v WHERE v.usuarioZona = :usuarioZona"),
    @NamedQuery(name = "VSolicitudesUsuariosGestiones.findByGestionEstado", query = "SELECT v FROM VSolicitudesUsuariosGestiones v WHERE v.gestionEstado = :gestionEstado"),
    @NamedQuery(name = "VSolicitudesUsuariosGestiones.findByGestionFechaHoraCrea", query = "SELECT v FROM VSolicitudesUsuariosGestiones v WHERE v.gestionFechaHoraCrea = :gestionFechaHoraCrea"),
    @NamedQuery(name = "VSolicitudesUsuariosGestiones.findBySolicitudRadicado", query = "SELECT v FROM VSolicitudesUsuariosGestiones v WHERE v.solicitudRadicado = :solicitudRadicado"),
    @NamedQuery(name = "VSolicitudesUsuariosGestiones.findBySolicitudFechaHoraCrea", query = "SELECT v FROM VSolicitudesUsuariosGestiones v WHERE v.solicitudFechaHoraCrea = :solicitudFechaHoraCrea")})
public class VSolicitudesUsuariosGestiones implements Serializable {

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
    @Size(min = 1, max = 11)
    @Column(name = "gestion_estado")
    private String gestionEstado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "gestion_fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date gestionFechaHoraCrea;
    @Basic(optional = false)
    @NotNull
    @Column(name = "solicitud_radicado")
    private int solicitudRadicado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "solicitud_fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date solicitudFechaHoraCrea;

    public VSolicitudesUsuariosGestiones() {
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

    public String getGestionEstado() {
        return gestionEstado;
    }

    public void setGestionEstado(String gestionEstado) {
        this.gestionEstado = gestionEstado;
    }

    public Date getGestionFechaHoraCrea() {
        return gestionFechaHoraCrea;
    }

    public void setGestionFechaHoraCrea(Date gestionFechaHoraCrea) {
        this.gestionFechaHoraCrea = gestionFechaHoraCrea;
    }

    public int getSolicitudRadicado() {
        return solicitudRadicado;
    }

    public void setSolicitudRadicado(int solicitudRadicado) {
        this.solicitudRadicado = solicitudRadicado;
    }

    public Date getSolicitudFechaHoraCrea() {
        return solicitudFechaHoraCrea;
    }

    public void setSolicitudFechaHoraCrea(Date solicitudFechaHoraCrea) {
        this.solicitudFechaHoraCrea = solicitudFechaHoraCrea;
    }
    
}
