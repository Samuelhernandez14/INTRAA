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
@Table(name = "daily_dias")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "DailyDias.findAll", query = "SELECT d FROM DailyDias d"),
    @NamedQuery(name = "DailyDias.findById", query = "SELECT d FROM DailyDias d WHERE d.id = :id"),
    @NamedQuery(name = "DailyDias.findByFecha", query = "SELECT d FROM DailyDias d WHERE d.fecha = :fecha"),
    @NamedQuery(name = "DailyDias.findByMaeEstadoValor", query = "SELECT d FROM DailyDias d WHERE d.maeEstadoValor = :maeEstadoValor"),
    @NamedQuery(name = "DailyDias.findByMaeEstadoCodigo", query = "SELECT d FROM DailyDias d WHERE d.maeEstadoCodigo = :maeEstadoCodigo"),
    @NamedQuery(name = "DailyDias.findByMaeEstadoId", query = "SELECT d FROM DailyDias d WHERE d.maeEstadoId = :maeEstadoId"),
    @NamedQuery(name = "DailyDias.findByUsuarioCrea", query = "SELECT d FROM DailyDias d WHERE d.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "DailyDias.findByTerminalCrea", query = "SELECT d FROM DailyDias d WHERE d.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "DailyDias.findByFechaHoraCrea", query = "SELECT d FROM DailyDias d WHERE d.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "DailyDias.findByUsuarioModifica", query = "SELECT d FROM DailyDias d WHERE d.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "DailyDias.findByTerminalModifica", query = "SELECT d FROM DailyDias d WHERE d.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "DailyDias.findByFechaHoraModifica", query = "SELECT d FROM DailyDias d WHERE d.fechaHoraModifica = :fechaHoraModifica")})
public class DailyDias implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Size(max = 128)
    @Column(name = "mae_estado_valor")
    private String maeEstadoValor;
    @Size(max = 8)
    @Column(name = "mae_estado_codigo")
    private String maeEstadoCodigo;
    @Column(name = "mae_estado_id")
    private Integer maeEstadoId;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "dailyDiasId", fetch = FetchType.LAZY)
    private List<DailyRegistros> dailyRegistrosList;
    @JoinColumn(name = "daily_daily_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private DailyDaily dailyDailyId;
    @JoinColumn(name = "int_areas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntAreas intAreasId;

    public DailyDias() {
    }

    public DailyDias(Integer id) {
        this.id = id;
    }

    public DailyDias(Integer id, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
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

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getMaeEstadoValor() {
        return maeEstadoValor;
    }

    public void setMaeEstadoValor(String maeEstadoValor) {
        this.maeEstadoValor = maeEstadoValor;
    }

    public String getMaeEstadoCodigo() {
        return maeEstadoCodigo;
    }

    public void setMaeEstadoCodigo(String maeEstadoCodigo) {
        this.maeEstadoCodigo = maeEstadoCodigo;
    }

    public Integer getMaeEstadoId() {
        return maeEstadoId;
    }

    public void setMaeEstadoId(Integer maeEstadoId) {
        this.maeEstadoId = maeEstadoId;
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
    public List<DailyRegistros> getDailyRegistrosList() {
        return dailyRegistrosList;
    }

    public void setDailyRegistrosList(List<DailyRegistros> dailyRegistrosList) {
        this.dailyRegistrosList = dailyRegistrosList;
    }

    public DailyDaily getDailyDailyId() {
        return dailyDailyId;
    }

    public void setDailyDailyId(DailyDaily dailyDailyId) {
        this.dailyDailyId = dailyDailyId;
    }

    public IntAreas getIntAreasId() {
        return intAreasId;
    }

    public void setIntAreasId(IntAreas intAreasId) {
        this.intAreasId = intAreasId;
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
        if (!(object instanceof DailyDias)) {
            return false;
        }
        DailyDias other = (DailyDias) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.DailyDias[ id=" + id + " ]";
    }
    
}
