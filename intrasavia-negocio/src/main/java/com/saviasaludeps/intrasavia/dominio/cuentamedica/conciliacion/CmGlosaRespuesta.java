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

public class CmGlosaRespuesta extends Auditoria {

    private Integer id;
    private short valorCobroDetalle;
    private short valorFacturado;
    private short valorPagado;
    private short vaorPagadoEps;
    private short valorPendiente;
    private short valorAceptadoIps;
    private String observacion;
    private CmFactura cmFactura;
    private List<CmGlosaRespuestaDetalle> listaGlosaRespuestaDetalle;

    public CmGlosaRespuesta() {
    }

    public CmGlosaRespuesta(Integer id) {
        this.id = id;
    }

    public CmGlosaRespuesta(Integer id, short valorCobroDetalle, short valorFacturado, short valorPagado, short vaorPagadoEps, short valorPendiente, short valorAceptadoIps, String observacion, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.valorCobroDetalle = valorCobroDetalle;
        this.valorFacturado = valorFacturado;
        this.valorPagado = valorPagado;
        this.vaorPagadoEps = vaorPagadoEps;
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

    public short getVaorPagadoEps() {
        return vaorPagadoEps;
    }

    public void setVaorPagadoEps(short vaorPagadoEps) {
        this.vaorPagadoEps = vaorPagadoEps;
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

    public CmFactura getCmFactura() {
        return cmFactura;
    }

    public void setCmFactura(CmFactura cmFactura) {
        this.cmFactura = cmFactura;
    }

    public List<CmGlosaRespuestaDetalle> getListaGlosaRespuestaDetalle() {
        return listaGlosaRespuestaDetalle;
    }

    public void setListaGlosaRespuestaDetalle(List<CmGlosaRespuestaDetalle> listaGlosaRespuestaDetalle) {
        this.listaGlosaRespuestaDetalle = listaGlosaRespuestaDetalle;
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
        if (!(object instanceof CmGlosaRespuesta)) {
            return false;
        }
        CmGlosaRespuesta other = (CmGlosaRespuesta) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CmGlosaRespuesta{" + "id=" + id + ", valorCobroDetalle=" + valorCobroDetalle + ", valorFacturado=" + valorFacturado + ", valorPagado=" + valorPagado + ", vaorPagadoEps=" + vaorPagadoEps + ", valorPendiente=" + valorPendiente + ", valorAceptadoIps=" + valorAceptadoIps + ", observacion=" + observacion + ", cmFactura=" + cmFactura + ", listaGlosaRespuestaDetalle=" + listaGlosaRespuestaDetalle + '}';
    }

   
    
}
