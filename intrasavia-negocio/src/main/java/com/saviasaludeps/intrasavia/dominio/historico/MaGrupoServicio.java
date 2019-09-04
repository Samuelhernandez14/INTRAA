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

public class MaGrupoServicio extends Auditoria{

    private Integer id;
    private String nomGrupoServicio;
    private List<AuAnexo4Obj> auAnexo4List;

    public MaGrupoServicio() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNomGrupoServicio() {
        return nomGrupoServicio;
    }

    public void setNomGrupoServicio(String nomGrupoServicio) {
        this.nomGrupoServicio = nomGrupoServicio;
    }

    public List<AuAnexo4Obj> getAuAnexo4List() {
        return auAnexo4List;
    }

    public void setAuAnexo4List(List<AuAnexo4Obj> auAnexo4List) {
        this.auAnexo4List = auAnexo4List;
    }

    @Override
    public String toString() {
        return "MaGrupoServicio{" + "id=" + id + ", nomGrupoServicio=" + nomGrupoServicio + ", auAnexo4List=" + auAnexo4List + '}';
    }
     
}
