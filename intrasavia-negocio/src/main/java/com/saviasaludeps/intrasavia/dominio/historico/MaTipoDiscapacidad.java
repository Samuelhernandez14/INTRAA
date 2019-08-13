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
public class MaTipoDiscapacidad extends Auditoria{

    private static final long serialVersionUID = 1L;
    
    private Integer id;
    private int codTipoDiscapacidad;
    private String nomTipoDiscapacidad;
    private List<AfAfiliado> afAfiliadosList;

    public MaTipoDiscapacidad() {
    }

    public MaTipoDiscapacidad(Integer id) {
        this.id = id;
    }

    public MaTipoDiscapacidad(Integer id, int codTipoDiscapacidad, String nomTipoDiscapacidad) {
        this.id = id;
        this.codTipoDiscapacidad = codTipoDiscapacidad;
        this.nomTipoDiscapacidad = nomTipoDiscapacidad;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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
