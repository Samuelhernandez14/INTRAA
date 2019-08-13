/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class MaGrupoPoblacional extends Auditoria{

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String codGrupoPoblacional;
    private String nomGrupoPoblacional;
    private List<AfAfiliado> afAfiliadosList;

    public MaGrupoPoblacional() {
    }

    public MaGrupoPoblacional(Integer id) {
        this.id = id;
    }

    public MaGrupoPoblacional(Integer id, String codGrupoPoblacional, String nomGrupoPoblacional) {
        this.id = id;
        this.codGrupoPoblacional = codGrupoPoblacional;
        this.nomGrupoPoblacional = nomGrupoPoblacional;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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
