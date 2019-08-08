/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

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
public class MaDiagnostico implements Serializable {

    private Integer id;
    private String codDiagnostico;
    private String nomDiagnostico;
    private String codCategoria;
    private String asterisco;
    private String daga;
    private String estado;
    private Integer caInfantil;
    private List<AfAfiliadoAltoCosto> afAfiliadoAltoCostoList;

    public MaDiagnostico() {
        
    }

    public MaDiagnostico(Integer id) {
        this.id = id;
    }

    public MaDiagnostico(Integer id, String codDiagnostico, String nomDiagnostico, String codCategoria, String asterisco, String daga, String estado, Integer caInfantil, List<AfAfiliadoAltoCosto> afAfiliadoAltoCostoList) {
        this.id = id;
        this.codDiagnostico = codDiagnostico;
        this.nomDiagnostico = nomDiagnostico;
        this.codCategoria = codCategoria;
        this.asterisco = asterisco;
        this.daga = daga;
        this.estado = estado;
        this.caInfantil = caInfantil;
        this.afAfiliadoAltoCostoList = afAfiliadoAltoCostoList;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public List<AfAfiliadoAltoCosto> getAfAfiliadoAltoCostoList() {
        return afAfiliadoAltoCostoList;
    }

    public void setAfAfiliadoAltoCostoList(List<AfAfiliadoAltoCosto> afAfiliadoAltoCostoList) {
        this.afAfiliadoAltoCostoList = afAfiliadoAltoCostoList;
    }

    @Override
    public String toString() {
        return "MaDiagnostico{" + "id=" + id + ", codDiagnostico=" + codDiagnostico + ", nomDiagnostico=" + nomDiagnostico + ", codCategoria=" + codCategoria + ", asterisco=" + asterisco + ", daga=" + daga + ", estado=" + estado + ", caInfantil=" + caInfantil + ", afAfiliadoAltoCostoList=" + afAfiliadoAltoCostoList + '}';
    }

}
