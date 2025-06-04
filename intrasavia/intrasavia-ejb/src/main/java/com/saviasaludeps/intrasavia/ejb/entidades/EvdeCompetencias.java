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
@Table(name = "evde_competencias")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "EvdeCompetencias.findAll", query = "SELECT e FROM EvdeCompetencias e"),
    @NamedQuery(name = "EvdeCompetencias.findById", query = "SELECT e FROM EvdeCompetencias e WHERE e.id = :id"),
    @NamedQuery(name = "EvdeCompetencias.findByMaeTipoCompetencia", query = "SELECT e FROM EvdeCompetencias e WHERE e.maeTipoCompetencia = :maeTipoCompetencia"),
    @NamedQuery(name = "EvdeCompetencias.findByTipo", query = "SELECT e FROM EvdeCompetencias e WHERE e.tipo = :tipo"),
    @NamedQuery(name = "EvdeCompetencias.findByNombre", query = "SELECT e FROM EvdeCompetencias e WHERE e.nombre = :nombre"),
    @NamedQuery(name = "EvdeCompetencias.findByDescripcion", query = "SELECT e FROM EvdeCompetencias e WHERE e.descripcion = :descripcion"),
    @NamedQuery(name = "EvdeCompetencias.findByActivo", query = "SELECT e FROM EvdeCompetencias e WHERE e.activo = :activo"),
    @NamedQuery(name = "EvdeCompetencias.findByUsuarioCrea", query = "SELECT e FROM EvdeCompetencias e WHERE e.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "EvdeCompetencias.findByTerminalCrea", query = "SELECT e FROM EvdeCompetencias e WHERE e.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "EvdeCompetencias.findByFechaHoraCrea", query = "SELECT e FROM EvdeCompetencias e WHERE e.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "EvdeCompetencias.findByUsuarioModifica", query = "SELECT e FROM EvdeCompetencias e WHERE e.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "EvdeCompetencias.findByTerminalModifica", query = "SELECT e FROM EvdeCompetencias e WHERE e.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "EvdeCompetencias.findByFechaHoraModifica", query = "SELECT e FROM EvdeCompetencias e WHERE e.fechaHoraModifica = :fechaHoraModifica")})
public class EvdeCompetencias implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_tipo_competencia")
    private int maeTipoCompetencia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo")
    private int tipo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2048)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "activo")
    private boolean activo;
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
    @Column(name = "terminal_modifica")
    private String terminalModifica;
    @Column(name = "fecha_hora_modifica")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraModifica;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "evdeCompetenciasId", fetch = FetchType.LAZY)
    private List<EvdePreguntas> evdePreguntasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "evdeCompetenciasId", fetch = FetchType.LAZY)
    private List<EvdeFormularios> evdeFormulariosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "evdeCompetenciasId", fetch = FetchType.LAZY)
    private List<EvdeCargoCompetencias> evdeCargoCompetenciasList;

    public EvdeCompetencias() {
    }

    public EvdeCompetencias(Integer id) {
        this.id = id;
    }

    public EvdeCompetencias(Integer id, int maeTipoCompetencia, int tipo, String nombre, String descripcion, boolean activo, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.maeTipoCompetencia = maeTipoCompetencia;
        this.tipo = tipo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.activo = activo;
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

    public int getMaeTipoCompetencia() {
        return maeTipoCompetencia;
    }

    public void setMaeTipoCompetencia(int maeTipoCompetencia) {
        this.maeTipoCompetencia = maeTipoCompetencia;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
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

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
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
    public List<EvdePreguntas> getEvdePreguntasList() {
        return evdePreguntasList;
    }

    public void setEvdePreguntasList(List<EvdePreguntas> evdePreguntasList) {
        this.evdePreguntasList = evdePreguntasList;
    }

    @XmlTransient
    public List<EvdeFormularios> getEvdeFormulariosList() {
        return evdeFormulariosList;
    }

    public void setEvdeFormulariosList(List<EvdeFormularios> evdeFormulariosList) {
        this.evdeFormulariosList = evdeFormulariosList;
    }

    @XmlTransient
    public List<EvdeCargoCompetencias> getEvdeCargoCompetenciasList() {
        return evdeCargoCompetenciasList;
    }

    public void setEvdeCargoCompetenciasList(List<EvdeCargoCompetencias> evdeCargoCompetenciasList) {
        this.evdeCargoCompetenciasList = evdeCargoCompetenciasList;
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
        if (!(object instanceof EvdeCompetencias)) {
            return false;
        }
        EvdeCompetencias other = (EvdeCompetencias) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.EvdeCompetencias[ id=" + id + " ]";
    }
    
}
