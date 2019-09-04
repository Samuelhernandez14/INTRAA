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
public class MaTiposAnexosObj implements Serializable {

    private Integer id;
    private int codTipoAnexo;
    private String nomTipoAnexo;
    private String altTipoAnexo;
    private List<CrContactoAnexo> crContactosAnexosList;
    private List<CoContratoIpsAnexo> coContratosIpsAnexosList;
    private List<AuAnexo4AnexosObj> auAnexo4AnexosList;

    public MaTiposAnexosObj() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getCodTipoAnexo() {
        return codTipoAnexo;
    }

    public void setCodTipoAnexo(int codTipoAnexo) {
        this.codTipoAnexo = codTipoAnexo;
    }

    public String getNomTipoAnexo() {
        return nomTipoAnexo;
    }

    public void setNomTipoAnexo(String nomTipoAnexo) {
        this.nomTipoAnexo = nomTipoAnexo;
    }

    public String getAltTipoAnexo() {
        return altTipoAnexo;
    }

    public void setAltTipoAnexo(String altTipoAnexo) {
        this.altTipoAnexo = altTipoAnexo;
    }

    public List<CrContactoAnexo> getCrContactosAnexosList() {
        return crContactosAnexosList;
    }

    public void setCrContactosAnexosList(List<CrContactoAnexo> crContactosAnexosList) {
        this.crContactosAnexosList = crContactosAnexosList;
    }

    public List<CoContratoIpsAnexo> getCoContratosIpsAnexosList() {
        return coContratosIpsAnexosList;
    }

    public void setCoContratosIpsAnexosList(List<CoContratoIpsAnexo> coContratosIpsAnexosList) {
        this.coContratosIpsAnexosList = coContratosIpsAnexosList;
    }

    public List<AuAnexo4AnexosObj> getAuAnexo4AnexosList() {
        return auAnexo4AnexosList;
    }

    public void setAuAnexo4AnexosList(List<AuAnexo4AnexosObj> auAnexo4AnexosList) {
        this.auAnexo4AnexosList = auAnexo4AnexosList;
    }
    
    @Override
    public String toString() {
        return "MaTiposAnexos{" + "id=" + id + ", codTipoAnexo=" + codTipoAnexo + ", nomTipoAnexo=" + nomTipoAnexo + ", altTipoAnexo=" + altTipoAnexo + ", crContactosAnexosList=" + crContactosAnexosList + ", coContratosIpsAnexosList=" + coContratosIpsAnexosList + ", auAnexo4AnexosList=" + auAnexo4AnexosList + '}';
    }

}
