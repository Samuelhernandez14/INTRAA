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
public class MaTipoDocumento extends Auditoria{

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String codTipoDocumento;
    private String nomTipoDocumento;
    private Integer altTipoDocumento;
    private Integer somos;
    private int lonTipoDocumento;
    private List<AfAfiliado> afAfiliadosList;

    public MaTipoDocumento() {
    }

    public MaTipoDocumento(Integer id) {
        this.id = id;
    }

    public MaTipoDocumento(Integer id, String codTipoDocumento, String nomTipoDocumento, int lonTipoDocumento) {
        this.id = id;
        this.codTipoDocumento = codTipoDocumento;
        this.nomTipoDocumento = nomTipoDocumento;
        this.lonTipoDocumento = lonTipoDocumento;
    }

    public Integer getIdTipoDocumento() {
        return id;
    }

    public void setIdTipoDocumento(Integer id) {
        this.id = id;
    }

    public String getCodTipoDocumento() {
        return codTipoDocumento;
    }

    public void setCodTipoDocumento(String codTipoDocumento) {
        this.codTipoDocumento = codTipoDocumento;
    }

    public String getNomTipoDocumento() {
        return nomTipoDocumento;
    }

    public void setNomTipoDocumento(String nomTipoDocumento) {
        this.nomTipoDocumento = nomTipoDocumento;
    }

    public Integer getAltTipoDocumento() {
        return altTipoDocumento;
    }

    public void setAltTipoDocumento(Integer altTipoDocumento) {
        this.altTipoDocumento = altTipoDocumento;
    }

    public Integer getSomos() {
        return somos;
    }

    public void setSomos(Integer somos) {
        this.somos = somos;
    }

    public int getLonTipoDocumento() {
        return lonTipoDocumento;
    }

    public void setLonTipoDocumento(int lonTipoDocumento) {
        this.lonTipoDocumento = lonTipoDocumento;
    }

    public List<AfAfiliado> getAfAfiliadosList() {
        return afAfiliadosList;
    }

    public void setAfAfiliadosList(List<AfAfiliado> afAfiliadosList) {
        this.afAfiliadosList = afAfiliadosList;
    }

    @Override
    public String toString() {
        return "MaTipoDocumento{" + "id=" + id + ", codTipoDocumento=" + codTipoDocumento + ", nomTipoDocumento=" + nomTipoDocumento + ", altTipoDocumento=" + altTipoDocumento + ", somos=" + somos + ", lonTipoDocumento=" + lonTipoDocumento + ", afAfiliadosList=" + afAfiliadosList + '}';
    }
}
