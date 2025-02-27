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
@Table(name = "ct_mipres_evaluacion_procedimientos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CtMipresEvaluacionProcedimientos.findAll", query = "SELECT c FROM CtMipresEvaluacionProcedimientos c"),
    @NamedQuery(name = "CtMipresEvaluacionProcedimientos.findByIdEvaluacionMipresProcedimiento", query = "SELECT c FROM CtMipresEvaluacionProcedimientos c WHERE c.idEvaluacionMipresProcedimiento = :idEvaluacionMipresProcedimiento"),
    @NamedQuery(name = "CtMipresEvaluacionProcedimientos.findByIdGrupoServicio", query = "SELECT c FROM CtMipresEvaluacionProcedimientos c WHERE c.idGrupoServicio = :idGrupoServicio"),
    @NamedQuery(name = "CtMipresEvaluacionProcedimientos.findByNumPrescripcion", query = "SELECT c FROM CtMipresEvaluacionProcedimientos c WHERE c.numPrescripcion = :numPrescripcion"),
    @NamedQuery(name = "CtMipresEvaluacionProcedimientos.findByConsecutivoOrden", query = "SELECT c FROM CtMipresEvaluacionProcedimientos c WHERE c.consecutivoOrden = :consecutivoOrden"),
    @NamedQuery(name = "CtMipresEvaluacionProcedimientos.findByAnalisis", query = "SELECT c FROM CtMipresEvaluacionProcedimientos c WHERE c.analisis = :analisis"),
    @NamedQuery(name = "CtMipresEvaluacionProcedimientos.findByConceptoEvaluacion", query = "SELECT c FROM CtMipresEvaluacionProcedimientos c WHERE c.conceptoEvaluacion = :conceptoEvaluacion"),
    @NamedQuery(name = "CtMipresEvaluacionProcedimientos.findByCodGrupo", query = "SELECT c FROM CtMipresEvaluacionProcedimientos c WHERE c.codGrupo = :codGrupo"),
    @NamedQuery(name = "CtMipresEvaluacionProcedimientos.findByCodServicio", query = "SELECT c FROM CtMipresEvaluacionProcedimientos c WHERE c.codServicio = :codServicio"),
    @NamedQuery(name = "CtMipresEvaluacionProcedimientos.findByNumOrden", query = "SELECT c FROM CtMipresEvaluacionProcedimientos c WHERE c.numOrden = :numOrden"),
    @NamedQuery(name = "CtMipresEvaluacionProcedimientos.findByCantAutorizar", query = "SELECT c FROM CtMipresEvaluacionProcedimientos c WHERE c.cantAutorizar = :cantAutorizar"),
    @NamedQuery(name = "CtMipresEvaluacionProcedimientos.findByNombreUsuario", query = "SELECT c FROM CtMipresEvaluacionProcedimientos c WHERE c.nombreUsuario = :nombreUsuario"),
    @NamedQuery(name = "CtMipresEvaluacionProcedimientos.findByFecEvaluacion", query = "SELECT c FROM CtMipresEvaluacionProcedimientos c WHERE c.fecEvaluacion = :fecEvaluacion"),
    @NamedQuery(name = "CtMipresEvaluacionProcedimientos.findByCodEvaluacion", query = "SELECT c FROM CtMipresEvaluacionProcedimientos c WHERE c.codEvaluacion = :codEvaluacion"),
    @NamedQuery(name = "CtMipresEvaluacionProcedimientos.findByCausaNoEntrega", query = "SELECT c FROM CtMipresEvaluacionProcedimientos c WHERE c.causaNoEntrega = :causaNoEntrega"),
    @NamedQuery(name = "CtMipresEvaluacionProcedimientos.findByNumPrescripcionAsociada", query = "SELECT c FROM CtMipresEvaluacionProcedimientos c WHERE c.numPrescripcionAsociada = :numPrescripcionAsociada"),
    @NamedQuery(name = "CtMipresEvaluacionProcedimientos.findByConsecutivoOrdenAsociada", query = "SELECT c FROM CtMipresEvaluacionProcedimientos c WHERE c.consecutivoOrdenAsociada = :consecutivoOrdenAsociada")})
public class CtMipresEvaluacionProcedimientos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_evaluacion_mipres_procedimiento")
    private Integer idEvaluacionMipresProcedimiento;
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
    @Column(name = "cant_autorizar")
    private Integer cantAutorizar;
    @Size(max = 50)
    @Column(name = "nombre_usuario")
    private String nombreUsuario;
    @Column(name = "fec_evaluacion")
    @Temporal(TemporalType.DATE)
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
    @JoinColumn(name = "id_usuario_sistema", referencedColumnName = "id_usuario_sistema")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaUsuariosSistema idUsuarioSistema;
    @JoinColumn(name = "id_mipres_prescripcion", referencedColumnName = "id_mipres_prescripcion")
    @ManyToOne(fetch = FetchType.LAZY)
    private CtMipresPrescripcion idMipresPrescripcion;
    @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaServicios idServicio;

    public CtMipresEvaluacionProcedimientos() {
    }

    public CtMipresEvaluacionProcedimientos(Integer idEvaluacionMipresProcedimiento) {
        this.idEvaluacionMipresProcedimiento = idEvaluacionMipresProcedimiento;
    }

    public Integer getIdEvaluacionMipresProcedimiento() {
        return idEvaluacionMipresProcedimiento;
    }

    public void setIdEvaluacionMipresProcedimiento(Integer idEvaluacionMipresProcedimiento) {
        this.idEvaluacionMipresProcedimiento = idEvaluacionMipresProcedimiento;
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

    public Integer getCantAutorizar() {
        return cantAutorizar;
    }

    public void setCantAutorizar(Integer cantAutorizar) {
        this.cantAutorizar = cantAutorizar;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEvaluacionMipresProcedimiento != null ? idEvaluacionMipresProcedimiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CtMipresEvaluacionProcedimientos)) {
            return false;
        }
        CtMipresEvaluacionProcedimientos other = (CtMipresEvaluacionProcedimientos) object;
        if ((this.idEvaluacionMipresProcedimiento == null && other.idEvaluacionMipresProcedimiento != null) || (this.idEvaluacionMipresProcedimiento != null && !this.idEvaluacionMipresProcedimiento.equals(other.idEvaluacionMipresProcedimiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CtMipresEvaluacionProcedimientos[ idEvaluacionMipresProcedimiento=" + idEvaluacionMipresProcedimiento + " ]";
    }
    
}
