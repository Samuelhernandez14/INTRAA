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
@Table(name = "evde_formulario_asignaciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "EvdeFormularioAsignaciones.findAll", query = "SELECT e FROM EvdeFormularioAsignaciones e"),
    @NamedQuery(name = "EvdeFormularioAsignaciones.findById", query = "SELECT e FROM EvdeFormularioAsignaciones e WHERE e.id = :id"),
    @NamedQuery(name = "EvdeFormularioAsignaciones.findByCalificacion", query = "SELECT e FROM EvdeFormularioAsignaciones e WHERE e.calificacion = :calificacion"),
    @NamedQuery(name = "EvdeFormularioAsignaciones.findByUsuarioCrea", query = "SELECT e FROM EvdeFormularioAsignaciones e WHERE e.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "EvdeFormularioAsignaciones.findByTerminalCrea", query = "SELECT e FROM EvdeFormularioAsignaciones e WHERE e.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "EvdeFormularioAsignaciones.findByFechaHoraCrea", query = "SELECT e FROM EvdeFormularioAsignaciones e WHERE e.fechaHoraCrea = :fechaHoraCrea")})
public class EvdeFormularioAsignaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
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
    @JoinColumn(name = "evde_formularios_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private EvdeFormularios evdeFormulariosId;
    @JoinColumn(name = "personas_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Personas personasId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "evdeFormularioAsignacionesId", fetch = FetchType.LAZY)
    private List<EvdeFormularioPreguntas> evdeFormularioPreguntasList;

    public EvdeFormularioAsignaciones() {
    }

    public EvdeFormularioAsignaciones(Integer id) {
        this.id = id;
    }

    public EvdeFormularioAsignaciones(Integer id, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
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

    public EvdeFormularios getEvdeFormulariosId() {
        return evdeFormulariosId;
    }

    public void setEvdeFormulariosId(EvdeFormularios evdeFormulariosId) {
        this.evdeFormulariosId = evdeFormulariosId;
    }

    public Personas getPersonasId() {
        return personasId;
    }

    public void setPersonasId(Personas personasId) {
        this.personasId = personasId;
    }

    @XmlTransient
    public List<EvdeFormularioPreguntas> getEvdeFormularioPreguntasList() {
        return evdeFormularioPreguntasList;
    }

    public void setEvdeFormularioPreguntasList(List<EvdeFormularioPreguntas> evdeFormularioPreguntasList) {
        this.evdeFormularioPreguntasList = evdeFormularioPreguntasList;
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
        if (!(object instanceof EvdeFormularioAsignaciones)) {
            return false;
        }
        EvdeFormularioAsignaciones other = (EvdeFormularioAsignaciones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.EvdeFormularioAsignaciones[ id=" + id + " ]";
    }
    
}
