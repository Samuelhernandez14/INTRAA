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
public class MaTipoDiscapacidade extends Auditoria{

    private static final long serialVersionUID = 1L;
    
    private Integer id;
    private int codTipoDiscapacidad;
    private String nomTipoDiscapacidad;
    private List<AfAfiliado> afAfiliadosList;

    public MaTipoDiscapacidade() {
    }

    public MaTipoDiscapacidade(Integer id) {
        this.id = id;
    }

    public MaTipoDiscapacidade(Integer id, int codTipoDiscapacidad, String nomTipoDiscapacidad) {
        this.id = id;
        this.codTipoDiscapacidad = codTipoDiscapacidad;
        this.nomTipoDiscapacidad = nomTipoDiscapacidad;
    }

    public Integer getIdTipoDiscapacidad() {
        return id;
    }

    public void setIdTipoDiscapacidad(Integer id) {
        this.id = id;
    }

    public int getCodTipoDiscapacidad() {
        return codTipoDiscapacidad;
    }

    public void setCodTipoDiscapacidad(int codTipoDiscapacidad) {
        this.codTipoDiscapacidad = codTipoDiscapacidad;
    }

    public String getNomTipoDiscapacidad() {
        return nomTipoDiscapacidad;
    }

    public void setNomTipoDiscapacidad(String nomTipoDiscapacidad) {
        this.nomTipoDiscapacidad = nomTipoDiscapacidad;
    }

    public List<AfAfiliado> getAfAfiliadosList() {
        return afAfiliadosList;
    }

    public void setAfAfiliadosList(List<AfAfiliado> afAfiliadosList) {
        this.afAfiliadosList = afAfiliadosList;
    }

    @Override
    public String toString() {
        return "MaTipoDiscapacidade{" + "id=" + id + ", codTipoDiscapacidad=" + codTipoDiscapacidad + ", nomTipoDiscapacidad=" + nomTipoDiscapacidad + ", afAfiliadosList=" + afAfiliadosList + '}';
    }
}
