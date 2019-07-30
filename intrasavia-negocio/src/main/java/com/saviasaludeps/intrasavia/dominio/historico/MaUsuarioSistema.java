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
public class MaUsuarioSistema extends Auditoria{
    
    private static final long serialVersionUID = 1L;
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

    public Integer getIdUsuarioSistema() {
        return id;
    }

    public void setIdUsuarioSistema(Integer id) {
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
