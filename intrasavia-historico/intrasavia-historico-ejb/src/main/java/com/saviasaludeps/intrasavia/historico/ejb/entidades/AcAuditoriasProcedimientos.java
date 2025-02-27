/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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
@Table(name = "ac_auditorias_procedimientos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AcAuditoriasProcedimientos.findAll", query = "SELECT a FROM AcAuditoriasProcedimientos a"),
    @NamedQuery(name = "AcAuditoriasProcedimientos.findByIdProcedimiento", query = "SELECT a FROM AcAuditoriasProcedimientos a WHERE a.idProcedimiento = :idProcedimiento"),
    @NamedQuery(name = "AcAuditoriasProcedimientos.findByIdGrupoServicio", query = "SELECT a FROM AcAuditoriasProcedimientos a WHERE a.idGrupoServicio = :idGrupoServicio"),
    @NamedQuery(name = "AcAuditoriasProcedimientos.findByConsecutivoProcedimiento", query = "SELECT a FROM AcAuditoriasProcedimientos a WHERE a.consecutivoProcedimiento = :consecutivoProcedimiento"),
    @NamedQuery(name = "AcAuditoriasProcedimientos.findByNumAuditoria", query = "SELECT a FROM AcAuditoriasProcedimientos a WHERE a.numAuditoria = :numAuditoria"),
    @NamedQuery(name = "AcAuditoriasProcedimientos.findByCodServicio", query = "SELECT a FROM AcAuditoriasProcedimientos a WHERE a.codServicio = :codServicio"),
    @NamedQuery(name = "AcAuditoriasProcedimientos.findByCodGrupo", query = "SELECT a FROM AcAuditoriasProcedimientos a WHERE a.codGrupo = :codGrupo"),
    @NamedQuery(name = "AcAuditoriasProcedimientos.findByPatologia", query = "SELECT a FROM AcAuditoriasProcedimientos a WHERE a.patologia = :patologia"),
    @NamedQuery(name = "AcAuditoriasProcedimientos.findByTratamiento", query = "SELECT a FROM AcAuditoriasProcedimientos a WHERE a.tratamiento = :tratamiento"),
    @NamedQuery(name = "AcAuditoriasProcedimientos.findByEstanciaProlongada", query = "SELECT a FROM AcAuditoriasProcedimientos a WHERE a.estanciaProlongada = :estanciaProlongada"),
    @NamedQuery(name = "AcAuditoriasProcedimientos.findByObsProcedimiento", query = "SELECT a FROM AcAuditoriasProcedimientos a WHERE a.obsProcedimiento = :obsProcedimiento"),
    @NamedQuery(name = "AcAuditoriasProcedimientos.findByDescProcedimiento", query = "SELECT a FROM AcAuditoriasProcedimientos a WHERE a.descProcedimiento = :descProcedimiento"),
    @NamedQuery(name = "AcAuditoriasProcedimientos.findByFecProcesoProcedimiento", query = "SELECT a FROM AcAuditoriasProcedimientos a WHERE a.fecProcesoProcedimiento = :fecProcesoProcedimiento"),
    @NamedQuery(name = "AcAuditoriasProcedimientos.findByFecProcedimiento", query = "SELECT a FROM AcAuditoriasProcedimientos a WHERE a.fecProcedimiento = :fecProcedimiento"),
    @NamedQuery(name = "AcAuditoriasProcedimientos.findByProcedimientoPrincipal", query = "SELECT a FROM AcAuditoriasProcedimientos a WHERE a.procedimientoPrincipal = :procedimientoPrincipal"),
    @NamedQuery(name = "AcAuditoriasProcedimientos.findByValorServicio", query = "SELECT a FROM AcAuditoriasProcedimientos a WHERE a.valorServicio = :valorServicio")})
public class AcAuditoriasProcedimientos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_procedimiento")
    private Integer idProcedimiento;
    @Column(name = "id_grupo_servicio")
    private Integer idGrupoServicio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "consecutivo_procedimiento")
    private BigInteger consecutivoProcedimiento;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_auditoria")
    private long numAuditoria;
    @Size(max = 20)
    @Column(name = "cod_servicio")
    private String codServicio;
    @Size(max = 100)
    @Column(name = "cod_grupo")
    private String codGrupo;
    @Size(max = 100)
    @Column(name = "patologia")
    private String patologia;
    @Size(max = 100)
    @Column(name = "tratamiento")
    private String tratamiento;
    @Size(max = 1000)
    @Column(name = "estancia_prolongada")
    private String estanciaProlongada;
    @Size(max = 2000)
    @Column(name = "obs_procedimiento")
    private String obsProcedimiento;
    @Size(max = 2000)
    @Column(name = "desc_procedimiento")
    private String descProcedimiento;
    @Column(name = "fec_proceso_procedimiento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecProcesoProcedimiento;
    @Column(name = "fec_procedimiento")
    @Temporal(TemporalType.DATE)
    private Date fecProcedimiento;
    @Size(max = 2)
    @Column(name = "procedimiento_principal")
    private String procedimientoPrincipal;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "valor_servicio")
    private BigDecimal valorServicio;
    @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaServicios idServicio;
    @JoinColumn(name = "id_auditoria", referencedColumnName = "id_auditoria")
    @ManyToOne(fetch = FetchType.LAZY)
    private AcAuditorias idAuditoria;
    @OneToMany(mappedBy = "idProcedimiento", fetch = FetchType.LAZY)
    private List<AcAuditoriasObjecionesGlosas> acAuditoriasObjecionesGlosasList;

    public AcAuditoriasProcedimientos() {
    }

    public AcAuditoriasProcedimientos(Integer idProcedimiento) {
        this.idProcedimiento = idProcedimiento;
    }

    public AcAuditoriasProcedimientos(Integer idProcedimiento, BigInteger consecutivoProcedimiento, long numAuditoria) {
        this.idProcedimiento = idProcedimiento;
        this.consecutivoProcedimiento = consecutivoProcedimiento;
        this.numAuditoria = numAuditoria;
    }

    public Integer getIdProcedimiento() {
        return idProcedimiento;
    }

    public void setIdProcedimiento(Integer idProcedimiento) {
        this.idProcedimiento = idProcedimiento;
    }

    public Integer getIdGrupoServicio() {
        return idGrupoServicio;
    }

    public void setIdGrupoServicio(Integer idGrupoServicio) {
        this.idGrupoServicio = idGrupoServicio;
    }

    public BigInteger getConsecutivoProcedimiento() {
        return consecutivoProcedimiento;
    }

    public void setConsecutivoProcedimiento(BigInteger consecutivoProcedimiento) {
        this.consecutivoProcedimiento = consecutivoProcedimiento;
    }

    public long getNumAuditoria() {
        return numAuditoria;
    }

    public void setNumAuditoria(long numAuditoria) {
        this.numAuditoria = numAuditoria;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getCodGrupo() {
        return codGrupo;
    }

    public void setCodGrupo(String codGrupo) {
        this.codGrupo = codGrupo;
    }

    public String getPatologia() {
        return patologia;
    }

    public void setPatologia(String patologia) {
        this.patologia = patologia;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public String getEstanciaProlongada() {
        return estanciaProlongada;
    }

    public void setEstanciaProlongada(String estanciaProlongada) {
        this.estanciaProlongada = estanciaProlongada;
    }

    public String getObsProcedimiento() {
        return obsProcedimiento;
    }

    public void setObsProcedimiento(String obsProcedimiento) {
        this.obsProcedimiento = obsProcedimiento;
    }

    public String getDescProcedimiento() {
        return descProcedimiento;
    }

    public void setDescProcedimiento(String descProcedimiento) {
        this.descProcedimiento = descProcedimiento;
    }

    public Date getFecProcesoProcedimiento() {
        return fecProcesoProcedimiento;
    }

    public void setFecProcesoProcedimiento(Date fecProcesoProcedimiento) {
        this.fecProcesoProcedimiento = fecProcesoProcedimiento;
    }

    public Date getFecProcedimiento() {
        return fecProcedimiento;
    }

    public void setFecProcedimiento(Date fecProcedimiento) {
        this.fecProcedimiento = fecProcedimiento;
    }

    public String getProcedimientoPrincipal() {
        return procedimientoPrincipal;
    }

    public void setProcedimientoPrincipal(String procedimientoPrincipal) {
        this.procedimientoPrincipal = procedimientoPrincipal;
    }

    public BigDecimal getValorServicio() {
        return valorServicio;
    }

    public void setValorServicio(BigDecimal valorServicio) {
        this.valorServicio = valorServicio;
    }

    public MaServicios getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(MaServicios idServicio) {
        this.idServicio = idServicio;
    }

    public AcAuditorias getIdAuditoria() {
        return idAuditoria;
    }

    public void setIdAuditoria(AcAuditorias idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    @XmlTransient
    public List<AcAuditoriasObjecionesGlosas> getAcAuditoriasObjecionesGlosasList() {
        return acAuditoriasObjecionesGlosasList;
    }

    public void setAcAuditoriasObjecionesGlosasList(List<AcAuditoriasObjecionesGlosas> acAuditoriasObjecionesGlosasList) {
        this.acAuditoriasObjecionesGlosasList = acAuditoriasObjecionesGlosasList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idProcedimiento != null ? idProcedimiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AcAuditoriasProcedimientos)) {
            return false;
        }
        AcAuditoriasProcedimientos other = (AcAuditoriasProcedimientos) object;
        if ((this.idProcedimiento == null && other.idProcedimiento != null) || (this.idProcedimiento != null && !this.idProcedimiento.equals(other.idProcedimiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AcAuditoriasProcedimientos[ idProcedimiento=" + idProcedimiento + " ]";
    }
    
}
