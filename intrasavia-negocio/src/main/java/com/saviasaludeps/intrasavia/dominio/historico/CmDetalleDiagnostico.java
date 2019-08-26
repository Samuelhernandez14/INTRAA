/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigInteger;

/**
 *
 * @author Fabian Coronel
 */
public class CmDetalleDiagnostico extends Auditoria{

    private Integer id;
    private BigInteger numRadica;
    private int item;
    private Integer idDiagnosticoPpal;
    private String codDiagnostico;
    private Integer idDiagnosticoRel1;
    private String codDiagnosticoRelacionado;
    private Integer idDiagnosticoRel2;
    private String codDiagnosticoRelacionado2;
    private Integer idDiagnosticoRel3;
    private String codDiagnosticoRelacionado3;
    private CmCuentaMedicaDetalle cuentaMedicaDetalle;

    public CmDetalleDiagnostico() {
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

    public Integer getIdDiagnosticoPpal() {
        return idDiagnosticoPpal;
    }

    public void setIdDiagnosticoPpal(Integer idDiagnosticoPpal) {
        this.idDiagnosticoPpal = idDiagnosticoPpal;
    }

    public String getCodDiagnostico() {
        return codDiagnostico;
    }

    public void setCodDiagnostico(String codDiagnostico) {
        this.codDiagnostico = codDiagnostico;
    }

    public Integer getIdDiagnosticoRel1() {
        return idDiagnosticoRel1;
    }

    public void setIdDiagnosticoRel1(Integer idDiagnosticoRel1) {
        this.idDiagnosticoRel1 = idDiagnosticoRel1;
    }

    public String getCodDiagnosticoRelacionado() {
        return codDiagnosticoRelacionado;
    }

    public void setCodDiagnosticoRelacionado(String codDiagnosticoRelacionado) {
        this.codDiagnosticoRelacionado = codDiagnosticoRelacionado;
    }

    public Integer getIdDiagnosticoRel2() {
        return idDiagnosticoRel2;
    }

    public void setIdDiagnosticoRel2(Integer idDiagnosticoRel2) {
        this.idDiagnosticoRel2 = idDiagnosticoRel2;
    }

    public String getCodDiagnosticoRelacionado2() {
        return codDiagnosticoRelacionado2;
    }

    public void setCodDiagnosticoRelacionado2(String codDiagnosticoRelacionado2) {
        this.codDiagnosticoRelacionado2 = codDiagnosticoRelacionado2;
    }

    public Integer getIdDiagnosticoRel3() {
        return idDiagnosticoRel3;
    }

    public void setIdDiagnosticoRel3(Integer idDiagnosticoRel3) {
        this.idDiagnosticoRel3 = idDiagnosticoRel3;
    }

    public String getCodDiagnosticoRelacionado3() {
        return codDiagnosticoRelacionado3;
    }

    public void setCodDiagnosticoRelacionado3(String codDiagnosticoRelacionado3) {
        this.codDiagnosticoRelacionado3 = codDiagnosticoRelacionado3;
    }

    public CmCuentaMedicaDetalle getCuentaMedicaDetalle() {
        return cuentaMedicaDetalle;
    }

    public void setCuentaMedicaDetalle(CmCuentaMedicaDetalle cuentaMedicaDetalle) {
        this.cuentaMedicaDetalle = cuentaMedicaDetalle;
    }
    

    @Override
    public String toString() {
        return "CmDetalleDiagnostico{" + "id=" + id + ", numRadica=" + numRadica + ", item=" + item + ", idDiagnosticoPpal=" + idDiagnosticoPpal + ", codDiagnostico=" + codDiagnostico + ", idDiagnosticoRel1=" + idDiagnosticoRel1 + ", codDiagnosticoRelacionado=" + codDiagnosticoRelacionado + ", idDiagnosticoRel2=" + idDiagnosticoRel2 + ", codDiagnosticoRelacionado2=" + codDiagnosticoRelacionado2 + ", idDiagnosticoRel3=" + idDiagnosticoRel3 + ", codDiagnosticoRelacionado3=" + codDiagnosticoRelacionado3 + ", cuentaMedicaDetalle=" + cuentaMedicaDetalle + '}';
    }
    
}
