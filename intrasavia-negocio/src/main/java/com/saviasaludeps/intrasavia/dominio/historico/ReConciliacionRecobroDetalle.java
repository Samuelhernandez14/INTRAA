/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Fabian Coronel
 */
public class ReConciliacionRecobroDetalle extends Auditoria{
    private Integer id;
    private long numConciliacion;
    private String tipoRecobro;
    private int item;
    private long numRadica;
    private String numFactura;
    private String contratoAfil;
    private MaConceptoContable codConceptoContable;
    private String crefi;
    private BigDecimal valorRecobro;
    private BigDecimal valorAPagar;
    private BigDecimal valorConcepto;
    private Long notaDebito;
    private String observacion;
    private String contratoMunicipio;
    private String enviadoRecobro;
    private String conciliado;
    private String gruServicio;
    private String codServicio;
    private String nomServicio;
    private Date fecServicio;
    private ReConciliacionRecobro reConciliacionRecobro;
    private String valorRecobroFormat;

    public ReConciliacionRecobroDetalle() {
    }

    public ReConciliacionRecobroDetalle(Integer id) {
        this.id = id;
    }

    public ReConciliacionRecobroDetalle(Integer id, long numConciliacion, String tipoRecobro, int item, long numRadica, String numFactura, String contratoAfil, MaConceptoContable codConceptoContable, String crefi, BigDecimal valorRecobro, BigDecimal valorAPagar, BigDecimal valorConcepto, String gruServicio, String codServicio, String nomServicio, Date fecServicio) {
        this.id = id;
        this.numConciliacion = numConciliacion;
        this.tipoRecobro = tipoRecobro;
        this.item = item;
        this.numRadica = numRadica;
        this.numFactura = numFactura;
        this.contratoAfil = contratoAfil;
        this.codConceptoContable = codConceptoContable;
        this.crefi = crefi;
        this.valorRecobro = valorRecobro;
        this.valorAPagar = valorAPagar;
        this.valorConcepto = valorConcepto;
        this.gruServicio = gruServicio;
        this.codServicio = codServicio;
        this.nomServicio = nomServicio;
        this.fecServicio = fecServicio;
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

    public String getTipoRecobro() {
        return tipoRecobro;
    }

    public void setTipoRecobro(String tipoRecobro) {
        this.tipoRecobro = tipoRecobro;
    }

    public int getItem() {
        return item;
    }

    public void setItem(int item) {
        this.item = item;
    }

    public long getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(long numRadica) {
        this.numRadica = numRadica;
    }

    public String getNumFactura() {
        return numFactura;
    }

    public void setNumFactura(String numFactura) {
        this.numFactura = numFactura;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public MaConceptoContable getCodConceptoContable() {
        return codConceptoContable;
    }

    public void setCodConceptoContable(MaConceptoContable codConceptoContable) {
        this.codConceptoContable = codConceptoContable;
    }

    public String getCrefi() {
        return crefi;
    }

    public void setCrefi(String crefi) {
        this.crefi = crefi;
    }

    public BigDecimal getValorRecobro() {
        return valorRecobro;
    }

    public void setValorRecobro(BigDecimal valorRecobro) {
        this.valorRecobro = valorRecobro;
    }

    public BigDecimal getValorAPagar() {
        return valorAPagar;
    }

    public void setValorAPagar(BigDecimal valorAPagar) {
        this.valorAPagar = valorAPagar;
    }

    public BigDecimal getValorConcepto() {
        return valorConcepto;
    }

    public void setValorConcepto(BigDecimal valorConcepto) {
        this.valorConcepto = valorConcepto;
    }

    public Long getNotaDebito() {
        return notaDebito;
    }

    public void setNotaDebito(Long notaDebito) {
        this.notaDebito = notaDebito;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getContratoMunicipio() {
        return contratoMunicipio;
    }

    public void setContratoMunicipio(String contratoMunicipio) {
        this.contratoMunicipio = contratoMunicipio;
    }

    public String getEnviadoRecobro() {
        return enviadoRecobro;
    }

    public void setEnviadoRecobro(String enviadoRecobro) {
        this.enviadoRecobro = enviadoRecobro;
    }

    public String getConciliado() {
        return conciliado;
    }

    public void setConciliado(String conciliado) {
        this.conciliado = conciliado;
    }

    public String getGruServicio() {
        return gruServicio;
    }

    public void setGruServicio(String gruServicio) {
        this.gruServicio = gruServicio;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getNomServicio() {
        return nomServicio;
    }

    public void setNomServicio(String nomServicio) {
        this.nomServicio = nomServicio;
    }

    public Date getFecServicio() {
        return fecServicio;
    }

    public void setFecServicio(Date fecServicio) {
        this.fecServicio = fecServicio;
    }

    public ReConciliacionRecobro getReConciliacionRecobro() {
        return reConciliacionRecobro;
    }

    public void setReConciliacionRecobro(ReConciliacionRecobro reConciliacionRecobro) {
        this.reConciliacionRecobro = reConciliacionRecobro;
    }

    public String getValorRecobroFormat() {
        return valorRecobroFormat;
    }

    public void setValorRecobroFormat(String valorRecobroFormat) {
        this.valorRecobroFormat = valorRecobroFormat;
    }
    
    @Override
    public String toString() {
        return "ReConciliacionRecobroDetalle{" + "id=" + id + ", numConciliacion=" + numConciliacion + ", tipoRecobro=" + tipoRecobro + ", item=" + item + ", numRadica=" + numRadica + ", numFactura=" + numFactura + ", contratoAfil=" + contratoAfil + ", codConceptoContable=" + codConceptoContable + ", crefi=" + crefi + ", valorRecobro=" + valorRecobro + ", valorAPagar=" + valorAPagar + ", valorConcepto=" + valorConcepto + ", notaDebito=" + notaDebito + ", observacion=" + observacion + ", contratoMunicipio=" + contratoMunicipio + ", enviadoRecobro=" + enviadoRecobro + ", conciliado=" + conciliado + ", gruServicio=" + gruServicio + ", codServicio=" + codServicio + ", nomServicio=" + nomServicio + ", fecServicio=" + fecServicio + ", reConciliacionRecobro=" + reConciliacionRecobro + '}';
    }
}
