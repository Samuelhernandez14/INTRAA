/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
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
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
@Table(name = "evde_formularios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "EvdeFormularios.findAll", query = "SELECT e FROM EvdeFormularios e"),
    @NamedQuery(name = "EvdeFormularios.findById", query = "SELECT e FROM EvdeFormularios e WHERE e.id = :id"),
    @NamedQuery(name = "EvdeFormularios.findByMaeTipoCompetencia", query = "SELECT e FROM EvdeFormularios e WHERE e.maeTipoCompetencia = :maeTipoCompetencia"),
    @NamedQuery(name = "EvdeFormularios.findByTipo", query = "SELECT e FROM EvdeFormularios e WHERE e.tipo = :tipo"),
    @NamedQuery(name = "EvdeFormularios.findByNombre", query = "SELECT e FROM EvdeFormularios e WHERE e.nombre = :nombre"),
    @NamedQuery(name = "EvdeFormularios.findByDescripcion", query = "SELECT e FROM EvdeFormularios e WHERE e.descripcion = :descripcion"),
    @NamedQuery(name = "EvdeFormularios.findByCalificacion", query = "SELECT e FROM EvdeFormularios e WHERE e.calificacion = :calificacion"),
    @NamedQuery(name = "EvdeFormularios.findByUsuarioCrea", query = "SELECT e FROM EvdeFormularios e WHERE e.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "EvdeFormularios.findByTerminalCrea", query = "SELECT e FROM EvdeFormularios e WHERE e.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "EvdeFormularios.findByFechaHoraCrea", query = "SELECT e FROM EvdeFormularios e WHERE e.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "EvdeFormularios.findByUsuarioModifica", query = "SELECT e FROM EvdeFormularios e WHERE e.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "EvdeFormularios.findByTerminalModifica", query = "SELECT e FROM EvdeFormularios e WHERE e.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "EvdeFormularios.findByFechaHoraModifica", query = "SELECT e FROM EvdeFormularios e WHERE e.fechaHoraModifica = :fechaHoraModifica")})
public class EvdeFormularios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "mae_tipo_competencia")
    private String maeTipoCompetencia;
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
    @Size(min = 1, max = 42048)
    @Column(name = "descripcion")
    private String descripcion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "calificacion")
    private BigDecimal calificacion;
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
    @JoinColumn(name = "evde_campanas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private EvdeCampanas evdeCampanasId;
    @JoinColumn(name = "personas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Personas personasId;
    @JoinColumn(name = "evde_competencias_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private EvdeCompetencias evdeCompetenciasId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "evdeFormulariosId", fetch = FetchType.LAZY)
    private List<EvdeFormularioAsignaciones> evdeFormularioAsignacionesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "evdeFormulariosId", fetch = FetchType.LAZY)
    private List<PlmePlanCompetencias> plmePlanCompetenciasList;

    public EvdeFormularios() {
    }

    public EvdeFormularios(Integer id) {
        this.id = id;
    }

    public EvdeFormularios(Integer id, String maeTipoCompetencia, int tipo, String nombre, String descripcion, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.maeTipoCompetencia = maeTipoCompetencia;
        this.tipo = tipo;
        this.nombre = nombre;
        this.descripcion = descripcion;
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

    public String getMaeTipoCompetencia() {
        return maeTipoCompetencia;
    }

    public void setMaeTipoCompetencia(String maeTipoCompetencia) {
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

    public BigDecimal getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(BigDecimal calificacion) {
        this.calificacion = calificacion;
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

    public EvdeCampanas getEvdeCampanasId() {
        return evdeCampanasId;
    }

    public void setEvdeCampanasId(EvdeCampanas evdeCampanasId) {
        this.evdeCampanasId = evdeCampanasId;
    }

    public Personas getPersonasId() {
        return personasId;
    }

    public void setPersonasId(Personas personasId) {
        this.personasId = personasId;
    }

    public EvdeCompetencias getEvdeCompetenciasId() {
        return evdeCompetenciasId;
    }

    public void setEvdeCompetenciasId(EvdeCompetencias evdeCompetenciasId) {
        this.evdeCompetenciasId = evdeCompetenciasId;
    }

    @XmlTransient
    public List<EvdeFormularioAsignaciones> getEvdeFormularioAsignacionesList() {
        return evdeFormularioAsignacionesList;
    }

    public void setEvdeFormularioAsignacionesList(List<EvdeFormularioAsignaciones> evdeFormularioAsignacionesList) {
        this.evdeFormularioAsignacionesList = evdeFormularioAsignacionesList;
    }

    @XmlTransient
    public List<PlmePlanCompetencias> getPlmePlanCompetenciasList() {
        return plmePlanCompetenciasList;
    }

    public void setPlmePlanCompetenciasList(List<PlmePlanCompetencias> plmePlanCompetenciasList) {
        this.plmePlanCompetenciasList = plmePlanCompetenciasList;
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
        if (!(object instanceof EvdeFormularios)) {
            return false;
        }
        EvdeFormularios other = (EvdeFormularios) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.EvdeFormularios[ id=" + id + " ]";
    }
    
}
