/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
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
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author ccmartinez
 */
@Entity
@Table(name = "gp_acta_aceptacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GpActaAceptacion.findAll", query = "SELECT g FROM GpActaAceptacion g"),
    @NamedQuery(name = "GpActaAceptacion.findById", query = "SELECT g FROM GpActaAceptacion g WHERE g.id = :id"),
    @NamedQuery(name = "GpActaAceptacion.findByAsunto", query = "SELECT g FROM GpActaAceptacion g WHERE g.asunto = :asunto"),
    @NamedQuery(name = "GpActaAceptacion.findByActaNumero", query = "SELECT g FROM GpActaAceptacion g WHERE g.actaNumero = :actaNumero"),
    @NamedQuery(name = "GpActaAceptacion.findByLugar", query = "SELECT g FROM GpActaAceptacion g WHERE g.lugar = :lugar"),
    @NamedQuery(name = "GpActaAceptacion.findByFechaReunion", query = "SELECT g FROM GpActaAceptacion g WHERE g.fechaReunion = :fechaReunion"),
    @NamedQuery(name = "GpActaAceptacion.findByFechaCumplimiento", query = "SELECT g FROM GpActaAceptacion g WHERE g.fechaCumplimiento = :fechaCumplimiento"),
    @NamedQuery(name = "GpActaAceptacion.findByUsuarioCrea", query = "SELECT g FROM GpActaAceptacion g WHERE g.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "GpActaAceptacion.findByTerminalCrea", query = "SELECT g FROM GpActaAceptacion g WHERE g.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "GpActaAceptacion.findByFechaHoraCrea", query = "SELECT g FROM GpActaAceptacion g WHERE g.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "GpActaAceptacion.findByUsuarioModifica", query = "SELECT g FROM GpActaAceptacion g WHERE g.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "GpActaAceptacion.findByTerminalModifica", query = "SELECT g FROM GpActaAceptacion g WHERE g.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "GpActaAceptacion.findByFechaHoraModifica", query = "SELECT g FROM GpActaAceptacion g WHERE g.fechaHoraModifica = :fechaHoraModifica")})
public class GpActaAceptacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(max = 128)
    @Column(name = "asunto")
    private String asunto;
    @Column(name = "acta_numero")
    private Integer actaNumero;
    @Size(max = 128)
    @Column(name = "lugar")
    private String lugar;
    @Column(name = "fecha_reunion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaReunion;
    @Column(name = "fecha_cumplimiento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCumplimiento;
    @Size(max = 128)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Size(max = 16)
    @Column(name = "terminal_crea")
    private String terminalCrea;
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
    @OneToMany(mappedBy = "gpActaAceptacionId", fetch = FetchType.LAZY)
    private List<GpSolicitudes> gpSolicitudesList;
    @JoinColumn(name = "gn_usuarios_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GnUsuarios gnUsuariosId;
    @JoinColumn(name = "gp_sprints_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GpSprints gpSprintsId;
    @JoinColumn(name = "int_personas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntPersonas intPersonasId;

    public GpActaAceptacion() {
    }

    public GpActaAceptacion(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public Integer getActaNumero() {
        return actaNumero;
    }

    public void setActaNumero(Integer actaNumero) {
        this.actaNumero = actaNumero;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public Date getFechaReunion() {
        return fechaReunion;
    }

    public void setFechaReunion(Date fechaReunion) {
        this.fechaReunion = fechaReunion;
    }

    public Date getFechaCumplimiento() {
        return fechaCumplimiento;
    }

    public void setFechaCumplimiento(Date fechaCumplimiento) {
        this.fechaCumplimiento = fechaCumplimiento;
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
    public List<GpSolicitudes> getGpSolicitudesList() {
        return gpSolicitudesList;
    }

    public void setGpSolicitudesList(List<GpSolicitudes> gpSolicitudesList) {
        this.gpSolicitudesList = gpSolicitudesList;
    }

    public GnUsuarios getGnUsuariosId() {
        return gnUsuariosId;
    }

    public void setGnUsuariosId(GnUsuarios gnUsuariosId) {
        this.gnUsuariosId = gnUsuariosId;
    }

    public GpSprints getGpSprintsId() {
        return gpSprintsId;
    }

    public void setGpSprintsId(GpSprints gpSprintsId) {
        this.gpSprintsId = gpSprintsId;
    }

    public IntPersonas getIntPersonasId() {
        return intPersonasId;
    }

    public void setIntPersonasId(IntPersonas intPersonasId) {
        this.intPersonasId = intPersonasId;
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
        if (!(object instanceof GpActaAceptacion)) {
            return false;
        }
        GpActaAceptacion other = (GpActaAceptacion) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.GpActaAceptacion[ id=" + id + " ]";
    }
    
}
