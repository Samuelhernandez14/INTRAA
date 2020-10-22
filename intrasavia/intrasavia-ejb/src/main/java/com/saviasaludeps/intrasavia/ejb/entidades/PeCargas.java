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
import javax.persistence.JoinColumn;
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
 * @author drgiraldo
 */
@Entity
@Table(name = "pe_cargas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PeCargas.findAll", query = "SELECT p FROM PeCargas p")
    , @NamedQuery(name = "PeCargas.findById", query = "SELECT p FROM PeCargas p WHERE p.id = :id")
    , @NamedQuery(name = "PeCargas.findByNombre", query = "SELECT p FROM PeCargas p WHERE p.nombre = :nombre")
    , @NamedQuery(name = "PeCargas.findByRuta", query = "SELECT p FROM PeCargas p WHERE p.ruta = :ruta")
    , @NamedQuery(name = "PeCargas.findByArchivo", query = "SELECT p FROM PeCargas p WHERE p.archivo = :archivo")
    , @NamedQuery(name = "PeCargas.findByEstado", query = "SELECT p FROM PeCargas p WHERE p.estado = :estado")
    , @NamedQuery(name = "PeCargas.findByRegistros", query = "SELECT p FROM PeCargas p WHERE p.registros = :registros")
    , @NamedQuery(name = "PeCargas.findByExitosos", query = "SELECT p FROM PeCargas p WHERE p.exitosos = :exitosos")
    , @NamedQuery(name = "PeCargas.findByFallidos", query = "SELECT p FROM PeCargas p WHERE p.fallidos = :fallidos")
    , @NamedQuery(name = "PeCargas.findByDetalle", query = "SELECT p FROM PeCargas p WHERE p.detalle = :detalle")
    , @NamedQuery(name = "PeCargas.findByFechaHoraInicio", query = "SELECT p FROM PeCargas p WHERE p.fechaHoraInicio = :fechaHoraInicio")
    , @NamedQuery(name = "PeCargas.findByFechaHoraFin", query = "SELECT p FROM PeCargas p WHERE p.fechaHoraFin = :fechaHoraFin")
    , @NamedQuery(name = "PeCargas.findByUsuarioCrea", query = "SELECT p FROM PeCargas p WHERE p.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "PeCargas.findByTerminalCrea", query = "SELECT p FROM PeCargas p WHERE p.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "PeCargas.findByFechaHoraCrea", query = "SELECT p FROM PeCargas p WHERE p.fechaHoraCrea = :fechaHoraCrea")})
public class PeCargas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 256)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 512)
    @Column(name = "ruta")
    private String ruta;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "archivo")
    private String archivo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "estado")
    private int estado;
    @Column(name = "registros")
    private Integer registros;
    @Column(name = "exitosos")
    private Integer exitosos;
    @Column(name = "fallidos")
    private Integer fallidos;
    @Size(max = 512)
    @Column(name = "detalle")
    private String detalle;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_inicio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraInicio;
    @Column(name = "fecha_hora_fin")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraFin;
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
    @JoinColumn(name = "pe_ips_programas_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private PeIpsProgramas peIpsProgramasId;

    public PeCargas() {
    }

    public PeCargas(Integer id) {
        this.id = id;
    }

    public PeCargas(Integer id, String nombre, String ruta, String archivo, int estado, Date fechaHoraInicio, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombre = nombre;
        this.ruta = ruta;
        this.archivo = archivo;
        this.estado = estado;
        this.fechaHoraInicio = fechaHoraInicio;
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

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public Integer getRegistros() {
        return registros;
    }

    public void setRegistros(Integer registros) {
        this.registros = registros;
    }

    public Integer getExitosos() {
        return exitosos;
    }

    public void setExitosos(Integer exitosos) {
        this.exitosos = exitosos;
    }

    public Integer getFallidos() {
        return fallidos;
    }

    public void setFallidos(Integer fallidos) {
        this.fallidos = fallidos;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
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

    public PeIpsProgramas getPeIpsProgramasId() {
        return peIpsProgramasId;
    }

    public void setPeIpsProgramasId(PeIpsProgramas peIpsProgramasId) {
        this.peIpsProgramasId = peIpsProgramasId;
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
        if (!(object instanceof PeCargas)) {
            return false;
        }
        PeCargas other = (PeCargas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.PeCargas[ id=" + id + " ]";
    }
    
}
