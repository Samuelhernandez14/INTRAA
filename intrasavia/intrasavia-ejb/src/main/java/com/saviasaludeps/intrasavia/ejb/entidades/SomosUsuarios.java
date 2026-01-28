/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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
 * @author sgiraldov
 */
@Entity
@Table(name = "somos_usuarios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "SomosUsuarios.findAll", query = "SELECT s FROM SomosUsuarios s"),
    @NamedQuery(name = "SomosUsuarios.findById", query = "SELECT s FROM SomosUsuarios s WHERE s.id = :id"),
    @NamedQuery(name = "SomosUsuarios.findByUsuario", query = "SELECT s FROM SomosUsuarios s WHERE s.usuario = :usuario"),
    @NamedQuery(name = "SomosUsuarios.findByNombre", query = "SELECT s FROM SomosUsuarios s WHERE s.nombre = :nombre"),
    @NamedQuery(name = "SomosUsuarios.findByTipoUsuario", query = "SELECT s FROM SomosUsuarios s WHERE s.tipoUsuario = :tipoUsuario"),
    @NamedQuery(name = "SomosUsuarios.findByTipoDocumento", query = "SELECT s FROM SomosUsuarios s WHERE s.tipoDocumento = :tipoDocumento"),
    @NamedQuery(name = "SomosUsuarios.findByDocumento", query = "SELECT s FROM SomosUsuarios s WHERE s.documento = :documento"),
    @NamedQuery(name = "SomosUsuarios.findByActivo", query = "SELECT s FROM SomosUsuarios s WHERE s.activo = :activo"),
    @NamedQuery(name = "SomosUsuarios.findByFechaHoraActivo", query = "SELECT s FROM SomosUsuarios s WHERE s.fechaHoraActivo = :fechaHoraActivo"),
    @NamedQuery(name = "SomosUsuarios.findByFechaHoraInactivo", query = "SELECT s FROM SomosUsuarios s WHERE s.fechaHoraInactivo = :fechaHoraInactivo"),
    @NamedQuery(name = "SomosUsuarios.findByFechaHoraRegistro", query = "SELECT s FROM SomosUsuarios s WHERE s.fechaHoraRegistro = :fechaHoraRegistro"),
    @NamedQuery(name = "SomosUsuarios.findByFechaHoraUltimoAcceso", query = "SELECT s FROM SomosUsuarios s WHERE s.fechaHoraUltimoAcceso = :fechaHoraUltimoAcceso")})
public class SomosUsuarios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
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
    @Column(name = "activo")
    private Boolean activo;
    @Column(name = "fecha_hora_activo")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraActivo;
    @Column(name = "fecha_hora_inactivo")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraInactivo;
    @Column(name = "fecha_hora_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraRegistro;
    @Column(name = "fecha_hora_ultimo_acceso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraUltimoAcceso;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "somosUsuariosId", fetch = FetchType.LAZY)
    private List<SomosAccesos> somosAccesosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "somosUsuariosId", fetch = FetchType.LAZY)
    private List<SomosUsuariosOperaciones> somosUsuariosOperacionesList;

    public SomosUsuarios() {
    }

    public SomosUsuarios(Integer id) {
        this.id = id;
    }

    public SomosUsuarios(Integer id, String usuario, String nombre, String tipoDocumento, String documento) {
        this.id = id;
        this.usuario = usuario;
        this.nombre = nombre;
        this.tipoDocumento = tipoDocumento;
        this.documento = documento;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Date getFechaHoraActivo() {
        return fechaHoraActivo;
    }

    public void setFechaHoraActivo(Date fechaHoraActivo) {
        this.fechaHoraActivo = fechaHoraActivo;
    }

    public Date getFechaHoraInactivo() {
        return fechaHoraInactivo;
    }

    public void setFechaHoraInactivo(Date fechaHoraInactivo) {
        this.fechaHoraInactivo = fechaHoraInactivo;
    }

    public Date getFechaHoraRegistro() {
        return fechaHoraRegistro;
    }

    public void setFechaHoraRegistro(Date fechaHoraRegistro) {
        this.fechaHoraRegistro = fechaHoraRegistro;
    }

    public Date getFechaHoraUltimoAcceso() {
        return fechaHoraUltimoAcceso;
    }

    public void setFechaHoraUltimoAcceso(Date fechaHoraUltimoAcceso) {
        this.fechaHoraUltimoAcceso = fechaHoraUltimoAcceso;
    }

    @XmlTransient
    public List<SomosAccesos> getSomosAccesosList() {
        return somosAccesosList;
    }

    public void setSomosAccesosList(List<SomosAccesos> somosAccesosList) {
        this.somosAccesosList = somosAccesosList;
    }

    @XmlTransient
    public List<SomosUsuariosOperaciones> getSomosUsuariosOperacionesList() {
        return somosUsuariosOperacionesList;
    }

    public void setSomosUsuariosOperacionesList(List<SomosUsuariosOperaciones> somosUsuariosOperacionesList) {
        this.somosUsuariosOperacionesList = somosUsuariosOperacionesList;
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
        if (!(object instanceof SomosUsuarios)) {
            return false;
        }
        SomosUsuarios other = (SomosUsuarios) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.SomosUsuarios[ id=" + id + " ]";
    }
    
}
