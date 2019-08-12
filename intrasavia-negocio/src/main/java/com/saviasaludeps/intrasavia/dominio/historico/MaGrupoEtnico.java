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
public class MaGrupoEtnico extends Auditoria{

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String codGrupoEtnico;
    private String nomGrupoEtnico;
    private List<AfAfiliado> afAfiliadosList;

    public MaGrupoEtnico() {
    }

    public MaGrupoEtnico(Integer id) {
        this.id = id;
    }

    public MaGrupoEtnico(Integer id, String codGrupoEtnico, String nomGrupoEtnico) {
        this.id = id;
        this.codGrupoEtnico = codGrupoEtnico;
        this.nomGrupoEtnico = nomGrupoEtnico;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodGrupoEtnico() {
        return codGrupoEtnico;
    }

    public void setCodGrupoEtnico(String codGrupoEtnico) {
        this.codGrupoEtnico = codGrupoEtnico;
    }

    public String getNomGrupoEtnico() {
        return nomGrupoEtnico;
    }

    public void setNomGrupoEtnico(String nomGrupoEtnico) {
        this.nomGrupoEtnico = nomGrupoEtnico;
    }

    public List<AfAfiliado> getAfAfiliadosList() {
        return afAfiliadosList;
    }

    public void setAfAfiliadosList(List<AfAfiliado> afAfiliadosList) {
        this.afAfiliadosList = afAfiliadosList;
    }

    @Override
    public String toString() {
        return "MaGrupoEtnico{" + "id=" + id + ", codGrupoEtnico=" + codGrupoEtnico + ", nomGrupoEtnico=" + nomGrupoEtnico + ", afAfiliadosList=" + afAfiliadosList + '}';
    }

    
}
