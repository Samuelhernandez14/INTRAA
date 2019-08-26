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
public class CmRespuestaGlosa extends Auditoria{

    private Integer id;
    private BigInteger numRadicaGlosa;
    private BigInteger numRadica;
    private BigDecimal valorRespuestaGlosa;
    private BigDecimal valorAceptadoEpsRespuestaGlosa;
    private BigDecimal valorAceptadoIpsRespuestaGlosa;
    private Date fecCobroGlosa;
    private Date fecRadicacionRespuestaGlosa;
    private Date fecProcesoRespuestaGlosa;
    private Date fecContableRespuestaGlosa;
    private String documentoRespuestaGlosa;
    private String estadoRespuestaGlosa;
    private String obsRespuestaGlosa;
    private List<CmRespuestaGlosaDetalle> cmRespuestasGlosasDetallesList;

    public CmRespuestaGlosa() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigInteger getNumRadicaGlosa() {
        return numRadicaGlosa;
    }

    public void setNumRadicaGlosa(BigInteger numRadicaGlosa) {
        this.numRadicaGlosa = numRadicaGlosa;
    }

    public BigInteger getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(BigInteger numRadica) {
        this.numRadica = numRadica;
    }

    public BigDecimal getValorRespuestaGlosa() {
        return valorRespuestaGlosa;
    }

    public void setValorRespuestaGlosa(BigDecimal valorRespuestaGlosa) {
        this.valorRespuestaGlosa = valorRespuestaGlosa;
    }

    public BigDecimal getValorAceptadoEpsRespuestaGlosa() {
        return valorAceptadoEpsRespuestaGlosa;
    }

    public void setValorAceptadoEpsRespuestaGlosa(BigDecimal valorAceptadoEpsRespuestaGlosa) {
        this.valorAceptadoEpsRespuestaGlosa = valorAceptadoEpsRespuestaGlosa;
    }

    public BigDecimal getValorAceptadoIpsRespuestaGlosa() {
        return valorAceptadoIpsRespuestaGlosa;
    }

    public void setValorAceptadoIpsRespuestaGlosa(BigDecimal valorAceptadoIpsRespuestaGlosa) {
        this.valorAceptadoIpsRespuestaGlosa = valorAceptadoIpsRespuestaGlosa;
    }

    public Date getFecCobroGlosa() {
        return fecCobroGlosa;
    }

    public void setFecCobroGlosa(Date fecCobroGlosa) {
        this.fecCobroGlosa = fecCobroGlosa;
    }

    public Date getFecRadicacionRespuestaGlosa() {
        return fecRadicacionRespuestaGlosa;
    }

    public void setFecRadicacionRespuestaGlosa(Date fecRadicacionRespuestaGlosa) {
        this.fecRadicacionRespuestaGlosa = fecRadicacionRespuestaGlosa;
    }

    public Date getFecProcesoRespuestaGlosa() {
        return fecProcesoRespuestaGlosa;
    }

    public void setFecProcesoRespuestaGlosa(Date fecProcesoRespuestaGlosa) {
        this.fecProcesoRespuestaGlosa = fecProcesoRespuestaGlosa;
    }

    public Date getFecContableRespuestaGlosa() {
        return fecContableRespuestaGlosa;
    }

    public void setFecContableRespuestaGlosa(Date fecContableRespuestaGlosa) {
        this.fecContableRespuestaGlosa = fecContableRespuestaGlosa;
    }

    public String getDocumentoRespuestaGlosa() {
        return documentoRespuestaGlosa;
    }

    public void setDocumentoRespuestaGlosa(String documentoRespuestaGlosa) {
        this.documentoRespuestaGlosa = documentoRespuestaGlosa;
    }

    public String getEstadoRespuestaGlosa() {
        return estadoRespuestaGlosa;
    }

    public void setEstadoRespuestaGlosa(String estadoRespuestaGlosa) {
        this.estadoRespuestaGlosa = estadoRespuestaGlosa;
    }

    public String getObsRespuestaGlosa() {
        return obsRespuestaGlosa;
    }

    public void setObsRespuestaGlosa(String obsRespuestaGlosa) {
        this.obsRespuestaGlosa = obsRespuestaGlosa;
    }

    public List<CmRespuestaGlosaDetalle> getCmRespuestasGlosasDetallesList() {
        return cmRespuestasGlosasDetallesList;
    }

    public void setCmRespuestasGlosasDetallesList(List<CmRespuestaGlosaDetalle> cmRespuestasGlosasDetallesList) {
        this.cmRespuestasGlosasDetallesList = cmRespuestasGlosasDetallesList;
    }
    
    

    @Override
    public String toString() {
        return "CmRespuestaGlosa{" + "id=" + id + ", numRadicaGlosa=" + numRadicaGlosa + ", numRadica=" + numRadica + ", valorRespuestaGlosa=" + valorRespuestaGlosa + ", valorAceptadoEpsRespuestaGlosa=" + valorAceptadoEpsRespuestaGlosa + ", valorAceptadoIpsRespuestaGlosa=" + valorAceptadoIpsRespuestaGlosa + ", fecCobroGlosa=" + fecCobroGlosa + ", fecRadicacionRespuestaGlosa=" + fecRadicacionRespuestaGlosa + ", fecProcesoRespuestaGlosa=" + fecProcesoRespuestaGlosa + ", fecContableRespuestaGlosa=" + fecContableRespuestaGlosa + ", documentoRespuestaGlosa=" + documentoRespuestaGlosa + ", estadoRespuestaGlosa=" + estadoRespuestaGlosa + ", obsRespuestaGlosa=" + obsRespuestaGlosa + ", cmRespuestasGlosasDetallesList=" + cmRespuestasGlosasDetallesList + '}';
    }

    
    
    
}
