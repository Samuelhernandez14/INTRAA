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
public class MaTipoAnexo extends Auditoria{

    private Integer id;
    private int codTipoAnexo;
    private String nomTipoAnexo;
    private String altTipoAnexo;
    private List<CoContratoIpsAnexo> coContratoIpsAnexoList;

    public MaTipoAnexo() {
    }

    public MaTipoAnexo(Integer id) {
        this.id = id;
    }

    public MaTipoAnexo(Integer id, int codTipoAnexo, String nomTipoAnexo, String altTipoAnexo, List<CoContratoIpsAnexo> coContratoIpsAnexoList) {
        this.id = id;
        this.codTipoAnexo = codTipoAnexo;
        this.nomTipoAnexo = nomTipoAnexo;
        this.altTipoAnexo = altTipoAnexo;
        this.coContratoIpsAnexoList = coContratoIpsAnexoList;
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

    public List<CoContratoIpsAnexo> getCoContratoIpsAnexoList() {
        return coContratoIpsAnexoList;
    }

    public void setCoContratoIpsAnexoList(List<CoContratoIpsAnexo> coContratoIpsAnexoList) {
        this.coContratoIpsAnexoList = coContratoIpsAnexoList;
    }

    @Override
    public String toString() {
        return "MaTipoAnexo{" + "id=" + id + ", codTipoAnexo=" + codTipoAnexo + ", nomTipoAnexo=" + nomTipoAnexo + ", altTipoAnexo=" + altTipoAnexo + ", coContratoIpsAnexoList=" + coContratoIpsAnexoList + '}';
    }
    
}
