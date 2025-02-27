/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name = "ac_auditorias_evoluciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AcAuditoriasEvoluciones.findAll", query = "SELECT a FROM AcAuditoriasEvoluciones a"),
    @NamedQuery(name = "AcAuditoriasEvoluciones.findByIdEvolucion", query = "SELECT a FROM AcAuditoriasEvoluciones a WHERE a.idEvolucion = :idEvolucion"),
    @NamedQuery(name = "AcAuditoriasEvoluciones.findByIdGrupoServicio", query = "SELECT a FROM AcAuditoriasEvoluciones a WHERE a.idGrupoServicio = :idGrupoServicio"),
    @NamedQuery(name = "AcAuditoriasEvoluciones.findByObsEvolucion", query = "SELECT a FROM AcAuditoriasEvoluciones a WHERE a.obsEvolucion = :obsEvolucion"),
    @NamedQuery(name = "AcAuditoriasEvoluciones.findByNumAuditoria", query = "SELECT a FROM AcAuditoriasEvoluciones a WHERE a.numAuditoria = :numAuditoria"),
    @NamedQuery(name = "AcAuditoriasEvoluciones.findByCodServicioEvolucion", query = "SELECT a FROM AcAuditoriasEvoluciones a WHERE a.codServicioEvolucion = :codServicioEvolucion"),
    @NamedQuery(name = "AcAuditoriasEvoluciones.findByCodGrupoEvolucion", query = "SELECT a FROM AcAuditoriasEvoluciones a WHERE a.codGrupoEvolucion = :codGrupoEvolucion"),
    @NamedQuery(name = "AcAuditoriasEvoluciones.findByServicioEvolucion", query = "SELECT a FROM AcAuditoriasEvoluciones a WHERE a.servicioEvolucion = :servicioEvolucion"),
    @NamedQuery(name = "AcAuditoriasEvoluciones.findByCodDiagonosticoEvolucion", query = "SELECT a FROM AcAuditoriasEvoluciones a WHERE a.codDiagonosticoEvolucion = :codDiagonosticoEvolucion"),
    @NamedQuery(name = "AcAuditoriasEvoluciones.findByDiagnosticoPrincipal", query = "SELECT a FROM AcAuditoriasEvoluciones a WHERE a.diagnosticoPrincipal = :diagnosticoPrincipal"),
    @NamedQuery(name = "AcAuditoriasEvoluciones.findByFecProcesoEvolucion", query = "SELECT a FROM AcAuditoriasEvoluciones a WHERE a.fecProcesoEvolucion = :fecProcesoEvolucion"),
    @NamedQuery(name = "AcAuditoriasEvoluciones.findByUsuarioRegistraEvolucion", query = "SELECT a FROM AcAuditoriasEvoluciones a WHERE a.usuarioRegistraEvolucion = :usuarioRegistraEvolucion"),
    @NamedQuery(name = "AcAuditoriasEvoluciones.findByFecRegistroEvolucion", query = "SELECT a FROM AcAuditoriasEvoluciones a WHERE a.fecRegistroEvolucion = :fecRegistroEvolucion"),
    @NamedQuery(name = "AcAuditoriasEvoluciones.findByValorServicioEvolucion", query = "SELECT a FROM AcAuditoriasEvoluciones a WHERE a.valorServicioEvolucion = :valorServicioEvolucion")})
public class AcAuditoriasEvoluciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_evolucion")
    private Integer idEvolucion;
    @Column(name = "id_grupo_servicio")
    private Integer idGrupoServicio;
    @Size(max = 1024)
    @Column(name = "obs_evolucion")
    private String obsEvolucion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_auditoria")
    private long numAuditoria;
    @Size(max = 20)
    @Column(name = "cod_servicio_evolucion")
    private String codServicioEvolucion;
    @Size(max = 20)
    @Column(name = "cod_grupo_evolucion")
    private String codGrupoEvolucion;
    @Size(max = 500)
    @Column(name = "servicio_evolucion")
    private String servicioEvolucion;
    @Size(max = 10)
    @Column(name = "cod_diagonostico_evolucion")
    private String codDiagonosticoEvolucion;
    @Size(max = 2)
    @Column(name = "diagnostico_principal")
    private String diagnosticoPrincipal;
    @Column(name = "fec_proceso_evolucion")
    @Temporal(TemporalType.DATE)
    private Date fecProcesoEvolucion;
    @Size(max = 50)
    @Column(name = "usuario_registra_evolucion")
    private String usuarioRegistraEvolucion;
    @Column(name = "fec_registro_evolucion")
    @Temporal(TemporalType.DATE)
    private Date fecRegistroEvolucion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "valor_servicio_evolucion")
    private BigDecimal valorServicioEvolucion;
    @JoinColumn(name = "id_auditoria", referencedColumnName = "id_auditoria")
    @ManyToOne(fetch = FetchType.LAZY)
    private AcAuditorias idAuditoria;
    @JoinColumn(name = "id_diagnostico", referencedColumnName = "id_diagnostico")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaDiagnosticos idDiagnostico;
    @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaServicios idServicio;
    @JoinColumn(name = "id_usuario_sistema", referencedColumnName = "id_usuario_sistema")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaUsuariosSistema idUsuarioSistema;

    public AcAuditoriasEvoluciones() {
    }

    public AcAuditoriasEvoluciones(Integer idEvolucion) {
        this.idEvolucion = idEvolucion;
    }

    public AcAuditoriasEvoluciones(Integer idEvolucion, long numAuditoria) {
        this.idEvolucion = idEvolucion;
        this.numAuditoria = numAuditoria;
    }

    public Integer getIdEvolucion() {
        return idEvolucion;
    }

    public void setIdEvolucion(Integer idEvolucion) {
        this.idEvolucion = idEvolucion;
    }

    public Integer getIdGrupoServicio() {
        return idGrupoServicio;
    }

    public void setIdGrupoServicio(Integer idGrupoServicio) {
        this.idGrupoServicio = idGrupoServicio;
    }

    public String getObsEvolucion() {
        return obsEvolucion;
    }

    public void setObsEvolucion(String obsEvolucion) {
        this.obsEvolucion = obsEvolucion;
    }

    public long getNumAuditoria() {
        return numAuditoria;
    }

    public void setNumAuditoria(long numAuditoria) {
        this.numAuditoria = numAuditoria;
    }

    public String getCodServicioEvolucion() {
        return codServicioEvolucion;
    }

    public void setCodServicioEvolucion(String codServicioEvolucion) {
        this.codServicioEvolucion = codServicioEvolucion;
    }

    public String getCodGrupoEvolucion() {
        return codGrupoEvolucion;
    }

    public void setCodGrupoEvolucion(String codGrupoEvolucion) {
        this.codGrupoEvolucion = codGrupoEvolucion;
    }

    public String getServicioEvolucion() {
        return servicioEvolucion;
    }

    public void setServicioEvolucion(String servicioEvolucion) {
        this.servicioEvolucion = servicioEvolucion;
    }

    public String getCodDiagonosticoEvolucion() {
        return codDiagonosticoEvolucion;
    }

    public void setCodDiagonosticoEvolucion(String codDiagonosticoEvolucion) {
        this.codDiagonosticoEvolucion = codDiagonosticoEvolucion;
    }

    public String getDiagnosticoPrincipal() {
        return diagnosticoPrincipal;
    }

    public void setDiagnosticoPrincipal(String diagnosticoPrincipal) {
        this.diagnosticoPrincipal = diagnosticoPrincipal;
    }

    public Date getFecProcesoEvolucion() {
        return fecProcesoEvolucion;
    }

    public void setFecProcesoEvolucion(Date fecProcesoEvolucion) {
        this.fecProcesoEvolucion = fecProcesoEvolucion;
    }

    public String getUsuarioRegistraEvolucion() {
        return usuarioRegistraEvolucion;
    }

    public void setUsuarioRegistraEvolucion(String usuarioRegistraEvolucion) {
        this.usuarioRegistraEvolucion = usuarioRegistraEvolucion;
    }

    public Date getFecRegistroEvolucion() {
        return fecRegistroEvolucion;
    }

    public void setFecRegistroEvolucion(Date fecRegistroEvolucion) {
        this.fecRegistroEvolucion = fecRegistroEvolucion;
    }

    public BigDecimal getValorServicioEvolucion() {
        return valorServicioEvolucion;
    }

    public void setValorServicioEvolucion(BigDecimal valorServicioEvolucion) {
        this.valorServicioEvolucion = valorServicioEvolucion;
    }

    public AcAuditorias getIdAuditoria() {
        return idAuditoria;
    }

    public void setIdAuditoria(AcAuditorias idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    public MaDiagnosticos getIdDiagnostico() {
        return idDiagnostico;
    }

    public void setIdDiagnostico(MaDiagnosticos idDiagnostico) {
        this.idDiagnostico = idDiagnostico;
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
        hash += (idEvolucion != null ? idEvolucion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AcAuditoriasEvoluciones)) {
            return false;
        }
        AcAuditoriasEvoluciones other = (AcAuditoriasEvoluciones) object;
        if ((this.idEvolucion == null && other.idEvolucion != null) || (this.idEvolucion != null && !this.idEvolucion.equals(other.idEvolucion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AcAuditoriasEvoluciones[ idEvolucion=" + idEvolucion + " ]";
    }
    
}
