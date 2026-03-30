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
@Table(name = "v_somos_usuarios_ampliacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "VSomosUsuariosAmpliacion.findAll", query = "SELECT v FROM VSomosUsuariosAmpliacion v"),
    @NamedQuery(name = "VSomosUsuariosAmpliacion.findByUsuario", query = "SELECT v FROM VSomosUsuariosAmpliacion v WHERE v.usuario = :usuario"),
    @NamedQuery(name = "VSomosUsuariosAmpliacion.findByNombre", query = "SELECT v FROM VSomosUsuariosAmpliacion v WHERE v.nombre = :nombre"),
    @NamedQuery(name = "VSomosUsuariosAmpliacion.findByTipoUsuario", query = "SELECT v FROM VSomosUsuariosAmpliacion v WHERE v.tipoUsuario = :tipoUsuario"),
    @NamedQuery(name = "VSomosUsuariosAmpliacion.findByTipoDocumento", query = "SELECT v FROM VSomosUsuariosAmpliacion v WHERE v.tipoDocumento = :tipoDocumento"),
    @NamedQuery(name = "VSomosUsuariosAmpliacion.findByDocumento", query = "SELECT v FROM VSomosUsuariosAmpliacion v WHERE v.documento = :documento"),
    @NamedQuery(name = "VSomosUsuariosAmpliacion.findByActivo", query = "SELECT v FROM VSomosUsuariosAmpliacion v WHERE v.activo = :activo"),
    @NamedQuery(name = "VSomosUsuariosAmpliacion.findByFechaHoraUltimoAcceso", query = "SELECT v FROM VSomosUsuariosAmpliacion v WHERE v.fechaHoraUltimoAcceso = :fechaHoraUltimoAcceso"),
    @NamedQuery(name = "VSomosUsuariosAmpliacion.findByOperacionDescripcion", query = "SELECT v FROM VSomosUsuariosAmpliacion v WHERE v.operacionDescripcion = :operacionDescripcion"),
    @NamedQuery(name = "VSomosUsuariosAmpliacion.findByOperacionRol", query = "SELECT v FROM VSomosUsuariosAmpliacion v WHERE v.operacionRol = :operacionRol"),
    @NamedQuery(name = "VSomosUsuariosAmpliacion.findByOperacionMenu", query = "SELECT v FROM VSomosUsuariosAmpliacion v WHERE v.operacionMenu = :operacionMenu"),
    @NamedQuery(name = "VSomosUsuariosAmpliacion.findByOperacionSubmenu", query = "SELECT v FROM VSomosUsuariosAmpliacion v WHERE v.operacionSubmenu = :operacionSubmenu")})
public class VSomosUsuariosAmpliacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 256)
    @Column(name = "usuario")
    private String usuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 512)
    @Column(name = "nombre")
    private String nombre;
    @Size(max = 256)
    @Column(name = "tipo_usuario")
    private String tipoUsuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 32)
    @Column(name = "tipo_documento")
    private String tipoDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 32)
    @Column(name = "documento")
    private String documento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "activo")
    private String activo;
    @Column(name = "fecha_hora_ultimo_acceso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraUltimoAcceso;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 512)
    @Column(name = "operacion_descripcion")
    private String operacionDescripcion;
    @Size(max = 256)
    @Column(name = "operacion_rol")
    private String operacionRol;
    @Size(max = 128)
    @Column(name = "operacion_menu")
    private String operacionMenu;
    @Size(max = 256)
    @Column(name = "operacion_submenu")
    private String operacionSubmenu;

    public VSomosUsuariosAmpliacion() {
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getActivo() {
        return activo;
    }

    public void setActivo(String activo) {
        this.activo = activo;
    }

    public Date getFechaHoraUltimoAcceso() {
        return fechaHoraUltimoAcceso;
    }

    public void setFechaHoraUltimoAcceso(Date fechaHoraUltimoAcceso) {
        this.fechaHoraUltimoAcceso = fechaHoraUltimoAcceso;
    }

    public String getOperacionDescripcion() {
        return operacionDescripcion;
    }

    public void setOperacionDescripcion(String operacionDescripcion) {
        this.operacionDescripcion = operacionDescripcion;
    }

    public String getOperacionRol() {
        return operacionRol;
    }

    public void setOperacionRol(String operacionRol) {
        this.operacionRol = operacionRol;
    }

    public String getOperacionMenu() {
        return operacionMenu;
    }

    public void setOperacionMenu(String operacionMenu) {
        this.operacionMenu = operacionMenu;
    }

    public String getOperacionSubmenu() {
        return operacionSubmenu;
    }

    public void setOperacionSubmenu(String operacionSubmenu) {
        this.operacionSubmenu = operacionSubmenu;
    }
    
}
