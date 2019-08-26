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
public class MaActividadeEconomica extends Auditoria{

    private Integer id;
    private String codActividadEconomica;
    private String nomActividadEconomica;
    private List<CoIpsObj> coIpsList;

    public MaActividadeEconomica() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodActividadEconomica() {
        return codActividadEconomica;
    }

    public void setCodActividadEconomica(String codActividadEconomica) {
        this.codActividadEconomica = codActividadEconomica;
    }

    public String getNomActividadEconomica() {
        return nomActividadEconomica;
    }

    public void setNomActividadEconomica(String nomActividadEconomica) {
        this.nomActividadEconomica = nomActividadEconomica;
    }

    public List<CoIpsObj> getCoIpsList() {
        return coIpsList;
    }

    public void setCoIpsList(List<CoIpsObj> coIpsList) {
        this.coIpsList = coIpsList;
    }

    @Override
    public String toString() {
        return "MaActividadeEconomica{" + "id=" + id + ", codActividadEconomica=" + codActividadEconomica + ", nomActividadEconomica=" + nomActividadEconomica + ", coIpsList=" + coIpsList + '}';
    }

}
