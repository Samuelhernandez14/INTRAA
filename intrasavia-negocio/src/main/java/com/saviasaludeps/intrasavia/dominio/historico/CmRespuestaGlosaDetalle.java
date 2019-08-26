/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class CmRespuestaGlosaDetalle implements Serializable {

    private Integer id;
    private BigInteger numRadicaGlosa;
    private int itemGlosa;
    private int item;
    private Integer idAfiliado;
    private String contratoAfil;
    private Integer idServicio;
    private String codGrupo;
    private String codServicio;
    private String descServicio;
    private Date fecPrestacion;
    private BigDecimal valorAceptadoEpsRespuestaGlosa;
    private BigDecimal valorAceptadoIpsRespuestaGlosa;
    private int cantServicio;
    private String numFactura;
    private BigInteger autorizacionDetectadaSistema;
    private BigInteger autorizacionRegistrada;
    private Integer idAmbitoAtencion;
    private String crefi;
    private Integer idUsuario;
    private String nomUsuario;
    private String estadoItem;
    private String obsGlosaDetalle;
    private CmRespuestaGlosa respuestaGlosa;

    public CmRespuestaGlosaDetalle() {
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

    public int getItemGlosa() {
        return itemGlosa;
    }

    public void setItemGlosa(int itemGlosa) {
        this.itemGlosa = itemGlosa;
    }

    public int getItem() {
        return item;
    }

    public void setItem(int item) {
        this.item = item;
    }

    public Integer getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(Integer idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public Integer getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(Integer idServicio) {
        this.idServicio = idServicio;
    }

    public String getCodGrupo() {
        return codGrupo;
    }

    public void setCodGrupo(String codGrupo) {
        this.codGrupo = codGrupo;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getDescServicio() {
        return descServicio;
    }

    public void setDescServicio(String descServicio) {
        this.descServicio = descServicio;
    }

    public Date getFecPrestacion() {
        return fecPrestacion;
    }

    public void setFecPrestacion(Date fecPrestacion) {
        this.fecPrestacion = fecPrestacion;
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

    public int getCantServicio() {
        return cantServicio;
    }

    public void setCantServicio(int cantServicio) {
        this.cantServicio = cantServicio;
    }

    public String getNumFactura() {
        return numFactura;
    }

    public void setNumFactura(String numFactura) {
        this.numFactura = numFactura;
    }

    public BigInteger getAutorizacionDetectadaSistema() {
        return autorizacionDetectadaSistema;
    }

    public void setAutorizacionDetectadaSistema(BigInteger autorizacionDetectadaSistema) {
        this.autorizacionDetectadaSistema = autorizacionDetectadaSistema;
    }

    public BigInteger getAutorizacionRegistrada() {
        return autorizacionRegistrada;
    }

    public void setAutorizacionRegistrada(BigInteger autorizacionRegistrada) {
        this.autorizacionRegistrada = autorizacionRegistrada;
    }

    public Integer getIdAmbitoAtencion() {
        return idAmbitoAtencion;
    }

    public void setIdAmbitoAtencion(Integer idAmbitoAtencion) {
        this.idAmbitoAtencion = idAmbitoAtencion;
    }

    public String getCrefi() {
        return crefi;
    }

    public void setCrefi(String crefi) {
        this.crefi = crefi;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public String getEstadoItem() {
        return estadoItem;
    }

    public void setEstadoItem(String estadoItem) {
        this.estadoItem = estadoItem;
    }

    public String getObsGlosaDetalle() {
        return obsGlosaDetalle;
    }

    public void setObsGlosaDetalle(String obsGlosaDetalle) {
        this.obsGlosaDetalle = obsGlosaDetalle;
    }

    public CmRespuestaGlosa getRespuestaGlosa() {
        return respuestaGlosa;
    }

    public void setRespuestaGlosa(CmRespuestaGlosa respuestaGlosa) {
        this.respuestaGlosa = respuestaGlosa;
    }

    @Override
    public String toString() {
        return "CmRespuestaGlosaDetalle{" + "id=" + id + ", numRadicaGlosa=" + numRadicaGlosa + ", itemGlosa=" + itemGlosa + ", item=" + item + ", idAfiliado=" + idAfiliado + ", contratoAfil=" + contratoAfil + ", idServicio=" + idServicio + ", codGrupo=" + codGrupo + ", codServicio=" + codServicio + ", descServicio=" + descServicio + ", fecPrestacion=" + fecPrestacion + ", valorAceptadoEpsRespuestaGlosa=" + valorAceptadoEpsRespuestaGlosa + ", valorAceptadoIpsRespuestaGlosa=" + valorAceptadoIpsRespuestaGlosa + ", cantServicio=" + cantServicio + ", numFactura=" + numFactura + ", autorizacionDetectadaSistema=" + autorizacionDetectadaSistema + ", autorizacionRegistrada=" + autorizacionRegistrada + ", idAmbitoAtencion=" + idAmbitoAtencion + ", crefi=" + crefi + ", idUsuario=" + idUsuario + ", nomUsuario=" + nomUsuario + ", estadoItem=" + estadoItem + ", obsGlosaDetalle=" + obsGlosaDetalle + ", respuestaGlosa=" + respuestaGlosa + '}';
    }
    
}
