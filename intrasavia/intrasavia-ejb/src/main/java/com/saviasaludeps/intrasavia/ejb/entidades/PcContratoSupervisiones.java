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
@Table(name = "pc_contrato_supervisiones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PcContratoSupervisiones.findAll", query = "SELECT p FROM PcContratoSupervisiones p"),
    @NamedQuery(name = "PcContratoSupervisiones.findById", query = "SELECT p FROM PcContratoSupervisiones p WHERE p.id = :id"),
    @NamedQuery(name = "PcContratoSupervisiones.findByPeriodo", query = "SELECT p FROM PcContratoSupervisiones p WHERE p.periodo = :periodo"),
    @NamedQuery(name = "PcContratoSupervisiones.findByDescripcion", query = "SELECT p FROM PcContratoSupervisiones p WHERE p.descripcion = :descripcion"),
    @NamedQuery(name = "PcContratoSupervisiones.findByAdjunto", query = "SELECT p FROM PcContratoSupervisiones p WHERE p.adjunto = :adjunto"),
    @NamedQuery(name = "PcContratoSupervisiones.findByUsuarioCrea", query = "SELECT p FROM PcContratoSupervisiones p WHERE p.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "PcContratoSupervisiones.findByTerminalCrea", query = "SELECT p FROM PcContratoSupervisiones p WHERE p.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "PcContratoSupervisiones.findByFechaHoraCrea", query = "SELECT p FROM PcContratoSupervisiones p WHERE p.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "PcContratoSupervisiones.findByUsuarioModifica", query = "SELECT p FROM PcContratoSupervisiones p WHERE p.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "PcContratoSupervisiones.findByTerminalModifica", query = "SELECT p FROM PcContratoSupervisiones p WHERE p.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "PcContratoSupervisiones.findByFechaHoraModifica", query = "SELECT p FROM PcContratoSupervisiones p WHERE p.fechaHoraModifica = :fechaHoraModifica")})
public class PcContratoSupervisiones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "periodo")
    @Temporal(TemporalType.DATE)
    private Date periodo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2048)
    @Column(name = "descripcion")
    private String descripcion;
    @Size(max = 256)
    @Column(name = "adjunto")
    private String adjunto;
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
    @JoinColumn(name = "personas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Personas personasId;
    @JoinColumn(name = "pc_contratos_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private PcContratos pcContratosId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "pcContratoSupervisionesId", fetch = FetchType.LAZY)
    private List<PcContratoSupervisionObligaciones> pcContratoSupervisionObligacionesList;

    public PcContratoSupervisiones() {
    }

    public PcContratoSupervisiones(Integer id) {
        this.id = id;
    }

    public PcContratoSupervisiones(Integer id, Date periodo, String descripcion, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.periodo = periodo;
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

    public Date getPeriodo() {
        return periodo;
    }

    public void setPeriodo(Date periodo) {
        this.periodo = periodo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAdjunto() {
        return adjunto;
    }

    public void setAdjunto(String adjunto) {
        this.adjunto = adjunto;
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

    public Personas getPersonasId() {
        return personasId;
    }

    public void setPersonasId(Personas personasId) {
        this.personasId = personasId;
    }

    public PcContratos getPcContratosId() {
        return pcContratosId;
    }

    public void setPcContratosId(PcContratos pcContratosId) {
        this.pcContratosId = pcContratosId;
    }

    @XmlTransient
    public List<PcContratoSupervisionObligaciones> getPcContratoSupervisionObligacionesList() {
        return pcContratoSupervisionObligacionesList;
    }

    public void setPcContratoSupervisionObligacionesList(List<PcContratoSupervisionObligaciones> pcContratoSupervisionObligacionesList) {
        this.pcContratoSupervisionObligacionesList = pcContratoSupervisionObligacionesList;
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
        if (!(object instanceof PcContratoSupervisiones)) {
            return false;
        }
        PcContratoSupervisiones other = (PcContratoSupervisiones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.PcContratoSupervisiones[ id=" + id + " ]";
    }
    
}
