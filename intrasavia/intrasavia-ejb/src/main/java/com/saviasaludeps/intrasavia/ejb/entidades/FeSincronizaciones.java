/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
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
 * @author drgiraldo
 */
@Entity
@Table(name = "fe_sincronizaciones", catalog = "intra_savia", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "FeSincronizaciones.findAll", query = "SELECT f FROM FeSincronizaciones f")
    , @NamedQuery(name = "FeSincronizaciones.findById", query = "SELECT f FROM FeSincronizaciones f WHERE f.id = :id")
    , @NamedQuery(name = "FeSincronizaciones.findByTipo", query = "SELECT f FROM FeSincronizaciones f WHERE f.tipo = :tipo")
    , @NamedQuery(name = "FeSincronizaciones.findByFechaHoraReferenciaInicial", query = "SELECT f FROM FeSincronizaciones f WHERE f.fechaHoraReferenciaInicial = :fechaHoraReferenciaInicial")
    , @NamedQuery(name = "FeSincronizaciones.findByFechaHoraReferenciaFinal", query = "SELECT f FROM FeSincronizaciones f WHERE f.fechaHoraReferenciaFinal = :fechaHoraReferenciaFinal")
    , @NamedQuery(name = "FeSincronizaciones.findByFechaHoraInicio", query = "SELECT f FROM FeSincronizaciones f WHERE f.fechaHoraInicio = :fechaHoraInicio")
    , @NamedQuery(name = "FeSincronizaciones.findByFechaHoraFin", query = "SELECT f FROM FeSincronizaciones f WHERE f.fechaHoraFin = :fechaHoraFin")
    , @NamedQuery(name = "FeSincronizaciones.findByDuracion", query = "SELECT f FROM FeSincronizaciones f WHERE f.duracion = :duracion")
    , @NamedQuery(name = "FeSincronizaciones.findByEstado", query = "SELECT f FROM FeSincronizaciones f WHERE f.estado = :estado")
    , @NamedQuery(name = "FeSincronizaciones.findByDescripcion", query = "SELECT f FROM FeSincronizaciones f WHERE f.descripcion = :descripcion")
    , @NamedQuery(name = "FeSincronizaciones.findByRegistrosNuevos", query = "SELECT f FROM FeSincronizaciones f WHERE f.registrosNuevos = :registrosNuevos")
    , @NamedQuery(name = "FeSincronizaciones.findByRegistrosActualizados", query = "SELECT f FROM FeSincronizaciones f WHERE f.registrosActualizados = :registrosActualizados")})
public class FeSincronizaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo")
    private int tipo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_referencia_inicial")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraReferenciaInicial;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_referencia_final")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraReferenciaFinal;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_inicio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraInicio;
    @Column(name = "fecha_hora_fin")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraFin;
    @Column(name = "duracion")
    private Integer duracion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "estado")
    private int estado;
    @Size(max = 1024)
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "registros_nuevos")
    private Integer registrosNuevos;
    @Column(name = "registros_actualizados")
    private Integer registrosActualizados;

    public FeSincronizaciones() {
    }

    public FeSincronizaciones(Integer id) {
        this.id = id;
    }

    public FeSincronizaciones(Integer id, int tipo, Date fechaHoraReferenciaInicial, Date fechaHoraReferenciaFinal, Date fechaHoraInicio, int estado) {
        this.id = id;
        this.tipo = tipo;
        this.fechaHoraReferenciaInicial = fechaHoraReferenciaInicial;
        this.fechaHoraReferenciaFinal = fechaHoraReferenciaFinal;
        this.fechaHoraInicio = fechaHoraInicio;
        this.estado = estado;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public Date getFechaHoraReferenciaInicial() {
        return fechaHoraReferenciaInicial;
    }

    public void setFechaHoraReferenciaInicial(Date fechaHoraReferenciaInicial) {
        this.fechaHoraReferenciaInicial = fechaHoraReferenciaInicial;
    }

    public Date getFechaHoraReferenciaFinal() {
        return fechaHoraReferenciaFinal;
    }

    public void setFechaHoraReferenciaFinal(Date fechaHoraReferenciaFinal) {
        this.fechaHoraReferenciaFinal = fechaHoraReferenciaFinal;
    }

    public Date getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public void setFechaHoraInicio(Date fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public Date getFechaHoraFin() {
        return fechaHoraFin;
    }

    public void setFechaHoraFin(Date fechaHoraFin) {
        this.fechaHoraFin = fechaHoraFin;
    }

    public Integer getDuracion() {
        return duracion;
    }

    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getRegistrosNuevos() {
        return registrosNuevos;
    }

    public void setRegistrosNuevos(Integer registrosNuevos) {
        this.registrosNuevos = registrosNuevos;
    }

    public Integer getRegistrosActualizados() {
        return registrosActualizados;
    }

    public void setRegistrosActualizados(Integer registrosActualizados) {
        this.registrosActualizados = registrosActualizados;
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
        if (!(object instanceof FeSincronizaciones)) {
            return false;
        }
        FeSincronizaciones other = (FeSincronizaciones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.FeSincronizaciones[ id=" + id + " ]";
    }
    
}
