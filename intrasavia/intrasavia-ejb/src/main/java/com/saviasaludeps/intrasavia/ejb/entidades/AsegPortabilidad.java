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
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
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
 * @author jyperez
 */
@Entity
@Table(name = "aseg_portabilidad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AsegPortabilidad.findAll", query = "SELECT a FROM AsegPortabilidad a"),
    @NamedQuery(name = "AsegPortabilidad.findById", query = "SELECT a FROM AsegPortabilidad a WHERE a.id = :id"),
    @NamedQuery(name = "AsegPortabilidad.findByPeriodoInicial", query = "SELECT a FROM AsegPortabilidad a WHERE a.periodoInicial = :periodoInicial"),
    @NamedQuery(name = "AsegPortabilidad.findByPeriodoFinal", query = "SELECT a FROM AsegPortabilidad a WHERE a.periodoFinal = :periodoFinal"),
    @NamedQuery(name = "AsegPortabilidad.findByOrigenSolicitud", query = "SELECT a FROM AsegPortabilidad a WHERE a.origenSolicitud = :origenSolicitud"),
    @NamedQuery(name = "AsegPortabilidad.findByTipoPortabilidad", query = "SELECT a FROM AsegPortabilidad a WHERE a.tipoPortabilidad = :tipoPortabilidad"),
    @NamedQuery(name = "AsegPortabilidad.findByEstadoPortabilidad", query = "SELECT a FROM AsegPortabilidad a WHERE a.estadoPortabilidad = :estadoPortabilidad"),
    @NamedQuery(name = "AsegPortabilidad.findByDireccion", query = "SELECT a FROM AsegPortabilidad a WHERE a.direccion = :direccion"),
    @NamedQuery(name = "AsegPortabilidad.findByTelefonoContacto", query = "SELECT a FROM AsegPortabilidad a WHERE a.telefonoContacto = :telefonoContacto"),
    @NamedQuery(name = "AsegPortabilidad.findByTelefonoContacto2", query = "SELECT a FROM AsegPortabilidad a WHERE a.telefonoContacto2 = :telefonoContacto2"),
    @NamedQuery(name = "AsegPortabilidad.findByFechaSolicitudCancelacion", query = "SELECT a FROM AsegPortabilidad a WHERE a.fechaSolicitudCancelacion = :fechaSolicitudCancelacion"),
    @NamedQuery(name = "AsegPortabilidad.findByFechaCancelacion", query = "SELECT a FROM AsegPortabilidad a WHERE a.fechaCancelacion = :fechaCancelacion"),
    @NamedQuery(name = "AsegPortabilidad.findByUsuarioCancela", query = "SELECT a FROM AsegPortabilidad a WHERE a.usuarioCancela = :usuarioCancela"),
    @NamedQuery(name = "AsegPortabilidad.findByUsuarioCrea", query = "SELECT a FROM AsegPortabilidad a WHERE a.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "AsegPortabilidad.findByFechaHoraCrea", query = "SELECT a FROM AsegPortabilidad a WHERE a.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "AsegPortabilidad.findByTerminalCrea", query = "SELECT a FROM AsegPortabilidad a WHERE a.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "AsegPortabilidad.findByUsuarioModifica", query = "SELECT a FROM AsegPortabilidad a WHERE a.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "AsegPortabilidad.findByFechaHoraModifica", query = "SELECT a FROM AsegPortabilidad a WHERE a.fechaHoraModifica = :fechaHoraModifica"),
    @NamedQuery(name = "AsegPortabilidad.findByTerminalModifica", query = "SELECT a FROM AsegPortabilidad a WHERE a.terminalModifica = :terminalModifica")})
public class AsegPortabilidad implements Serializable {

    @JoinColumn(name = "cnt_prestador_sedes_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private CntPrestadorSedes cntPrestadorSedesId;

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "periodo_inicial")
    @Temporal(TemporalType.DATE)
    private Date periodoInicial;
    @Basic(optional = false)
    @NotNull
    @Column(name = "periodo_final")
    @Temporal(TemporalType.DATE)
    private Date periodoFinal;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "origen_solicitud")
    private String origenSolicitud;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "tipo_portabilidad")
    private String tipoPortabilidad;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "estado_portabilidad")
    private String estadoPortabilidad;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 256)
    @Column(name = "direccion")
    private String direccion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "telefono_contacto")
    private String telefonoContacto;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "telefono_contacto_2")
    private String telefonoContacto2;
    @Lob
    @Size(max = 65535)
    @Column(name = "observacion_usuario")
    private String observacionUsuario;
    @Lob
    @Size(max = 65535)
    @Column(name = "observacion_aseguramiento")
    private String observacionAseguramiento;
    @Column(name = "fecha_solicitud_cancelacion")
    @Temporal(TemporalType.DATE)
    private Date fechaSolicitudCancelacion;
    @Column(name = "fecha_cancelacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCancelacion;
    @Size(max = 64)
    @Column(name = "usuario_cancela")
    private String usuarioCancela;
    @Lob
    @Size(max = 65535)
    @Column(name = "observacion_cancelacion")
    private String observacionCancelacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "terminal_crea")
    private String terminalCrea;
    @Size(max = 64)
    @Column(name = "usuario_modifica")
    private String usuarioModifica;
    @Column(name = "fecha_hora_modifica")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraModifica;
    @Size(max = 64)
    @Column(name = "terminal_modifica")
    private String terminalModifica;
    @JoinColumn(name = "aseg_afiliados_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private AsegAfiliados asegAfiliadosId;
    @JoinColumn(name = "prestador_sedes_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private PrestadorSedes prestadorSedesId;
    @JoinColumn(name = "ubicaciones_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Ubicaciones ubicacionesId;

    public AsegPortabilidad() {
    }

    public AsegPortabilidad(Integer id) {
        this.id = id;
    }

    public AsegPortabilidad(Integer id, Date periodoInicial, Date periodoFinal, String origenSolicitud, String tipoPortabilidad, String estadoPortabilidad, String direccion, String telefonoContacto, String telefonoContacto2, String usuarioCrea, Date fechaHoraCrea, String terminalCrea) {
        this.id = id;
        this.periodoInicial = periodoInicial;
        this.periodoFinal = periodoFinal;
        this.origenSolicitud = origenSolicitud;
        this.tipoPortabilidad = tipoPortabilidad;
        this.estadoPortabilidad = estadoPortabilidad;
        this.direccion = direccion;
        this.telefonoContacto = telefonoContacto;
        this.telefonoContacto2 = telefonoContacto2;
        this.usuarioCrea = usuarioCrea;
        this.fechaHoraCrea = fechaHoraCrea;
        this.terminalCrea = terminalCrea;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getPeriodoInicial() {
        return periodoInicial;
    }

    public void setPeriodoInicial(Date periodoInicial) {
        this.periodoInicial = periodoInicial;
    }

    public Date getPeriodoFinal() {
        return periodoFinal;
    }

    public void setPeriodoFinal(Date periodoFinal) {
        this.periodoFinal = periodoFinal;
    }

    public String getOrigenSolicitud() {
        return origenSolicitud;
    }

    public void setOrigenSolicitud(String origenSolicitud) {
        this.origenSolicitud = origenSolicitud;
    }

    public String getTipoPortabilidad() {
        return tipoPortabilidad;
    }

    public void setTipoPortabilidad(String tipoPortabilidad) {
        this.tipoPortabilidad = tipoPortabilidad;
    }

    public String getEstadoPortabilidad() {
        return estadoPortabilidad;
    }

    public void setEstadoPortabilidad(String estadoPortabilidad) {
        this.estadoPortabilidad = estadoPortabilidad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    public String getTelefonoContacto2() {
        return telefonoContacto2;
    }

    public void setTelefonoContacto2(String telefonoContacto2) {
        this.telefonoContacto2 = telefonoContacto2;
    }

    public String getObservacionUsuario() {
        return observacionUsuario;
    }

    public void setObservacionUsuario(String observacionUsuario) {
        this.observacionUsuario = observacionUsuario;
    }

    public String getObservacionAseguramiento() {
        return observacionAseguramiento;
    }

    public void setObservacionAseguramiento(String observacionAseguramiento) {
        this.observacionAseguramiento = observacionAseguramiento;
    }

    public Date getFechaSolicitudCancelacion() {
        return fechaSolicitudCancelacion;
    }

    public void setFechaSolicitudCancelacion(Date fechaSolicitudCancelacion) {
        this.fechaSolicitudCancelacion = fechaSolicitudCancelacion;
    }

    public Date getFechaCancelacion() {
        return fechaCancelacion;
    }

    public void setFechaCancelacion(Date fechaCancelacion) {
        this.fechaCancelacion = fechaCancelacion;
    }

    public String getUsuarioCancela() {
        return usuarioCancela;
    }

    public void setUsuarioCancela(String usuarioCancela) {
        this.usuarioCancela = usuarioCancela;
    }

    public String getObservacionCancelacion() {
        return observacionCancelacion;
    }

    public void setObservacionCancelacion(String observacionCancelacion) {
        this.observacionCancelacion = observacionCancelacion;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public String getTerminalCrea() {
        return terminalCrea;
    }

    public void setTerminalCrea(String terminalCrea) {
        this.terminalCrea = terminalCrea;
    }

    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    public Date getFechaHoraModifica() {
        return fechaHoraModifica;
    }

    public void setFechaHoraModifica(Date fechaHoraModifica) {
        this.fechaHoraModifica = fechaHoraModifica;
    }

    public String getTerminalModifica() {
        return terminalModifica;
    }

    public void setTerminalModifica(String terminalModifica) {
        this.terminalModifica = terminalModifica;
    }

    public AsegAfiliados getAsegAfiliadosId() {
        return asegAfiliadosId;
    }

    public void setAsegAfiliadosId(AsegAfiliados asegAfiliadosId) {
        this.asegAfiliadosId = asegAfiliadosId;
    }

    public PrestadorSedes getPrestadorSedesId() {
        return prestadorSedesId;
    }

    public void setPrestadorSedesId(PrestadorSedes prestadorSedesId) {
        this.prestadorSedesId = prestadorSedesId;
    }

    public Ubicaciones getUbicacionesId() {
        return ubicacionesId;
    }

    public void setUbicacionesId(Ubicaciones ubicacionesId) {
        this.ubicacionesId = ubicacionesId;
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
        if (!(object instanceof AsegPortabilidad)) {
            return false;
        }
        AsegPortabilidad other = (AsegPortabilidad) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.AsegPortabilidad[ id=" + id + " ]";
    }

    public CntPrestadorSedes getCntPrestadorSedesId() {
        return cntPrestadorSedesId;
    }

    public void setCntPrestadorSedesId(CntPrestadorSedes cntPrestadorSedesId) {
        this.cntPrestadorSedesId = cntPrestadorSedesId;
    }
    
}
