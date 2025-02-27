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
@Table(name = "ct_mipres_evaluacion_medicamentos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findAll", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByIdEvaluacionMipresMedicamento", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.idEvaluacionMipresMedicamento = :idEvaluacionMipresMedicamento"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByIdGrupoServicio", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.idGrupoServicio = :idGrupoServicio"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByNumPrescripcion", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.numPrescripcion = :numPrescripcion"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByConsecutivoOrden", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.consecutivoOrden = :consecutivoOrden"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByAnalisis", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.analisis = :analisis"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByConceptoEvaluacion", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.conceptoEvaluacion = :conceptoEvaluacion"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByCodGrupo", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.codGrupo = :codGrupo"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByCodServicio", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.codServicio = :codServicio"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByGrupoTerapeutico", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.grupoTerapeutico = :grupoTerapeutico"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByNumOrden", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.numOrden = :numOrden"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByCantidadAutorizar", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.cantidadAutorizar = :cantidadAutorizar"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByNombreUsuario", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.nombreUsuario = :nombreUsuario"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByFecEvaluacion", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.fecEvaluacion = :fecEvaluacion"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByCodEvaluacion", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.codEvaluacion = :codEvaluacion"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByCausaNoEntrega", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.causaNoEntrega = :causaNoEntrega"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByRequiereCantidadDiferida", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.requiereCantidadDiferida = :requiereCantidadDiferida"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByCanAutorizada1", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.canAutorizada1 = :canAutorizada1"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByCanAutorizada2", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.canAutorizada2 = :canAutorizada2"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByCanAutorizada3", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.canAutorizada3 = :canAutorizada3"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByCanAutorizada4", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.canAutorizada4 = :canAutorizada4"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByCanAutorizada5", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.canAutorizada5 = :canAutorizada5"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByCanAutorizada6", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.canAutorizada6 = :canAutorizada6"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByCanAutorizada7", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.canAutorizada7 = :canAutorizada7"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByCanAutorizada8", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.canAutorizada8 = :canAutorizada8"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByCanAutorizada9", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.canAutorizada9 = :canAutorizada9"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByCanAutorizada10", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.canAutorizada10 = :canAutorizada10"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByCanAutorizada11", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.canAutorizada11 = :canAutorizada11"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByCanAutorizada12", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.canAutorizada12 = :canAutorizada12"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByNumPrescripcionAsociada", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.numPrescripcionAsociada = :numPrescripcionAsociada"),
    @NamedQuery(name = "CtMipresEvaluacionMedicamentos.findByConsecutivoOrdenAsociada", query = "SELECT c FROM CtMipresEvaluacionMedicamentos c WHERE c.consecutivoOrdenAsociada = :consecutivoOrdenAsociada")})
public class CtMipresEvaluacionMedicamentos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_evaluacion_mipres_medicamento")
    private Integer idEvaluacionMipresMedicamento;
    @Column(name = "id_grupo_servicio")
    private Integer idGrupoServicio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "num_prescripcion")
    private String numPrescripcion;
    @Size(max = 4)
    @Column(name = "consecutivo_orden")
    private String consecutivoOrden;
    @Size(max = 2500)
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
    @Size(max = 100)
    @Column(name = "grupo_terapeutico")
    private String grupoTerapeutico;
    @Column(name = "num_orden")
    private Integer numOrden;
    @Column(name = "cantidad_autorizar")
    private Integer cantidadAutorizar;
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
    @Column(name = "requiere_cantidad_diferida")
    private Boolean requiereCantidadDiferida;
    @Column(name = "can_autorizada_1")
    private Integer canAutorizada1;
    @Column(name = "can_autorizada_2")
    private Integer canAutorizada2;
    @Column(name = "can_autorizada_3")
    private Integer canAutorizada3;
    @Column(name = "can_autorizada_4")
    private Integer canAutorizada4;
    @Column(name = "can_autorizada_5")
    private Integer canAutorizada5;
    @Column(name = "can_autorizada_6")
    private Integer canAutorizada6;
    @Column(name = "can_autorizada_7")
    private Integer canAutorizada7;
    @Column(name = "can_autorizada_8")
    private Integer canAutorizada8;
    @Column(name = "can_autorizada_9")
    private Integer canAutorizada9;
    @Column(name = "can_autorizada_10")
    private Integer canAutorizada10;
    @Column(name = "can_autorizada_11")
    private Integer canAutorizada11;
    @Column(name = "can_autorizada_12")
    private Integer canAutorizada12;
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

    public CtMipresEvaluacionMedicamentos() {
    }

    public CtMipresEvaluacionMedicamentos(Integer idEvaluacionMipresMedicamento) {
        this.idEvaluacionMipresMedicamento = idEvaluacionMipresMedicamento;
    }

    public CtMipresEvaluacionMedicamentos(Integer idEvaluacionMipresMedicamento, String numPrescripcion) {
        this.idEvaluacionMipresMedicamento = idEvaluacionMipresMedicamento;
        this.numPrescripcion = numPrescripcion;
    }

    public Integer getIdEvaluacionMipresMedicamento() {
        return idEvaluacionMipresMedicamento;
    }

    public void setIdEvaluacionMipresMedicamento(Integer idEvaluacionMipresMedicamento) {
        this.idEvaluacionMipresMedicamento = idEvaluacionMipresMedicamento;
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

    public String getGrupoTerapeutico() {
        return grupoTerapeutico;
    }

    public void setGrupoTerapeutico(String grupoTerapeutico) {
        this.grupoTerapeutico = grupoTerapeutico;
    }

    public Integer getNumOrden() {
        return numOrden;
    }

    public void setNumOrden(Integer numOrden) {
        this.numOrden = numOrden;
    }

    public Integer getCantidadAutorizar() {
        return cantidadAutorizar;
    }

    public void setCantidadAutorizar(Integer cantidadAutorizar) {
        this.cantidadAutorizar = cantidadAutorizar;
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

    public Boolean getRequiereCantidadDiferida() {
        return requiereCantidadDiferida;
    }

    public void setRequiereCantidadDiferida(Boolean requiereCantidadDiferida) {
        this.requiereCantidadDiferida = requiereCantidadDiferida;
    }

    public Integer getCanAutorizada1() {
        return canAutorizada1;
    }

    public void setCanAutorizada1(Integer canAutorizada1) {
        this.canAutorizada1 = canAutorizada1;
    }

    public Integer getCanAutorizada2() {
        return canAutorizada2;
    }

    public void setCanAutorizada2(Integer canAutorizada2) {
        this.canAutorizada2 = canAutorizada2;
    }

    public Integer getCanAutorizada3() {
        return canAutorizada3;
    }

    public void setCanAutorizada3(Integer canAutorizada3) {
        this.canAutorizada3 = canAutorizada3;
    }

    public Integer getCanAutorizada4() {
        return canAutorizada4;
    }

    public void setCanAutorizada4(Integer canAutorizada4) {
        this.canAutorizada4 = canAutorizada4;
    }

    public Integer getCanAutorizada5() {
        return canAutorizada5;
    }

    public void setCanAutorizada5(Integer canAutorizada5) {
        this.canAutorizada5 = canAutorizada5;
    }

    public Integer getCanAutorizada6() {
        return canAutorizada6;
    }

    public void setCanAutorizada6(Integer canAutorizada6) {
        this.canAutorizada6 = canAutorizada6;
    }

    public Integer getCanAutorizada7() {
        return canAutorizada7;
    }

    public void setCanAutorizada7(Integer canAutorizada7) {
        this.canAutorizada7 = canAutorizada7;
    }

    public Integer getCanAutorizada8() {
        return canAutorizada8;
    }

    public void setCanAutorizada8(Integer canAutorizada8) {
        this.canAutorizada8 = canAutorizada8;
    }

    public Integer getCanAutorizada9() {
        return canAutorizada9;
    }

    public void setCanAutorizada9(Integer canAutorizada9) {
        this.canAutorizada9 = canAutorizada9;
    }

    public Integer getCanAutorizada10() {
        return canAutorizada10;
    }

    public void setCanAutorizada10(Integer canAutorizada10) {
        this.canAutorizada10 = canAutorizada10;
    }

    public Integer getCanAutorizada11() {
        return canAutorizada11;
    }

    public void setCanAutorizada11(Integer canAutorizada11) {
        this.canAutorizada11 = canAutorizada11;
    }

    public Integer getCanAutorizada12() {
        return canAutorizada12;
    }

    public void setCanAutorizada12(Integer canAutorizada12) {
        this.canAutorizada12 = canAutorizada12;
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
        hash += (idEvaluacionMipresMedicamento != null ? idEvaluacionMipresMedicamento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CtMipresEvaluacionMedicamentos)) {
            return false;
        }
        CtMipresEvaluacionMedicamentos other = (CtMipresEvaluacionMedicamentos) object;
        if ((this.idEvaluacionMipresMedicamento == null && other.idEvaluacionMipresMedicamento != null) || (this.idEvaluacionMipresMedicamento != null && !this.idEvaluacionMipresMedicamento.equals(other.idEvaluacionMipresMedicamento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CtMipresEvaluacionMedicamentos[ idEvaluacionMipresMedicamento=" + idEvaluacionMipresMedicamento + " ]";
    }
    
}
