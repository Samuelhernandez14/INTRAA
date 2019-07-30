/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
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
public class MaGrupoPoblacionale extends Auditoria{

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String codGrupoPoblacional;
    private String nomGrupoPoblacional;
    private List<AfAfiliado> afAfiliadosList;

    public MaGrupoPoblacionale() {
    }

    public MaGrupoPoblacionale(Integer id) {
        this.id = id;
    }

    public MaGrupoPoblacionale(Integer id, String codGrupoPoblacional, String nomGrupoPoblacional) {
        this.id = id;
        this.codGrupoPoblacional = codGrupoPoblacional;
        this.nomGrupoPoblacional = nomGrupoPoblacional;
    }

    public Integer getIdGrupoPoblacional() {
        return id;
    }

    public void setIdGrupoPoblacional(Integer id) {
        this.id = id;
    }

    public String getCodGrupoPoblacional() {
        return codGrupoPoblacional;
    }

    public void setCodGrupoPoblacional(String codGrupoPoblacional) {
        this.codGrupoPoblacional = codGrupoPoblacional;
    }

    public String getNomGrupoPoblacional() {
        return nomGrupoPoblacional;
    }

    public void setNomGrupoPoblacional(String nomGrupoPoblacional) {
        this.nomGrupoPoblacional = nomGrupoPoblacional;
    }

    public List<AfAfiliado> getAfAfiliadosList() {
        return afAfiliadosList;
    }

    public void setAfAfiliadosList(List<AfAfiliado> afAfiliadosList) {
        this.afAfiliadosList = afAfiliadosList;
    }

    @Override
    public String toString() {
        return "MaGrupoPoblacionale{" + "id=" + id + ", codGrupoPoblacional=" + codGrupoPoblacional + ", nomGrupoPoblacional=" + nomGrupoPoblacional + ", afAfiliadosList=" + afAfiliadosList + '}';
    }
    
}
