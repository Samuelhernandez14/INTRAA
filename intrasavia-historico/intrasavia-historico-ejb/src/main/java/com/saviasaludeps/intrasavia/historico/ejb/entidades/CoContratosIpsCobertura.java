/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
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
 * @author Fabian Coronel
 */
@Entity
@Table(name = "co_contratos_ips_cobertura")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CoContratosIpsCobertura.findAll", query = "SELECT c FROM CoContratosIpsCobertura c"),
    @NamedQuery(name = "CoContratosIpsCobertura.findByIdContratoCobertura", query = "SELECT c FROM CoContratosIpsCobertura c WHERE c.idContratoCobertura = :idContratoCobertura"),
    @NamedQuery(name = "CoContratosIpsCobertura.findByNumContrato", query = "SELECT c FROM CoContratosIpsCobertura c WHERE c.numContrato = :numContrato"),
    @NamedQuery(name = "CoContratosIpsCobertura.findByNumAdicion", query = "SELECT c FROM CoContratosIpsCobertura c WHERE c.numAdicion = :numAdicion"),
    @NamedQuery(name = "CoContratosIpsCobertura.findByRegional", query = "SELECT c FROM CoContratosIpsCobertura c WHERE c.regional = :regional"),
    @NamedQuery(name = "CoContratosIpsCobertura.findByIdMunicipio", query = "SELECT c FROM CoContratosIpsCobertura c WHERE c.idMunicipio = :idMunicipio"),
    @NamedQuery(name = "CoContratosIpsCobertura.findByCodMunicipio", query = "SELECT c FROM CoContratosIpsCobertura c WHERE c.codMunicipio = :codMunicipio"),
    @NamedQuery(name = "CoContratosIpsCobertura.findByModeloContrata", query = "SELECT c FROM CoContratosIpsCobertura c WHERE c.modeloContrata = :modeloContrata"),
    @NamedQuery(name = "CoContratosIpsCobertura.findByFecInicio", query = "SELECT c FROM CoContratosIpsCobertura c WHERE c.fecInicio = :fecInicio"),
    @NamedQuery(name = "CoContratosIpsCobertura.findByFecFinal", query = "SELECT c FROM CoContratosIpsCobertura c WHERE c.fecFinal = :fecFinal"),
    @NamedQuery(name = "CoContratosIpsCobertura.findByIdIpsSede", query = "SELECT c FROM CoContratosIpsCobertura c WHERE c.idIpsSede = :idIpsSede"),
    @NamedQuery(name = "CoContratosIpsCobertura.findByCodHabilitacionSede", query = "SELECT c FROM CoContratosIpsCobertura c WHERE c.codHabilitacionSede = :codHabilitacionSede")})
public class CoContratosIpsCobertura implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_contrato_cobertura")
    private Integer idContratoCobertura;
    @Size(max = 20)
    @Column(name = "num_contrato")
    private String numContrato;
    @Column(name = "num_adicion")
    private Integer numAdicion;
    @Size(max = 30)
    @Column(name = "regional")
    private String regional;
    @Column(name = "id_municipio")
    private Integer idMunicipio;
    @Size(max = 5)
    @Column(name = "cod_municipio")
    private String codMunicipio;
    @Column(name = "modelo_contrata")
    private Integer modeloContrata;
    @Column(name = "fec_inicio")
    @Temporal(TemporalType.DATE)
    private Date fecInicio;
    @Column(name = "fec_final")
    @Temporal(TemporalType.DATE)
    private Date fecFinal;
    @Column(name = "id_ips_sede")
    private Integer idIpsSede;
    @Size(max = 13)
    @Column(name = "cod_habilitacion_sede")
    private String codHabilitacionSede;
    @JoinColumn(name = "id_contrato_ips", referencedColumnName = "id_contrato_ips")
    @ManyToOne
    private CoContratosIps idContratoIps;

    public CoContratosIpsCobertura() {
    }

    public CoContratosIpsCobertura(Integer idContratoCobertura) {
        this.idContratoCobertura = idContratoCobertura;
    }

    public Integer getIdContratoCobertura() {
        return idContratoCobertura;
    }

    public void setIdContratoCobertura(Integer idContratoCobertura) {
        this.idContratoCobertura = idContratoCobertura;
    }

    public String getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(String numContrato) {
        this.numContrato = numContrato;
    }

    public Integer getNumAdicion() {
        return numAdicion;
    }

    public void setNumAdicion(Integer numAdicion) {
        this.numAdicion = numAdicion;
    }

    public String getRegional() {
        return regional;
    }

    public void setRegional(String regional) {
        this.regional = regional;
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

    public Integer getModeloContrata() {
        return modeloContrata;
    }

    public void setModeloContrata(Integer modeloContrata) {
        this.modeloContrata = modeloContrata;
    }

    public Date getFecInicio() {
        return fecInicio;
    }

    public void setFecInicio(Date fecInicio) {
        this.fecInicio = fecInicio;
    }

    public Date getFecFinal() {
        return fecFinal;
    }

    public void setFecFinal(Date fecFinal) {
        this.fecFinal = fecFinal;
    }

    public Integer getIdIpsSede() {
        return idIpsSede;
    }

    public void setIdIpsSede(Integer idIpsSede) {
        this.idIpsSede = idIpsSede;
    }

    public String getCodHabilitacionSede() {
        return codHabilitacionSede;
    }

    public void setCodHabilitacionSede(String codHabilitacionSede) {
        this.codHabilitacionSede = codHabilitacionSede;
    }

    public CoContratosIps getIdContratoIps() {
        return idContratoIps;
    }

    public void setIdContratoIps(CoContratosIps idContratoIps) {
        this.idContratoIps = idContratoIps;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idContratoCobertura != null ? idContratoCobertura.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CoContratosIpsCobertura)) {
            return false;
        }
        CoContratosIpsCobertura other = (CoContratosIpsCobertura) object;
        if ((this.idContratoCobertura == null && other.idContratoCobertura != null) || (this.idContratoCobertura != null && !this.idContratoCobertura.equals(other.idContratoCobertura))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CoContratosIpsCobertura[ idContratoCobertura=" + idContratoCobertura + " ]";
    }
    
}
