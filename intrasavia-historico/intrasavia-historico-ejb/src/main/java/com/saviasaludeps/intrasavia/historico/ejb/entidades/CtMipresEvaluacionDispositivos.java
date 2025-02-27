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
import javax.persistence.FetchType;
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
@Table(name = "ct_mipres_evaluacion_dispositivos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CtMipresEvaluacionDispositivos.findAll", query = "SELECT c FROM CtMipresEvaluacionDispositivos c"),
    @NamedQuery(name = "CtMipresEvaluacionDispositivos.findByIdEvaluacionMipresDispositivo", query = "SELECT c FROM CtMipresEvaluacionDispositivos c WHERE c.idEvaluacionMipresDispositivo = :idEvaluacionMipresDispositivo"),
    @NamedQuery(name = "CtMipresEvaluacionDispositivos.findByIdGrupoServicio", query = "SELECT c FROM CtMipresEvaluacionDispositivos c WHERE c.idGrupoServicio = :idGrupoServicio"),
    @NamedQuery(name = "CtMipresEvaluacionDispositivos.findByNumPrescripcion", query = "SELECT c FROM CtMipresEvaluacionDispositivos c WHERE c.numPrescripcion = :numPrescripcion"),
    @NamedQuery(name = "CtMipresEvaluacionDispositivos.findByConsecutivoOrden", query = "SELECT c FROM CtMipresEvaluacionDispositivos c WHERE c.consecutivoOrden = :consecutivoOrden"),
    @NamedQuery(name = "CtMipresEvaluacionDispositivos.findByAnalisis", query = "SELECT c FROM CtMipresEvaluacionDispositivos c WHERE c.analisis = :analisis"),
    @NamedQuery(name = "CtMipresEvaluacionDispositivos.findByConceptoEvaluacion", query = "SELECT c FROM CtMipresEvaluacionDispositivos c WHERE c.conceptoEvaluacion = :conceptoEvaluacion"),
    @NamedQuery(name = "CtMipresEvaluacionDispositivos.findByCodGrupo", query = "SELECT c FROM CtMipresEvaluacionDispositivos c WHERE c.codGrupo = :codGrupo"),
    @NamedQuery(name = "CtMipresEvaluacionDispositivos.findByCodServicio", query = "SELECT c FROM CtMipresEvaluacionDispositivos c WHERE c.codServicio = :codServicio"),
    @NamedQuery(name = "CtMipresEvaluacionDispositivos.findByNumOrden", query = "SELECT c FROM CtMipresEvaluacionDispositivos c WHERE c.numOrden = :numOrden"),
    @NamedQuery(name = "CtMipresEvaluacionDispositivos.findByCanAutorizar", query = "SELECT c FROM CtMipresEvaluacionDispositivos c WHERE c.canAutorizar = :canAutorizar"),
    @NamedQuery(name = "CtMipresEvaluacionDispositivos.findByNomUsuario", query = "SELECT c FROM CtMipresEvaluacionDispositivos c WHERE c.nomUsuario = :nomUsuario"),
    @NamedQuery(name = "CtMipresEvaluacionDispositivos.findByFecEvaluacion", query = "SELECT c FROM CtMipresEvaluacionDispositivos c WHERE c.fecEvaluacion = :fecEvaluacion"),
    @NamedQuery(name = "CtMipresEvaluacionDispositivos.findByCodEvaluacion", query = "SELECT c FROM CtMipresEvaluacionDispositivos c WHERE c.codEvaluacion = :codEvaluacion"),
    @NamedQuery(name = "CtMipresEvaluacionDispositivos.findByCausaNoEntrega", query = "SELECT c FROM CtMipresEvaluacionDispositivos c WHERE c.causaNoEntrega = :causaNoEntrega"),
    @NamedQuery(name = "CtMipresEvaluacionDispositivos.findByNumPrescripcionAsociada", query = "SELECT c FROM CtMipresEvaluacionDispositivos c WHERE c.numPrescripcionAsociada = :numPrescripcionAsociada"),
    @NamedQuery(name = "CtMipresEvaluacionDispositivos.findByConsecutivoOrdenAsociada", query = "SELECT c FROM CtMipresEvaluacionDispositivos c WHERE c.consecutivoOrdenAsociada = :consecutivoOrdenAsociada")})
public class CtMipresEvaluacionDispositivos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_evaluacion_mipres_dispositivo")
    private Integer idEvaluacionMipresDispositivo;
    @Column(name = "id_grupo_servicio")
    private Integer idGrupoServicio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "num_prescripcion")
    private String numPrescripcion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 4)
    @Column(name = "consecutivo_orden")
    private String consecutivoOrden;
    @Size(max = 1000)
    @Column(name = "analisis")
    private String analisis;
    @Size(max = 50)
    @Column(name = "concepto_evaluacion")
    private String conceptoEvaluacion;
    @Size(max = 20)
    @Column(name = "cod_grupo")
    private String codGrupo;
    @Size(max = 20)
    @Column(name = "cod_servicio")
    private String codServicio;
    @Column(name = "num_orden")
    private Integer numOrden;
    @Column(name = "can_autorizar")
    private Integer canAutorizar;
    @Size(max = 50)
    @Column(name = "nom_usuario")
    private String nomUsuario;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_evaluacion")
    @Temporal(TemporalType.DATE)
    private Date fecEvaluacion;
    @Size(max = 1)
    @Column(name = "cod_evaluacion")
    private String codEvaluacion;
    @Size(max = 200)
    @Column(name = "causa_no_entrega")
    private String causaNoEntrega;
    @Size(max = 20)
    @Column(name = "num_prescripcion_asociada")
    private String numPrescripcionAsociada;
    @Size(max = 4)
    @Column(name = "consecutivo_orden_asociada")
    private String consecutivoOrdenAsociada;
    @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaServicios idServicio;
    @JoinColumn(name = "id_usuario_sistema", referencedColumnName = "id_usuario_sistema")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaUsuariosSistema idUsuarioSistema;
    @JoinColumn(name = "id_mipres_prescripcion", referencedColumnName = "id_mipres_prescripcion")
    @ManyToOne(fetch = FetchType.LAZY)
    private CtMipresPrescripcion idMipresPrescripcion;

    public CtMipresEvaluacionDispositivos() {
    }

    public CtMipresEvaluacionDispositivos(Integer idEvaluacionMipresDispositivo) {
        this.idEvaluacionMipresDispositivo = idEvaluacionMipresDispositivo;
    }

    public CtMipresEvaluacionDispositivos(Integer idEvaluacionMipresDispositivo, String numPrescripcion, String consecutivoOrden, Date fecEvaluacion) {
        this.idEvaluacionMipresDispositivo = idEvaluacionMipresDispositivo;
        this.numPrescripcion = numPrescripcion;
        this.consecutivoOrden = consecutivoOrden;
        this.fecEvaluacion = fecEvaluacion;
    }

    public Integer getIdEvaluacionMipresDispositivo() {
        return idEvaluacionMipresDispositivo;
    }

    public void setIdEvaluacionMipresDispositivo(Integer idEvaluacionMipresDispositivo) {
        this.idEvaluacionMipresDispositivo = idEvaluacionMipresDispositivo;
    }

    public Integer getIdGrupoServicio() {
        return idGrupoServicio;
    }

    public void setIdGrupoServicio(Integer idGrupoServicio) {
        this.idGrupoServicio = idGrupoServicio;
    }

    public String getNumPrescripcion() {
        return numPrescripcion;
    }

    public void setNumPrescripcion(String numPrescripcion) {
        this.numPrescripcion = numPrescripcion;
    }

    public String getConsecutivoOrden() {
        return consecutivoOrden;
    }

    public void setConsecutivoOrden(String consecutivoOrden) {
        this.consecutivoOrden = consecutivoOrden;
    }

    public String getAnalisis() {
        return analisis;
    }

    public void setAnalisis(String analisis) {
        this.analisis = analisis;
    }

    public String getConceptoEvaluacion() {
        return conceptoEvaluacion;
    }

    public void setConceptoEvaluacion(String conceptoEvaluacion) {
        this.conceptoEvaluacion = conceptoEvaluacion;
    }

    public String getCodGrupo() {
        return codGrupo;
    }

    public void setCodGrupo(String codGrupo) {
        this.codGrupo = codGrupo;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public Integer getNumOrden() {
        return numOrden;
    }

    public void setNumOrden(Integer numOrden) {
        this.numOrden = numOrden;
    }

    public Integer getCanAutorizar() {
        return canAutorizar;
    }

    public void setCanAutorizar(Integer canAutorizar) {
        this.canAutorizar = canAutorizar;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public Date getFecEvaluacion() {
        return fecEvaluacion;
    }

    public void setFecEvaluacion(Date fecEvaluacion) {
        this.fecEvaluacion = fecEvaluacion;
    }

    public String getCodEvaluacion() {
        return codEvaluacion;
    }

    public void setCodEvaluacion(String codEvaluacion) {
        this.codEvaluacion = codEvaluacion;
    }

    public String getCausaNoEntrega() {
        return causaNoEntrega;
    }

    public void setCausaNoEntrega(String causaNoEntrega) {
        this.causaNoEntrega = causaNoEntrega;
    }

    public String getNumPrescripcionAsociada() {
        return numPrescripcionAsociada;
    }

    public void setNumPrescripcionAsociada(String numPrescripcionAsociada) {
        this.numPrescripcionAsociada = numPrescripcionAsociada;
    }

    public String getConsecutivoOrdenAsociada() {
        return consecutivoOrdenAsociada;
    }

    public void setConsecutivoOrdenAsociada(String consecutivoOrdenAsociada) {
        this.consecutivoOrdenAsociada = consecutivoOrdenAsociada;
    }

    public MaServicios getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(MaServicios idServicio) {
        this.idServicio = idServicio;
    }

    public MaUsuariosSistema getIdUsuarioSistema() {
        return idUsuarioSistema;
    }

    public void setIdUsuarioSistema(MaUsuariosSistema idUsuarioSistema) {
        this.idUsuarioSistema = idUsuarioSistema;
    }

    public CtMipresPrescripcion getIdMipresPrescripcion() {
        return idMipresPrescripcion;
    }

    public void setIdMipresPrescripcion(CtMipresPrescripcion idMipresPrescripcion) {
        this.idMipresPrescripcion = idMipresPrescripcion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEvaluacionMipresDispositivo != null ? idEvaluacionMipresDispositivo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CtMipresEvaluacionDispositivos)) {
            return false;
        }
        CtMipresEvaluacionDispositivos other = (CtMipresEvaluacionDispositivos) object;
        if ((this.idEvaluacionMipresDispositivo == null && other.idEvaluacionMipresDispositivo != null) || (this.idEvaluacionMipresDispositivo != null && !this.idEvaluacionMipresDispositivo.equals(other.idEvaluacionMipresDispositivo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CtMipresEvaluacionDispositivos[ idEvaluacionMipresDispositivo=" + idEvaluacionMipresDispositivo + " ]";
    }
    
}
