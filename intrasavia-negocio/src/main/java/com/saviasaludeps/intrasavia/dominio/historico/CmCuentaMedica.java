/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class CmCuentaMedica extends Auditoria{

    private Integer id;
    private BigInteger numRadica;
    private String numFactura;
    private String nit;
    private String codHabilitacionIps;
    private Date fecFactura;
    private BigDecimal valorFactura;
    private BigDecimal valorPagado;
    private BigDecimal valorGlosa;
    private BigDecimal valorRegistrado;
    private BigDecimal valorCopago;
    private BigDecimal valorDescuento;
    private String observacionRadicacion;
    private String tipoCuenta;
    private Date fecRadicacion;
    private Date fecProcesoRadica;
    private Date fecContable;
    private BigDecimal valorIva;
    private BigDecimal valorRetefuente;
    private BigInteger periodoCobro;
    private String estadoFactura;
    private BigDecimal valorGlosaAceptadaEps;
    private BigDecimal valorGlosaAceptadaIps;
    private String documentoSigic;
    private String motivoDevolucion;
    private BigDecimal valorBaseGravable;
    private String codEps;
    private String regimen;
    private String regional;
    private String contratoIps;
    private BigDecimal valorNotaDebito;
    private BigDecimal valorNotaCredito;
    private String tipoContrato;
    private CoIpsObj ips;
    private List<CmCuentaMedicaDetalle> cmCuentasMedicasDetallesList;
    private List<CmRespuestaGlosa> cmRespuestasGlosasList;

    public CmCuentaMedica() {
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

    public String getNumFactura() {
        return numFactura;
    }

    public void setNumFactura(String numFactura) {
        this.numFactura = numFactura;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getCodHabilitacionIps() {
        return codHabilitacionIps;
    }

    public void setCodHabilitacionIps(String codHabilitacionIps) {
        this.codHabilitacionIps = codHabilitacionIps;
    }

    public Date getFecFactura() {
        return fecFactura;
    }

    public void setFecFactura(Date fecFactura) {
        this.fecFactura = fecFactura;
    }

    public BigDecimal getValorFactura() {
        return valorFactura;
    }

    public void setValorFactura(BigDecimal valorFactura) {
        this.valorFactura = valorFactura;
    }

    public BigDecimal getValorPagado() {
        return valorPagado;
    }

    public void setValorPagado(BigDecimal valorPagado) {
        this.valorPagado = valorPagado;
    }

    public BigDecimal getValorGlosa() {
        return valorGlosa;
    }

    public void setValorGlosa(BigDecimal valorGlosa) {
        this.valorGlosa = valorGlosa;
    }

    public BigDecimal getValorRegistrado() {
        return valorRegistrado;
    }

    public void setValorRegistrado(BigDecimal valorRegistrado) {
        this.valorRegistrado = valorRegistrado;
    }

    public BigDecimal getValorCopago() {
        return valorCopago;
    }

    public void setValorCopago(BigDecimal valorCopago) {
        this.valorCopago = valorCopago;
    }

    public BigDecimal getValorDescuento() {
        return valorDescuento;
    }

    public void setValorDescuento(BigDecimal valorDescuento) {
        this.valorDescuento = valorDescuento;
    }

    public String getObservacionRadicacion() {
        return observacionRadicacion;
    }

    public void setObservacionRadicacion(String observacionRadicacion) {
        this.observacionRadicacion = observacionRadicacion;
    }

    public String getTipoCuenta() {
        return tipoCuenta;
    }

    public void setTipoCuenta(String tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public Date getFecRadicacion() {
        return fecRadicacion;
    }

    public void setFecRadicacion(Date fecRadicacion) {
        this.fecRadicacion = fecRadicacion;
    }

    public Date getFecProcesoRadica() {
        return fecProcesoRadica;
    }

    public void setFecProcesoRadica(Date fecProcesoRadica) {
        this.fecProcesoRadica = fecProcesoRadica;
    }

    public Date getFecContable() {
        return fecContable;
    }

    public void setFecContable(Date fecContable) {
        this.fecContable = fecContable;
    }

    public BigDecimal getValorIva() {
        return valorIva;
    }

    public void setValorIva(BigDecimal valorIva) {
        this.valorIva = valorIva;
    }

    public BigDecimal getValorRetefuente() {
        return valorRetefuente;
    }

    public void setValorRetefuente(BigDecimal valorRetefuente) {
        this.valorRetefuente = valorRetefuente;
    }

    public BigInteger getPeriodoCobro() {
        return periodoCobro;
    }

    public void setPeriodoCobro(BigInteger periodoCobro) {
        this.periodoCobro = periodoCobro;
    }

    public String getEstadoFactura() {
        return estadoFactura;
    }

    public void setEstadoFactura(String estadoFactura) {
        this.estadoFactura = estadoFactura;
    }

    public BigDecimal getValorGlosaAceptadaEps() {
        return valorGlosaAceptadaEps;
    }

    public void setValorGlosaAceptadaEps(BigDecimal valorGlosaAceptadaEps) {
        this.valorGlosaAceptadaEps = valorGlosaAceptadaEps;
    }

    public BigDecimal getValorGlosaAceptadaIps() {
        return valorGlosaAceptadaIps;
    }

    public void setValorGlosaAceptadaIps(BigDecimal valorGlosaAceptadaIps) {
        this.valorGlosaAceptadaIps = valorGlosaAceptadaIps;
    }

    public String getDocumentoSigic() {
        return documentoSigic;
    }

    public void setDocumentoSigic(String documentoSigic) {
        this.documentoSigic = documentoSigic;
    }

    public String getMotivoDevolucion() {
        return motivoDevolucion;
    }

    public void setMotivoDevolucion(String motivoDevolucion) {
        this.motivoDevolucion = motivoDevolucion;
    }

    public BigDecimal getValorBaseGravable() {
        return valorBaseGravable;
    }

    public void setValorBaseGravable(BigDecimal valorBaseGravable) {
        this.valorBaseGravable = valorBaseGravable;
    }

    public String getCodEps() {
        return codEps;
    }

    public void setCodEps(String codEps) {
        this.codEps = codEps;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public String getRegional() {
        return regional;
    }

    public void setRegional(String regional) {
        this.regional = regional;
    }

    public String getContratoIps() {
        return contratoIps;
    }

    public void setContratoIps(String contratoIps) {
        this.contratoIps = contratoIps;
    }

    public BigDecimal getValorNotaDebito() {
        return valorNotaDebito;
    }

    public void setValorNotaDebito(BigDecimal valorNotaDebito) {
        this.valorNotaDebito = valorNotaDebito;
    }

    public BigDecimal getValorNotaCredito() {
        return valorNotaCredito;
    }

    public void setValorNotaCredito(BigDecimal valorNotaCredito) {
        this.valorNotaCredito = valorNotaCredito;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public CoIpsObj getIps() {
        return ips;
    }

    public void setIps(CoIpsObj ips) {
        this.ips = ips;
    }

    public List<CmCuentaMedicaDetalle> getCmCuentasMedicasDetallesList() {
        return cmCuentasMedicasDetallesList;
    }

    public void setCmCuentasMedicasDetallesList(List<CmCuentaMedicaDetalle> cmCuentasMedicasDetallesList) {
        this.cmCuentasMedicasDetallesList = cmCuentasMedicasDetallesList;
    }

    public List<CmRespuestaGlosa> getCmRespuestasGlosasList() {
        return cmRespuestasGlosasList;
    }

    public void setCmRespuestasGlosasList(List<CmRespuestaGlosa> cmRespuestasGlosasList) {
        this.cmRespuestasGlosasList = cmRespuestasGlosasList;
    }
    
    @Override
    public String toString() {
        return "CmCuentaMedica{" + "id=" + id + ", numRadica=" + numRadica + ", numFactura=" + numFactura + ", nit=" + nit + ", codHabilitacionIps=" + codHabilitacionIps + ", fecFactura=" + fecFactura + ", valorFactura=" + valorFactura + ", valorPagado=" + valorPagado + ", valorGlosa=" + valorGlosa + ", valorRegistrado=" + valorRegistrado + ", valorCopago=" + valorCopago + ", valorDescuento=" + valorDescuento + ", observacionRadicacion=" + observacionRadicacion + ", tipoCuenta=" + tipoCuenta + ", fecRadicacion=" + fecRadicacion + ", fecProcesoRadica=" + fecProcesoRadica + ", fecContable=" + fecContable + ", valorIva=" + valorIva + ", valorRetefuente=" + valorRetefuente + ", periodoCobro=" + periodoCobro + ", estadoFactura=" + estadoFactura + ", valorGlosaAceptadaEps=" + valorGlosaAceptadaEps + ", valorGlosaAceptadaIps=" + valorGlosaAceptadaIps + ", documentoSigic=" + documentoSigic + ", motivoDevolucion=" + motivoDevolucion + ", valorBaseGravable=" + valorBaseGravable + ", codEps=" + codEps + ", regimen=" + regimen + ", regional=" + regional + ", contratoIps=" + contratoIps + ", valorNotaDebito=" + valorNotaDebito + ", valorNotaCredito=" + valorNotaCredito + ", tipoContrato=" + tipoContrato + ", ips=" + ips + ", cmCuentasMedicasDetallesList=" + cmCuentasMedicasDetallesList + '}';
    }  
    
}
