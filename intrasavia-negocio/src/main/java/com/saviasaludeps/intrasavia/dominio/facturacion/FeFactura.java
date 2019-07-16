/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.facturacion;

import com.saviasaludeps.intrasavia.dominio.administracion.Empresa;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author rpalacic
 */

public class FeFactura extends Auditoria {

    private Empresa empresa;
    private Integer id;
    private String ct;
    private String factura;
    private Date fechaFactura;
    private Date fechaInicio;
    private Date fechaFinal;
    private BigDecimal valorCopago;
    private BigDecimal valorComision;
    private BigDecimal valorDescuento;
    private BigDecimal valorNeto;
    private boolean dian;
    private boolean rips;
    private Date fechaHoraDian;
    private Date fechaHoraRips;
    private FeProveedor feProveedor;

    public FeFactura() {
    }

    public FeFactura(Integer id) {
        this.id = id;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCt() {
        return ct;
    }

    public void setCt(String ct) {
        this.ct = ct;
    }

    public String getFactura() {
        return factura;
    }

    public void setFactura(String factura) {
        this.factura = factura;
    }

    public Date getFechaFactura() {
        return fechaFactura;
    }

    public void setFechaFactura(Date fechaFactura) {
        this.fechaFactura = fechaFactura;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFinal() {
        return fechaFinal;
    }

    public void setFechaFinal(Date fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public BigDecimal getValorCopago() {
        return valorCopago;
    }

    public void setValorCopago(BigDecimal valorCopago) {
        this.valorCopago = valorCopago;
    }

    public BigDecimal getValorComision() {
        return valorComision;
    }

    public void setValorComision(BigDecimal valorComision) {
        this.valorComision = valorComision;
    }

    public BigDecimal getValorDescuento() {
        return valorDescuento;
    }

    public void setValorDescuento(BigDecimal valorDescuento) {
        this.valorDescuento = valorDescuento;
    }

    public BigDecimal getValorNeto() {
        return valorNeto;
    }

    public void setValorNeto(BigDecimal valorNeto) {
        this.valorNeto = valorNeto;
    }

    public boolean isDian() {
        return dian;
    }

    public void setDian(boolean dian) {
        this.dian = dian;
    }

    public boolean isRips() {
        return rips;
    }

    public void setRips(boolean rips) {
        this.rips = rips;
    }

    public Date getFechaHoraDian() {
        return fechaHoraDian;
    }

    public void setFechaHoraDian(Date fechaHoraDian) {
        this.fechaHoraDian = fechaHoraDian;
    }

    public Date getFechaHoraRips() {
        return fechaHoraRips;
    }

    public void setFechaHoraRips(Date fechaHoraRips) {
        this.fechaHoraRips = fechaHoraRips;
    }

    public FeProveedor getFeProveedor() {
        return feProveedor;
    }

    public void setFeProveedor(FeProveedor feProveedor) {
        this.feProveedor = feProveedor;
    }

    @Override
    public String toString() {
        return "FeFactura{" + "empresa=" + empresa + ", id=" + id + ", ct=" + ct + ", factura=" + factura + ", fechaFactura=" + fechaFactura + ", fechaInicio=" + fechaInicio + ", fechaFinal=" + fechaFinal + ", valorCopago=" + valorCopago + ", valorComision=" + valorComision + ", valorDescuento=" + valorDescuento + ", valorNeto=" + valorNeto + ", dian=" + dian + ", rips=" + rips + ", fechaHoraDian=" + fechaHoraDian + ", fechaHoraRips=" + fechaHoraRips + ", feProveedor=" + feProveedor + '}';
    }
    
}
