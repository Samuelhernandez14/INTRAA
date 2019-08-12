/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class CoContratoIpsCobertura extends Auditoria{

    private Integer id;
    private String numContrato;
    private Integer numAdicion;
    private String regional;
    private Integer idMunicipio;
    private String codMunicipio;
    private Integer modeloContrata;
    private Date fecInicio;
    private Date fecFinal;
    private Integer idIpsSede;
    private String codHabilitacionSede;
    private CoContratoIps idContratoIps;

    public CoContratoIpsCobertura() {
    }

    public CoContratoIpsCobertura(Integer id) {
        this.id = id;
    }

    public CoContratoIpsCobertura(Integer id, String numContrato, Integer numAdicion, String regional, Integer idMunicipio, String codMunicipio, Integer modeloContrata, Date fecInicio, Date fecFinal, Integer idIpsSede, String codHabilitacionSede, CoContratoIps idContratoIps) {
        this.id = id;
        this.numContrato = numContrato;
        this.numAdicion = numAdicion;
        this.regional = regional;
        this.idMunicipio = idMunicipio;
        this.codMunicipio = codMunicipio;
        this.modeloContrata = modeloContrata;
        this.fecInicio = fecInicio;
        this.fecFinal = fecFinal;
        this.idIpsSede = idIpsSede;
        this.codHabilitacionSede = codHabilitacionSede;
        this.idContratoIps = idContratoIps;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public CoContratoIps getIdContratoIps() {
        return idContratoIps;
    }

    public void setIdContratoIps(CoContratoIps idContratoIps) {
        this.idContratoIps = idContratoIps;
    }

    @Override
    public String toString() {
        return "CoContratoIpsCobertura{" + "id=" + id + ", numContrato=" + numContrato + ", numAdicion=" + numAdicion + ", regional=" + regional + ", idMunicipio=" + idMunicipio + ", codMunicipio=" + codMunicipio + ", modeloContrata=" + modeloContrata + ", fecInicio=" + fecInicio + ", fecFinal=" + fecFinal + ", idIpsSede=" + idIpsSede + ", codHabilitacionSede=" + codHabilitacionSede + ", idContratoIps=" + idContratoIps + '}';
    }

}
