/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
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
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "ma_servicios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaServicios.findAll", query = "SELECT m FROM MaServicios m"),
    @NamedQuery(name = "MaServicios.findByIdServicio", query = "SELECT m FROM MaServicios m WHERE m.idServicio = :idServicio"),
    @NamedQuery(name = "MaServicios.findByCodServicio", query = "SELECT m FROM MaServicios m WHERE m.codServicio = :codServicio"),
    @NamedQuery(name = "MaServicios.findByCodGrupo", query = "SELECT m FROM MaServicios m WHERE m.codGrupo = :codGrupo"),
    @NamedQuery(name = "MaServicios.findByNomServicio", query = "SELECT m FROM MaServicios m WHERE m.nomServicio = :nomServicio"),
    @NamedQuery(name = "MaServicios.findByAbreviatura", query = "SELECT m FROM MaServicios m WHERE m.abreviatura = :abreviatura"),
    @NamedQuery(name = "MaServicios.findByCodEntidad", query = "SELECT m FROM MaServicios m WHERE m.codEntidad = :codEntidad"),
    @NamedQuery(name = "MaServicios.findByClasificacionContable", query = "SELECT m FROM MaServicios m WHERE m.clasificacionContable = :clasificacionContable"),
    @NamedQuery(name = "MaServicios.findByAplicaEspecialidad", query = "SELECT m FROM MaServicios m WHERE m.aplicaEspecialidad = :aplicaEspecialidad"),
    @NamedQuery(name = "MaServicios.findByCodEntidadSinPuntos", query = "SELECT m FROM MaServicios m WHERE m.codEntidadSinPuntos = :codEntidadSinPuntos"),
    @NamedQuery(name = "MaServicios.findByComplejidad", query = "SELECT m FROM MaServicios m WHERE m.complejidad = :complejidad"),
    @NamedQuery(name = "MaServicios.findByRegistroSanitario", query = "SELECT m FROM MaServicios m WHERE m.registroSanitario = :registroSanitario"),
    @NamedQuery(name = "MaServicios.findByTipoServicio", query = "SELECT m FROM MaServicios m WHERE m.tipoServicio = :tipoServicio"),
    @NamedQuery(name = "MaServicios.findByEstadoServicio", query = "SELECT m FROM MaServicios m WHERE m.estadoServicio = :estadoServicio"),
    @NamedQuery(name = "MaServicios.findByCum", query = "SELECT m FROM MaServicios m WHERE m.cum = :cum"),
    @NamedQuery(name = "MaServicios.findByObsServicio", query = "SELECT m FROM MaServicios m WHERE m.obsServicio = :obsServicio"),
    @NamedQuery(name = "MaServicios.findByFormulaMagistral", query = "SELECT m FROM MaServicios m WHERE m.formulaMagistral = :formulaMagistral"),
    @NamedQuery(name = "MaServicios.findByVitalDisponible", query = "SELECT m FROM MaServicios m WHERE m.vitalDisponible = :vitalDisponible"),
    @NamedQuery(name = "MaServicios.findByDescTecnologia", query = "SELECT m FROM MaServicios m WHERE m.descTecnologia = :descTecnologia"),
    @NamedQuery(name = "MaServicios.findByCodConceptoContableEvento", query = "SELECT m FROM MaServicios m WHERE m.codConceptoContableEvento = :codConceptoContableEvento"),
    @NamedQuery(name = "MaServicios.findByCodConceptoContableCapita", query = "SELECT m FROM MaServicios m WHERE m.codConceptoContableCapita = :codConceptoContableCapita")})
public class MaServicios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_servicio")
    private Integer idServicio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "cod_servicio")
    private String codServicio;
    @Size(max = 20)
    @Column(name = "cod_grupo")
    private String codGrupo;
    @Size(max = 254)
    @Column(name = "nom_servicio")
    private String nomServicio;
    @Size(max = 18)
    @Column(name = "abreviatura")
    private String abreviatura;
    @Size(max = 18)
    @Column(name = "cod_entidad")
    private String codEntidad;
    @Size(max = 50)
    @Column(name = "clasificacion_contable")
    private String clasificacionContable;
    @Column(name = "aplica_especialidad")
    private Character aplicaEspecialidad;
    @Size(max = 18)
    @Column(name = "cod_entidad_sin_puntos")
    private String codEntidadSinPuntos;
    @Column(name = "complejidad")
    private Character complejidad;
    @Size(max = 25)
    @Column(name = "registro_sanitario")
    private String registroSanitario;
    @Size(max = 100)
    @Column(name = "tipo_servicio")
    private String tipoServicio;
    @Size(max = 8)
    @Column(name = "estado_servicio")
    private String estadoServicio;
    @Size(max = 20)
    @Column(name = "cum")
    private String cum;
    @Size(max = 8000)
    @Column(name = "obs_servicio")
    private String obsServicio;
    @Size(max = 2)
    @Column(name = "formula_magistral")
    private String formulaMagistral;
    @Size(max = 8)
    @Column(name = "vital_disponible")
    private String vitalDisponible;
    @Size(max = 500)
    @Column(name = "desc_tecnologia")
    private String descTecnologia;
    @Column(name = "cod_concepto_contable_evento")
    private Integer codConceptoContableEvento;
    @Column(name = "cod_concepto_contable_capita")
    private Integer codConceptoContableCapita;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<AuAnexo4LogAutorizaciones> auAnexo4LogAutorizacionesList;
    @OneToMany(mappedBy = "idServicioHomologo", fetch = FetchType.LAZY)
    private List<CtCtcMedicamentos> ctCtcMedicamentosList;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<CtCtcMedicamentos> ctCtcMedicamentosList1;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<CmRipsProcedimientos> cmRipsProcedimientosList;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<AcAuditoriasProcedimientos> acAuditoriasProcedimientosList;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<CtMipresEvaluacionProcedimientos> ctMipresEvaluacionProcedimientosList;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<RexConciliacionesRecobrosDetalles> rexConciliacionesRecobrosDetallesList;
    @JoinColumn(name = "id_concepto_contable_evento", referencedColumnName = "id_concepto_contable")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaConceptosContables idConceptoContableEvento;
    @JoinColumn(name = "id_concepto_contable_capita", referencedColumnName = "id_concepto_contable")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaConceptosContables idConceptoContableCapita;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<CtMipresEvaluacionDispositivos> ctMipresEvaluacionDispositivosList;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<CtMipresEvaluacionMedicamentos> ctMipresEvaluacionMedicamentosList;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<RexRecobros> rexRecobrosList;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<CmRespuestasGlosasDetalles> cmRespuestasGlosasDetallesList;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<CmHomoloMedicamentos> cmHomoloMedicamentosList;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<AcAuditoriasEvoluciones> acAuditoriasEvolucionesList;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<AuAnexo3> auAnexo3List;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<AuAnexo4LogAnulaciones> auAnexo4LogAnulacionesList;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<CtMipresEvaluacionComplementarios> ctMipresEvaluacionComplementariosList;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<AuAnexo4> auAnexo4List;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<CtMipresEvaluacionNutricionales> ctMipresEvaluacionNutricionalesList;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<CoContratosIpsDetalle> coContratosIpsDetalleList;
    @OneToMany(mappedBy = "idServicioHomologo", fetch = FetchType.LAZY)
    private List<CtCtcProcedimientos> ctCtcProcedimientosList;
    @OneToMany(mappedBy = "idServicio", fetch = FetchType.LAZY)
    private List<CtCtcProcedimientos> ctCtcProcedimientosList1;

    public MaServicios() {
    }

    public MaServicios(Integer idServicio) {
        this.idServicio = idServicio;
    }

    public MaServicios(Integer idServicio, String codServicio) {
        this.idServicio = idServicio;
        this.codServicio = codServicio;
    }

    public Integer getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(Integer idServicio) {
        this.idServicio = idServicio;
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

    public String getNomServicio() {
        return nomServicio;
    }

    public void setNomServicio(String nomServicio) {
        this.nomServicio = nomServicio;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public String getCodEntidad() {
        return codEntidad;
    }

    public void setCodEntidad(String codEntidad) {
        this.codEntidad = codEntidad;
    }

    public String getClasificacionContable() {
        return clasificacionContable;
    }

    public void setClasificacionContable(String clasificacionContable) {
        this.clasificacionContable = clasificacionContable;
    }

    public Character getAplicaEspecialidad() {
        return aplicaEspecialidad;
    }

    public void setAplicaEspecialidad(Character aplicaEspecialidad) {
        this.aplicaEspecialidad = aplicaEspecialidad;
    }

    public String getCodEntidadSinPuntos() {
        return codEntidadSinPuntos;
    }

    public void setCodEntidadSinPuntos(String codEntidadSinPuntos) {
        this.codEntidadSinPuntos = codEntidadSinPuntos;
    }

    public Character getComplejidad() {
        return complejidad;
    }

    public void setComplejidad(Character complejidad) {
        this.complejidad = complejidad;
    }

    public String getRegistroSanitario() {
        return registroSanitario;
    }

    public void setRegistroSanitario(String registroSanitario) {
        this.registroSanitario = registroSanitario;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public String getEstadoServicio() {
        return estadoServicio;
    }

    public void setEstadoServicio(String estadoServicio) {
        this.estadoServicio = estadoServicio;
    }

    public String getCum() {
        return cum;
    }

    public void setCum(String cum) {
        this.cum = cum;
    }

    public String getObsServicio() {
        return obsServicio;
    }

    public void setObsServicio(String obsServicio) {
        this.obsServicio = obsServicio;
    }

    public String getFormulaMagistral() {
        return formulaMagistral;
    }

    public void setFormulaMagistral(String formulaMagistral) {
        this.formulaMagistral = formulaMagistral;
    }

    public String getVitalDisponible() {
        return vitalDisponible;
    }

    public void setVitalDisponible(String vitalDisponible) {
        this.vitalDisponible = vitalDisponible;
    }

    public String getDescTecnologia() {
        return descTecnologia;
    }

    public void setDescTecnologia(String descTecnologia) {
        this.descTecnologia = descTecnologia;
    }

    public Integer getCodConceptoContableEvento() {
        return codConceptoContableEvento;
    }

    public void setCodConceptoContableEvento(Integer codConceptoContableEvento) {
        this.codConceptoContableEvento = codConceptoContableEvento;
    }

    public Integer getCodConceptoContableCapita() {
        return codConceptoContableCapita;
    }

    public void setCodConceptoContableCapita(Integer codConceptoContableCapita) {
        this.codConceptoContableCapita = codConceptoContableCapita;
    }

    @XmlTransient
    public List<AuAnexo4LogAutorizaciones> getAuAnexo4LogAutorizacionesList() {
        return auAnexo4LogAutorizacionesList;
    }

    public void setAuAnexo4LogAutorizacionesList(List<AuAnexo4LogAutorizaciones> auAnexo4LogAutorizacionesList) {
        this.auAnexo4LogAutorizacionesList = auAnexo4LogAutorizacionesList;
    }

    @XmlTransient
    public List<CtCtcMedicamentos> getCtCtcMedicamentosList() {
        return ctCtcMedicamentosList;
    }

    public void setCtCtcMedicamentosList(List<CtCtcMedicamentos> ctCtcMedicamentosList) {
        this.ctCtcMedicamentosList = ctCtcMedicamentosList;
    }

    @XmlTransient
    public List<CtCtcMedicamentos> getCtCtcMedicamentosList1() {
        return ctCtcMedicamentosList1;
    }

    public void setCtCtcMedicamentosList1(List<CtCtcMedicamentos> ctCtcMedicamentosList1) {
        this.ctCtcMedicamentosList1 = ctCtcMedicamentosList1;
    }

    @XmlTransient
    public List<CmRipsProcedimientos> getCmRipsProcedimientosList() {
        return cmRipsProcedimientosList;
    }

    public void setCmRipsProcedimientosList(List<CmRipsProcedimientos> cmRipsProcedimientosList) {
        this.cmRipsProcedimientosList = cmRipsProcedimientosList;
    }

    @XmlTransient
    public List<AcAuditoriasProcedimientos> getAcAuditoriasProcedimientosList() {
        return acAuditoriasProcedimientosList;
    }

    public void setAcAuditoriasProcedimientosList(List<AcAuditoriasProcedimientos> acAuditoriasProcedimientosList) {
        this.acAuditoriasProcedimientosList = acAuditoriasProcedimientosList;
    }

    @XmlTransient
    public List<CtMipresEvaluacionProcedimientos> getCtMipresEvaluacionProcedimientosList() {
        return ctMipresEvaluacionProcedimientosList;
    }

    public void setCtMipresEvaluacionProcedimientosList(List<CtMipresEvaluacionProcedimientos> ctMipresEvaluacionProcedimientosList) {
        this.ctMipresEvaluacionProcedimientosList = ctMipresEvaluacionProcedimientosList;
    }

    @XmlTransient
    public List<RexConciliacionesRecobrosDetalles> getRexConciliacionesRecobrosDetallesList() {
        return rexConciliacionesRecobrosDetallesList;
    }

    public void setRexConciliacionesRecobrosDetallesList(List<RexConciliacionesRecobrosDetalles> rexConciliacionesRecobrosDetallesList) {
        this.rexConciliacionesRecobrosDetallesList = rexConciliacionesRecobrosDetallesList;
    }

    public MaConceptosContables getIdConceptoContableEvento() {
        return idConceptoContableEvento;
    }

    public void setIdConceptoContableEvento(MaConceptosContables idConceptoContableEvento) {
        this.idConceptoContableEvento = idConceptoContableEvento;
    }

    public MaConceptosContables getIdConceptoContableCapita() {
        return idConceptoContableCapita;
    }

    public void setIdConceptoContableCapita(MaConceptosContables idConceptoContableCapita) {
        this.idConceptoContableCapita = idConceptoContableCapita;
    }

    @XmlTransient
    public List<CtMipresEvaluacionDispositivos> getCtMipresEvaluacionDispositivosList() {
        return ctMipresEvaluacionDispositivosList;
    }

    public void setCtMipresEvaluacionDispositivosList(List<CtMipresEvaluacionDispositivos> ctMipresEvaluacionDispositivosList) {
        this.ctMipresEvaluacionDispositivosList = ctMipresEvaluacionDispositivosList;
    }

    @XmlTransient
    public List<CtMipresEvaluacionMedicamentos> getCtMipresEvaluacionMedicamentosList() {
        return ctMipresEvaluacionMedicamentosList;
    }

    public void setCtMipresEvaluacionMedicamentosList(List<CtMipresEvaluacionMedicamentos> ctMipresEvaluacionMedicamentosList) {
        this.ctMipresEvaluacionMedicamentosList = ctMipresEvaluacionMedicamentosList;
    }

    @XmlTransient
    public List<RexRecobros> getRexRecobrosList() {
        return rexRecobrosList;
    }

    public void setRexRecobrosList(List<RexRecobros> rexRecobrosList) {
        this.rexRecobrosList = rexRecobrosList;
    }

    @XmlTransient
    public List<CmRespuestasGlosasDetalles> getCmRespuestasGlosasDetallesList() {
        return cmRespuestasGlosasDetallesList;
    }

    public void setCmRespuestasGlosasDetallesList(List<CmRespuestasGlosasDetalles> cmRespuestasGlosasDetallesList) {
        this.cmRespuestasGlosasDetallesList = cmRespuestasGlosasDetallesList;
    }

    @XmlTransient
    public List<CmHomoloMedicamentos> getCmHomoloMedicamentosList() {
        return cmHomoloMedicamentosList;
    }

    public void setCmHomoloMedicamentosList(List<CmHomoloMedicamentos> cmHomoloMedicamentosList) {
        this.cmHomoloMedicamentosList = cmHomoloMedicamentosList;
    }

    @XmlTransient
    public List<AcAuditoriasEvoluciones> getAcAuditoriasEvolucionesList() {
        return acAuditoriasEvolucionesList;
    }

    public void setAcAuditoriasEvolucionesList(List<AcAuditoriasEvoluciones> acAuditoriasEvolucionesList) {
        this.acAuditoriasEvolucionesList = acAuditoriasEvolucionesList;
    }

    @XmlTransient
    public List<AuAnexo3> getAuAnexo3List() {
        return auAnexo3List;
    }

    public void setAuAnexo3List(List<AuAnexo3> auAnexo3List) {
        this.auAnexo3List = auAnexo3List;
    }

    @XmlTransient
    public List<AuAnexo4LogAnulaciones> getAuAnexo4LogAnulacionesList() {
        return auAnexo4LogAnulacionesList;
    }

    public void setAuAnexo4LogAnulacionesList(List<AuAnexo4LogAnulaciones> auAnexo4LogAnulacionesList) {
        this.auAnexo4LogAnulacionesList = auAnexo4LogAnulacionesList;
    }

    @XmlTransient
    public List<CtMipresEvaluacionComplementarios> getCtMipresEvaluacionComplementariosList() {
        return ctMipresEvaluacionComplementariosList;
    }

    public void setCtMipresEvaluacionComplementariosList(List<CtMipresEvaluacionComplementarios> ctMipresEvaluacionComplementariosList) {
        this.ctMipresEvaluacionComplementariosList = ctMipresEvaluacionComplementariosList;
    }

    @XmlTransient
    public List<AuAnexo4> getAuAnexo4List() {
        return auAnexo4List;
    }

    public void setAuAnexo4List(List<AuAnexo4> auAnexo4List) {
        this.auAnexo4List = auAnexo4List;
    }

    @XmlTransient
    public List<CtMipresEvaluacionNutricionales> getCtMipresEvaluacionNutricionalesList() {
        return ctMipresEvaluacionNutricionalesList;
    }

    public void setCtMipresEvaluacionNutricionalesList(List<CtMipresEvaluacionNutricionales> ctMipresEvaluacionNutricionalesList) {
        this.ctMipresEvaluacionNutricionalesList = ctMipresEvaluacionNutricionalesList;
    }

    @XmlTransient
    public List<CoContratosIpsDetalle> getCoContratosIpsDetalleList() {
        return coContratosIpsDetalleList;
    }

    public void setCoContratosIpsDetalleList(List<CoContratosIpsDetalle> coContratosIpsDetalleList) {
        this.coContratosIpsDetalleList = coContratosIpsDetalleList;
    }

    @XmlTransient
    public List<CtCtcProcedimientos> getCtCtcProcedimientosList() {
        return ctCtcProcedimientosList;
    }

    public void setCtCtcProcedimientosList(List<CtCtcProcedimientos> ctCtcProcedimientosList) {
        this.ctCtcProcedimientosList = ctCtcProcedimientosList;
    }

    @XmlTransient
    public List<CtCtcProcedimientos> getCtCtcProcedimientosList1() {
        return ctCtcProcedimientosList1;
    }

    public void setCtCtcProcedimientosList1(List<CtCtcProcedimientos> ctCtcProcedimientosList1) {
        this.ctCtcProcedimientosList1 = ctCtcProcedimientosList1;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idServicio != null ? idServicio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaServicios)) {
            return false;
        }
        MaServicios other = (MaServicios) object;
        if ((this.idServicio == null && other.idServicio != null) || (this.idServicio != null && !this.idServicio.equals(other.idServicio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaServicios[ idServicio=" + idServicio + " ]";
    }
    
}
