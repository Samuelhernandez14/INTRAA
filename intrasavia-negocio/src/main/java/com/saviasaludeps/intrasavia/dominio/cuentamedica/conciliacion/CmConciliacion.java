/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;
import java.util.List;

/**
 *
 * @author rpalacios
 */
public class CmConciliacion extends Auditoria {

    private static final long serialVersionUID = 1L;
    private Integer id;
    private short valorCobroDetalle;
    private short valorFacturado;
    private short valorPagado;
    private short valorPagadoEps;
    private short valorPendiente;
    private short valorAceptadoIps;
    private String observacion;
    private List<CmFactura> listaFacturas;
    private List<CmDetalleConciliacion> listaDetalleConciliacion;

    public CmConciliacion() {
    }

    public CmConciliacion(Integer id) {
        this.id = id;
    }

    public CmConciliacion(Integer id, short valorCobroDetalle, short valorFacturado, short valorPagado, short valorPagadoEps, short valorPendiente, short valorAceptadoIps, String observacion, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.valorCobroDetalle = valorCobroDetalle;
        this.valorFacturado = valorFacturado;
        this.valorPagado = valorPagado;
        this.valorPagadoEps = valorPagadoEps;
        this.valorPendiente = valorPendiente;
        this.valorAceptadoIps = valorAceptadoIps;
        this.observacion = observacion;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public short getValorCobroDetalle() {
        return valorCobroDetalle;
    }

    public void setValorCobroDetalle(short valorCobroDetalle) {
        this.valorCobroDetalle = valorCobroDetalle;
    }

    public short getValorFacturado() {
        return valorFacturado;
    }

    public void setValorFacturado(short valorFacturado) {
        this.valorFacturado = valorFacturado;
    }

    public short getValorPagado() {
        return valorPagado;
    }

    public void setValorPagado(short valorPagado) {
        this.valorPagado = valorPagado;
    }

    public short getValorPagadoEps() {
        return valorPagadoEps;
    }

    public void setValorPagadoEps(short valorPagadoEps) {
        this.valorPagadoEps = valorPagadoEps;
    }

    public short getValorPendiente() {
        return valorPendiente;
    }

    public void setValorPendiente(short valorPendiente) {
        this.valorPendiente = valorPendiente;
    }

    public short getValorAceptadoIps() {
        return valorAceptadoIps;
    }

    public void setValorAceptadoIps(short valorAceptadoIps) {
        this.valorAceptadoIps = valorAceptadoIps;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public List<CmFactura> getListaFacturas() {
        return listaFacturas;
    }

    public void setListaFacturas(List<CmFactura> listaFacturas) {
        this.listaFacturas = listaFacturas;
    }

    public List<CmDetalleConciliacion> getListaDetalleConciliacion() {
        return listaDetalleConciliacion;
    }

    public void setListaDetalleConciliacion(List<CmDetalleConciliacion> listaDetalleConciliacion) {
        this.listaDetalleConciliacion = listaDetalleConciliacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmConciliacion)) {
            return false;
        }
        CmConciliacion other = (CmConciliacion) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CmConciliacion{" + "id=" + id + ", valorCobroDetalle=" + valorCobroDetalle + ", valorFacturado=" + valorFacturado + ", valorPagado=" + valorPagado + ", valorPagadoEps=" + valorPagadoEps + ", valorPendiente=" + valorPendiente + ", valorAceptadoIps=" + valorAceptadoIps + ", observacion=" + observacion + ", listaFacturas=" + listaFacturas + ", listaDetalleConciliacion=" + listaDetalleConciliacion + '}';
    }

    
}
