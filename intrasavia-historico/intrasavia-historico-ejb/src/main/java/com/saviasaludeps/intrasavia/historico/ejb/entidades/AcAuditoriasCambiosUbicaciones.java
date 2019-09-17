/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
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
 * @author Fabian Coronel
 */
@Entity
@Table(name = "ac_auditorias_cambios_ubicaciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AcAuditoriasCambiosUbicaciones.findAll", query = "SELECT a FROM AcAuditoriasCambiosUbicaciones a"),
    @NamedQuery(name = "AcAuditoriasCambiosUbicaciones.findByIdCambioUbicacion", query = "SELECT a FROM AcAuditoriasCambiosUbicaciones a WHERE a.idCambioUbicacion = :idCambioUbicacion"),
    @NamedQuery(name = "AcAuditoriasCambiosUbicaciones.findByConsecutivoCambioUbicacion", query = "SELECT a FROM AcAuditoriasCambiosUbicaciones a WHERE a.consecutivoCambioUbicacion = :consecutivoCambioUbicacion"),
    @NamedQuery(name = "AcAuditoriasCambiosUbicaciones.findByNumAuditoria", query = "SELECT a FROM AcAuditoriasCambiosUbicaciones a WHERE a.numAuditoria = :numAuditoria"),
    @NamedQuery(name = "AcAuditoriasCambiosUbicaciones.findByUbicacionAnterior", query = "SELECT a FROM AcAuditoriasCambiosUbicaciones a WHERE a.ubicacionAnterior = :ubicacionAnterior"),
    @NamedQuery(name = "AcAuditoriasCambiosUbicaciones.findByCamaAnterior", query = "SELECT a FROM AcAuditoriasCambiosUbicaciones a WHERE a.camaAnterior = :camaAnterior"),
    @NamedQuery(name = "AcAuditoriasCambiosUbicaciones.findByUbicacionNueva", query = "SELECT a FROM AcAuditoriasCambiosUbicaciones a WHERE a.ubicacionNueva = :ubicacionNueva"),
    @NamedQuery(name = "AcAuditoriasCambiosUbicaciones.findByCamaNueva", query = "SELECT a FROM AcAuditoriasCambiosUbicaciones a WHERE a.camaNueva = :camaNueva"),
    @NamedQuery(name = "AcAuditoriasCambiosUbicaciones.findByFecCambioUbicacion", query = "SELECT a FROM AcAuditoriasCambiosUbicaciones a WHERE a.fecCambioUbicacion = :fecCambioUbicacion"),
    @NamedQuery(name = "AcAuditoriasCambiosUbicaciones.findByUsuarioRealizaCambioUbicacion", query = "SELECT a FROM AcAuditoriasCambiosUbicaciones a WHERE a.usuarioRealizaCambioUbicacion = :usuarioRealizaCambioUbicacion"),
    @NamedQuery(name = "AcAuditoriasCambiosUbicaciones.findByFecProcesoUbicacion", query = "SELECT a FROM AcAuditoriasCambiosUbicaciones a WHERE a.fecProcesoUbicacion = :fecProcesoUbicacion")})
public class AcAuditoriasCambiosUbicaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_cambio_ubicacion")
    private Integer idCambioUbicacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "consecutivo_cambio_ubicacion")
    private BigInteger consecutivoCambioUbicacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_auditoria")
    private long numAuditoria;
    @Size(max = 200)
    @Column(name = "ubicacion_anterior")
    private String ubicacionAnterior;
    @Size(max = 100)
    @Column(name = "cama_anterior")
    private String camaAnterior;
    @Size(max = 200)
    @Column(name = "ubicacion_nueva")
    private String ubicacionNueva;
    @Size(max = 100)
    @Column(name = "cama_nueva")
    private String camaNueva;
    @Column(name = "fec_cambio_ubicacion")
    @Temporal(TemporalType.DATE)
    private Date fecCambioUbicacion;
    @Size(max = 50)
    @Column(name = "usuario_realiza_cambio_ubicacion")
    private String usuarioRealizaCambioUbicacion;
    @Column(name = "fec_proceso_ubicacion")
    @Temporal(TemporalType.DATE)
    private Date fecProcesoUbicacion;
    @JoinColumn(name = "id_auditoria", referencedColumnName = "id_auditoria")
    @ManyToOne
    private AcAuditorias idAuditoria;
    @JoinColumn(name = "id_usuario_sistema", referencedColumnName = "id_usuario_sistema")
    @ManyToOne
    private MaUsuariosSistema idUsuarioSistema;

    public AcAuditoriasCambiosUbicaciones() {
    }

    public AcAuditoriasCambiosUbicaciones(Integer idCambioUbicacion) {
        this.idCambioUbicacion = idCambioUbicacion;
    }

    public AcAuditoriasCambiosUbicaciones(Integer idCambioUbicacion, BigInteger consecutivoCambioUbicacion, long numAuditoria) {
        this.idCambioUbicacion = idCambioUbicacion;
        this.consecutivoCambioUbicacion = consecutivoCambioUbicacion;
        this.numAuditoria = numAuditoria;
    }

    public Integer getIdCambioUbicacion() {
        return idCambioUbicacion;
    }

    public void setIdCambioUbicacion(Integer idCambioUbicacion) {
        this.idCambioUbicacion = idCambioUbicacion;
    }

    public BigInteger getConsecutivoCambioUbicacion() {
        return consecutivoCambioUbicacion;
    }

    public void setConsecutivoCambioUbicacion(BigInteger consecutivoCambioUbicacion) {
        this.consecutivoCambioUbicacion = consecutivoCambioUbicacion;
    }

    public long getNumAuditoria() {
        return numAuditoria;
    }

    public void setNumAuditoria(long numAuditoria) {
        this.numAuditoria = numAuditoria;
    }

    public String getUbicacionAnterior() {
        return ubicacionAnterior;
    }

    public void setUbicacionAnterior(String ubicacionAnterior) {
        this.ubicacionAnterior = ubicacionAnterior;
    }

    public String getCamaAnterior() {
        return camaAnterior;
    }

    public void setCamaAnterior(String camaAnterior) {
        this.camaAnterior = camaAnterior;
    }

    public String getUbicacionNueva() {
        return ubicacionNueva;
    }

    public void setUbicacionNueva(String ubicacionNueva) {
        this.ubicacionNueva = ubicacionNueva;
    }

    public String getCamaNueva() {
        return camaNueva;
    }

    public void setCamaNueva(String camaNueva) {
        this.camaNueva = camaNueva;
    }

    public Date getFecCambioUbicacion() {
        return fecCambioUbicacion;
    }

    public void setFecCambioUbicacion(Date fecCambioUbicacion) {
        this.fecCambioUbicacion = fecCambioUbicacion;
    }

    public String getUsuarioRealizaCambioUbicacion() {
        return usuarioRealizaCambioUbicacion;
    }

    public void setUsuarioRealizaCambioUbicacion(String usuarioRealizaCambioUbicacion) {
        this.usuarioRealizaCambioUbicacion = usuarioRealizaCambioUbicacion;
    }

    public Date getFecProcesoUbicacion() {
        return fecProcesoUbicacion;
    }

    public void setFecProcesoUbicacion(Date fecProcesoUbicacion) {
        this.fecProcesoUbicacion = fecProcesoUbicacion;
    }

    public AcAuditorias getIdAuditoria() {
        return idAuditoria;
    }

    public void setIdAuditoria(AcAuditorias idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    public MaUsuariosSistema getIdUsuarioSistema() {
        return idUsuarioSistema;
    }

    public void setIdUsuarioSistema(MaUsuariosSistema idUsuarioSistema) {
        this.idUsuarioSistema = idUsuarioSistema;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCambioUbicacion != null ? idCambioUbicacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AcAuditoriasCambiosUbicaciones)) {
            return false;
        }
        AcAuditoriasCambiosUbicaciones other = (AcAuditoriasCambiosUbicaciones) object;
        if ((this.idCambioUbicacion == null && other.idCambioUbicacion != null) || (this.idCambioUbicacion != null && !this.idCambioUbicacion.equals(other.idCambioUbicacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AcAuditoriasCambiosUbicaciones[ idCambioUbicacion=" + idCambioUbicacion + " ]";
    }
    
}
