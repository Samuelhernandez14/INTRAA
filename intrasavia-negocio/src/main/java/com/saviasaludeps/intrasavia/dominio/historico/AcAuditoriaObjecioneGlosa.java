/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class AcAuditoriaObjecioneGlosa extends Auditoria {

    private Integer id;
    private BigInteger consecutivoGlosa;
    private long numAuditoria;
    private BigInteger consecutivoProcedimiento;
    private String medicoTratante;
    private String objecion;
    private String factura;
    private String valor;
    private Date fecProcesoObjecion;
    private AcAuditoria auditoria;
    private AcAuditoriaProcedimiento procedimiento;

    public AcAuditoriaObjecioneGlosa() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigInteger getConsecutivoGlosa() {
        return consecutivoGlosa;
    }

    public void setConsecutivoGlosa(BigInteger consecutivoGlosa) {
        this.consecutivoGlosa = consecutivoGlosa;
    }

    public long getNumAuditoria() {
        return numAuditoria;
    }

    public void setNumAuditoria(long numAuditoria) {
        this.numAuditoria = numAuditoria;
    }

    public BigInteger getConsecutivoProcedimiento() {
        return consecutivoProcedimiento;
    }

    public void setConsecutivoProcedimiento(BigInteger consecutivoProcedimiento) {
        this.consecutivoProcedimiento = consecutivoProcedimiento;
    }

    public String getMedicoTratante() {
        return medicoTratante;
    }

    public void setMedicoTratante(String medicoTratante) {
        this.medicoTratante = medicoTratante;
    }

    public String getObjecion() {
        return objecion;
    }

    public void setObjecion(String objecion) {
        this.objecion = objecion;
    }

    public String getFactura() {
        return factura;
    }

    public void setFactura(String factura) {
        this.factura = factura;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public Date getFecProcesoObjecion() {
        return fecProcesoObjecion;
    }

    public void setFecProcesoObjecion(Date fecProcesoObjecion) {
        this.fecProcesoObjecion = fecProcesoObjecion;
    }

    public AcAuditoria getAuditoria() {
        return auditoria;
    }

    public void setAuditoria(AcAuditoria auditoria) {
        this.auditoria = auditoria;
    }

    public AcAuditoriaProcedimiento getProcedimiento() {
        return procedimiento;
    }

    public void setProcedimiento(AcAuditoriaProcedimiento procedimiento) {
        this.procedimiento = procedimiento;
    }

    @Override
    public String toString() {
        return "AcAuditoriasObjecionesGlosas{" + "id=" + id + ", consecutivoGlosa=" + consecutivoGlosa + ", numAuditoria=" + numAuditoria + ", consecutivoProcedimiento=" + consecutivoProcedimiento + ", medicoTratante=" + medicoTratante + ", objecion=" + objecion + ", factura=" + factura + ", valor=" + valor + ", fecProcesoObjecion=" + fecProcesoObjecion + ", auditoria=" + auditoria + ", procedimiento=" + procedimiento + '}';
    }
    
}
