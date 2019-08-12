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
public class MaManualTarifario extends Auditoria{

    private Integer id;
    private String nomManualTarifario;
    private List<CoContratoIpsDetalle> coContratoIpsDetalleList;

    public MaManualTarifario() {
    }

    public MaManualTarifario(Integer id) {
        this.id = id;
    }

    public MaManualTarifario(Integer id, String nomManualTarifario, List<CoContratoIpsDetalle> coContratoIpsDetalleList) {
        this.id = id;
        this.nomManualTarifario = nomManualTarifario;
        this.coContratoIpsDetalleList = coContratoIpsDetalleList;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNomManualTarifario() {
        return nomManualTarifario;
    }

    public void setNomManualTarifario(String nomManualTarifario) {
        this.nomManualTarifario = nomManualTarifario;
    }

    public List<CoContratoIpsDetalle> getCoContratoIpsDetalleList() {
        return coContratoIpsDetalleList;
    }

    public void setCoContratoIpsDetalleList(List<CoContratoIpsDetalle> coContratoIpsDetalleList) {
        this.coContratoIpsDetalleList = coContratoIpsDetalleList;
    }

    @Override
    public String toString() {
        return "MaManualTarifario{" + "id=" + id + ", nomManualTarifario=" + nomManualTarifario + ", coContratoIpsDetalleList=" + coContratoIpsDetalleList + '}';
    }

}
