/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class CmConceptoContable extends Auditoria{

    private Integer id;
    private Integer codConcepto;
    private BigInteger numRadica;
    private Integer item;
    private BigDecimal porcentaje;
    private MaConceptoContable maConceptoContable;
    private List<CmCuentaMedicaDetalle> cmCuentasMedicasDetallesList;

    public CmConceptoContable() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getCodConcepto() {
        return codConcepto;
    }

    public void setCodConcepto(Integer codConcepto) {
        this.codConcepto = codConcepto;
    }

    public BigInteger getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(BigInteger numRadica) {
        this.numRadica = numRadica;
    }

    public Integer getItem() {
        return item;
    }

    public void setItem(Integer item) {
        this.item = item;
    }

    public BigDecimal getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(BigDecimal porcentaje) {
        this.porcentaje = porcentaje;
    }

    public MaConceptoContable getMaConceptoContable() {
        return maConceptoContable;
    }

    public void setMaConceptoContable(MaConceptoContable maConceptoContable) {
        this.maConceptoContable = maConceptoContable;
    }

    public List<CmCuentaMedicaDetalle> getCmCuentasMedicasDetallesList() {
        return cmCuentasMedicasDetallesList;
    }

    public void setCmCuentasMedicasDetallesList(List<CmCuentaMedicaDetalle> cmCuentasMedicasDetallesList) {
        this.cmCuentasMedicasDetallesList = cmCuentasMedicasDetallesList;
    }

    @Override
    public String toString() {
        return "CmConceptoContable{" + "id=" + id + ", codConcepto=" + codConcepto + ", numRadica=" + numRadica + ", item=" + item + ", porcentaje=" + porcentaje + ", maConceptoContable=" + maConceptoContable + ", cmCuentasMedicasDetallesList=" + cmCuentasMedicasDetallesList + '}';
    }
    
}
