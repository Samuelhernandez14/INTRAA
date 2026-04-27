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
@Table(name = "daily_daily")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "DailyDaily.findAll", query = "SELECT d FROM DailyDaily d"),
    @NamedQuery(name = "DailyDaily.findById", query = "SELECT d FROM DailyDaily d WHERE d.id = :id"),
    @NamedQuery(name = "DailyDaily.findByPeriodicidad", query = "SELECT d FROM DailyDaily d WHERE d.periodicidad = :periodicidad"),
    @NamedQuery(name = "DailyDaily.findByDias", query = "SELECT d FROM DailyDaily d WHERE d.dias = :dias"),
    @NamedQuery(name = "DailyDaily.findByNombre", query = "SELECT d FROM DailyDaily d WHERE d.nombre = :nombre"),
    @NamedQuery(name = "DailyDaily.findByTipo", query = "SELECT d FROM DailyDaily d WHERE d.tipo = :tipo"),
    @NamedQuery(name = "DailyDaily.findByFechaFin", query = "SELECT d FROM DailyDaily d WHERE d.fechaFin = :fechaFin"),
    @NamedQuery(name = "DailyDaily.findByAplicaMensajeInicio", query = "SELECT d FROM DailyDaily d WHERE d.aplicaMensajeInicio = :aplicaMensajeInicio"),
    @NamedQuery(name = "DailyDaily.findByUsuarioCrea", query = "SELECT d FROM DailyDaily d WHERE d.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "DailyDaily.findByTerminalCrea", query = "SELECT d FROM DailyDaily d WHERE d.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "DailyDaily.findByFechaHoraCrea", query = "SELECT d FROM DailyDaily d WHERE d.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "DailyDaily.findByUsuarioModifica", query = "SELECT d FROM DailyDaily d WHERE d.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "DailyDaily.findByTerminalModifica", query = "SELECT d FROM DailyDaily d WHERE d.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "DailyDaily.findByFechaHoraModifica", query = "SELECT d FROM DailyDaily d WHERE d.fechaHoraModifica = :fechaHoraModifica")})
public class DailyDaily implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(max = 45)
    @Column(name = "periodicidad")
    private String periodicidad;
    @Size(max = 8)
    @Column(name = "dias")
    private String dias;
    @Size(max = 128)
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "tipo")
    private Integer tipo;
    @Column(name = "fecha_fin")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaFin;
    @Column(name = "aplica_mensaje_inicio")
    private Boolean aplicaMensajeInicio;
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
    @JoinColumn(name = "int_areas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntAreas intAreasId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "dailyDailyId", fetch = FetchType.LAZY)
    private List<DailyDias> dailyDiasList;

    public DailyDaily() {
    }

    public DailyDaily(Integer id) {
        this.id = id;
    }

    public DailyDaily(Integer id, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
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

    public String getPeriodicidad() {
        return periodicidad;
    }

    public void setPeriodicidad(String periodicidad) {
        this.periodicidad = periodicidad;
    }

    public String getDias() {
        return dias;
    }

    public void setDias(String dias) {
        this.dias = dias;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getTipo() {
        return tipo;
    }

    public void setTipo(Integer tipo) {
        this.tipo = tipo;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Boolean getAplicaMensajeInicio() {
        return aplicaMensajeInicio;
    }

    public void setAplicaMensajeInicio(Boolean aplicaMensajeInicio) {
        this.aplicaMensajeInicio = aplicaMensajeInicio;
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

    public IntAreas getIntAreasId() {
        return intAreasId;
    }

    public void setIntAreasId(IntAreas intAreasId) {
        this.intAreasId = intAreasId;
    }

    @XmlTransient
    public List<DailyDias> getDailyDiasList() {
        return dailyDiasList;
    }

    public void setDailyDiasList(List<DailyDias> dailyDiasList) {
        this.dailyDiasList = dailyDiasList;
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
        if (!(object instanceof DailyDaily)) {
            return false;
        }
        DailyDaily other = (DailyDaily) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.DailyDaily[ id=" + id + " ]";
    }

}
