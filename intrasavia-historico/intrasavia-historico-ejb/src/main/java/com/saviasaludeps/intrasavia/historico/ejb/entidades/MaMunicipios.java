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
@Table(name = "ma_municipios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaMunicipios.findAll", query = "SELECT m FROM MaMunicipios m"),
    @NamedQuery(name = "MaMunicipios.findByIdMunicipio", query = "SELECT m FROM MaMunicipios m WHERE m.idMunicipio = :idMunicipio"),
    @NamedQuery(name = "MaMunicipios.findByCodMunicipio", query = "SELECT m FROM MaMunicipios m WHERE m.codMunicipio = :codMunicipio"),
    @NamedQuery(name = "MaMunicipios.findByNomMunicipio", query = "SELECT m FROM MaMunicipios m WHERE m.nomMunicipio = :nomMunicipio"),
    @NamedQuery(name = "MaMunicipios.findByDescRegion", query = "SELECT m FROM MaMunicipios m WHERE m.descRegion = :descRegion"),
    @NamedQuery(name = "MaMunicipios.findByCodDepartamento", query = "SELECT m FROM MaMunicipios m WHERE m.codDepartamento = :codDepartamento")})
public class MaMunicipios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_municipio")
    private Integer idMunicipio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "cod_municipio")
    private String codMunicipio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_municipio")
    private String nomMunicipio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "desc_region")
    private String descRegion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "cod_departamento")
    private String codDepartamento;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<AfAfiliadosAltoCosto> afAfiliadosAltoCostoList;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<PqeCasos> pqeCasosList;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<AcAuditorias> acAuditoriasList;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<CrContactosFallidos> crContactosFallidosList;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<CoIpsSedes> coIpsSedesList;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<CtCtcMedicamentos> ctCtcMedicamentosList;
    @JoinColumn(name = "id_departamento", referencedColumnName = "id_departamento")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaDepartamentos idDepartamento;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<AfAfiliadosPortabilidad> afAfiliadosPortabilidadList;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<RexConciliacionesRecobros> rexConciliacionesRecobrosList;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<RexConciliacionesRecobrosDetalles> rexConciliacionesRecobrosDetallesList;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<CtMipresPrescripcion> ctMipresPrescripcionList;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<CrAcciones> crAccionesList;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<CrContactos> crContactosList;
    @OneToMany(mappedBy = "idCodMunicipio", fetch = FetchType.LAZY)
    private List<AfAfiliados> afAfiliadosList;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<CoContratosIpsCobertura> coContratosIpsCoberturaList;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<RexRecobros> rexRecobrosList;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<ReRecobros> reRecobrosList;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<AuAnexo3> auAnexo3List;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<AuAnexo4> auAnexo4List;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<CoIps> coIpsList;
    @OneToMany(mappedBy = "idMunicipio", fetch = FetchType.LAZY)
    private List<CtCtcProcedimientos> ctCtcProcedimientosList;

    public MaMunicipios() {
    }

    public MaMunicipios(Integer idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public MaMunicipios(Integer idMunicipio, String codMunicipio, String nomMunicipio, String descRegion, String codDepartamento) {
        this.idMunicipio = idMunicipio;
        this.codMunicipio = codMunicipio;
        this.nomMunicipio = nomMunicipio;
        this.descRegion = descRegion;
        this.codDepartamento = codDepartamento;
    }

    public Integer getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(Integer idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public String getCodMunicipio() {
        return codMunicipio;
    }

    public void setCodMunicipio(String codMunicipio) {
        this.codMunicipio = codMunicipio;
    }

    public String getNomMunicipio() {
        return nomMunicipio;
    }

    public void setNomMunicipio(String nomMunicipio) {
        this.nomMunicipio = nomMunicipio;
    }

    public String getDescRegion() {
        return descRegion;
    }

    public void setDescRegion(String descRegion) {
        this.descRegion = descRegion;
    }

    public String getCodDepartamento() {
        return codDepartamento;
    }

    public void setCodDepartamento(String codDepartamento) {
        this.codDepartamento = codDepartamento;
    }

    @XmlTransient
    public List<AfAfiliadosAltoCosto> getAfAfiliadosAltoCostoList() {
        return afAfiliadosAltoCostoList;
    }

    public void setAfAfiliadosAltoCostoList(List<AfAfiliadosAltoCosto> afAfiliadosAltoCostoList) {
        this.afAfiliadosAltoCostoList = afAfiliadosAltoCostoList;
    }

    @XmlTransient
    public List<PqeCasos> getPqeCasosList() {
        return pqeCasosList;
    }

    public void setPqeCasosList(List<PqeCasos> pqeCasosList) {
        this.pqeCasosList = pqeCasosList;
    }

    @XmlTransient
    public List<AcAuditorias> getAcAuditoriasList() {
        return acAuditoriasList;
    }

    public void setAcAuditoriasList(List<AcAuditorias> acAuditoriasList) {
        this.acAuditoriasList = acAuditoriasList;
    }

    @XmlTransient
    public List<CrContactosFallidos> getCrContactosFallidosList() {
        return crContactosFallidosList;
    }

    public void setCrContactosFallidosList(List<CrContactosFallidos> crContactosFallidosList) {
        this.crContactosFallidosList = crContactosFallidosList;
    }

    @XmlTransient
    public List<CoIpsSedes> getCoIpsSedesList() {
        return coIpsSedesList;
    }

    public void setCoIpsSedesList(List<CoIpsSedes> coIpsSedesList) {
        this.coIpsSedesList = coIpsSedesList;
    }

    @XmlTransient
    public List<CtCtcMedicamentos> getCtCtcMedicamentosList() {
        return ctCtcMedicamentosList;
    }

    public void setCtCtcMedicamentosList(List<CtCtcMedicamentos> ctCtcMedicamentosList) {
        this.ctCtcMedicamentosList = ctCtcMedicamentosList;
    }

    public MaDepartamentos getIdDepartamento() {
        return idDepartamento;
    }

    public void setIdDepartamento(MaDepartamentos idDepartamento) {
        this.idDepartamento = idDepartamento;
    }

    @XmlTransient
    public List<AfAfiliadosPortabilidad> getAfAfiliadosPortabilidadList() {
        return afAfiliadosPortabilidadList;
    }

    public void setAfAfiliadosPortabilidadList(List<AfAfiliadosPortabilidad> afAfiliadosPortabilidadList) {
        this.afAfiliadosPortabilidadList = afAfiliadosPortabilidadList;
    }

    @XmlTransient
    public List<RexConciliacionesRecobros> getRexConciliacionesRecobrosList() {
        return rexConciliacionesRecobrosList;
    }

    public void setRexConciliacionesRecobrosList(List<RexConciliacionesRecobros> rexConciliacionesRecobrosList) {
        this.rexConciliacionesRecobrosList = rexConciliacionesRecobrosList;
    }

    @XmlTransient
    public List<RexConciliacionesRecobrosDetalles> getRexConciliacionesRecobrosDetallesList() {
        return rexConciliacionesRecobrosDetallesList;
    }

    public void setRexConciliacionesRecobrosDetallesList(List<RexConciliacionesRecobrosDetalles> rexConciliacionesRecobrosDetallesList) {
        this.rexConciliacionesRecobrosDetallesList = rexConciliacionesRecobrosDetallesList;
    }

    @XmlTransient
    public List<CtMipresPrescripcion> getCtMipresPrescripcionList() {
        return ctMipresPrescripcionList;
    }

    public void setCtMipresPrescripcionList(List<CtMipresPrescripcion> ctMipresPrescripcionList) {
        this.ctMipresPrescripcionList = ctMipresPrescripcionList;
    }

    @XmlTransient
    public List<CrAcciones> getCrAccionesList() {
        return crAccionesList;
    }

    public void setCrAccionesList(List<CrAcciones> crAccionesList) {
        this.crAccionesList = crAccionesList;
    }

    @XmlTransient
    public List<CrContactos> getCrContactosList() {
        return crContactosList;
    }

    public void setCrContactosList(List<CrContactos> crContactosList) {
        this.crContactosList = crContactosList;
    }

    @XmlTransient
    public List<AfAfiliados> getAfAfiliadosList() {
        return afAfiliadosList;
    }

    public void setAfAfiliadosList(List<AfAfiliados> afAfiliadosList) {
        this.afAfiliadosList = afAfiliadosList;
    }

    @XmlTransient
    public List<CoContratosIpsCobertura> getCoContratosIpsCoberturaList() {
        return coContratosIpsCoberturaList;
    }

    public void setCoContratosIpsCoberturaList(List<CoContratosIpsCobertura> coContratosIpsCoberturaList) {
        this.coContratosIpsCoberturaList = coContratosIpsCoberturaList;
    }

    @XmlTransient
    public List<RexRecobros> getRexRecobrosList() {
        return rexRecobrosList;
    }

    public void setRexRecobrosList(List<RexRecobros> rexRecobrosList) {
        this.rexRecobrosList = rexRecobrosList;
    }

    @XmlTransient
    public List<ReRecobros> getReRecobrosList() {
        return reRecobrosList;
    }

    public void setReRecobrosList(List<ReRecobros> reRecobrosList) {
        this.reRecobrosList = reRecobrosList;
    }

    @XmlTransient
    public List<AuAnexo3> getAuAnexo3List() {
        return auAnexo3List;
    }

    public void setAuAnexo3List(List<AuAnexo3> auAnexo3List) {
        this.auAnexo3List = auAnexo3List;
    }

    @XmlTransient
    public List<AuAnexo4> getAuAnexo4List() {
        return auAnexo4List;
    }

    public void setAuAnexo4List(List<AuAnexo4> auAnexo4List) {
        this.auAnexo4List = auAnexo4List;
    }

    @XmlTransient
    public List<CoIps> getCoIpsList() {
        return coIpsList;
    }

    public void setCoIpsList(List<CoIps> coIpsList) {
        this.coIpsList = coIpsList;
    }

    @XmlTransient
    public List<CtCtcProcedimientos> getCtCtcProcedimientosList() {
        return ctCtcProcedimientosList;
    }

    public void setCtCtcProcedimientosList(List<CtCtcProcedimientos> ctCtcProcedimientosList) {
        this.ctCtcProcedimientosList = ctCtcProcedimientosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMunicipio != null ? idMunicipio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaMunicipios)) {
            return false;
        }
        MaMunicipios other = (MaMunicipios) object;
        if ((this.idMunicipio == null && other.idMunicipio != null) || (this.idMunicipio != null && !this.idMunicipio.equals(other.idMunicipio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaMunicipios[ idMunicipio=" + idMunicipio + " ]";
    }
    
}
