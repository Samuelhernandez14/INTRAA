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
public class AfAfiliadoAltoCosto extends Auditoria{

    private Integer id;
    private String contratoAfil;
    private String patologia;
    private Date fecIngresoAltoCosto;
    private AfAfiliado idAfiliado;
    private MaDiagnostico diagnostico;
    private MaMunicipio municipio;

    public AfAfiliadoAltoCosto() {
    }

    public AfAfiliadoAltoCosto(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getPatologia() {
        return patologia;
    }

    public void setPatologia(String patologia) {
        this.patologia = patologia;
    }

    public Date getFecIngresoAltoCosto() {
        return fecIngresoAltoCosto;
    }

    public void setFecIngresoAltoCosto(Date fecIngresoAltoCosto) {
        this.fecIngresoAltoCosto = fecIngresoAltoCosto;
    }

    public AfAfiliado getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(AfAfiliado idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public MaDiagnostico getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(MaDiagnostico diagnostico) {
        this.diagnostico = diagnostico;
    }

    public MaMunicipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(MaMunicipio municipio) {
        this.municipio = municipio;
    }

    @Override
    public String toString() {
        return "AfAfiliadoAltoCosto{" + "id=" + id + ", contratoAfil=" + contratoAfil + ", patologia=" + patologia + ", fecIngresoAltoCosto=" + fecIngresoAltoCosto + ", idAfiliado=" + idAfiliado + ", diagnostico=" + diagnostico + ", municipio=" + municipio + '}';
    }

    
    

}
