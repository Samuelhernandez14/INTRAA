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
@Table(name = "ms_tikets")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MsTikets.findAll", query = "SELECT m FROM MsTikets m"),
    @NamedQuery(name = "MsTikets.findById", query = "SELECT m FROM MsTikets m WHERE m.id = :id"),
    @NamedQuery(name = "MsTikets.findByMaeGrupoId", query = "SELECT m FROM MsTikets m WHERE m.maeGrupoId = :maeGrupoId"),
    @NamedQuery(name = "MsTikets.findByMaeGrupoCodigo", query = "SELECT m FROM MsTikets m WHERE m.maeGrupoCodigo = :maeGrupoCodigo"),
    @NamedQuery(name = "MsTikets.findByMaeGrupoValor", query = "SELECT m FROM MsTikets m WHERE m.maeGrupoValor = :maeGrupoValor"),
    @NamedQuery(name = "MsTikets.findByMaeSubGrupoId", query = "SELECT m FROM MsTikets m WHERE m.maeSubGrupoId = :maeSubGrupoId"),
    @NamedQuery(name = "MsTikets.findByMaeSubGrupoCodigo", query = "SELECT m FROM MsTikets m WHERE m.maeSubGrupoCodigo = :maeSubGrupoCodigo"),
    @NamedQuery(name = "MsTikets.findByMaeSubGrupoValor", query = "SELECT m FROM MsTikets m WHERE m.maeSubGrupoValor = :maeSubGrupoValor"),
    @NamedQuery(name = "MsTikets.findByMaeTipoTiketId", query = "SELECT m FROM MsTikets m WHERE m.maeTipoTiketId = :maeTipoTiketId"),
    @NamedQuery(name = "MsTikets.findByMaeTipoTiketCodigo", query = "SELECT m FROM MsTikets m WHERE m.maeTipoTiketCodigo = :maeTipoTiketCodigo"),
    @NamedQuery(name = "MsTikets.findByMaeTipoTiketValor", query = "SELECT m FROM MsTikets m WHERE m.maeTipoTiketValor = :maeTipoTiketValor"),
    @NamedQuery(name = "MsTikets.findByMaePrioridadId", query = "SELECT m FROM MsTikets m WHERE m.maePrioridadId = :maePrioridadId"),
    @NamedQuery(name = "MsTikets.findByMaePrioridadCodigo", query = "SELECT m FROM MsTikets m WHERE m.maePrioridadCodigo = :maePrioridadCodigo"),
    @NamedQuery(name = "MsTikets.findByMaePrioridadValor", query = "SELECT m FROM MsTikets m WHERE m.maePrioridadValor = :maePrioridadValor"),
    @NamedQuery(name = "MsTikets.findByUsuarioCrea", query = "SELECT m FROM MsTikets m WHERE m.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "MsTikets.findByTerminalCrea", query = "SELECT m FROM MsTikets m WHERE m.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "MsTikets.findByFechaHoraCrea", query = "SELECT m FROM MsTikets m WHERE m.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "MsTikets.findByUsuarioModifica", query = "SELECT m FROM MsTikets m WHERE m.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "MsTikets.findByTerminalModifica", query = "SELECT m FROM MsTikets m WHERE m.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "MsTikets.findByFechaHoraModifica", query = "SELECT m FROM MsTikets m WHERE m.fechaHoraModifica = :fechaHoraModifica")})
public class MsTikets implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "mae_grupo_id")
    private Integer maeGrupoId;
    @Size(max = 16)
    @Column(name = "mae_grupo_codigo")
    private String maeGrupoCodigo;
    @Size(max = 128)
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
    @JoinColumn(name = "gn_usuarios_id_responsable", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GnUsuarios gnUsuariosIdResponsable;
    @JoinColumn(name = "gn_usuarios_id_asignado", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GnUsuarios gnUsuariosIdAsignado;
    @JoinColumn(name = "ms_categorias_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MsCategorias msCategoriasId;
    @JoinColumn(name = "ms_servicios_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MsServicios msServiciosId;
    @JoinColumn(name = "ms_solicitudes_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MsSolicitudes msSolicitudesId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "msTiketsId", fetch = FetchType.LAZY)
    private List<MsHistoricos> msHistoricosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "msTiketsId", fetch = FetchType.LAZY)
    private List<MsTiketCumplimientos> msTiketCumplimientosList;
    @OneToMany(mappedBy = "msTiketsId", fetch = FetchType.LAZY)
    private List<MsGestiones> msGestionesList;
    @OneToMany(mappedBy = "msTiketsId", fetch = FetchType.LAZY)
    private List<MsAdjuntos> msAdjuntosList;

    public MsTikets() {
    }

    public MsTikets(Integer id) {
        this.id = id;
    }

    public MsTikets(Integer id, int maeSubGrupoId, String maeSubGrupoCodigo, String maeSubGrupoValor, int maeTipoTiketId, String maeTipoTiketCodigo, String maeTipoTiketValor, int maePrioridadId, String maePrioridadCodigo, String maePrioridadValor) {
        this.id = id;
        this.maeSubGrupoId = maeSubGrupoId;
        this.maeSubGrupoCodigo = maeSubGrupoCodigo;
        this.maeSubGrupoValor = maeSubGrupoValor;
        this.maeTipoTiketId = maeTipoTiketId;
        this.maeTipoTiketCodigo = maeTipoTiketCodigo;
        this.maeTipoTiketValor = maeTipoTiketValor;
        this.maePrioridadId = maePrioridadId;
        this.maePrioridadCodigo = maePrioridadCodigo;
        this.maePrioridadValor = maePrioridadValor;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getMaeGrupoId() {
        return maeGrupoId;
    }

    public void setMaeGrupoId(Integer maeGrupoId) {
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

    public GnUsuarios getGnUsuariosIdResponsable() {
        return gnUsuariosIdResponsable;
    }

    public void setGnUsuariosIdResponsable(GnUsuarios gnUsuariosIdResponsable) {
        this.gnUsuariosIdResponsable = gnUsuariosIdResponsable;
    }

    public GnUsuarios getGnUsuariosIdAsignado() {
        return gnUsuariosIdAsignado;
    }

    public void setGnUsuariosIdAsignado(GnUsuarios gnUsuariosIdAsignado) {
        this.gnUsuariosIdAsignado = gnUsuariosIdAsignado;
    }

    public MsCategorias getMsCategoriasId() {
        return msCategoriasId;
    }

    public void setMsCategoriasId(MsCategorias msCategoriasId) {
        this.msCategoriasId = msCategoriasId;
    }

    public MsServicios getMsServiciosId() {
        return msServiciosId;
    }

    public void setMsServiciosId(MsServicios msServiciosId) {
        this.msServiciosId = msServiciosId;
    }

    public MsSolicitudes getMsSolicitudesId() {
        return msSolicitudesId;
    }

    public void setMsSolicitudesId(MsSolicitudes msSolicitudesId) {
        this.msSolicitudesId = msSolicitudesId;
    }

    @XmlTransient
    public List<MsHistoricos> getMsHistoricosList() {
        return msHistoricosList;
    }

    public void setMsHistoricosList(List<MsHistoricos> msHistoricosList) {
        this.msHistoricosList = msHistoricosList;
    }

    @XmlTransient
    public List<MsTiketCumplimientos> getMsTiketCumplimientosList() {
        return msTiketCumplimientosList;
    }

    public void setMsTiketCumplimientosList(List<MsTiketCumplimientos> msTiketCumplimientosList) {
        this.msTiketCumplimientosList = msTiketCumplimientosList;
    }

    @XmlTransient
    public List<MsGestiones> getMsGestionesList() {
        return msGestionesList;
    }

    public void setMsGestionesList(List<MsGestiones> msGestionesList) {
        this.msGestionesList = msGestionesList;
    }

    @XmlTransient
    public List<MsAdjuntos> getMsAdjuntosList() {
        return msAdjuntosList;
    }

    public void setMsAdjuntosList(List<MsAdjuntos> msAdjuntosList) {
        this.msAdjuntosList = msAdjuntosList;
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
        if (!(object instanceof MsTikets)) {
            return false;
        }
        MsTikets other = (MsTikets) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MsTikets[ id=" + id + " ]";
    }
    
}
