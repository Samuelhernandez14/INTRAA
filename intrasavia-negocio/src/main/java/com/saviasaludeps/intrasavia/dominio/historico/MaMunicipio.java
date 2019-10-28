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
public class MaMunicipio extends Auditoria{

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String codMunicipio;
    private String nomMunicipio;
    private String descRegion;
    private String codDepartamento;
    private MaDepartamento departamento;
    private List<ReRecobro> reRecobrosList;
    private List<AfAfiliado> afAfiliadosList;

    public MaMunicipio() {
    }

    public MaMunicipio(Integer id) {
        this.id = id;
    }

    public MaMunicipio(Integer id, String codMunicipio, String nomMunicipio, String descRegion, String codDepartamento) {
        this.id = id;
        this.codMunicipio = codMunicipio;
        this.nomMunicipio = nomMunicipio;
        this.descRegion = descRegion;
        this.codDepartamento = codDepartamento;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodMunicipio() {
        return codMunicipio;
    }

    public void setCodMunicipio(String codMunicipio) {
        this.codMunicipio = codMunicipio;
    }

    public String getNomMunicipio() {
        return nomMunicipio;
    }

    public void setNomMunicipio(String nomMunicipio) {
        this.nomMunicipio = nomMunicipio;
    }

    public String getDescRegion() {
        return descRegion;
    }

    public void setDescRegion(String descRegion) {
        this.descRegion = descRegion;
    }

    public String getCodDepartamento() {
        return codDepartamento;
    }

    public void setCodDepartamento(String codDepartamento) {
        this.codDepartamento = codDepartamento;
    }

    public List<ReRecobro> getReRecobrosList() {
        return reRecobrosList;
    }

    public void setReRecobrosList(List<ReRecobro> reRecobrosList) {
        this.reRecobrosList = reRecobrosList;
    }

    public List<AfAfiliado> getAfAfiliadosList() {
        return afAfiliadosList;
    }

    public void setAfAfiliadosList(List<AfAfiliado> afAfiliadosList) {
        this.afAfiliadosList = afAfiliadosList;
    }

    public MaDepartamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(MaDepartamento departamento) {
        this.departamento = departamento;
    }
    
    @Override
    public String toString() {
        return "MaMunicipio{" + "id=" + id + ", codMunicipio=" + codMunicipio + ", nomMunicipio=" + nomMunicipio + ", descRegion=" + descRegion + ", codDepartamento=" + codDepartamento + ", reRecobrosList=" + reRecobrosList + ", afAfiliadosList=" + afAfiliadosList + '}';
    }

}
