/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.financiero;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

/**
 *
 * @author rpalacios
 */
public class OrdenDetalle extends Auditoria{
    
    public static final int ACCION_INSERTAR = 0;
    public static final int ACCION_BORRAR = 1;
    public static final int ACCION_NINGUNO= 2;

    private Integer id;
    private String descripcion;
    private int maeUnidadMedida;
    private int cantidad = 0;
    private double valorUnitario = 0.0;
    private double subTotal = 0.0;
    private int porcentajeIva = 0;
    private double valorIva = 0.0;
    private double total = 0.0;
    private Orden orden;
    private int pos;
    private int accion = ACCION_INSERTAR;

    public OrdenDetalle() {
    }

    public OrdenDetalle(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getMaeUnidadMedida() {
        return maeUnidadMedida;
    }

    public void setMaeUnidadMedida(int maeUnidadMedida) {
        this.maeUnidadMedida = maeUnidadMedida;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public double getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }

    public int getPorcentajeIva() {
        return porcentajeIva;
    }

    public void setPorcentajeIva(int porcentajeIva) {
        this.porcentajeIva = porcentajeIva;
    }

    public double getValorIva() {
        return valorIva;
    }

    public void setValorIva(double valorIva) {
        this.valorIva = valorIva;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Orden getOrden() {
        return orden;
    }

    public void setOrden(Orden orden) {
        this.orden = orden;
    }

    public int getPos() {
        return pos;
    }

    public void setPos(int pos) {
        this.pos = pos;
    }

    public int getAccion() {
        return accion;
    }

    public void setAccion(int accion) {
        this.accion = accion;
    }

    @Override
    public String toString() {
        return "OrdenDetalle{" + "id=" + id + ", descripcion=" + descripcion + ", maeUnidadMedida=" + maeUnidadMedida + ", cantidad=" + cantidad + ", valorUnitario=" + valorUnitario + ", subTotal=" + subTotal + ", porcentajeIva=" + porcentajeIva + ", valorIva=" + valorIva + ", total=" + total + ", orden=" + orden + '}';
    }
    
}
