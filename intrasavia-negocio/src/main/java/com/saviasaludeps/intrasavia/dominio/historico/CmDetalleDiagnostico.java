/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigInteger;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 *
 * @author Fabian Coronel
 */
public class CmDetalleDiagnostico extends Auditoria{

    private Integer id;
    private BigInteger numRadica;
    private int item;
    private String codDiagnostico;
    private String codDiagnosticoRelacionado;
    private String codDiagnosticoRelacionado2;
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

    public String getCodDiagnostico() {
        return codDiagnostico;
    }

    public void setCodDiagnostico(String codDiagnostico) {
        this.codDiagnostico = codDiagnostico;
    }

    public String getCodDiagnosticoRelacionado() {
        return codDiagnosticoRelacionado;
    }

    public void setCodDiagnosticoRelacionado(String codDiagnosticoRelacionado) {
        this.codDiagnosticoRelacionado = codDiagnosticoRelacionado;
    }

    public String getCodDiagnosticoRelacionado2() {
        return codDiagnosticoRelacionado2;
    }

    public void setCodDiagnosticoRelacionado2(String codDiagnosticoRelacionado2) {
        this.codDiagnosticoRelacionado2 = codDiagnosticoRelacionado2;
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
        return "CmDetalleDiagnostico{" + "id=" + id + ", numRadica=" + numRadica + ", item=" + item + ", codDiagnostico=" + codDiagnostico + ", codDiagnosticoRelacionado=" + codDiagnosticoRelacionado + ", codDiagnosticoRelacionado2=" + codDiagnosticoRelacionado2 + ", codDiagnosticoRelacionado3=" + codDiagnosticoRelacionado3 + ", cuentaMedicaDetalle=" + cuentaMedicaDetalle + '}';
    }
    
}
