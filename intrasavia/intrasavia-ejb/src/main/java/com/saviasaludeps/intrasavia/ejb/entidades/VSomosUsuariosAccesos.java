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
@Table(name = "v_somos_usuarios_accesos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "VSomosUsuariosAccesos.findAll", query = "SELECT v FROM VSomosUsuariosAccesos v"),
    @NamedQuery(name = "VSomosUsuariosAccesos.findByTipoDocumento", query = "SELECT v FROM VSomosUsuariosAccesos v WHERE v.tipoDocumento = :tipoDocumento"),
    @NamedQuery(name = "VSomosUsuariosAccesos.findByDocumento", query = "SELECT v FROM VSomosUsuariosAccesos v WHERE v.documento = :documento"),
    @NamedQuery(name = "VSomosUsuariosAccesos.findByNombre", query = "SELECT v FROM VSomosUsuariosAccesos v WHERE v.nombre = :nombre"),
    @NamedQuery(name = "VSomosUsuariosAccesos.findByUsuario", query = "SELECT v FROM VSomosUsuariosAccesos v WHERE v.usuario = :usuario"),
    @NamedQuery(name = "VSomosUsuariosAccesos.findByTipoUsuario", query = "SELECT v FROM VSomosUsuariosAccesos v WHERE v.tipoUsuario = :tipoUsuario"),
    @NamedQuery(name = "VSomosUsuariosAccesos.findByEstado", query = "SELECT v FROM VSomosUsuariosAccesos v WHERE v.estado = :estado"),
    @NamedQuery(name = "VSomosUsuariosAccesos.findByFechaHoraAcceso", query = "SELECT v FROM VSomosUsuariosAccesos v WHERE v.fechaHoraAcceso = :fechaHoraAcceso")})
public class VSomosUsuariosAccesos implements Serializable {

    private static final long serialVersionUID = 1L;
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
    @Size(min = 1, max = 512)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 256)
    @Column(name = "usuario")
    private String usuario;
    @Size(max = 256)
    @Column(name = "tipo_usuario")
    private String tipoUsuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "estado")
    private String estado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_acceso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraAcceso;

    public VSomosUsuariosAccesos() {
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

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Date getFechaHoraAcceso() {
        return fechaHoraAcceso;
    }

    public void setFechaHoraAcceso(Date fechaHoraAcceso) {
        this.fechaHoraAcceso = fechaHoraAcceso;
    }
    
}
