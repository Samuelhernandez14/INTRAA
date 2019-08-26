/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 *
 * @author Fabian Coronel
 */
public class CmDetalleGlosa extends Auditoria{

    private Integer id;
    private BigInteger numRadica;
    private int item;
    private String glosa;
    private Short codGlosa;
    private String claseGlosa;
    private BigDecimal valorGlosa;
    private BigDecimal valorPorcentajeGlosa;
    private String obsGlosa;
    private String obsGlosa1;
    private String obsGlosa2;
    private String obsGlosa3;
    private String obsGlosa4;
    private String obsGlosa5;
    private String obsGlosa6;
    private String obsGlosaParcial;
    private String obsGlosaTotal;
    private CmCuentaMedicaDetalle cuentaMedicaDetalle;

    public CmDetalleGlosa() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigInteger getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(BigInteger numRadica) {
        this.numRadica = numRadica;
    }

    public int getItem() {
        return item;
    }

    public void setItem(int item) {
        this.item = item;
    }

    public String getGlosa() {
        return glosa;
    }

    public void setGlosa(String glosa) {
        this.glosa = glosa;
    }

    public Short getCodGlosa() {
        return codGlosa;
    }

    public void setCodGlosa(Short codGlosa) {
        this.codGlosa = codGlosa;
    }

    public String getClaseGlosa() {
        return claseGlosa;
    }

    public void setClaseGlosa(String claseGlosa) {
        this.claseGlosa = claseGlosa;
    }

    public BigDecimal getValorGlosa() {
        return valorGlosa;
    }

    public void setValorGlosa(BigDecimal valorGlosa) {
        this.valorGlosa = valorGlosa;
    }

    public BigDecimal getValorPorcentajeGlosa() {
        return valorPorcentajeGlosa;
    }

    public void setValorPorcentajeGlosa(BigDecimal valorPorcentajeGlosa) {
        this.valorPorcentajeGlosa = valorPorcentajeGlosa;
    }

    public String getObsGlosa() {
        return obsGlosa;
    }

    public void setObsGlosa(String obsGlosa) {
        this.obsGlosa = obsGlosa;
    }

    public String getObsGlosa1() {
        return obsGlosa1;
    }

    public void setObsGlosa1(String obsGlosa1) {
        this.obsGlosa1 = obsGlosa1;
    }

    public String getObsGlosa2() {
        return obsGlosa2;
    }

    public void setObsGlosa2(String obsGlosa2) {
        this.obsGlosa2 = obsGlosa2;
    }

    public String getObsGlosa3() {
        return obsGlosa3;
    }

    public void setObsGlosa3(String obsGlosa3) {
        this.obsGlosa3 = obsGlosa3;
    }

    public String getObsGlosa4() {
        return obsGlosa4;
    }

    public void setObsGlosa4(String obsGlosa4) {
        this.obsGlosa4 = obsGlosa4;
    }

    public String getObsGlosa5() {
        return obsGlosa5;
    }

    public void setObsGlosa5(String obsGlosa5) {
        this.obsGlosa5 = obsGlosa5;
    }

    public String getObsGlosa6() {
        return obsGlosa6;
    }

    public void setObsGlosa6(String obsGlosa6) {
        this.obsGlosa6 = obsGlosa6;
    }

    public String getObsGlosaParcial() {
        return obsGlosaParcial;
    }

    public void setObsGlosaParcial(String obsGlosaParcial) {
        this.obsGlosaParcial = obsGlosaParcial;
    }

    public String getObsGlosaTotal() {
        return obsGlosaTotal;
    }

    public void setObsGlosaTotal(String obsGlosaTotal) {
        this.obsGlosaTotal = obsGlosaTotal;
    }

    public CmCuentaMedicaDetalle getCuentaMedicaDetalle() {
        return cuentaMedicaDetalle;
    }

    public void setCuentaMedicaDetalle(CmCuentaMedicaDetalle cuentaMedicaDetalle) {
        this.cuentaMedicaDetalle = cuentaMedicaDetalle;
    }
    
    

    @Override
    public String toString() {
        return "CmDetalleGlosa{" + "id=" + id + ", numRadica=" + numRadica + ", item=" + item + ", glosa=" + glosa + ", codGlosa=" + codGlosa + ", claseGlosa=" + claseGlosa + ", valorGlosa=" + valorGlosa + ", valorPorcentajeGlosa=" + valorPorcentajeGlosa + ", obsGlosa=" + obsGlosa + ", obsGlosa1=" + obsGlosa1 + ", obsGlosa2=" + obsGlosa2 + ", obsGlosa3=" + obsGlosa3 + ", obsGlosa4=" + obsGlosa4 + ", obsGlosa5=" + obsGlosa5 + ", obsGlosa6=" + obsGlosa6 + ", obsGlosaParcial=" + obsGlosaParcial + ", obsGlosaTotal=" + obsGlosaTotal + ", cuentaMedicaDetalle=" + cuentaMedicaDetalle + '}';
    }

    
}
