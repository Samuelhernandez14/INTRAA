/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class MaDepartamento implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String codDepartamento;
    private String nomDepartamento;
    private List<MaMunicipio> maMunicipiosList;

    public MaDepartamento() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodDepartamento() {
        return codDepartamento;
    }

    public void setCodDepartamento(String codDepartamento) {
        this.codDepartamento = codDepartamento;
    }

    public String getNomDepartamento() {
        return nomDepartamento;
    }

    public void setNomDepartamento(String nomDepartamento) {
        this.nomDepartamento = nomDepartamento;
    }

    public List<MaMunicipio> getMaMunicipiosList() {
        return maMunicipiosList;
    }

    public void setMaMunicipiosList(List<MaMunicipio> maMunicipiosList) {
        this.maMunicipiosList = maMunicipiosList;
    }

    @Override
    public String toString() {
        return "MaDepartamento{" + "id=" + id + ", codDepartamento=" + codDepartamento + ", nomDepartamento=" + nomDepartamento + ", maMunicipiosList=" + maMunicipiosList + '}';
    }

    
}
