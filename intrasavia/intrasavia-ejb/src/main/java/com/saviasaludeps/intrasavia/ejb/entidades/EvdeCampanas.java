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
@Table(name = "evde_campanas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "EvdeCampanas.findAll", query = "SELECT e FROM EvdeCampanas e"),
    @NamedQuery(name = "EvdeCampanas.findById", query = "SELECT e FROM EvdeCampanas e WHERE e.id = :id"),
    @NamedQuery(name = "EvdeCampanas.findByNombre", query = "SELECT e FROM EvdeCampanas e WHERE e.nombre = :nombre"),
    @NamedQuery(name = "EvdeCampanas.findByDescripcion", query = "SELECT e FROM EvdeCampanas e WHERE e.descripcion = :descripcion"),
    @NamedQuery(name = "EvdeCampanas.findByFechaInicio", query = "SELECT e FROM EvdeCampanas e WHERE e.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "EvdeCampanas.findByFechaFin", query = "SELECT e FROM EvdeCampanas e WHERE e.fechaFin = :fechaFin"),
    @NamedQuery(name = "EvdeCampanas.findByEstado", query = "SELECT e FROM EvdeCampanas e WHERE e.estado = :estado"),
    @NamedQuery(name = "EvdeCampanas.findByUsuarioCrea", query = "SELECT e FROM EvdeCampanas e WHERE e.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "EvdeCampanas.findByTerminalCrea", query = "SELECT e FROM EvdeCampanas e WHERE e.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "EvdeCampanas.findByFechaHoraCrea", query = "SELECT e FROM EvdeCampanas e WHERE e.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "EvdeCampanas.findByUsuarioModifica", query = "SELECT e FROM EvdeCampanas e WHERE e.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "EvdeCampanas.findByTerminalModifica", query = "SELECT e FROM EvdeCampanas e WHERE e.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "EvdeCampanas.findByFechaHoraModifica", query = "SELECT e FROM EvdeCampanas e WHERE e.fechaHoraModifica = :fechaHoraModifica")})
public class EvdeCampanas implements Serializable {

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
    @Size(min = 1, max = 1028)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_inicio")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_fin")
    @Temporal(TemporalType.DATE)
    private Date fechaFin;
    @Basic(optional = false)
    @NotNull
    @Column(name = "estado")
    private int estado;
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
    @Size(max = 416)
    @Column(name = "terminal_modifica")
    private String terminalModifica;
    @Column(name = "fecha_hora_modifica")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraModifica;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "evdeCampanasId", fetch = FetchType.LAZY)
    private List<EvdeFormularios> evdeFormulariosList;

    public EvdeCampanas() {
    }

    public EvdeCampanas(Integer id) {
        this.id = id;
    }

    public EvdeCampanas(Integer id, String nombre, String descripcion, Date fechaInicio, Date fechaFin, int estado, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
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

    public String getTerminalModifica() {
        return terminalModifica;
    }

    public void setTerminalModifica(String terminalModifica) {
        this.terminalModifica = terminalModifica;
    }

    public Date getFechaHoraModifica() {
        return fechaHoraModifica;
    }

    public void setFechaHoraModifica(Date fechaHoraModifica) {
        this.fechaHoraModifica = fechaHoraModifica;
    }

    @XmlTransient
    public List<EvdeFormularios> getEvdeFormulariosList() {
        return evdeFormulariosList;
    }

    public void setEvdeFormulariosList(List<EvdeFormularios> evdeFormulariosList) {
        this.evdeFormulariosList = evdeFormulariosList;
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
        if (!(object instanceof EvdeCampanas)) {
            return false;
        }
        EvdeCampanas other = (EvdeCampanas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.EvdeCampanas[ id=" + id + " ]";
    }
    
}
