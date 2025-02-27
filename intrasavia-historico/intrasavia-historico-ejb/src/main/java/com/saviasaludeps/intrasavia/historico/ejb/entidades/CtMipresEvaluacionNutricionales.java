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
@Table(name = "ct_mipres_evaluacion_nutricionales")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CtMipresEvaluacionNutricionales.findAll", query = "SELECT c FROM CtMipresEvaluacionNutricionales c"),
    @NamedQuery(name = "CtMipresEvaluacionNutricionales.findByIdEvaluacionMipresNutricional", query = "SELECT c FROM CtMipresEvaluacionNutricionales c WHERE c.idEvaluacionMipresNutricional = :idEvaluacionMipresNutricional"),
    @NamedQuery(name = "CtMipresEvaluacionNutricionales.findByIdGrupoServicio", query = "SELECT c FROM CtMipresEvaluacionNutricionales c WHERE c.idGrupoServicio = :idGrupoServicio"),
    @NamedQuery(name = "CtMipresEvaluacionNutricionales.findByNumPrescripcion", query = "SELECT c FROM CtMipresEvaluacionNutricionales c WHERE c.numPrescripcion = :numPrescripcion"),
    @NamedQuery(name = "CtMipresEvaluacionNutricionales.findByConsecutivoOrden", query = "SELECT c FROM CtMipresEvaluacionNutricionales c WHERE c.consecutivoOrden = :consecutivoOrden"),
    @NamedQuery(name = "CtMipresEvaluacionNutricionales.findByAnalisis", query = "SELECT c FROM CtMipresEvaluacionNutricionales c WHERE c.analisis = :analisis"),
    @NamedQuery(name = "CtMipresEvaluacionNutricionales.findByConceptoEvaluacion", query = "SELECT c FROM CtMipresEvaluacionNutricionales c WHERE c.conceptoEvaluacion = :conceptoEvaluacion"),
    @NamedQuery(name = "CtMipresEvaluacionNutricionales.findByCodGrupo", query = "SELECT c FROM CtMipresEvaluacionNutricionales c WHERE c.codGrupo = :codGrupo"),
    @NamedQuery(name = "CtMipresEvaluacionNutricionales.findByCodServicio", query = "SELECT c FROM CtMipresEvaluacionNutricionales c WHERE c.codServicio = :codServicio"),
    @NamedQuery(name = "CtMipresEvaluacionNutricionales.findByNumOrden", query = "SELECT c FROM CtMipresEvaluacionNutricionales c WHERE c.numOrden = :numOrden"),
    @NamedQuery(name = "CtMipresEvaluacionNutricionales.findByCanAutorizar", query = "SELECT c FROM CtMipresEvaluacionNutricionales c WHERE c.canAutorizar = :canAutorizar"),
    @NamedQuery(name = "CtMipresEvaluacionNutricionales.findByNomUsuario", query = "SELECT c FROM CtMipresEvaluacionNutricionales c WHERE c.nomUsuario = :nomUsuario"),
    @NamedQuery(name = "CtMipresEvaluacionNutricionales.findByFecEvaluacion", query = "SELECT c FROM CtMipresEvaluacionNutricionales c WHERE c.fecEvaluacion = :fecEvaluacion"),
    @NamedQuery(name = "CtMipresEvaluacionNutricionales.findByCodEvaluacion", query = "SELECT c FROM CtMipresEvaluacionNutricionales c WHERE c.codEvaluacion = :codEvaluacion"),
    @NamedQuery(name = "CtMipresEvaluacionNutricionales.findByCausaNoEntrega", query = "SELECT c FROM CtMipresEvaluacionNutricionales c WHERE c.causaNoEntrega = :causaNoEntrega"),
    @NamedQuery(name = "CtMipresEvaluacionNutricionales.findByNumPrescripcionAsociada", query = "SELECT c FROM CtMipresEvaluacionNutricionales c WHERE c.numPrescripcionAsociada = :numPrescripcionAsociada"),
    @NamedQuery(name = "CtMipresEvaluacionNutricionales.findByConsecutivoOrdenAsociada", query = "SELECT c FROM CtMipresEvaluacionNutricionales c WHERE c.consecutivoOrdenAsociada = :consecutivoOrdenAsociada")})
public class CtMipresEvaluacionNutricionales implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_evaluacion_mipres_nutricional")
    private Integer idEvaluacionMipresNutricional;
    @Column(name = "id_grupo_servicio")
    private Integer idGrupoServicio;
    @Size(max = 20)
    @Column(name = "num_prescripcion")
    private String numPrescripcion;
    @Size(max = 4)
    @Column(name = "consecutivo_orden")
    private String consecutivoOrden;
    @Size(max = 2000)
    @Column(name = "analisis")
    private String analisis;
    @Size(max = 100)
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
    @Column(name = "fec_evaluacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecEvaluacion;
    @Size(max = 1)
    @Column(name = "cod_evaluacion")
    private String codEvaluacion;
    @Size(max = 100)
    @Column(name = "causa_no_entrega")
    private String causaNoEntrega;
    @Size(max = 20)
    @Column(name = "num_prescripcion_asociada")
    private String numPrescripcionAsociada;
    @Size(max = 4)
    @Column(name = "consecutivo_orden_asociada")
    private String consecutivoOrdenAsociada;
    @JoinColumn(name = "id_mipres_prescripcion", referencedColumnName = "id_mipres_prescripcion")
    @ManyToOne(fetch = FetchType.LAZY)
    private CtMipresPrescripcion idMipresPrescripcion;
    @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaServicios idServicio;
    @JoinColumn(name = "id_usuario_sistema", referencedColumnName = "id_usuario_sistema")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaUsuariosSistema idUsuarioSistema;

    public CtMipresEvaluacionNutricionales() {
    }

    public CtMipresEvaluacionNutricionales(Integer idEvaluacionMipresNutricional) {
        this.idEvaluacionMipresNutricional = idEvaluacionMipresNutricional;
    }

    public Integer getIdEvaluacionMipresNutricional() {
        return idEvaluacionMipresNutricional;
    }

    public void setIdEvaluacionMipresNutricional(Integer idEvaluacionMipresNutricional) {
        this.idEvaluacionMipresNutricional = idEvaluacionMipresNutricional;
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

    public CtMipresPrescripcion getIdMipresPrescripcion() {
        return idMipresPrescripcion;
    }

    public void setIdMipresPrescripcion(CtMipresPrescripcion idMipresPrescripcion) {
        this.idMipresPrescripcion = idMipresPrescripcion;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEvaluacionMipresNutricional != null ? idEvaluacionMipresNutricional.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CtMipresEvaluacionNutricionales)) {
            return false;
        }
        CtMipresEvaluacionNutricionales other = (CtMipresEvaluacionNutricionales) object;
        if ((this.idEvaluacionMipresNutricional == null && other.idEvaluacionMipresNutricional != null) || (this.idEvaluacionMipresNutricional != null && !this.idEvaluacionMipresNutricional.equals(other.idEvaluacionMipresNutricional))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CtMipresEvaluacionNutricionales[ idEvaluacionMipresNutricional=" + idEvaluacionMipresNutricional + " ]";
    }
    
}
