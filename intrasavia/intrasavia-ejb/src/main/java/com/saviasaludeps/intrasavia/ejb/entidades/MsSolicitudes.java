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
@Table(name = "ms_solicitudes")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MsSolicitudes.findAll", query = "SELECT m FROM MsSolicitudes m"),
    @NamedQuery(name = "MsSolicitudes.findById", query = "SELECT m FROM MsSolicitudes m WHERE m.id = :id"),
    @NamedQuery(name = "MsSolicitudes.findByCorreoElectronico", query = "SELECT m FROM MsSolicitudes m WHERE m.correoElectronico = :correoElectronico"),
    @NamedQuery(name = "MsSolicitudes.findByNombre", query = "SELECT m FROM MsSolicitudes m WHERE m.nombre = :nombre"),
    @NamedQuery(name = "MsSolicitudes.findByDescripcion", query = "SELECT m FROM MsSolicitudes m WHERE m.descripcion = :descripcion"),
    @NamedQuery(name = "MsSolicitudes.findByMaeEstadoId", query = "SELECT m FROM MsSolicitudes m WHERE m.maeEstadoId = :maeEstadoId"),
    @NamedQuery(name = "MsSolicitudes.findByMaeEstadoCodigo", query = "SELECT m FROM MsSolicitudes m WHERE m.maeEstadoCodigo = :maeEstadoCodigo"),
    @NamedQuery(name = "MsSolicitudes.findByMaeEstadoValor", query = "SELECT m FROM MsSolicitudes m WHERE m.maeEstadoValor = :maeEstadoValor"),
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
    @Size(min = 1, max = 128)
    @Column(name = "correo_electronico")
    private String correoElectronico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 4096)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_estado_id")
    private int maeEstadoId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "mae_estado_codigo")
    private String maeEstadoCodigo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "mae_estado_valor")
    private String maeEstadoValor;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "msSolicitudesId", fetch = FetchType.LAZY)
    private List<MsTikets> msTiketsList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "msSolicitudesId", fetch = FetchType.LAZY)
    private List<MsHistoricos> msHistoricosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "msSolicitudesId", fetch = FetchType.LAZY)
    private List<MsGestiones> msGestionesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "msSolicitudesId", fetch = FetchType.LAZY)
    private List<MsAdjuntos> msAdjuntosList;
    @JoinColumn(name = "gn_usuarios_id_responsable", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GnUsuarios gnUsuariosIdResponsable;
    @JoinColumn(name = "int_personas_id_solicita", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntPersonas intPersonasIdSolicita;
    @JoinColumn(name = "ms_categorias_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private MsCategorias msCategoriasId;
    @JoinColumn(name = "ms_servicios_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private MsServicios msServiciosId;

    public MsSolicitudes() {
    }

    public MsSolicitudes(Integer id) {
        this.id = id;
    }

    public MsSolicitudes(Integer id, String correoElectronico, String nombre, String descripcion, int maeEstadoId, String maeEstadoCodigo, String maeEstadoValor, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.correoElectronico = correoElectronico;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.maeEstadoId = maeEstadoId;
        this.maeEstadoCodigo = maeEstadoCodigo;
        this.maeEstadoValor = maeEstadoValor;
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

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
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

    public int getMaeEstadoId() {
        return maeEstadoId;
    }

    public void setMaeEstadoId(int maeEstadoId) {
        this.maeEstadoId = maeEstadoId;
    }

    public String getMaeEstadoCodigo() {
        return maeEstadoCodigo;
    }

    public void setMaeEstadoCodigo(String maeEstadoCodigo) {
        this.maeEstadoCodigo = maeEstadoCodigo;
    }

    public String getMaeEstadoValor() {
        return maeEstadoValor;
    }

    public void setMaeEstadoValor(String maeEstadoValor) {
        this.maeEstadoValor = maeEstadoValor;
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
    public List<MsTikets> getMsTiketsList() {
        return msTiketsList;
    }

    public void setMsTiketsList(List<MsTikets> msTiketsList) {
        this.msTiketsList = msTiketsList;
    }

    @XmlTransient
    public List<MsHistoricos> getMsHistoricosList() {
        return msHistoricosList;
    }

    public void setMsHistoricosList(List<MsHistoricos> msHistoricosList) {
        this.msHistoricosList = msHistoricosList;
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

    public GnUsuarios getGnUsuariosIdResponsable() {
        return gnUsuariosIdResponsable;
    }

    public void setGnUsuariosIdResponsable(GnUsuarios gnUsuariosIdResponsable) {
        this.gnUsuariosIdResponsable = gnUsuariosIdResponsable;
    }

    public IntPersonas getIntPersonasIdSolicita() {
        return intPersonasIdSolicita;
    }

    public void setIntPersonasIdSolicita(IntPersonas intPersonasIdSolicita) {
        this.intPersonasIdSolicita = intPersonasIdSolicita;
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
