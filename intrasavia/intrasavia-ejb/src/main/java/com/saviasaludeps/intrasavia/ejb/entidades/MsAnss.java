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
@Table(name = "ms_anss")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MsAnss.findAll", query = "SELECT m FROM MsAnss m"),
    @NamedQuery(name = "MsAnss.findById", query = "SELECT m FROM MsAnss m WHERE m.id = :id"),
    @NamedQuery(name = "MsAnss.findByMaeGrupoId", query = "SELECT m FROM MsAnss m WHERE m.maeGrupoId = :maeGrupoId"),
    @NamedQuery(name = "MsAnss.findByMaeGrupoCodigo", query = "SELECT m FROM MsAnss m WHERE m.maeGrupoCodigo = :maeGrupoCodigo"),
    @NamedQuery(name = "MsAnss.findByMaeGrupoValor", query = "SELECT m FROM MsAnss m WHERE m.maeGrupoValor = :maeGrupoValor"),
    @NamedQuery(name = "MsAnss.findByMaeSubGrupoId", query = "SELECT m FROM MsAnss m WHERE m.maeSubGrupoId = :maeSubGrupoId"),
    @NamedQuery(name = "MsAnss.findByMaeSubGrupoCodigo", query = "SELECT m FROM MsAnss m WHERE m.maeSubGrupoCodigo = :maeSubGrupoCodigo"),
    @NamedQuery(name = "MsAnss.findByMaeSubGrupoValor", query = "SELECT m FROM MsAnss m WHERE m.maeSubGrupoValor = :maeSubGrupoValor"),
    @NamedQuery(name = "MsAnss.findByMaeTipoTiketId", query = "SELECT m FROM MsAnss m WHERE m.maeTipoTiketId = :maeTipoTiketId"),
    @NamedQuery(name = "MsAnss.findByMaeTipoTiketCodigo", query = "SELECT m FROM MsAnss m WHERE m.maeTipoTiketCodigo = :maeTipoTiketCodigo"),
    @NamedQuery(name = "MsAnss.findByMaeTipoTiketValor", query = "SELECT m FROM MsAnss m WHERE m.maeTipoTiketValor = :maeTipoTiketValor"),
    @NamedQuery(name = "MsAnss.findByMaePrioridadId", query = "SELECT m FROM MsAnss m WHERE m.maePrioridadId = :maePrioridadId"),
    @NamedQuery(name = "MsAnss.findByMaePrioridadCodigo", query = "SELECT m FROM MsAnss m WHERE m.maePrioridadCodigo = :maePrioridadCodigo"),
    @NamedQuery(name = "MsAnss.findByMaePrioridadValor", query = "SELECT m FROM MsAnss m WHERE m.maePrioridadValor = :maePrioridadValor"),
    @NamedQuery(name = "MsAnss.findByActivo", query = "SELECT m FROM MsAnss m WHERE m.activo = :activo"),
    @NamedQuery(name = "MsAnss.findByHoras", query = "SELECT m FROM MsAnss m WHERE m.horas = :horas"),
    @NamedQuery(name = "MsAnss.findByMinutos", query = "SELECT m FROM MsAnss m WHERE m.minutos = :minutos"),
    @NamedQuery(name = "MsAnss.findByUsuarioCrea", query = "SELECT m FROM MsAnss m WHERE m.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "MsAnss.findByTerminalCrea", query = "SELECT m FROM MsAnss m WHERE m.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "MsAnss.findByFechaHoraCrea", query = "SELECT m FROM MsAnss m WHERE m.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "MsAnss.findByUsuarioModifica", query = "SELECT m FROM MsAnss m WHERE m.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "MsAnss.findByTerminalModifica", query = "SELECT m FROM MsAnss m WHERE m.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "MsAnss.findByFechaHoraModifica", query = "SELECT m FROM MsAnss m WHERE m.fechaHoraModifica = :fechaHoraModifica"),
    @NamedQuery(name = "MsAnss.findByUsuarioElimina", query = "SELECT m FROM MsAnss m WHERE m.usuarioElimina = :usuarioElimina"),
    @NamedQuery(name = "MsAnss.findByTerminalElimina", query = "SELECT m FROM MsAnss m WHERE m.terminalElimina = :terminalElimina"),
    @NamedQuery(name = "MsAnss.findByFechaHoraElimina", query = "SELECT m FROM MsAnss m WHERE m.fechaHoraElimina = :fechaHoraElimina")})
public class MsAnss implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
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
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_tipo_tiket_id")
    private int maeTipoTiketId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "mae_tipo_tiket_codigo")
    private String maeTipoTiketCodigo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "mae_tipo_tiket_valor")
    private String maeTipoTiketValor;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_prioridad_id")
    private int maePrioridadId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "mae_prioridad_codigo")
    private String maePrioridadCodigo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "mae_prioridad_valor")
    private String maePrioridadValor;
    @Basic(optional = false)
    @NotNull
    @Column(name = "activo")
    private boolean activo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "horas")
    private int horas;
    @Basic(optional = false)
    @NotNull
    @Column(name = "minutos")
    private int minutos;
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
    @Size(max = 128)
    @Column(name = "usuario_elimina")
    private String usuarioElimina;
    @Size(max = 16)
    @Column(name = "terminal_elimina")
    private String terminalElimina;
    @Column(name = "fecha_hora_elimina")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraElimina;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "msAnssId", fetch = FetchType.LAZY)
    private List<MsTiketCumplimientos> msTiketCumplimientosList;

    public MsAnss() {
    }

    public MsAnss(Integer id) {
        this.id = id;
    }

    public MsAnss(Integer id, int maeGrupoId, String maeGrupoCodigo, String maeGrupoValor, int maeSubGrupoId, String maeSubGrupoCodigo, String maeSubGrupoValor, int maeTipoTiketId, String maeTipoTiketCodigo, String maeTipoTiketValor, int maePrioridadId, String maePrioridadCodigo, String maePrioridadValor, boolean activo, int horas, int minutos, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.maeGrupoId = maeGrupoId;
        this.maeGrupoCodigo = maeGrupoCodigo;
        this.maeGrupoValor = maeGrupoValor;
        this.maeSubGrupoId = maeSubGrupoId;
        this.maeSubGrupoCodigo = maeSubGrupoCodigo;
        this.maeSubGrupoValor = maeSubGrupoValor;
        this.maeTipoTiketId = maeTipoTiketId;
        this.maeTipoTiketCodigo = maeTipoTiketCodigo;
        this.maeTipoTiketValor = maeTipoTiketValor;
        this.maePrioridadId = maePrioridadId;
        this.maePrioridadCodigo = maePrioridadCodigo;
        this.maePrioridadValor = maePrioridadValor;
        this.activo = activo;
        this.horas = horas;
        this.minutos = minutos;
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

    public int getMaeTipoTiketId() {
        return maeTipoTiketId;
    }

    public void setMaeTipoTiketId(int maeTipoTiketId) {
        this.maeTipoTiketId = maeTipoTiketId;
    }

    public String getMaeTipoTiketCodigo() {
        return maeTipoTiketCodigo;
    }

    public void setMaeTipoTiketCodigo(String maeTipoTiketCodigo) {
        this.maeTipoTiketCodigo = maeTipoTiketCodigo;
    }

    public String getMaeTipoTiketValor() {
        return maeTipoTiketValor;
    }

    public void setMaeTipoTiketValor(String maeTipoTiketValor) {
        this.maeTipoTiketValor = maeTipoTiketValor;
    }

    public int getMaePrioridadId() {
        return maePrioridadId;
    }

    public void setMaePrioridadId(int maePrioridadId) {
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

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public int getMinutos() {
        return minutos;
    }

    public void setMinutos(int minutos) {
        this.minutos = minutos;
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

    public String getUsuarioElimina() {
        return usuarioElimina;
    }

    public void setUsuarioElimina(String usuarioElimina) {
        this.usuarioElimina = usuarioElimina;
    }

    public String getTerminalElimina() {
        return terminalElimina;
    }

    public void setTerminalElimina(String terminalElimina) {
        this.terminalElimina = terminalElimina;
    }

    public Date getFechaHoraElimina() {
        return fechaHoraElimina;
    }

    public void setFechaHoraElimina(Date fechaHoraElimina) {
        this.fechaHoraElimina = fechaHoraElimina;
    }

    @XmlTransient
    public List<MsTiketCumplimientos> getMsTiketCumplimientosList() {
        return msTiketCumplimientosList;
    }

    public void setMsTiketCumplimientosList(List<MsTiketCumplimientos> msTiketCumplimientosList) {
        this.msTiketCumplimientosList = msTiketCumplimientosList;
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
        if (!(object instanceof MsAnss)) {
            return false;
        }
        MsAnss other = (MsAnss) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MsAnss[ id=" + id + " ]";
    }
    
}
