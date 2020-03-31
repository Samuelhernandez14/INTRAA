/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;


/**
 *
 * @author rpalacios
 */
public class CmDetalle extends Auditoria {

    private Integer id;
    private String tipoDocumento;
    private String documento;
    private String nombreCompletoAfiliado;
    private String codigoServicio;
    private String nombreServicio;
    private short valorTotalDetalle;
    private short valorCopago;
    private short valorFacturado;
    private short valorPagado;
    private short valorPendiente;
    private short valorAceptadoIps;
    private String observacion;
    private String cmDetallescol;
    private CmFactura cmFacturasId;
    private CmGlosa cmGlosasId;

    public CmDetalle() {
    }

    public CmDetalle(Integer id) {
        this.id = id;
    }
    
    public CmDetalle(Integer id,String documento, String nombreCompletoAfiliado ) {
        this.id = id;
        this.documento = documento;
        this.nombreCompletoAfiliado = nombreCompletoAfiliado;
    }

    public CmDetalle(Integer id, String tipoDocumento, String documento, String nombreCompletoAfiliado, String codigoServicio, String nombreServicio, short valorTotalDetalle, short valorCopago, short valorFacturado, short valorPagado, short valorPendiente, short valorAceptadoIps, String observacion, String usuarioCrea, String terminalCrea, Date fechaHoraCrea, String usuarioModifica, String terminalModifica, Date fechaHoraModifica, String cmDetallescol) {
        this.id = id;
        this.tipoDocumento = tipoDocumento;
        this.documento = documento;
        this.nombreCompletoAfiliado = nombreCompletoAfiliado;
        this.codigoServicio = codigoServicio;
        this.nombreServicio = nombreServicio;
        this.valorTotalDetalle = valorTotalDetalle;
        this.valorCopago = valorCopago;
        this.valorFacturado = valorFacturado;
        this.valorPagado = valorPagado;
        this.valorPendiente = valorPendiente;
        this.valorAceptadoIps = valorAceptadoIps;
        this.observacion = observacion;
        this.cmDetallescol = cmDetallescol;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombreCompletoAfiliado() {
        return nombreCompletoAfiliado;
    }

    public void setNombreCompletoAfiliado(String nombreCompletoAfiliado) {
        this.nombreCompletoAfiliado = nombreCompletoAfiliado;
    }

    public String getCodigoServicio() {
        return codigoServicio;
    }

    public void setCodigoServicio(String codigoServicio) {
        this.codigoServicio = codigoServicio;
    }

    public String getNombreServicio() {
        return nombreServicio;
    }

    public void setNombreServicio(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    public short getValorTotalDetalle() {
        return valorTotalDetalle;
    }

    public void setValorTotalDetalle(short valorTotalDetalle) {
        this.valorTotalDetalle = valorTotalDetalle;
    }

    public short getValorCopago() {
        return valorCopago;
    }

    public void setValorCopago(short valorCopago) {
        this.valorCopago = valorCopago;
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

    public String getCmDetallescol() {
        return cmDetallescol;
    }

    public void setCmDetallescol(String cmDetallescol) {
        this.cmDetallescol = cmDetallescol;
    }

    public CmFactura getCmFacturasId() {
        return cmFacturasId;
    }

    public void setCmFacturasId(CmFactura cmFacturasId) {
        this.cmFacturasId = cmFacturasId;
    }

    public CmGlosa getCmGlosasId() {
        return cmGlosasId;
    }

    public void setCmGlosasId(CmGlosa cmGlosasId) {
        this.cmGlosasId = cmGlosasId;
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
        if (!(object instanceof CmDetalle)) {
            return false;
        }
        CmDetalle other = (CmDetalle) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CmDetalle{" + "id=" + id + ", tipoDocumento=" + tipoDocumento + ", documento=" + documento + ", nombreCompletoAfiliado=" + nombreCompletoAfiliado + ", codigoServicio=" + codigoServicio + ", nombreServicio=" + nombreServicio + ", valorTotalDetalle=" + valorTotalDetalle + ", valorCopago=" + valorCopago + ", valorFacturado=" + valorFacturado + ", valorPagado=" + valorPagado + ", valorPendiente=" + valorPendiente + ", valorAceptadoIps=" + valorAceptadoIps + ", observacion=" + observacion + ", cmDetallescol=" + cmDetallescol + ", cmFacturasId=" + cmFacturasId + ", cmGlosasId=" + cmGlosasId + '}';
    }

  
    
}
