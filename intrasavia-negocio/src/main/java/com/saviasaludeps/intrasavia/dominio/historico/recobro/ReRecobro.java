/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico.recobro;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author Fabian Coronel
 */
public class ReRecobro implements Serializable{

    private static final long serialVersionUID = 1L;
    private Integer idReRecobros;
    private long numRadica;
    private int item;
    private String numFactura;
    private String numFacturaEntidad;
    private String contratoAfil;
    private String tipoRecobro;
    private String codGrupo;
    private String codServicio;
    private String nomServicio;
    private Date fecServicio;
    private Date fecProceso;
    private Date fecRecobro;
    private long valorRecobro;
    private Long numAutorizacion;
    private String nitIps;
    private String razonSocial;
    private String contratoMunicipio;
    private Long valorRecuperado;
    private Date fechaRecuperacion;
    private int cantidad;
    private String enviadoRecobro;
    private Integer numEnvio;
    private String auditoria;
    private Date fecAuditoria;
    private String conciliado;
    private String clasificado;
    private String observaciones;
    private String origenRecobro;
    private String codMunicipio;
    private List<ReRecobroDetalle> listaReRecobrosDetalle;

    public ReRecobro() {
    }

    public ReRecobro(Integer idReRecobros) {
        this.idReRecobros = idReRecobros;
    }

    public ReRecobro(Integer idReRecobros, long numRadica, int item, String numFactura, String contratoAfil, String tipoRecobro, String codGrupo, String codServicio, Date fecServicio, Date fecProceso, long valorRecobro, String contratoMunicipio, int cantidad, String enviadoRecobro, String auditoria, String conciliado, String clasificado, String codMunicipio) {
        this.idReRecobros = idReRecobros;
        this.numRadica = numRadica;
        this.item = item;
        this.numFactura = numFactura;
        this.contratoAfil = contratoAfil;
        this.tipoRecobro = tipoRecobro;
        this.codGrupo = codGrupo;
        this.codServicio = codServicio;
        this.fecServicio = fecServicio;
        this.fecProceso = fecProceso;
        this.valorRecobro = valorRecobro;
        this.contratoMunicipio = contratoMunicipio;
        this.cantidad = cantidad;
        this.enviadoRecobro = enviadoRecobro;
        this.auditoria = auditoria;
        this.conciliado = conciliado;
        this.clasificado = clasificado;
        this.codMunicipio = codMunicipio;
    }

    public Integer getIdReRecobros() {
        return idReRecobros;
    }

    public void setIdReRecobros(Integer idReRecobros) {
        this.idReRecobros = idReRecobros;
    }

    public long getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(long numRadica) {
        this.numRadica = numRadica;
    }

    public int getItem() {
        return item;
    }

    public void setItem(int item) {
        this.item = item;
    }

    public String getNumFactura() {
        return numFactura;
    }

    public void setNumFactura(String numFactura) {
        this.numFactura = numFactura;
    }

    public String getNumFacturaEntidad() {
        return numFacturaEntidad;
    }

    public void setNumFacturaEntidad(String numFacturaEntidad) {
        this.numFacturaEntidad = numFacturaEntidad;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getTipoRecobro() {
        return tipoRecobro;
    }

    public void setTipoRecobro(String tipoRecobro) {
        this.tipoRecobro = tipoRecobro;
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

    public Date getFecProceso() {
        return fecProceso;
    }

    public void setFecProceso(Date fecProceso) {
        this.fecProceso = fecProceso;
    }

    public Date getFecRecobro() {
        return fecRecobro;
    }

    public void setFecRecobro(Date fecRecobro) {
        this.fecRecobro = fecRecobro;
    }

    public long getValorRecobro() {
        return valorRecobro;
    }

    public void setValorRecobro(long valorRecobro) {
        this.valorRecobro = valorRecobro;
    }

    public Long getNumAutorizacion() {
        return numAutorizacion;
    }

    public void setNumAutorizacion(Long numAutorizacion) {
        this.numAutorizacion = numAutorizacion;
    }

    public String getNitIps() {
        return nitIps;
    }

    public void setNitIps(String nitIps) {
        this.nitIps = nitIps;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getContratoMunicipio() {
        return contratoMunicipio;
    }

    public void setContratoMunicipio(String contratoMunicipio) {
        this.contratoMunicipio = contratoMunicipio;
    }

    public Long getValorRecuperado() {
        return valorRecuperado;
    }

    public void setValorRecuperado(Long valorRecuperado) {
        this.valorRecuperado = valorRecuperado;
    }

    public Date getFechaRecuperacion() {
        return fechaRecuperacion;
    }

    public void setFechaRecuperacion(Date fechaRecuperacion) {
        this.fechaRecuperacion = fechaRecuperacion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getEnviadoRecobro() {
        return enviadoRecobro;
    }

    public void setEnviadoRecobro(String enviadoRecobro) {
        this.enviadoRecobro = enviadoRecobro;
    }

    public Integer getNumEnvio() {
        return numEnvio;
    }

    public void setNumEnvio(Integer numEnvio) {
        this.numEnvio = numEnvio;
    }

    public String getAuditoria() {
        return auditoria;
    }

    public void setAuditoria(String auditoria) {
        this.auditoria = auditoria;
    }

    public Date getFecAuditoria() {
        return fecAuditoria;
    }

    public void setFecAuditoria(Date fecAuditoria) {
        this.fecAuditoria = fecAuditoria;
    }

    public String getConciliado() {
        return conciliado;
    }

    public void setConciliado(String conciliado) {
        this.conciliado = conciliado;
    }

    public String getClasificado() {
        return clasificado;
    }

    public void setClasificado(String clasificado) {
        this.clasificado = clasificado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getOrigenRecobro() {
        return origenRecobro;
    }

    public void setOrigenRecobro(String origenRecobro) {
        this.origenRecobro = origenRecobro;
    }

    public String getCodMunicipio() {
        return codMunicipio;
    }

    public void setCodMunicipio(String codMunicipio) {
        this.codMunicipio = codMunicipio;
    }

    public List<ReRecobroDetalle> getListaReRecobrosDetalle() {
        return listaReRecobrosDetalle;
    }

    public void setListaReRecobrosDetalle(List<ReRecobroDetalle> listaReRecobrosDetalle) {
        this.listaReRecobrosDetalle = listaReRecobrosDetalle;
    }

    @Override
    public String toString() {
        return "ReRecobro{" + "idReRecobros=" + idReRecobros + ", numRadica=" + numRadica + ", item=" + item + ", numFactura=" + numFactura + ", numFacturaEntidad=" + numFacturaEntidad + ", contratoAfil=" + contratoAfil + ", tipoRecobro=" + tipoRecobro + ", codGrupo=" + codGrupo + ", codServicio=" + codServicio + ", nomServicio=" + nomServicio + ", fecServicio=" + fecServicio + ", fecProceso=" + fecProceso + ", fecRecobro=" + fecRecobro + ", valorRecobro=" + valorRecobro + ", numAutorizacion=" + numAutorizacion + ", nitIps=" + nitIps + ", razonSocial=" + razonSocial + ", contratoMunicipio=" + contratoMunicipio + ", valorRecuperado=" + valorRecuperado + ", fechaRecuperacion=" + fechaRecuperacion + ", cantidad=" + cantidad + ", enviadoRecobro=" + enviadoRecobro + ", numEnvio=" + numEnvio + ", auditoria=" + auditoria + ", fecAuditoria=" + fecAuditoria + ", conciliado=" + conciliado + ", clasificado=" + clasificado + ", observaciones=" + observaciones + ", origenRecobro=" + origenRecobro + ", codMunicipio=" + codMunicipio + ", listaReRecobrosDetalle=" + listaReRecobrosDetalle + '}';
    }

    
}
