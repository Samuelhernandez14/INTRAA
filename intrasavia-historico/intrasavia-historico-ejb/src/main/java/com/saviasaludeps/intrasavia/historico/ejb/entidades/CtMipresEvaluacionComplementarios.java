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
@Table(name = "ct_mipres_evaluacion_complementarios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CtMipresEvaluacionComplementarios.findAll", query = "SELECT c FROM CtMipresEvaluacionComplementarios c"),
    @NamedQuery(name = "CtMipresEvaluacionComplementarios.findByIdEvaluacionMipresComplementario", query = "SELECT c FROM CtMipresEvaluacionComplementarios c WHERE c.idEvaluacionMipresComplementario = :idEvaluacionMipresComplementario"),
    @NamedQuery(name = "CtMipresEvaluacionComplementarios.findByIdGrupoServicio", query = "SELECT c FROM CtMipresEvaluacionComplementarios c WHERE c.idGrupoServicio = :idGrupoServicio"),
    @NamedQuery(name = "CtMipresEvaluacionComplementarios.findByNumPrescripcion", query = "SELECT c FROM CtMipresEvaluacionComplementarios c WHERE c.numPrescripcion = :numPrescripcion"),
    @NamedQuery(name = "CtMipresEvaluacionComplementarios.findByConsecutivoOrden", query = "SELECT c FROM CtMipresEvaluacionComplementarios c WHERE c.consecutivoOrden = :consecutivoOrden"),
    @NamedQuery(name = "CtMipresEvaluacionComplementarios.findByAnalisis", query = "SELECT c FROM CtMipresEvaluacionComplementarios c WHERE c.analisis = :analisis"),
    @NamedQuery(name = "CtMipresEvaluacionComplementarios.findByConceptoEvaluacion", query = "SELECT c FROM CtMipresEvaluacionComplementarios c WHERE c.conceptoEvaluacion = :conceptoEvaluacion"),
    @NamedQuery(name = "CtMipresEvaluacionComplementarios.findByCodGrupo", query = "SELECT c FROM CtMipresEvaluacionComplementarios c WHERE c.codGrupo = :codGrupo"),
    @NamedQuery(name = "CtMipresEvaluacionComplementarios.findByCodServicio", query = "SELECT c FROM CtMipresEvaluacionComplementarios c WHERE c.codServicio = :codServicio"),
    @NamedQuery(name = "CtMipresEvaluacionComplementarios.findByNumOrden", query = "SELECT c FROM CtMipresEvaluacionComplementarios c WHERE c.numOrden = :numOrden"),
    @NamedQuery(name = "CtMipresEvaluacionComplementarios.findByCanAutorizar", query = "SELECT c FROM CtMipresEvaluacionComplementarios c WHERE c.canAutorizar = :canAutorizar"),
    @NamedQuery(name = "CtMipresEvaluacionComplementarios.findByNombreUsuario", query = "SELECT c FROM CtMipresEvaluacionComplementarios c WHERE c.nombreUsuario = :nombreUsuario"),
    @NamedQuery(name = "CtMipresEvaluacionComplementarios.findByFecEvaluacion", query = "SELECT c FROM CtMipresEvaluacionComplementarios c WHERE c.fecEvaluacion = :fecEvaluacion"),
    @NamedQuery(name = "CtMipresEvaluacionComplementarios.findByCodEvaluacion", query = "SELECT c FROM CtMipresEvaluacionComplementarios c WHERE c.codEvaluacion = :codEvaluacion"),
    @NamedQuery(name = "CtMipresEvaluacionComplementarios.findByCausaNoEntrega", query = "SELECT c FROM CtMipresEvaluacionComplementarios c WHERE c.causaNoEntrega = :causaNoEntrega"),
    @NamedQuery(name = "CtMipresEvaluacionComplementarios.findByNumPrescripcionAsociada", query = "SELECT c FROM CtMipresEvaluacionComplementarios c WHERE c.numPrescripcionAsociada = :numPrescripcionAsociada"),
    @NamedQuery(name = "CtMipresEvaluacionComplementarios.findByConsecutivoOrdenAsociada", query = "SELECT c FROM CtMipresEvaluacionComplementarios c WHERE c.consecutivoOrdenAsociada = :consecutivoOrdenAsociada")})
public class CtMipresEvaluacionComplementarios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_evaluacion_mipres_complementario")
    private Integer idEvaluacionMipresComplementario;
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
    @Size(max = 8000)
    @Column(name = "analisis")
    private String analisis;
    @Size(max = 1000)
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
    @Column(name = "nombre_usuario")
    private String nombreUsuario;
    @Column(name = "fec_evaluacion")
    @Temporal(TemporalType.TIMESTAMP)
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
    @JoinColumn(name = "id_usuario_sistema", referencedColumnName = "id_usuario_sistema")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaUsuariosSistema idUsuarioSistema;
    @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaServicios idServicio;
    @JoinColumn(name = "id_mipres_prescripcion", referencedColumnName = "id_mipres_prescripcion")
    @ManyToOne(fetch = FetchType.LAZY)
    private CtMipresPrescripcion idMipresPrescripcion;

    public CtMipresEvaluacionComplementarios() {
    }

    public CtMipresEvaluacionComplementarios(Integer idEvaluacionMipresComplementario) {
        this.idEvaluacionMipresComplementario = idEvaluacionMipresComplementario;
    }

    public CtMipresEvaluacionComplementarios(Integer idEvaluacionMipresComplementario, String numPrescripcion, String consecutivoOrden) {
        this.idEvaluacionMipresComplementario = idEvaluacionMipresComplementario;
        this.numPrescripcion = numPrescripcion;
        this.consecutivoOrden = consecutivoOrden;
    }

    public Integer getIdEvaluacionMipresComplementario() {
        return idEvaluacionMipresComplementario;
    }

    public void setIdEvaluacionMipresComplementario(Integer idEvaluacionMipresComplementario) {
        this.idEvaluacionMipresComplementario = idEvaluacionMipresComplementario;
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

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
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

    public MaUsuariosSistema getIdUsuarioSistema() {
        return idUsuarioSistema;
    }

    public void setIdUsuarioSistema(MaUsuariosSistema idUsuarioSistema) {
        this.idUsuarioSistema = idUsuarioSistema;
    }

    public MaServicios getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(MaServicios idServicio) {
        this.idServicio = idServicio;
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
        hash += (idEvaluacionMipresComplementario != null ? idEvaluacionMipresComplementario.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CtMipresEvaluacionComplementarios)) {
            return false;
        }
        CtMipresEvaluacionComplementarios other = (CtMipresEvaluacionComplementarios) object;
        if ((this.idEvaluacionMipresComplementario == null && other.idEvaluacionMipresComplementario != null) || (this.idEvaluacionMipresComplementario != null && !this.idEvaluacionMipresComplementario.equals(other.idEvaluacionMipresComplementario))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CtMipresEvaluacionComplementarios[ idEvaluacionMipresComplementario=" + idEvaluacionMipresComplementario + " ]";
    }
    
}
