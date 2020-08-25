/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author rpalacios
 */
public class CmConciliacion extends Auditoria implements Cloneable{

 
    private Integer id;
    private CntPrestador cntPrestadores;
    private List<CmGlosaRespuesta> cmGlosaRespuestas;
    private BigDecimal valorFacturasPrecalculado;
    private BigDecimal valorFacturasGlosaInicialPrecalculado;
    private BigDecimal valorFacturasPendienteActualPrecalculado;
    private BigDecimal valorFacturasPendienteActualMasivo;
    private BigDecimal valorFacturasPagadoEpsPrecalculado;
    private BigDecimal valorFacturasAceptadoIpsPrecalculado;
    private int tipoEstadoRespuesta;
    private BigDecimal porcentajeAceptadoIps;
    private BigDecimal valorAceptadoIps;
    private BigDecimal porcentajePagadoEps;
    private BigDecimal valorPagadoEps;
    private String observacion;
    private BigDecimal valor;
    private BigDecimal porcentaje;
    private String representanteEps;
    private String representanteIps;
    
    public CmConciliacion() {
    }
   
    @Override
    public Object clone()throws CloneNotSupportedException{  
        CmConciliacion clone;
           try {
              clone = (CmConciliacion)super.clone(); 
           }
           catch (CloneNotSupportedException e) {
               throw new Error("Error al clonar objeto CmFactura");
           }
	 return clone;
    }

    public CmConciliacion(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public CntPrestador getCntPrestadores() {
        return cntPrestadores;
    }

    public void setCntPrestadores(CntPrestador cntPrestadores) {
        this.cntPrestadores = cntPrestadores;
    }

    public List<CmGlosaRespuesta> getCmGlosaRespuestas() {
        return cmGlosaRespuestas;
    }

    public void setCmGlosaRespuestas(List<CmGlosaRespuesta> cmGlosaRespuestas) {
        this.cmGlosaRespuestas = cmGlosaRespuestas;
    }

    public BigDecimal getValorFacturasPrecalculado() {
        return valorFacturasPrecalculado;
    }

    public void setValorFacturasPrecalculado(BigDecimal valorFacturasPrecalculado) {
        this.valorFacturasPrecalculado = valorFacturasPrecalculado;
    }

    public BigDecimal getValorFacturasGlosaInicialPrecalculado() {
        return valorFacturasGlosaInicialPrecalculado;
    }

    public void setValorFacturasGlosaInicialPrecalculado(BigDecimal valorFacturasGlosaInicialPrecalculado) {
        this.valorFacturasGlosaInicialPrecalculado = valorFacturasGlosaInicialPrecalculado;
    }

    public BigDecimal getValorFacturasPendienteActualPrecalculado() {
        return valorFacturasPendienteActualPrecalculado;
    }

    public void setValorFacturasPendienteActualPrecalculado(BigDecimal valorFacturasPendienteActualPrecalculado) {
        this.valorFacturasPendienteActualPrecalculado = valorFacturasPendienteActualPrecalculado;
    }

    public int getTipoEstadoRespuesta() {
        return tipoEstadoRespuesta;
    }

    public void setTipoEstadoRespuesta(int tipoEstadoRespuesta) {
        this.tipoEstadoRespuesta = tipoEstadoRespuesta;
    }

    public BigDecimal getPorcentajeAceptadoIps() {
        return porcentajeAceptadoIps;
    }

    public void setPorcentajeAceptadoIps(BigDecimal porcentajeAceptadoIps) {
        this.porcentajeAceptadoIps = porcentajeAceptadoIps;
    }

    public BigDecimal getValorAceptadoIps() {
        return valorAceptadoIps;
    }

    public void setValorAceptadoIps(BigDecimal valorAceptadoIps) {
        this.valorAceptadoIps = valorAceptadoIps;
    }

    public BigDecimal getPorcentajePagadoEps() {
        return porcentajePagadoEps;
    }

    public void setPorcentajePagadoEps(BigDecimal porcentajePagadoEps) {
        this.porcentajePagadoEps = porcentajePagadoEps;
    }

    public BigDecimal getValorPagadoEps() {
        return valorPagadoEps;
    }

    public void setValorPagadoEps(BigDecimal valorPagadoEps) {
        this.valorPagadoEps = valorPagadoEps;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public BigDecimal getValorFacturasPagadoEpsPrecalculado() {
        return valorFacturasPagadoEpsPrecalculado;
    }

    public void setValorFacturasPagadoEpsPrecalculado(BigDecimal valorFacturasPagadoEpsPrecalculado) {
        this.valorFacturasPagadoEpsPrecalculado = valorFacturasPagadoEpsPrecalculado;
    }

    public BigDecimal getValorFacturasAceptadoIpsPrecalculado() {
        return valorFacturasAceptadoIpsPrecalculado;
    }

    public void setValorFacturasAceptadoIpsPrecalculado(BigDecimal valorFacturasAceptadoIpsPrecalculado) {
        this.valorFacturasAceptadoIpsPrecalculado = valorFacturasAceptadoIpsPrecalculado;
    }

    public BigDecimal getValorFacturasPendienteActualMasivo() {
        return valorFacturasPendienteActualMasivo;
    }

    public void setValorFacturasPendienteActualMasivo(BigDecimal valorFacturasPendienteActualMasivo) {
        this.valorFacturasPendienteActualMasivo = valorFacturasPendienteActualMasivo;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public BigDecimal getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(BigDecimal porcentaje) {
        this.porcentaje = porcentaje;
    } 

    public String getRepresentanteEps() {
        return representanteEps;
    }

    public void setRepresentanteEps(String representanteEps) {
        this.representanteEps = representanteEps;
    }

    public String getRepresentanteIps() {
        return representanteIps;
    }

    public void setRepresentanteIps(String representanteIps) {
        this.representanteIps = representanteIps;
    }
     
    @Override
    public String toString() {
        return "CmConciliacion{" + "id=" + id + ", cntPrestadores=" + cntPrestadores + ", cmGlosaRespuestas=" + cmGlosaRespuestas + ", valorFacturasPrecalculado=" + valorFacturasPrecalculado + ", valorFacturasGlosaInicialPrecalculado=" + valorFacturasGlosaInicialPrecalculado + ", valorFacturasPendienteActualPrecalculado=" + valorFacturasPendienteActualPrecalculado + ", tipoEstadoRespuesta=" + tipoEstadoRespuesta + ", porcentajeAceptadoIps=" + porcentajeAceptadoIps + ", valorAceptadoIps=" + valorAceptadoIps + ", porcentajePagadoEps=" + porcentajePagadoEps + ", valorPagadoEps=" + valorPagadoEps + ", observacion=" + observacion + '}';
    }

   
  
}
