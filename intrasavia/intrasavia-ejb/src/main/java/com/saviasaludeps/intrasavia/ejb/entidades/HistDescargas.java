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
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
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
 * @author sgiraldov
 */
@Entity
@Table(name = "hist_descargas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "HistDescargas.findAll", query = "SELECT h FROM HistDescargas h"),
    @NamedQuery(name = "HistDescargas.findById", query = "SELECT h FROM HistDescargas h WHERE h.id = :id"),
    @NamedQuery(name = "HistDescargas.findByGnUsuariosId", query = "SELECT h FROM HistDescargas h WHERE h.gnUsuariosId = :gnUsuariosId"),
    @NamedQuery(name = "HistDescargas.findByTipo", query = "SELECT h FROM HistDescargas h WHERE h.tipo = :tipo"),
    @NamedQuery(name = "HistDescargas.findByEstado", query = "SELECT h FROM HistDescargas h WHERE h.estado = :estado"),
    @NamedQuery(name = "HistDescargas.findByFechaHoraSolicitud", query = "SELECT h FROM HistDescargas h WHERE h.fechaHoraSolicitud = :fechaHoraSolicitud"),
    @NamedQuery(name = "HistDescargas.findByFechaHoraInicio", query = "SELECT h FROM HistDescargas h WHERE h.fechaHoraInicio = :fechaHoraInicio"),
    @NamedQuery(name = "HistDescargas.findByResgistrosTotal", query = "SELECT h FROM HistDescargas h WHERE h.resgistrosTotal = :resgistrosTotal"),
    @NamedQuery(name = "HistDescargas.findByRegistrosProceso", query = "SELECT h FROM HistDescargas h WHERE h.registrosProceso = :registrosProceso"),
    @NamedQuery(name = "HistDescargas.findByMensaje", query = "SELECT h FROM HistDescargas h WHERE h.mensaje = :mensaje"),
    @NamedQuery(name = "HistDescargas.findByRuta", query = "SELECT h FROM HistDescargas h WHERE h.ruta = :ruta"),
    @NamedQuery(name = "HistDescargas.findByFiltros", query = "SELECT h FROM HistDescargas h WHERE h.filtros = :filtros"),
    @NamedQuery(name = "HistDescargas.findByNombre", query = "SELECT h FROM HistDescargas h WHERE h.nombre = :nombre")})
public class HistDescargas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "gn_usuarios_id")
    private int gnUsuariosId;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo")
    private int tipo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "estado")
    private int estado;
    @Size(max = 45)
    @Column(name = "fecha_hora_solicitud")
    private String fechaHoraSolicitud;
    @Column(name = "fecha_hora_inicio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraInicio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "resgistros_total")
    private int resgistrosTotal;
    @Basic(optional = false)
    @NotNull
    @Column(name = "registros_proceso")
    private int registrosProceso;
    @Size(max = 128)
    @Column(name = "mensaje")
    private String mensaje;
    @Size(max = 128)
    @Column(name = "ruta")
    private String ruta;
    @Size(max = 128)
    @Column(name = "filtros")
    private String filtros;
    @Size(max = 128)
    @Column(name = "nombre")
    private String nombre;

    public HistDescargas() {
    }

    public HistDescargas(Integer id) {
        this.id = id;
    }

    public HistDescargas(Integer id, int gnUsuariosId, int tipo, int estado, int resgistrosTotal, int registrosProceso) {
        this.id = id;
        this.gnUsuariosId = gnUsuariosId;
        this.tipo = tipo;
        this.estado = estado;
        this.resgistrosTotal = resgistrosTotal;
        this.registrosProceso = registrosProceso;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getGnUsuariosId() {
        return gnUsuariosId;
    }

    public void setGnUsuariosId(int gnUsuariosId) {
        this.gnUsuariosId = gnUsuariosId;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public String getFechaHoraSolicitud() {
        return fechaHoraSolicitud;
    }

    public void setFechaHoraSolicitud(String fechaHoraSolicitud) {
        this.fechaHoraSolicitud = fechaHoraSolicitud;
    }

    public Date getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public void setFechaHoraInicio(Date fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public int getResgistrosTotal() {
        return resgistrosTotal;
    }

    public void setResgistrosTotal(int resgistrosTotal) {
        this.resgistrosTotal = resgistrosTotal;
    }

    public int getRegistrosProceso() {
        return registrosProceso;
    }

    public void setRegistrosProceso(int registrosProceso) {
        this.registrosProceso = registrosProceso;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getFiltros() {
        return filtros;
    }

    public void setFiltros(String filtros) {
        this.filtros = filtros;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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
        if (!(object instanceof HistDescargas)) {
            return false;
        }
        HistDescargas other = (HistDescargas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.HistDescargas[ id=" + id + " ]";
    }
    
}
