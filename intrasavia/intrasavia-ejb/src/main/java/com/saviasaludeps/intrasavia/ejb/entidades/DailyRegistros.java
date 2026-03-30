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
 * @author ccmartinez
 */
@Entity
@Table(name = "daily_registros")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "DailyRegistros.findAll", query = "SELECT d FROM DailyRegistros d"),
    @NamedQuery(name = "DailyRegistros.findById", query = "SELECT d FROM DailyRegistros d WHERE d.id = :id"),
    @NamedQuery(name = "DailyRegistros.findByTipo", query = "SELECT d FROM DailyRegistros d WHERE d.tipo = :tipo"),
    @NamedQuery(name = "DailyRegistros.findByImpedimento", query = "SELECT d FROM DailyRegistros d WHERE d.impedimento = :impedimento"),
    @NamedQuery(name = "DailyRegistros.findByUsuarioCrea", query = "SELECT d FROM DailyRegistros d WHERE d.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "DailyRegistros.findByTerminalCrea", query = "SELECT d FROM DailyRegistros d WHERE d.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "DailyRegistros.findByFechaHoraCrea", query = "SELECT d FROM DailyRegistros d WHERE d.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "DailyRegistros.findByUsuarioModifica", query = "SELECT d FROM DailyRegistros d WHERE d.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "DailyRegistros.findByTerminalModifica", query = "SELECT d FROM DailyRegistros d WHERE d.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "DailyRegistros.findByFechaHoraModifica", query = "SELECT d FROM DailyRegistros d WHERE d.fechaHoraModifica = :fechaHoraModifica"),
    @NamedQuery(name = "DailyRegistros.findByDescripcion", query = "SELECT d FROM DailyRegistros d WHERE d.descripcion = :descripcion")})
public class DailyRegistros implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "tipo")
    private Integer tipo;
    @Size(max = 256)
    @Column(name = "impedimento")
    private String impedimento;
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
    @Size(max = 2048)
    @Column(name = "descripcion")
    private String descripcion;
    @JoinColumn(name = "daily_dias_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private DailyDias dailyDiasId;
    @JoinColumn(name = "daily_tareas_id_hace", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private DailyTareas dailyTareasIdHace;
    @JoinColumn(name = "daily_tareas_id_hice", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private DailyTareas dailyTareasIdHice;
    @JoinColumn(name = "gn_usuarios_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GnUsuarios gnUsuariosId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "dailyRegistrosId", fetch = FetchType.LAZY)
    private List<DailyTareasHistorico> dailyTareasHistoricoList;

    public DailyRegistros() {
    }

    public DailyRegistros(Integer id) {
        this.id = id;
    }

    public DailyRegistros(Integer id, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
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

    public Integer getTipo() {
        return tipo;
    }

    public void setTipo(Integer tipo) {
        this.tipo = tipo;
    }

    public String getImpedimento() {
        return impedimento;
    }

    public void setImpedimento(String impedimento) {
        this.impedimento = impedimento;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public DailyDias getDailyDiasId() {
        return dailyDiasId;
    }

    public void setDailyDiasId(DailyDias dailyDiasId) {
        this.dailyDiasId = dailyDiasId;
    }

    public DailyTareas getDailyTareasIdHace() {
        return dailyTareasIdHace;
    }

    public void setDailyTareasIdHace(DailyTareas dailyTareasIdHace) {
        this.dailyTareasIdHace = dailyTareasIdHace;
    }

    public DailyTareas getDailyTareasIdHice() {
        return dailyTareasIdHice;
    }

    public void setDailyTareasIdHice(DailyTareas dailyTareasIdHice) {
        this.dailyTareasIdHice = dailyTareasIdHice;
    }

    public GnUsuarios getGnUsuariosId() {
        return gnUsuariosId;
    }

    public void setGnUsuariosId(GnUsuarios gnUsuariosId) {
        this.gnUsuariosId = gnUsuariosId;
    }

    @XmlTransient
    public List<DailyTareasHistorico> getDailyTareasHistoricoList() {
        return dailyTareasHistoricoList;
    }

    public void setDailyTareasHistoricoList(List<DailyTareasHistorico> dailyTareasHistoricoList) {
        this.dailyTareasHistoricoList = dailyTareasHistoricoList;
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
        if (!(object instanceof DailyRegistros)) {
            return false;
        }
        DailyRegistros other = (DailyRegistros) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.DailyRegistros[ id=" + id + " ]";
    }
    
}
