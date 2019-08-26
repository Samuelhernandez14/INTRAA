/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class CmConciliacionDetalle extends Auditoria{

    private Integer id;
    private long numConciliacion;
    private long numRadica;
    private BigDecimal valorConciliar;
    private BigDecimal valorAceptadaIps;
    private BigDecimal valorAFavorEps;
    private String notaDebito;
    private String estadoFacturaConciliacion;
    private Date fecContable;
    private String obsFactura;
    private CmConciliacion idCmConciliacion;

    public CmConciliacionDetalle() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public long getNumConciliacion() {
        return numConciliacion;
    }

    public void setNumConciliacion(long numConciliacion) {
        this.numConciliacion = numConciliacion;
    }

    public long getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(long numRadica) {
        this.numRadica = numRadica;
    }

    public BigDecimal getValorConciliar() {
        return valorConciliar;
    }

    public void setValorConciliar(BigDecimal valorConciliar) {
        this.valorConciliar = valorConciliar;
    }

    public BigDecimal getValorAceptadaIps() {
        return valorAceptadaIps;
    }

    public void setValorAceptadaIps(BigDecimal valorAceptadaIps) {
        this.valorAceptadaIps = valorAceptadaIps;
    }

    public BigDecimal getValorAFavorEps() {
        return valorAFavorEps;
    }

    public void setValorAFavorEps(BigDecimal valorAFavorEps) {
        this.valorAFavorEps = valorAFavorEps;
    }

    public String getNotaDebito() {
        return notaDebito;
    }

    public void setNotaDebito(String notaDebito) {
        this.notaDebito = notaDebito;
    }

    public String getEstadoFacturaConciliacion() {
        return estadoFacturaConciliacion;
    }

    public void setEstadoFacturaConciliacion(String estadoFacturaConciliacion) {
        this.estadoFacturaConciliacion = estadoFacturaConciliacion;
    }

    public Date getFecContable() {
        return fecContable;
    }

    public void setFecContable(Date fecContable) {
        this.fecContable = fecContable;
    }

    public String getObsFactura() {
        return obsFactura;
    }

    public void setObsFactura(String obsFactura) {
        this.obsFactura = obsFactura;
    }

    public CmConciliacion getIdCmConciliacion() {
        return idCmConciliacion;
    }

    public void setIdCmConciliacion(CmConciliacion idCmConciliacion) {
        this.idCmConciliacion = idCmConciliacion;
    }
    

    @Override
    public String toString() {
        return "CmConciliacionDetalle{" + "id=" + id + ", numConciliacion=" + numConciliacion + ", numRadica=" + numRadica + ", valorConciliar=" + valorConciliar + ", valorAceptadaIps=" + valorAceptadaIps + ", valorAFavorEps=" + valorAFavorEps + ", notaDebito=" + notaDebito + ", estadoFacturaConciliacion=" + estadoFacturaConciliacion + ", fecContable=" + fecContable + ", obsFactura=" + obsFactura + ", idCmConciliacion=" + idCmConciliacion + '}';
    }

    
    
}
