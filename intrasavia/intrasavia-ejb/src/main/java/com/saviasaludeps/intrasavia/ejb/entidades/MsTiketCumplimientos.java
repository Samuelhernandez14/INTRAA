/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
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
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "ms_tiket_cumplimientos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MsTiketCumplimientos.findAll", query = "SELECT m FROM MsTiketCumplimientos m"),
    @NamedQuery(name = "MsTiketCumplimientos.findById", query = "SELECT m FROM MsTiketCumplimientos m WHERE m.id = :id"),
    @NamedQuery(name = "MsTiketCumplimientos.findByFechaHoraInicio", query = "SELECT m FROM MsTiketCumplimientos m WHERE m.fechaHoraInicio = :fechaHoraInicio"),
    @NamedQuery(name = "MsTiketCumplimientos.findByFechaHoraFin", query = "SELECT m FROM MsTiketCumplimientos m WHERE m.fechaHoraFin = :fechaHoraFin"),
    @NamedQuery(name = "MsTiketCumplimientos.findByFechaHoraFinReal", query = "SELECT m FROM MsTiketCumplimientos m WHERE m.fechaHoraFinReal = :fechaHoraFinReal"),
    @NamedQuery(name = "MsTiketCumplimientos.findBySustituido", query = "SELECT m FROM MsTiketCumplimientos m WHERE m.sustituido = :sustituido"),
    @NamedQuery(name = "MsTiketCumplimientos.findByMaeGrupoId", query = "SELECT m FROM MsTiketCumplimientos m WHERE m.maeGrupoId = :maeGrupoId"),
    @NamedQuery(name = "MsTiketCumplimientos.findByMaeGrupoCodigo", query = "SELECT m FROM MsTiketCumplimientos m WHERE m.maeGrupoCodigo = :maeGrupoCodigo"),
    @NamedQuery(name = "MsTiketCumplimientos.findByMaeGrupoValor", query = "SELECT m FROM MsTiketCumplimientos m WHERE m.maeGrupoValor = :maeGrupoValor"),
    @NamedQuery(name = "MsTiketCumplimientos.findByMaeSubGrupoId", query = "SELECT m FROM MsTiketCumplimientos m WHERE m.maeSubGrupoId = :maeSubGrupoId"),
    @NamedQuery(name = "MsTiketCumplimientos.findByMaeSubGrupoCodigo", query = "SELECT m FROM MsTiketCumplimientos m WHERE m.maeSubGrupoCodigo = :maeSubGrupoCodigo"),
    @NamedQuery(name = "MsTiketCumplimientos.findByMaeSubGrupoValor", query = "SELECT m FROM MsTiketCumplimientos m WHERE m.maeSubGrupoValor = :maeSubGrupoValor"),
    @NamedQuery(name = "MsTiketCumplimientos.findByMaePrioridadId", query = "SELECT m FROM MsTiketCumplimientos m WHERE m.maePrioridadId = :maePrioridadId"),
    @NamedQuery(name = "MsTiketCumplimientos.findByMaePrioridadCodigo", query = "SELECT m FROM MsTiketCumplimientos m WHERE m.maePrioridadCodigo = :maePrioridadCodigo"),
    @NamedQuery(name = "MsTiketCumplimientos.findByMaePrioridadValor", query = "SELECT m FROM MsTiketCumplimientos m WHERE m.maePrioridadValor = :maePrioridadValor"),
    @NamedQuery(name = "MsTiketCumplimientos.findByUsuarioCrea", query = "SELECT m FROM MsTiketCumplimientos m WHERE m.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "MsTiketCumplimientos.findByTerminalCrea", query = "SELECT m FROM MsTiketCumplimientos m WHERE m.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "MsTiketCumplimientos.findByFechaHoraCrea", query = "SELECT m FROM MsTiketCumplimientos m WHERE m.fechaHoraCrea = :fechaHoraCrea")})
public class MsTiketCumplimientos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_inicio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraInicio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_fin")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraFin;
    @Column(name = "fecha_hora_fin_real")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraFinReal;
    @Basic(optional = false)
    @NotNull
    @Column(name = "sustituido")
    private boolean sustituido;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_grupo_id")
    private int maeGrupoId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "mae_grupo_codigo")
    private String maeGrupoCodigo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "mae_grupo_valor")
    private String maeGrupoValor;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_sub_grupo_id")
    private int maeSubGrupoId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "mae_sub_grupo_codigo")
    private String maeSubGrupoCodigo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "mae_sub_grupo_valor")
    private String maeSubGrupoValor;
    @Column(name = "mae_prioridad_id")
    private Integer maePrioridadId;
    @Size(max = 16)
    @Column(name = "mae_prioridad_codigo")
    private String maePrioridadCodigo;
    @Size(max = 128)
    @Column(name = "mae_prioridad_valor")
    private String maePrioridadValor;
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
    @JoinColumn(name = "ms_anss_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MsAnss msAnssId;
    @JoinColumn(name = "ms_tikets_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MsTikets msTiketsId;

    public MsTiketCumplimientos() {
    }

    public MsTiketCumplimientos(Integer id) {
        this.id = id;
    }

    public MsTiketCumplimientos(Integer id, Date fechaHoraInicio, Date fechaHoraFin, boolean sustituido, int maeGrupoId, String maeGrupoCodigo, String maeGrupoValor, int maeSubGrupoId, String maeSubGrupoCodigo, String maeSubGrupoValor, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.fechaHoraInicio = fechaHoraInicio;
        this.fechaHoraFin = fechaHoraFin;
        this.sustituido = sustituido;
        this.maeGrupoId = maeGrupoId;
        this.maeGrupoCodigo = maeGrupoCodigo;
        this.maeGrupoValor = maeGrupoValor;
        this.maeSubGrupoId = maeSubGrupoId;
        this.maeSubGrupoCodigo = maeSubGrupoCodigo;
        this.maeSubGrupoValor = maeSubGrupoValor;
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

    public Date getFechaHoraFinReal() {
        return fechaHoraFinReal;
    }

    public void setFechaHoraFinReal(Date fechaHoraFinReal) {
        this.fechaHoraFinReal = fechaHoraFinReal;
    }

    public boolean getSustituido() {
        return sustituido;
    }

    public void setSustituido(boolean sustituido) {
        this.sustituido = sustituido;
    }

    public int getMaeGrupoId() {
        return maeGrupoId;
    }

    public void setMaeGrupoId(int maeGrupoId) {
        this.maeGrupoId = maeGrupoId;
    }

    public String getMaeGrupoCodigo() {
        return maeGrupoCodigo;
    }

    public void setMaeGrupoCodigo(String maeGrupoCodigo) {
        this.maeGrupoCodigo = maeGrupoCodigo;
    }

    public String getMaeGrupoValor() {
        return maeGrupoValor;
    }

    public void setMaeGrupoValor(String maeGrupoValor) {
        this.maeGrupoValor = maeGrupoValor;
    }

    public int getMaeSubGrupoId() {
        return maeSubGrupoId;
    }

    public void setMaeSubGrupoId(int maeSubGrupoId) {
        this.maeSubGrupoId = maeSubGrupoId;
    }

    public String getMaeSubGrupoCodigo() {
        return maeSubGrupoCodigo;
    }

    public void setMaeSubGrupoCodigo(String maeSubGrupoCodigo) {
        this.maeSubGrupoCodigo = maeSubGrupoCodigo;
    }

    public String getMaeSubGrupoValor() {
        return maeSubGrupoValor;
    }

    public void setMaeSubGrupoValor(String maeSubGrupoValor) {
        this.maeSubGrupoValor = maeSubGrupoValor;
    }

    public Integer getMaePrioridadId() {
        return maePrioridadId;
    }

    public void setMaePrioridadId(Integer maePrioridadId) {
        this.maePrioridadId = maePrioridadId;
    }

    public String getMaePrioridadCodigo() {
        return maePrioridadCodigo;
    }

    public void setMaePrioridadCodigo(String maePrioridadCodigo) {
        this.maePrioridadCodigo = maePrioridadCodigo;
    }

    public String getMaePrioridadValor() {
        return maePrioridadValor;
    }

    public void setMaePrioridadValor(String maePrioridadValor) {
        this.maePrioridadValor = maePrioridadValor;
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

    public MsAnss getMsAnssId() {
        return msAnssId;
    }

    public void setMsAnssId(MsAnss msAnssId) {
        this.msAnssId = msAnssId;
    }

    public MsTikets getMsTiketsId() {
        return msTiketsId;
    }

    public void setMsTiketsId(MsTikets msTiketsId) {
        this.msTiketsId = msTiketsId;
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
        if (!(object instanceof MsTiketCumplimientos)) {
            return false;
        }
        MsTiketCumplimientos other = (MsTiketCumplimientos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MsTiketCumplimientos[ id=" + id + " ]";
    }
    
}
