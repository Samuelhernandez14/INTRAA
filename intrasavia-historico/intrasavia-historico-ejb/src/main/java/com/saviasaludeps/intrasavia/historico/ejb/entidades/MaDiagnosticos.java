/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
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
 * @author Fabian Coronel
 */
@Entity
@Table(name = "ma_diagnosticos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaDiagnosticos.findAll", query = "SELECT m FROM MaDiagnosticos m"),
    @NamedQuery(name = "MaDiagnosticos.findByIdDiagnostico", query = "SELECT m FROM MaDiagnosticos m WHERE m.idDiagnostico = :idDiagnostico"),
    @NamedQuery(name = "MaDiagnosticos.findByCodDiagnostico", query = "SELECT m FROM MaDiagnosticos m WHERE m.codDiagnostico = :codDiagnostico"),
    @NamedQuery(name = "MaDiagnosticos.findByNomDiagnostico", query = "SELECT m FROM MaDiagnosticos m WHERE m.nomDiagnostico = :nomDiagnostico"),
    @NamedQuery(name = "MaDiagnosticos.findByCodCategoria", query = "SELECT m FROM MaDiagnosticos m WHERE m.codCategoria = :codCategoria"),
    @NamedQuery(name = "MaDiagnosticos.findByAsterisco", query = "SELECT m FROM MaDiagnosticos m WHERE m.asterisco = :asterisco"),
    @NamedQuery(name = "MaDiagnosticos.findByDaga", query = "SELECT m FROM MaDiagnosticos m WHERE m.daga = :daga"),
    @NamedQuery(name = "MaDiagnosticos.findByEstado", query = "SELECT m FROM MaDiagnosticos m WHERE m.estado = :estado"),
    @NamedQuery(name = "MaDiagnosticos.findByCaInfantil", query = "SELECT m FROM MaDiagnosticos m WHERE m.caInfantil = :caInfantil")})
public class MaDiagnosticos implements Serializable {

    @OneToMany(mappedBy = "idDiagnostico")
    private List<CtMipresPrescripcionTutelas> ctMipresPrescripcionTutelasList;
    @OneToMany(mappedBy = "idDiagnostico1")
    private List<CtMipresPrescripcionTutelas> ctMipresPrescripcionTutelasList1;
    @OneToMany(mappedBy = "idDiagnostico2")
    private List<CtMipresPrescripcionTutelas> ctMipresPrescripcionTutelasList2;
    @OneToMany(mappedBy = "iddiagnosticoMot")
    private List<CtMipresPrescripcionTutelas> ctMipresPrescripcionTutelasList3;
    @OneToMany(mappedBy = "iddiagnosticoMotS2")
    private List<CtMipresPrescripcionTutelas> ctMipresPrescripcionTutelasList4;
    @OneToMany(mappedBy = "iddiagnosticoMotS3")
    private List<CtMipresPrescripcionTutelas> ctMipresPrescripcionTutelasList5;
    @OneToMany(mappedBy = "idDiagnostico")
    private List<CtMipresPrescripcion> ctMipresPrescripcionList;
    @OneToMany(mappedBy = "idDiagnostico1")
    private List<CtMipresPrescripcion> ctMipresPrescripcionList1;
    @OneToMany(mappedBy = "idDiagnostico2")
    private List<CtMipresPrescripcion> ctMipresPrescripcionList2;
    @OneToMany(mappedBy = "idDiagnostico")
    private List<CtCtcMedicamentos> ctCtcMedicamentosList;
    @OneToMany(mappedBy = "idDiagnostico")
    private List<CtCtcProcedimientos> ctCtcProcedimientosList;

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_diagnostico")
    private Integer idDiagnostico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "cod_diagnostico")
    private String codDiagnostico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1000)
    @Column(name = "nom_diagnostico")
    private String nomDiagnostico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 3)
    @Column(name = "cod_categoria")
    private String codCategoria;
    @Size(max = 10)
    @Column(name = "asterisco")
    private String asterisco;
    @Size(max = 10)
    @Column(name = "daga")
    private String daga;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "estado")
    private String estado;
    @Column(name = "ca_infantil")
    private Integer caInfantil;
    @OneToMany(mappedBy = "idDiagnostico")
    private List<AfAfiliadosAltoCosto> afAfiliadosAltoCostoList;
    @OneToMany(mappedBy = "idDiagnostico")
    private List<AcAuditoriasEvoluciones> acAuditoriasEvolucionesList;
    @OneToMany(mappedBy = "idDiagnostico")
    private List<AuAnexo3> auAnexo3List;
    @OneToMany(mappedBy = "idDiagnostico1")
    private List<AuAnexo3> auAnexo3List1;
    @OneToMany(mappedBy = "idDiagnostico2")
    private List<AuAnexo3> auAnexo3List2;
    @OneToMany(mappedBy = "idDiagnostico")
    private List<AuAnexo4> auAnexo4List;
    @OneToMany(mappedBy = "idDiagnosticoPpal")
    private List<CmDetallesDiagnosticos> cmDetallesDiagnosticosList;
    @OneToMany(mappedBy = "idDiagnosticoRel1")
    private List<CmDetallesDiagnosticos> cmDetallesDiagnosticosList1;
    @OneToMany(mappedBy = "idDiagnosticoRel2")
    private List<CmDetallesDiagnosticos> cmDetallesDiagnosticosList2;
    @OneToMany(mappedBy = "idDiagnosticoRel3")
    private List<CmDetallesDiagnosticos> cmDetallesDiagnosticosList3;
    @OneToMany(mappedBy = "idDiagnostico")
    private List<CrContactosDatosClinicos> crContactosDatosClinicosList;
    @OneToMany(mappedBy = "idDiagnostico1")
    private List<CrContactosDatosClinicos> crContactosDatosClinicosList1;
    @OneToMany(mappedBy = "idDiagnostico2")
    private List<CrContactosDatosClinicos> crContactosDatosClinicosList2;

    public MaDiagnosticos() {
    }

    public MaDiagnosticos(Integer idDiagnostico) {
        this.idDiagnostico = idDiagnostico;
    }

    public MaDiagnosticos(Integer idDiagnostico, String codDiagnostico, String nomDiagnostico, String codCategoria, String estado) {
        this.idDiagnostico = idDiagnostico;
        this.codDiagnostico = codDiagnostico;
        this.nomDiagnostico = nomDiagnostico;
        this.codCategoria = codCategoria;
        this.estado = estado;
    }

    public Integer getIdDiagnostico() {
        return idDiagnostico;
    }

    public void setIdDiagnostico(Integer idDiagnostico) {
        this.idDiagnostico = idDiagnostico;
    }

    public String getCodDiagnostico() {
        return codDiagnostico;
    }

    public void setCodDiagnostico(String codDiagnostico) {
        this.codDiagnostico = codDiagnostico;
    }

    public String getNomDiagnostico() {
        return nomDiagnostico;
    }

    public void setNomDiagnostico(String nomDiagnostico) {
        this.nomDiagnostico = nomDiagnostico;
    }

    public String getCodCategoria() {
        return codCategoria;
    }

    public void setCodCategoria(String codCategoria) {
        this.codCategoria = codCategoria;
    }

    public String getAsterisco() {
        return asterisco;
    }

    public void setAsterisco(String asterisco) {
        this.asterisco = asterisco;
    }

    public String getDaga() {
        return daga;
    }

    public void setDaga(String daga) {
        this.daga = daga;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Integer getCaInfantil() {
        return caInfantil;
    }

    public void setCaInfantil(Integer caInfantil) {
        this.caInfantil = caInfantil;
    }

    @XmlTransient
    public List<AfAfiliadosAltoCosto> getAfAfiliadosAltoCostoList() {
        return afAfiliadosAltoCostoList;
    }

    public void setAfAfiliadosAltoCostoList(List<AfAfiliadosAltoCosto> afAfiliadosAltoCostoList) {
        this.afAfiliadosAltoCostoList = afAfiliadosAltoCostoList;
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
    public List<AuAnexo3> getAuAnexo3List1() {
        return auAnexo3List1;
    }

    public void setAuAnexo3List1(List<AuAnexo3> auAnexo3List1) {
        this.auAnexo3List1 = auAnexo3List1;
    }

    @XmlTransient
    public List<AuAnexo3> getAuAnexo3List2() {
        return auAnexo3List2;
    }

    public void setAuAnexo3List2(List<AuAnexo3> auAnexo3List2) {
        this.auAnexo3List2 = auAnexo3List2;
    }

    @XmlTransient
    public List<AuAnexo4> getAuAnexo4List() {
        return auAnexo4List;
    }

    public void setAuAnexo4List(List<AuAnexo4> auAnexo4List) {
        this.auAnexo4List = auAnexo4List;
    }

    @XmlTransient
    public List<CmDetallesDiagnosticos> getCmDetallesDiagnosticosList() {
        return cmDetallesDiagnosticosList;
    }

    public void setCmDetallesDiagnosticosList(List<CmDetallesDiagnosticos> cmDetallesDiagnosticosList) {
        this.cmDetallesDiagnosticosList = cmDetallesDiagnosticosList;
    }

    @XmlTransient
    public List<CmDetallesDiagnosticos> getCmDetallesDiagnosticosList1() {
        return cmDetallesDiagnosticosList1;
    }

    public void setCmDetallesDiagnosticosList1(List<CmDetallesDiagnosticos> cmDetallesDiagnosticosList1) {
        this.cmDetallesDiagnosticosList1 = cmDetallesDiagnosticosList1;
    }

    @XmlTransient
    public List<CmDetallesDiagnosticos> getCmDetallesDiagnosticosList2() {
        return cmDetallesDiagnosticosList2;
    }

    public void setCmDetallesDiagnosticosList2(List<CmDetallesDiagnosticos> cmDetallesDiagnosticosList2) {
        this.cmDetallesDiagnosticosList2 = cmDetallesDiagnosticosList2;
    }

    @XmlTransient
    public List<CmDetallesDiagnosticos> getCmDetallesDiagnosticosList3() {
        return cmDetallesDiagnosticosList3;
    }

    public void setCmDetallesDiagnosticosList3(List<CmDetallesDiagnosticos> cmDetallesDiagnosticosList3) {
        this.cmDetallesDiagnosticosList3 = cmDetallesDiagnosticosList3;
    }

    @XmlTransient
    public List<CrContactosDatosClinicos> getCrContactosDatosClinicosList() {
        return crContactosDatosClinicosList;
    }

    public void setCrContactosDatosClinicosList(List<CrContactosDatosClinicos> crContactosDatosClinicosList) {
        this.crContactosDatosClinicosList = crContactosDatosClinicosList;
    }

    @XmlTransient
    public List<CrContactosDatosClinicos> getCrContactosDatosClinicosList1() {
        return crContactosDatosClinicosList1;
    }

    public void setCrContactosDatosClinicosList1(List<CrContactosDatosClinicos> crContactosDatosClinicosList1) {
        this.crContactosDatosClinicosList1 = crContactosDatosClinicosList1;
    }

    @XmlTransient
    public List<CrContactosDatosClinicos> getCrContactosDatosClinicosList2() {
        return crContactosDatosClinicosList2;
    }

    public void setCrContactosDatosClinicosList2(List<CrContactosDatosClinicos> crContactosDatosClinicosList2) {
        this.crContactosDatosClinicosList2 = crContactosDatosClinicosList2;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDiagnostico != null ? idDiagnostico.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaDiagnosticos)) {
            return false;
        }
        MaDiagnosticos other = (MaDiagnosticos) object;
        if ((this.idDiagnostico == null && other.idDiagnostico != null) || (this.idDiagnostico != null && !this.idDiagnostico.equals(other.idDiagnostico))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaDiagnosticos[ idDiagnostico=" + idDiagnostico + " ]";
    }

    @XmlTransient
    public List<CtMipresPrescripcionTutelas> getCtMipresPrescripcionTutelasList() {
        return ctMipresPrescripcionTutelasList;
    }

    public void setCtMipresPrescripcionTutelasList(List<CtMipresPrescripcionTutelas> ctMipresPrescripcionTutelasList) {
        this.ctMipresPrescripcionTutelasList = ctMipresPrescripcionTutelasList;
    }

    @XmlTransient
    public List<CtMipresPrescripcionTutelas> getCtMipresPrescripcionTutelasList1() {
        return ctMipresPrescripcionTutelasList1;
    }

    public void setCtMipresPrescripcionTutelasList1(List<CtMipresPrescripcionTutelas> ctMipresPrescripcionTutelasList1) {
        this.ctMipresPrescripcionTutelasList1 = ctMipresPrescripcionTutelasList1;
    }

    @XmlTransient
    public List<CtMipresPrescripcionTutelas> getCtMipresPrescripcionTutelasList2() {
        return ctMipresPrescripcionTutelasList2;
    }

    public void setCtMipresPrescripcionTutelasList2(List<CtMipresPrescripcionTutelas> ctMipresPrescripcionTutelasList2) {
        this.ctMipresPrescripcionTutelasList2 = ctMipresPrescripcionTutelasList2;
    }

    @XmlTransient
    public List<CtMipresPrescripcionTutelas> getCtMipresPrescripcionTutelasList3() {
        return ctMipresPrescripcionTutelasList3;
    }

    public void setCtMipresPrescripcionTutelasList3(List<CtMipresPrescripcionTutelas> ctMipresPrescripcionTutelasList3) {
        this.ctMipresPrescripcionTutelasList3 = ctMipresPrescripcionTutelasList3;
    }

    @XmlTransient
    public List<CtMipresPrescripcionTutelas> getCtMipresPrescripcionTutelasList4() {
        return ctMipresPrescripcionTutelasList4;
    }

    public void setCtMipresPrescripcionTutelasList4(List<CtMipresPrescripcionTutelas> ctMipresPrescripcionTutelasList4) {
        this.ctMipresPrescripcionTutelasList4 = ctMipresPrescripcionTutelasList4;
    }

    @XmlTransient
    public List<CtMipresPrescripcionTutelas> getCtMipresPrescripcionTutelasList5() {
        return ctMipresPrescripcionTutelasList5;
    }

    public void setCtMipresPrescripcionTutelasList5(List<CtMipresPrescripcionTutelas> ctMipresPrescripcionTutelasList5) {
        this.ctMipresPrescripcionTutelasList5 = ctMipresPrescripcionTutelasList5;
    }

    @XmlTransient
    public List<CtMipresPrescripcion> getCtMipresPrescripcionList() {
        return ctMipresPrescripcionList;
    }

    public void setCtMipresPrescripcionList(List<CtMipresPrescripcion> ctMipresPrescripcionList) {
        this.ctMipresPrescripcionList = ctMipresPrescripcionList;
    }

    @XmlTransient
    public List<CtMipresPrescripcion> getCtMipresPrescripcionList1() {
        return ctMipresPrescripcionList1;
    }

    public void setCtMipresPrescripcionList1(List<CtMipresPrescripcion> ctMipresPrescripcionList1) {
        this.ctMipresPrescripcionList1 = ctMipresPrescripcionList1;
    }

    @XmlTransient
    public List<CtMipresPrescripcion> getCtMipresPrescripcionList2() {
        return ctMipresPrescripcionList2;
    }

    public void setCtMipresPrescripcionList2(List<CtMipresPrescripcion> ctMipresPrescripcionList2) {
        this.ctMipresPrescripcionList2 = ctMipresPrescripcionList2;
    }

    @XmlTransient
    public List<CtCtcMedicamentos> getCtCtcMedicamentosList() {
        return ctCtcMedicamentosList;
    }

    public void setCtCtcMedicamentosList(List<CtCtcMedicamentos> ctCtcMedicamentosList) {
        this.ctCtcMedicamentosList = ctCtcMedicamentosList;
    }

    @XmlTransient
    public List<CtCtcProcedimientos> getCtCtcProcedimientosList() {
        return ctCtcProcedimientosList;
    }

    public void setCtCtcProcedimientosList(List<CtCtcProcedimientos> ctCtcProcedimientosList) {
        this.ctCtcProcedimientosList = ctCtcProcedimientosList;
    }
    
}
