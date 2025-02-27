/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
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
@Table(name = "tu_ma_tipos_seguimiento_tutelas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TuMaTiposSeguimientoTutelas.findAll", query = "SELECT t FROM TuMaTiposSeguimientoTutelas t"),
    @NamedQuery(name = "TuMaTiposSeguimientoTutelas.findById", query = "SELECT t FROM TuMaTiposSeguimientoTutelas t WHERE t.id = :id"),
    @NamedQuery(name = "TuMaTiposSeguimientoTutelas.findByIdMaTipoSeguimientoTutela", query = "SELECT t FROM TuMaTiposSeguimientoTutelas t WHERE t.idMaTipoSeguimientoTutela = :idMaTipoSeguimientoTutela"),
    @NamedQuery(name = "TuMaTiposSeguimientoTutelas.findByNombre", query = "SELECT t FROM TuMaTiposSeguimientoTutelas t WHERE t.nombre = :nombre"),
    @NamedQuery(name = "TuMaTiposSeguimientoTutelas.findByActivo", query = "SELECT t FROM TuMaTiposSeguimientoTutelas t WHERE t.activo = :activo"),
    @NamedQuery(name = "TuMaTiposSeguimientoTutelas.findByRequiereEnvioNotificacion", query = "SELECT t FROM TuMaTiposSeguimientoTutelas t WHERE t.requiereEnvioNotificacion = :requiereEnvioNotificacion"),
    @NamedQuery(name = "TuMaTiposSeguimientoTutelas.findByIdProcesoAsociado", query = "SELECT t FROM TuMaTiposSeguimientoTutelas t WHERE t.idProcesoAsociado = :idProcesoAsociado"),
    @NamedQuery(name = "TuMaTiposSeguimientoTutelas.findByUsuarioCrea", query = "SELECT t FROM TuMaTiposSeguimientoTutelas t WHERE t.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "TuMaTiposSeguimientoTutelas.findByTerminalCrea", query = "SELECT t FROM TuMaTiposSeguimientoTutelas t WHERE t.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "TuMaTiposSeguimientoTutelas.findByFechaHoraCrea", query = "SELECT t FROM TuMaTiposSeguimientoTutelas t WHERE t.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "TuMaTiposSeguimientoTutelas.findByUsuarioModifica", query = "SELECT t FROM TuMaTiposSeguimientoTutelas t WHERE t.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "TuMaTiposSeguimientoTutelas.findByTerminalModifica", query = "SELECT t FROM TuMaTiposSeguimientoTutelas t WHERE t.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "TuMaTiposSeguimientoTutelas.findByFechaHoraModifica", query = "SELECT t FROM TuMaTiposSeguimientoTutelas t WHERE t.fechaHoraModifica = :fechaHoraModifica")})
public class TuMaTiposSeguimientoTutelas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_ma_tipo_seguimiento_tutela")
    private int idMaTipoSeguimientoTutela;
    @Size(max = 32)
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "activo")
    private Boolean activo;
    @Column(name = "requiere_envio_notificacion")
    private Boolean requiereEnvioNotificacion;
    @Column(name = "id_proceso_asociado")
    private Integer idProcesoAsociado;
    @Size(max = 100)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Size(max = 100)
    @Column(name = "terminal_crea")
    private String terminalCrea;
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @Size(max = 100)
    @Column(name = "usuario_modifica")
    private String usuarioModifica;
    @Size(max = 100)
    @Column(name = "terminal_modifica")
    private String terminalModifica;
    @Column(name = "fecha_hora_modifica")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraModifica;

    public TuMaTiposSeguimientoTutelas() {
    }

    public TuMaTiposSeguimientoTutelas(Integer id) {
        this.id = id;
    }

    public TuMaTiposSeguimientoTutelas(Integer id, int idMaTipoSeguimientoTutela) {
        this.id = id;
        this.idMaTipoSeguimientoTutela = idMaTipoSeguimientoTutela;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getIdMaTipoSeguimientoTutela() {
        return idMaTipoSeguimientoTutela;
    }

    public void setIdMaTipoSeguimientoTutela(int idMaTipoSeguimientoTutela) {
        this.idMaTipoSeguimientoTutela = idMaTipoSeguimientoTutela;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Boolean getRequiereEnvioNotificacion() {
        return requiereEnvioNotificacion;
    }

    public void setRequiereEnvioNotificacion(Boolean requiereEnvioNotificacion) {
        this.requiereEnvioNotificacion = requiereEnvioNotificacion;
    }

    public Integer getIdProcesoAsociado() {
        return idProcesoAsociado;
    }

    public void setIdProcesoAsociado(Integer idProcesoAsociado) {
        this.idProcesoAsociado = idProcesoAsociado;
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
        if (!(object instanceof TuMaTiposSeguimientoTutelas)) {
            return false;
        }
        TuMaTiposSeguimientoTutelas other = (TuMaTiposSeguimientoTutelas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.TuMaTiposSeguimientoTutelas[ id=" + id + " ]";
    }
    
}
