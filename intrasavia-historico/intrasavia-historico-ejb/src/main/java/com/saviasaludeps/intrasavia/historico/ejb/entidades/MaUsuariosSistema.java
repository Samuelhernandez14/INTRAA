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
@Table(name = "ma_usuarios_sistema")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaUsuariosSistema.findAll", query = "SELECT m FROM MaUsuariosSistema m"),
    @NamedQuery(name = "MaUsuariosSistema.findByIdUsuarioSistema", query = "SELECT m FROM MaUsuariosSistema m WHERE m.idUsuarioSistema = :idUsuarioSistema"),
    @NamedQuery(name = "MaUsuariosSistema.findByCodUsuarioSistema", query = "SELECT m FROM MaUsuariosSistema m WHERE m.codUsuarioSistema = :codUsuarioSistema"),
    @NamedQuery(name = "MaUsuariosSistema.findByNomUsuarioSistema", query = "SELECT m FROM MaUsuariosSistema m WHERE m.nomUsuarioSistema = :nomUsuarioSistema")})
public class MaUsuariosSistema implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_usuario_sistema")
    private Integer idUsuarioSistema;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "cod_usuario_sistema")
    private String codUsuarioSistema;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_usuario_sistema")
    private String nomUsuarioSistema;
    @OneToMany(mappedBy = "idUsuarioSistema", fetch = FetchType.LAZY)
    private List<AcAuditoriasCambiosUbicaciones> acAuditoriasCambiosUbicacionesList;
    @OneToMany(mappedBy = "idUsuarioSistemaUltreg", fetch = FetchType.LAZY)
    private List<AcAuditorias> acAuditoriasList;
    @OneToMany(mappedBy = "idUsuarioSistema", fetch = FetchType.LAZY)
    private List<AcAuditorias> acAuditoriasList1;
    @OneToMany(mappedBy = "idUsuarioSistema", fetch = FetchType.LAZY)
    private List<AuAnexo4LogAutorizaciones> auAnexo4LogAutorizacionesList;
    @OneToMany(mappedBy = "idUsuarioSistema", fetch = FetchType.LAZY)
    private List<ReConciliacionRecobros> reConciliacionRecobrosList;
    @OneToMany(mappedBy = "idUsuarioSistema", fetch = FetchType.LAZY)
    private List<RexConciliacionesRecobros> rexConciliacionesRecobrosList;
    @OneToMany(mappedBy = "idUsuario", fetch = FetchType.LAZY)
    private List<CmCuentasMedicasLote> cmCuentasMedicasLoteList;
    @OneToMany(mappedBy = "idUsuarioSistema", fetch = FetchType.LAZY)
    private List<CtMipresEvaluacionProcedimientos> ctMipresEvaluacionProcedimientosList;
    @OneToMany(mappedBy = "idUsuarioSistema", fetch = FetchType.LAZY)
    private List<CtMipresEvaluacionDispositivos> ctMipresEvaluacionDispositivosList;
    @OneToMany(mappedBy = "idUsuarioSistema", fetch = FetchType.LAZY)
    private List<CtMipresEvaluacionMedicamentos> ctMipresEvaluacionMedicamentosList;
    @OneToMany(mappedBy = "idUsuarioSistema", fetch = FetchType.LAZY)
    private List<AcAuditoriasEvoluciones> acAuditoriasEvolucionesList;
    @OneToMany(mappedBy = "idUsuarioSistema", fetch = FetchType.LAZY)
    private List<AcAuditoriasAtenciones> acAuditoriasAtencionesList;
    @OneToMany(mappedBy = "idUsuarioSistema", fetch = FetchType.LAZY)
    private List<CtMipresEvaluacionComplementarios> ctMipresEvaluacionComplementariosList;
    @OneToMany(mappedBy = "idUsuarioSistema", fetch = FetchType.LAZY)
    private List<AfAfiliadosAnexos> afAfiliadosAnexosList;
    @OneToMany(mappedBy = "idUsuarioSistema", fetch = FetchType.LAZY)
    private List<AcAuditoriasEventosAdversos> acAuditoriasEventosAdversosList;
    @OneToMany(mappedBy = "idUsuarioSistema", fetch = FetchType.LAZY)
    private List<CrContactosAnexos> crContactosAnexosList;
    @OneToMany(mappedBy = "idUsuarioSistema", fetch = FetchType.LAZY)
    private List<CtMipresEvaluacionNutricionales> ctMipresEvaluacionNutricionalesList;
    @OneToMany(mappedBy = "idUsuarioSistema", fetch = FetchType.LAZY)
    private List<CoContratosIpsAnexos> coContratosIpsAnexosList;
    @OneToMany(mappedBy = "idUsuarioSistema", fetch = FetchType.LAZY)
    private List<AuAnexo4Anexos> auAnexo4AnexosList;

    public MaUsuariosSistema() {
    }

    public MaUsuariosSistema(Integer idUsuarioSistema) {
        this.idUsuarioSistema = idUsuarioSistema;
    }

    public MaUsuariosSistema(Integer idUsuarioSistema, String codUsuarioSistema, String nomUsuarioSistema) {
        this.idUsuarioSistema = idUsuarioSistema;
        this.codUsuarioSistema = codUsuarioSistema;
        this.nomUsuarioSistema = nomUsuarioSistema;
    }

    public Integer getIdUsuarioSistema() {
        return idUsuarioSistema;
    }

    public void setIdUsuarioSistema(Integer idUsuarioSistema) {
        this.idUsuarioSistema = idUsuarioSistema;
    }

    public String getCodUsuarioSistema() {
        return codUsuarioSistema;
    }

    public void setCodUsuarioSistema(String codUsuarioSistema) {
        this.codUsuarioSistema = codUsuarioSistema;
    }

    public String getNomUsuarioSistema() {
        return nomUsuarioSistema;
    }

    public void setNomUsuarioSistema(String nomUsuarioSistema) {
        this.nomUsuarioSistema = nomUsuarioSistema;
    }

    @XmlTransient
    public List<AcAuditoriasCambiosUbicaciones> getAcAuditoriasCambiosUbicacionesList() {
        return acAuditoriasCambiosUbicacionesList;
    }

    public void setAcAuditoriasCambiosUbicacionesList(List<AcAuditoriasCambiosUbicaciones> acAuditoriasCambiosUbicacionesList) {
        this.acAuditoriasCambiosUbicacionesList = acAuditoriasCambiosUbicacionesList;
    }

    @XmlTransient
    public List<AcAuditorias> getAcAuditoriasList() {
        return acAuditoriasList;
    }

    public void setAcAuditoriasList(List<AcAuditorias> acAuditoriasList) {
        this.acAuditoriasList = acAuditoriasList;
    }

    @XmlTransient
    public List<AcAuditorias> getAcAuditoriasList1() {
        return acAuditoriasList1;
    }

    public void setAcAuditoriasList1(List<AcAuditorias> acAuditoriasList1) {
        this.acAuditoriasList1 = acAuditoriasList1;
    }

    @XmlTransient
    public List<AuAnexo4LogAutorizaciones> getAuAnexo4LogAutorizacionesList() {
        return auAnexo4LogAutorizacionesList;
    }

    public void setAuAnexo4LogAutorizacionesList(List<AuAnexo4LogAutorizaciones> auAnexo4LogAutorizacionesList) {
        this.auAnexo4LogAutorizacionesList = auAnexo4LogAutorizacionesList;
    }

    @XmlTransient
    public List<ReConciliacionRecobros> getReConciliacionRecobrosList() {
        return reConciliacionRecobrosList;
    }

    public void setReConciliacionRecobrosList(List<ReConciliacionRecobros> reConciliacionRecobrosList) {
        this.reConciliacionRecobrosList = reConciliacionRecobrosList;
    }

    @XmlTransient
    public List<RexConciliacionesRecobros> getRexConciliacionesRecobrosList() {
        return rexConciliacionesRecobrosList;
    }

    public void setRexConciliacionesRecobrosList(List<RexConciliacionesRecobros> rexConciliacionesRecobrosList) {
        this.rexConciliacionesRecobrosList = rexConciliacionesRecobrosList;
    }

    @XmlTransient
    public List<CmCuentasMedicasLote> getCmCuentasMedicasLoteList() {
        return cmCuentasMedicasLoteList;
    }

    public void setCmCuentasMedicasLoteList(List<CmCuentasMedicasLote> cmCuentasMedicasLoteList) {
        this.cmCuentasMedicasLoteList = cmCuentasMedicasLoteList;
    }

    @XmlTransient
    public List<CtMipresEvaluacionProcedimientos> getCtMipresEvaluacionProcedimientosList() {
        return ctMipresEvaluacionProcedimientosList;
    }

    public void setCtMipresEvaluacionProcedimientosList(List<CtMipresEvaluacionProcedimientos> ctMipresEvaluacionProcedimientosList) {
        this.ctMipresEvaluacionProcedimientosList = ctMipresEvaluacionProcedimientosList;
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
    public List<AcAuditoriasEvoluciones> getAcAuditoriasEvolucionesList() {
        return acAuditoriasEvolucionesList;
    }

    public void setAcAuditoriasEvolucionesList(List<AcAuditoriasEvoluciones> acAuditoriasEvolucionesList) {
        this.acAuditoriasEvolucionesList = acAuditoriasEvolucionesList;
    }

    @XmlTransient
    public List<AcAuditoriasAtenciones> getAcAuditoriasAtencionesList() {
        return acAuditoriasAtencionesList;
    }

    public void setAcAuditoriasAtencionesList(List<AcAuditoriasAtenciones> acAuditoriasAtencionesList) {
        this.acAuditoriasAtencionesList = acAuditoriasAtencionesList;
    }

    @XmlTransient
    public List<CtMipresEvaluacionComplementarios> getCtMipresEvaluacionComplementariosList() {
        return ctMipresEvaluacionComplementariosList;
    }

    public void setCtMipresEvaluacionComplementariosList(List<CtMipresEvaluacionComplementarios> ctMipresEvaluacionComplementariosList) {
        this.ctMipresEvaluacionComplementariosList = ctMipresEvaluacionComplementariosList;
    }

    @XmlTransient
    public List<AfAfiliadosAnexos> getAfAfiliadosAnexosList() {
        return afAfiliadosAnexosList;
    }

    public void setAfAfiliadosAnexosList(List<AfAfiliadosAnexos> afAfiliadosAnexosList) {
        this.afAfiliadosAnexosList = afAfiliadosAnexosList;
    }

    @XmlTransient
    public List<AcAuditoriasEventosAdversos> getAcAuditoriasEventosAdversosList() {
        return acAuditoriasEventosAdversosList;
    }

    public void setAcAuditoriasEventosAdversosList(List<AcAuditoriasEventosAdversos> acAuditoriasEventosAdversosList) {
        this.acAuditoriasEventosAdversosList = acAuditoriasEventosAdversosList;
    }

    @XmlTransient
    public List<CrContactosAnexos> getCrContactosAnexosList() {
        return crContactosAnexosList;
    }

    public void setCrContactosAnexosList(List<CrContactosAnexos> crContactosAnexosList) {
        this.crContactosAnexosList = crContactosAnexosList;
    }

    @XmlTransient
    public List<CtMipresEvaluacionNutricionales> getCtMipresEvaluacionNutricionalesList() {
        return ctMipresEvaluacionNutricionalesList;
    }

    public void setCtMipresEvaluacionNutricionalesList(List<CtMipresEvaluacionNutricionales> ctMipresEvaluacionNutricionalesList) {
        this.ctMipresEvaluacionNutricionalesList = ctMipresEvaluacionNutricionalesList;
    }

    @XmlTransient
    public List<CoContratosIpsAnexos> getCoContratosIpsAnexosList() {
        return coContratosIpsAnexosList;
    }

    public void setCoContratosIpsAnexosList(List<CoContratosIpsAnexos> coContratosIpsAnexosList) {
        this.coContratosIpsAnexosList = coContratosIpsAnexosList;
    }

    @XmlTransient
    public List<AuAnexo4Anexos> getAuAnexo4AnexosList() {
        return auAnexo4AnexosList;
    }

    public void setAuAnexo4AnexosList(List<AuAnexo4Anexos> auAnexo4AnexosList) {
        this.auAnexo4AnexosList = auAnexo4AnexosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUsuarioSistema != null ? idUsuarioSistema.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaUsuariosSistema)) {
            return false;
        }
        MaUsuariosSistema other = (MaUsuariosSistema) object;
        if ((this.idUsuarioSistema == null && other.idUsuarioSistema != null) || (this.idUsuarioSistema != null && !this.idUsuarioSistema.equals(other.idUsuarioSistema))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaUsuariosSistema[ idUsuarioSistema=" + idUsuarioSistema + " ]";
    }
    
}
