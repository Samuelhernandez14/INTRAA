/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.cuentamedica.validacion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

/**
 *
 * @author rpalacios
 */
public class CmRevEntrega  extends Auditoria{

    private Integer id;
    private int entrega;
    private String factura;
    private CmRevAutorizacion cmRevAutorizacion;

    public CmRevEntrega() {
    }

    public CmRevEntrega(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getEntrega() {
        return entrega;
    }

    public void setEntrega(int entrega) {
        this.entrega = entrega;
    }

    public String getFactura() {
        return factura;
    }

    public void setFactura(String factura) {
        this.factura = factura;
    }

    public CmRevAutorizacion getCmRevAutorizacion() {
        return cmRevAutorizacion;
    }

    public void setCmRevAutorizacion(CmRevAutorizacion cmRevAutorizacion) {
        this.cmRevAutorizacion = cmRevAutorizacion;
    }

    @Override
    public String toString() {
        return "CmRevEntrega{" + "id=" + id + ", entrega=" + entrega + ", factura=" + factura + ", cmRevAutorizacion=" + cmRevAutorizacion + '}';
    }
    
}
