/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author ccmartinez
 */
@Entity
@Table(name = "v_cm_glosas_respuestas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "VCmGlosasRespuestas.findAll", query = "SELECT v FROM VCmGlosasRespuestas v"),
    @NamedQuery(name = "VCmGlosasRespuestas.findById", query = "SELECT v FROM VCmGlosasRespuestas v WHERE v.id = :id"),
    @NamedQuery(name = "VCmGlosasRespuestas.findByNit", query = "SELECT v FROM VCmGlosasRespuestas v WHERE v.nit = :nit"),
    @NamedQuery(name = "VCmGlosasRespuestas.findByRazonSocial", query = "SELECT v FROM VCmGlosasRespuestas v WHERE v.razonSocial = :razonSocial"),
    @NamedQuery(name = "VCmGlosasRespuestas.findByNumeroradicado", query = "SELECT v FROM VCmGlosasRespuestas v WHERE v.numeroradicado = :numeroradicado"),
    @NamedQuery(name = "VCmGlosasRespuestas.findByNumerofactura", query = "SELECT v FROM VCmGlosasRespuestas v WHERE v.numerofactura = :numerofactura"),
    @NamedQuery(name = "VCmGlosasRespuestas.findByFechaRadicacion", query = "SELECT v FROM VCmGlosasRespuestas v WHERE v.fechaRadicacion = :fechaRadicacion"),
    @NamedQuery(name = "VCmGlosasRespuestas.findByValorFactura", query = "SELECT v FROM VCmGlosasRespuestas v WHERE v.valorFactura = :valorFactura"),
    @NamedQuery(name = "VCmGlosasRespuestas.findByValorpagado", query = "SELECT v FROM VCmGlosasRespuestas v WHERE v.valorpagado = :valorpagado"),
    @NamedQuery(name = "VCmGlosasRespuestas.findByVaorPagadoEps", query = "SELECT v FROM VCmGlosasRespuestas v WHERE v.vaorPagadoEps = :vaorPagadoEps"),
    @NamedQuery(name = "VCmGlosasRespuestas.findByValorAceptadoIps", query = "SELECT v FROM VCmGlosasRespuestas v WHERE v.valorAceptadoIps = :valorAceptadoIps"),
    @NamedQuery(name = "VCmGlosasRespuestas.findByValorPendienteActual", query = "SELECT v FROM VCmGlosasRespuestas v WHERE v.valorPendienteActual = :valorPendienteActual")})
public class VCmGlosasRespuestas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id")
    private int id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 13)
    @Column(name = "Nit")
    private String nit;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "razon_social")
    private String razonSocial;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Numero_radicado")
    private int numeroradicado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 28)
    @Column(name = "Numero_factura")
    private String numerofactura;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_radicacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRadicacion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_factura")
    private BigDecimal valorFactura;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Valor_pagado")
    private BigDecimal valorpagado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "vaor_pagado_eps")
    private BigDecimal vaorPagadoEps;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_aceptado_ips")
    private BigDecimal valorAceptadoIps;
    @Column(name = "valor_pendiente_actual")
    private BigDecimal valorPendienteActual;

    public VCmGlosasRespuestas() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public int getNumeroradicado() {
        return numeroradicado;
    }

    public void setNumeroradicado(int numeroradicado) {
        this.numeroradicado = numeroradicado;
    }

    public String getNumerofactura() {
        return numerofactura;
    }

    public void setNumerofactura(String numerofactura) {
        this.numerofactura = numerofactura;
    }

    public Date getFechaRadicacion() {
        return fechaRadicacion;
    }

    public void setFechaRadicacion(Date fechaRadicacion) {
        this.fechaRadicacion = fechaRadicacion;
    }

    public BigDecimal getValorFactura() {
        return valorFactura;
    }

    public void setValorFactura(BigDecimal valorFactura) {
        this.valorFactura = valorFactura;
    }

    public BigDecimal getValorpagado() {
        return valorpagado;
    }

    public void setValorpagado(BigDecimal valorpagado) {
        this.valorpagado = valorpagado;
    }

    public BigDecimal getVaorPagadoEps() {
        return vaorPagadoEps;
    }

    public void setVaorPagadoEps(BigDecimal vaorPagadoEps) {
        this.vaorPagadoEps = vaorPagadoEps;
    }

    public BigDecimal getValorAceptadoIps() {
        return valorAceptadoIps;
    }

    public void setValorAceptadoIps(BigDecimal valorAceptadoIps) {
        this.valorAceptadoIps = valorAceptadoIps;
    }

    public BigDecimal getValorPendienteActual() {
        return valorPendienteActual;
    }

    public void setValorPendienteActual(BigDecimal valorPendienteActual) {
        this.valorPendienteActual = valorPendienteActual;
    }
    
}
