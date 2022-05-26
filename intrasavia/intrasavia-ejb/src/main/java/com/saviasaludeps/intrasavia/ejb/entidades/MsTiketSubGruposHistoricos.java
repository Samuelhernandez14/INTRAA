/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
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
@Table(name = "ms_tiket_sub_grupos_historicos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MsTiketSubGruposHistoricos.findAll", query = "SELECT m FROM MsTiketSubGruposHistoricos m"),
    @NamedQuery(name = "MsTiketSubGruposHistoricos.findById", query = "SELECT m FROM MsTiketSubGruposHistoricos m WHERE m.id = :id"),
    @NamedQuery(name = "MsTiketSubGruposHistoricos.findByMaeGrupoSoporteId", query = "SELECT m FROM MsTiketSubGruposHistoricos m WHERE m.maeGrupoSoporteId = :maeGrupoSoporteId"),
    @NamedQuery(name = "MsTiketSubGruposHistoricos.findByMaeGrupoSoprteNombre", query = "SELECT m FROM MsTiketSubGruposHistoricos m WHERE m.maeGrupoSoprteNombre = :maeGrupoSoprteNombre"),
    @NamedQuery(name = "MsTiketSubGruposHistoricos.findByMaeGrupoSoporteValor", query = "SELECT m FROM MsTiketSubGruposHistoricos m WHERE m.maeGrupoSoporteValor = :maeGrupoSoporteValor"),
    @NamedQuery(name = "MsTiketSubGruposHistoricos.findByNombre", query = "SELECT m FROM MsTiketSubGruposHistoricos m WHERE m.nombre = :nombre"),
    @NamedQuery(name = "MsTiketSubGruposHistoricos.findByDescripcion", query = "SELECT m FROM MsTiketSubGruposHistoricos m WHERE m.descripcion = :descripcion"),
    @NamedQuery(name = "MsTiketSubGruposHistoricos.findByActivo", query = "SELECT m FROM MsTiketSubGruposHistoricos m WHERE m.activo = :activo"),
    @NamedQuery(name = "MsTiketSubGruposHistoricos.findByMaeTipoSolicitudId", query = "SELECT m FROM MsTiketSubGruposHistoricos m WHERE m.maeTipoSolicitudId = :maeTipoSolicitudId"),
    @NamedQuery(name = "MsTiketSubGruposHistoricos.findByMaeTipoSolicitudNombre", query = "SELECT m FROM MsTiketSubGruposHistoricos m WHERE m.maeTipoSolicitudNombre = :maeTipoSolicitudNombre"),
    @NamedQuery(name = "MsTiketSubGruposHistoricos.findByMaeTipoSolicitudValor", query = "SELECT m FROM MsTiketSubGruposHistoricos m WHERE m.maeTipoSolicitudValor = :maeTipoSolicitudValor"),
    @NamedQuery(name = "MsTiketSubGruposHistoricos.findByUsuarioCrea", query = "SELECT m FROM MsTiketSubGruposHistoricos m WHERE m.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "MsTiketSubGruposHistoricos.findByTerminalCrea", query = "SELECT m FROM MsTiketSubGruposHistoricos m WHERE m.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "MsTiketSubGruposHistoricos.findByFechaHoraCrea", query = "SELECT m FROM MsTiketSubGruposHistoricos m WHERE m.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "MsTiketSubGruposHistoricos.findByUsuarioModifica", query = "SELECT m FROM MsTiketSubGruposHistoricos m WHERE m.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "MsTiketSubGruposHistoricos.findByTerminalModifica", query = "SELECT m FROM MsTiketSubGruposHistoricos m WHERE m.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "MsTiketSubGruposHistoricos.findByFechaHoraModifica", query = "SELECT m FROM MsTiketSubGruposHistoricos m WHERE m.fechaHoraModifica = :fechaHoraModifica")})
public class MsTiketSubGruposHistoricos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "mae_grupo_soporte_id")
    private Integer maeGrupoSoporteId;
    @Size(max = 16)
    @Column(name = "mae_grupo_soprte_nombre")
    private String maeGrupoSoprteNombre;
    @Size(max = 128)
    @Column(name = "mae_grupo_soporte_valor")
    private String maeGrupoSoporteValor;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 32)
    @Column(name = "nombre")
    private String nombre;
    @Size(max = 512)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "activo")
    private boolean activo;
    @Column(name = "mae_tipo_solicitud_id")
    private Integer maeTipoSolicitudId;
    @Size(max = 16)
    @Column(name = "mae_tipo_solicitud_nombre")
    private String maeTipoSolicitudNombre;
    @Size(max = 128)
    @Column(name = "mae_tipo_solicitud_valor")
    private String maeTipoSolicitudValor;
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

    public MsTiketSubGruposHistoricos() {
    }

    public MsTiketSubGruposHistoricos(Integer id) {
        this.id = id;
    }

    public MsTiketSubGruposHistoricos(Integer id, String nombre, boolean activo, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombre = nombre;
        this.activo = activo;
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

    public Integer getMaeGrupoSoporteId() {
        return maeGrupoSoporteId;
    }

    public void setMaeGrupoSoporteId(Integer maeGrupoSoporteId) {
        this.maeGrupoSoporteId = maeGrupoSoporteId;
    }

    public String getMaeGrupoSoprteNombre() {
        return maeGrupoSoprteNombre;
    }

    public void setMaeGrupoSoprteNombre(String maeGrupoSoprteNombre) {
        this.maeGrupoSoprteNombre = maeGrupoSoprteNombre;
    }

    public String getMaeGrupoSoporteValor() {
        return maeGrupoSoporteValor;
    }

    public void setMaeGrupoSoporteValor(String maeGrupoSoporteValor) {
        this.maeGrupoSoporteValor = maeGrupoSoporteValor;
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

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Integer getMaeTipoSolicitudId() {
        return maeTipoSolicitudId;
    }

    public void setMaeTipoSolicitudId(Integer maeTipoSolicitudId) {
        this.maeTipoSolicitudId = maeTipoSolicitudId;
    }

    public String getMaeTipoSolicitudNombre() {
        return maeTipoSolicitudNombre;
    }

    public void setMaeTipoSolicitudNombre(String maeTipoSolicitudNombre) {
        this.maeTipoSolicitudNombre = maeTipoSolicitudNombre;
    }

    public String getMaeTipoSolicitudValor() {
        return maeTipoSolicitudValor;
    }

    public void setMaeTipoSolicitudValor(String maeTipoSolicitudValor) {
        this.maeTipoSolicitudValor = maeTipoSolicitudValor;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MsTiketSubGruposHistoricos)) {
            return false;
        }
        MsTiketSubGruposHistoricos other = (MsTiketSubGruposHistoricos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MsTiketSubGruposHistoricos[ id=" + id + " ]";
    }
    
}
