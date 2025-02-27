/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "re_resumen_aval")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ReResumenAval.findAll", query = "SELECT r FROM ReResumenAval r"),
    @NamedQuery(name = "ReResumenAval.findByIdResumenAval", query = "SELECT r FROM ReResumenAval r WHERE r.idResumenAval = :idResumenAval"),
    @NamedQuery(name = "ReResumenAval.findByNumAval", query = "SELECT r FROM ReResumenAval r WHERE r.numAval = :numAval"),
    @NamedQuery(name = "ReResumenAval.findByNumEnvioCm", query = "SELECT r FROM ReResumenAval r WHERE r.numEnvioCm = :numEnvioCm"),
    @NamedQuery(name = "ReResumenAval.findByValorRecobroCm", query = "SELECT r FROM ReResumenAval r WHERE r.valorRecobroCm = :valorRecobroCm"),
    @NamedQuery(name = "ReResumenAval.findByValorGlosaCm", query = "SELECT r FROM ReResumenAval r WHERE r.valorGlosaCm = :valorGlosaCm"),
    @NamedQuery(name = "ReResumenAval.findByValorNoAcuerdoCm", query = "SELECT r FROM ReResumenAval r WHERE r.valorNoAcuerdoCm = :valorNoAcuerdoCm"),
    @NamedQuery(name = "ReResumenAval.findByTotalPagadoCm", query = "SELECT r FROM ReResumenAval r WHERE r.totalPagadoCm = :totalPagadoCm"),
    @NamedQuery(name = "ReResumenAval.findByNumEnvioSec", query = "SELECT r FROM ReResumenAval r WHERE r.numEnvioSec = :numEnvioSec"),
    @NamedQuery(name = "ReResumenAval.findByValorFacturadoSec", query = "SELECT r FROM ReResumenAval r WHERE r.valorFacturadoSec = :valorFacturadoSec"),
    @NamedQuery(name = "ReResumenAval.findByTotalGlosaSec", query = "SELECT r FROM ReResumenAval r WHERE r.totalGlosaSec = :totalGlosaSec"),
    @NamedQuery(name = "ReResumenAval.findByValorNoAcuerdoSec", query = "SELECT r FROM ReResumenAval r WHERE r.valorNoAcuerdoSec = :valorNoAcuerdoSec"),
    @NamedQuery(name = "ReResumenAval.findByValorAvaladoSec", query = "SELECT r FROM ReResumenAval r WHERE r.valorAvaladoSec = :valorAvaladoSec"),
    @NamedQuery(name = "ReResumenAval.findByDifCuentasmedicasSec", query = "SELECT r FROM ReResumenAval r WHERE r.difCuentasmedicasSec = :difCuentasmedicasSec"),
    @NamedQuery(name = "ReResumenAval.findByValorEnSap", query = "SELECT r FROM ReResumenAval r WHERE r.valorEnSap = :valorEnSap"),
    @NamedQuery(name = "ReResumenAval.findByDifCuentasMedicasSap", query = "SELECT r FROM ReResumenAval r WHERE r.difCuentasMedicasSap = :difCuentasMedicasSap")})
public class ReResumenAval implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_resumen_aval")
    private Integer idResumenAval;
    @Size(max = 50)
    @Column(name = "num_aval")
    private String numAval;
    @Size(max = 50)
    @Column(name = "num_envio_cm")
    private String numEnvioCm;
    @Column(name = "valor_recobro_cm")
    private Long valorRecobroCm;
    @Column(name = "valor_glosa_cm")
    private Long valorGlosaCm;
    @Column(name = "valor_no_acuerdo_cm")
    private Long valorNoAcuerdoCm;
    @Column(name = "total_pagado_cm")
    private Long totalPagadoCm;
    @Size(max = 50)
    @Column(name = "num_envio_sec")
    private String numEnvioSec;
    @Column(name = "valor_facturado_sec")
    private Long valorFacturadoSec;
    @Column(name = "total_glosa_sec")
    private Long totalGlosaSec;
    @Column(name = "valor_no_acuerdo_sec")
    private Long valorNoAcuerdoSec;
    @Column(name = "valor_avalado_sec")
    private Long valorAvaladoSec;
    @Column(name = "dif_cuentasmedicas_sec")
    private Long difCuentasmedicasSec;
    @Column(name = "valor_en_sap")
    private Long valorEnSap;
    @Column(name = "dif_cuentas_medicas_sap")
    private Long difCuentasMedicasSap;

    public ReResumenAval() {
    }

    public ReResumenAval(Integer idResumenAval) {
        this.idResumenAval = idResumenAval;
    }

    public Integer getIdResumenAval() {
        return idResumenAval;
    }

    public void setIdResumenAval(Integer idResumenAval) {
        this.idResumenAval = idResumenAval;
    }

    public String getNumAval() {
        return numAval;
    }

    public void setNumAval(String numAval) {
        this.numAval = numAval;
    }

    public String getNumEnvioCm() {
        return numEnvioCm;
    }

    public void setNumEnvioCm(String numEnvioCm) {
        this.numEnvioCm = numEnvioCm;
    }

    public Long getValorRecobroCm() {
        return valorRecobroCm;
    }

    public void setValorRecobroCm(Long valorRecobroCm) {
        this.valorRecobroCm = valorRecobroCm;
    }

    public Long getValorGlosaCm() {
        return valorGlosaCm;
    }

    public void setValorGlosaCm(Long valorGlosaCm) {
        this.valorGlosaCm = valorGlosaCm;
    }

    public Long getValorNoAcuerdoCm() {
        return valorNoAcuerdoCm;
    }

    public void setValorNoAcuerdoCm(Long valorNoAcuerdoCm) {
        this.valorNoAcuerdoCm = valorNoAcuerdoCm;
    }

    public Long getTotalPagadoCm() {
        return totalPagadoCm;
    }

    public void setTotalPagadoCm(Long totalPagadoCm) {
        this.totalPagadoCm = totalPagadoCm;
    }

    public String getNumEnvioSec() {
        return numEnvioSec;
    }

    public void setNumEnvioSec(String numEnvioSec) {
        this.numEnvioSec = numEnvioSec;
    }

    public Long getValorFacturadoSec() {
        return valorFacturadoSec;
    }

    public void setValorFacturadoSec(Long valorFacturadoSec) {
        this.valorFacturadoSec = valorFacturadoSec;
    }

    public Long getTotalGlosaSec() {
        return totalGlosaSec;
    }

    public void setTotalGlosaSec(Long totalGlosaSec) {
        this.totalGlosaSec = totalGlosaSec;
    }

    public Long getValorNoAcuerdoSec() {
        return valorNoAcuerdoSec;
    }

    public void setValorNoAcuerdoSec(Long valorNoAcuerdoSec) {
        this.valorNoAcuerdoSec = valorNoAcuerdoSec;
    }

    public Long getValorAvaladoSec() {
        return valorAvaladoSec;
    }

    public void setValorAvaladoSec(Long valorAvaladoSec) {
        this.valorAvaladoSec = valorAvaladoSec;
    }

    public Long getDifCuentasmedicasSec() {
        return difCuentasmedicasSec;
    }

    public void setDifCuentasmedicasSec(Long difCuentasmedicasSec) {
        this.difCuentasmedicasSec = difCuentasmedicasSec;
    }

    public Long getValorEnSap() {
        return valorEnSap;
    }

    public void setValorEnSap(Long valorEnSap) {
        this.valorEnSap = valorEnSap;
    }

    public Long getDifCuentasMedicasSap() {
        return difCuentasMedicasSap;
    }

    public void setDifCuentasMedicasSap(Long difCuentasMedicasSap) {
        this.difCuentasMedicasSap = difCuentasMedicasSap;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idResumenAval != null ? idResumenAval.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ReResumenAval)) {
            return false;
        }
        ReResumenAval other = (ReResumenAval) object;
        if ((this.idResumenAval == null && other.idResumenAval != null) || (this.idResumenAval != null && !this.idResumenAval.equals(other.idResumenAval))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.ReResumenAval[ idResumenAval=" + idResumenAval + " ]";
    }
    
}
