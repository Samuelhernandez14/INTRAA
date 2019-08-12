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
public class MaUsuarioSistema extends Auditoria{
    
    private Integer id;
    private String codUsuarioSistema;
    private String nomUsuarioSistema;
    private List<ReConciliacionRecobro> reConciliacionRecobrosList;

    public MaUsuarioSistema() {
    }

    public MaUsuarioSistema(Integer id) {
        this.id = id;
    }

    public MaUsuarioSistema(Integer id, String codUsuarioSistema, String nomUsuarioSistema) {
        this.id = id;
        this.codUsuarioSistema = codUsuarioSistema;
        this.nomUsuarioSistema = nomUsuarioSistema;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodUsuarioSistema() {
        return codUsuarioSistema;
    }

    public void setCodUsuarioSistema(String codUsuarioSistema) {
        this.codUsuarioSistema = codUsuarioSistema;
    }

    public String getNomUsuarioSistema() {
        return nomUsuarioSistema;
    }

    public void setNomUsuarioSistema(String nomUsuarioSistema) {
        this.nomUsuarioSistema = nomUsuarioSistema;
    }

    public List<ReConciliacionRecobro> getReConciliacionRecobrosList() {
        return reConciliacionRecobrosList;
    }

    public void setReConciliacionRecobrosList(List<ReConciliacionRecobro> reConciliacionRecobrosList) {
        this.reConciliacionRecobrosList = reConciliacionRecobrosList;
    }

    @Override
    public String toString() {
        return "MaUsuarioSistema{" + "id=" + id + ", codUsuarioSistema=" + codUsuarioSistema + ", nomUsuarioSistema=" + nomUsuarioSistema + ", reConciliacionRecobrosList=" + reConciliacionRecobrosList + '}';
    }


    
}
