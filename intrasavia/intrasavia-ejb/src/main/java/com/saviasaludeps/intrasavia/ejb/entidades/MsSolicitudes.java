/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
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
@Table(name = "ms_solicitudes")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MsSolicitudes.findAll", query = "SELECT m FROM MsSolicitudes m"),
    @NamedQuery(name = "MsSolicitudes.findById", query = "SELECT m FROM MsSolicitudes m WHERE m.id = :id"),
    @NamedQuery(name = "MsSolicitudes.findByMaeTipoSolicitudId", query = "SELECT m FROM MsSolicitudes m WHERE m.maeTipoSolicitudId = :maeTipoSolicitudId"),
    @NamedQuery(name = "MsSolicitudes.findByMaeTipoSolicitudNombre", query = "SELECT m FROM MsSolicitudes m WHERE m.maeTipoSolicitudNombre = :maeTipoSolicitudNombre"),
    @NamedQuery(name = "MsSolicitudes.findByMaeTipoSolicitudValor", query = "SELECT m FROM MsSolicitudes m WHERE m.maeTipoSolicitudValor = :maeTipoSolicitudValor"),
    @NamedQuery(name = "MsSolicitudes.findByResumen", query = "SELECT m FROM MsSolicitudes m WHERE m.resumen = :resumen"),
    @NamedQuery(name = "MsSolicitudes.findByDescripcion", query = "SELECT m FROM MsSolicitudes m WHERE m.descripcion = :descripcion"),
    @NamedQuery(name = "MsSolicitudes.findByMaeServicioId", query = "SELECT m FROM MsSolicitudes m WHERE m.maeServicioId = :maeServicioId"),
    @NamedQuery(name = "MsSolicitudes.findByMaeServicioCodigo", query = "SELECT m FROM MsSolicitudes m WHERE m.maeServicioCodigo = :maeServicioCodigo"),
    @NamedQuery(name = "MsSolicitudes.findByMaeServicioValor", query = "SELECT m FROM MsSolicitudes m WHERE m.maeServicioValor = :maeServicioValor"),
    @NamedQuery(name = "MsSolicitudes.findByUsuarioCrea", query = "SELECT m FROM MsSolicitudes m WHERE m.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "MsSolicitudes.findByTerminalCrea", query = "SELECT m FROM MsSolicitudes m WHERE m.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "MsSolicitudes.findByFechaHoraCrea", query = "SELECT m FROM MsSolicitudes m WHERE m.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "MsSolicitudes.findByUsuarioModifica", query = "SELECT m FROM MsSolicitudes m WHERE m.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "MsSolicitudes.findByTerminalModifica", query = "SELECT m FROM MsSolicitudes m WHERE m.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "MsSolicitudes.findByFechaHoraModifica", query = "SELECT m FROM MsSolicitudes m WHERE m.fechaHoraModifica = :fechaHoraModifica")})
public class MsSolicitudes implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_tipo_solicitud_id")
    private int maeTipoSolicitudId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "mae_tipo_solicitud_nombre")
    private String maeTipoSolicitudNombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "mae_tipo_solicitud_valor")
    private String maeTipoSolicitudValor;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "resumen")
    private String resumen;
    @Size(max = 2046)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_servicio_id")
    private int maeServicioId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "mae_servicio_codigo")
    private String maeServicioCodigo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "mae_servicio_valor")
    private String maeServicioValor;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "msSolicitudesId")
    private List<MsRequerimientos> msRequerimientosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "msSolicitudesId")
    private List<MsSolicitudAdjuntos> msSolicitudAdjuntosList;
    @JoinColumn(name = "gn_usuarios_id_responsable", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private GnUsuarios gnUsuariosIdResponsable;
    @JoinColumn(name = "ms_solicitantes_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private MsSolicitantes msSolicitantesId;

    public MsSolicitudes() {
    }

    public MsSolicitudes(Integer id) {
        this.id = id;
    }

    public MsSolicitudes(Integer id, int maeTipoSolicitudId, String maeTipoSolicitudNombre, String maeTipoSolicitudValor, String resumen, int maeServicioId, String maeServicioCodigo, String maeServicioValor, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.maeTipoSolicitudId = maeTipoSolicitudId;
        this.maeTipoSolicitudNombre = maeTipoSolicitudNombre;
        this.maeTipoSolicitudValor = maeTipoSolicitudValor;
        this.resumen = resumen;
        this.maeServicioId = maeServicioId;
        this.maeServicioCodigo = maeServicioCodigo;
        this.maeServicioValor = maeServicioValor;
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

    public int getMaeTipoSolicitudId() {
        return maeTipoSolicitudId;
    }

    public void setMaeTipoSolicitudId(int maeTipoSolicitudId) {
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

    public String getResumen() {
        return resumen;
    }

    public void setResumen(String resumen) {
        this.resumen = resumen;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getMaeServicioId() {
        return maeServicioId;
    }

    public void setMaeServicioId(int maeServicioId) {
        this.maeServicioId = maeServicioId;
    }

    public String getMaeServicioCodigo() {
        return maeServicioCodigo;
    }

    public void setMaeServicioCodigo(String maeServicioCodigo) {
        this.maeServicioCodigo = maeServicioCodigo;
    }

    public String getMaeServicioValor() {
        return maeServicioValor;
    }

    public void setMaeServicioValor(String maeServicioValor) {
        this.maeServicioValor = maeServicioValor;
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
    public List<MsRequerimientos> getMsRequerimientosList() {
        return msRequerimientosList;
    }

    public void setMsRequerimientosList(List<MsRequerimientos> msRequerimientosList) {
        this.msRequerimientosList = msRequerimientosList;
    }

    @XmlTransient
    public List<MsSolicitudAdjuntos> getMsSolicitudAdjuntosList() {
        return msSolicitudAdjuntosList;
    }

    public void setMsSolicitudAdjuntosList(List<MsSolicitudAdjuntos> msSolicitudAdjuntosList) {
        this.msSolicitudAdjuntosList = msSolicitudAdjuntosList;
    }

    public GnUsuarios getGnUsuariosIdResponsable() {
        return gnUsuariosIdResponsable;
    }

    public void setGnUsuariosIdResponsable(GnUsuarios gnUsuariosIdResponsable) {
        this.gnUsuariosIdResponsable = gnUsuariosIdResponsable;
    }

    public MsSolicitantes getMsSolicitantesId() {
        return msSolicitantesId;
    }

    public void setMsSolicitantesId(MsSolicitantes msSolicitantesId) {
        this.msSolicitantesId = msSolicitantesId;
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
        if (!(object instanceof MsSolicitudes)) {
            return false;
        }
        MsSolicitudes other = (MsSolicitudes) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MsSolicitudes[ id=" + id + " ]";
    }
    
}
