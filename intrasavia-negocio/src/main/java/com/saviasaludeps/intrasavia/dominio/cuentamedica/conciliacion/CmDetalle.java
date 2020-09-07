/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;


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
    private BigDecimal valorTotalDetalle;
    private BigDecimal valorCopago;
    private BigDecimal valorFacturado;
    private BigDecimal valorPagado;
    private BigDecimal valorPendiente;
    private String observacion;
    private String observacionDetalleCorto;
    private CmFactura cmFacturas;
    private CmGlosa cmGlosas;
    private Integer radicadoGlosa;
    private String motivoGlosa;
    private BigDecimal valorAceptadoIps;
    private BigDecimal valorPendienteActual;
    private BigDecimal valorPagadoEPS;
    private BigDecimal porcentajePagadoEPS;
    private BigDecimal valorAceptadoIPS;
    private BigDecimal porcentajeAceptadoIPS;
    private String observacionGlosa;
    private List<CmConceptoContable> cmConceptoContableList;
    private String observacionRespuestaDetalles;
    
    public static final int TAMANIO_OBSERVACION = 20;
    public static final int TAMANIO_NOMBRE_SERVICIO= 20;
    private Boolean existeObservacionHistorica = false;

    public CmDetalle() {
    }

    public CmDetalle(Integer id) {
        this.id = id;
    }
    
    public CmDetalle(Integer id,String documento, String nombreCompletoAfiliado, List<CmConceptoContable> cmConceptoContableList) {
        this.id = id;
        this.documento = documento;
        this.nombreCompletoAfiliado = nombreCompletoAfiliado;
        this.cmConceptoContableList = cmConceptoContableList;
    }

    public CmDetalle(Integer id, String tipoDocumento, String documento, String nombreCompletoAfiliado, String codigoServicio, String nombreServicio, BigDecimal valorTotalDetalle, BigDecimal valorCopago, BigDecimal valorFacturado, BigDecimal valorPagado, BigDecimal valorPendiente, BigDecimal valorAceptadoIps, String observacion, String usuarioCrea, String terminalCrea, Date fechaHoraCrea, String usuarioModifica, String terminalModifica, Date fechaHoraModifica) {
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

    public BigDecimal getValorTotalDetalle() {
        return valorTotalDetalle;
    }

    public void setValorTotalDetalle(BigDecimal valorTotalDetalle) {
        this.valorTotalDetalle = valorTotalDetalle;
    }

    public BigDecimal getValorCopago() {
        return valorCopago;
    }

    public void setValorCopago(BigDecimal valorCopago) {
        this.valorCopago = valorCopago;
    }

    public BigDecimal getValorFacturado() {
        return valorFacturado;
    }

    public void setValorFacturado(BigDecimal valorFacturado) {
        this.valorFacturado = valorFacturado;
    }

    public BigDecimal getValorPagado() {
        return valorPagado;
    }

    public void setValorPagado(BigDecimal valorPagado) {
        this.valorPagado = valorPagado;
    }

    public BigDecimal getValorPendiente() {
        return valorPendiente;
    }

    public void setValorPendiente(BigDecimal valorPendiente) {
        this.valorPendiente = valorPendiente;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public BigDecimal getValorPendienteActual() {
        return valorPendienteActual;
    }

    public void setValorPendienteActual(BigDecimal valorPendienteActual) {
        this.valorPendienteActual = valorPendienteActual;
    }

    public BigDecimal getValorAceptadoIps() {
        return valorAceptadoIps;
    }

    public void setValorAceptadoIps(BigDecimal valorAceptadoIps) {
        this.valorAceptadoIps = valorAceptadoIps;
    }

    public String getObservacionGlosa() {
        return observacionGlosa;
    }

    public void setObservacionGlosa(String observacionGlosa) {
        this.observacionGlosa = observacionGlosa;
    }

    public Boolean getExisteObservacionHistorica() {
        if(this.getObservacionRespuestaDetalles() != null && 
           this.getObservacionRespuestaDetalles().trim().length() > 1 ){
            existeObservacionHistorica = true;
        }
        return existeObservacionHistorica;
    }

    public void setExisteObservacionHistorica(Boolean existeObservacionHistorica) {
        this.existeObservacionHistorica = existeObservacionHistorica;
    }
    
     public String getNombreServicioCorto() {
        if (nombreServicio != null && nombreServicio.length() >= TAMANIO_NOMBRE_SERVICIO) {
            return nombreServicio.substring(0, TAMANIO_NOMBRE_SERVICIO) + "...   ";
        } else {
            return nombreServicio;
        }
        
    }
   
    public String getObservacionCorto() {
        if (observacion != null && observacion.length() >= TAMANIO_OBSERVACION) {
            return observacion.substring(0, TAMANIO_OBSERVACION) + "...   ";
        } else {
            return observacion;
        }
        
    }
    
    public String getObservacionGlosaCorto() {
        if (observacionGlosa != null && observacionGlosa.length() >= TAMANIO_OBSERVACION) {
            return observacionGlosa.substring(0, TAMANIO_OBSERVACION) + "...   ";
        } else {
            return observacionGlosa;
        }
        
    }

    public String getObservacionDetalleCorto() {
         if (observacion != null && observacion.length() >= TAMANIO_OBSERVACION) {
            return observacion.substring(0, TAMANIO_OBSERVACION) + "...   ";
        } else {
            return observacion;
        }
    }

    public void setObservacionDetalleCorto(String observacionDetalleCorto) {
        this.observacionDetalleCorto = observacionDetalleCorto;
    }

    public String getObservacionRespuestaDetalles() {
        return observacionRespuestaDetalles;
    }

    public void setObservacionRespuestaDetalles(String observacionRespuestaDetalles) {
        this.observacionRespuestaDetalles = observacionRespuestaDetalles;
    }
    
    public CmFactura getCmFacturas() {
        return cmFacturas;
    }

    public void setCmFacturas(CmFactura cmFacturas) {
        this.cmFacturas = cmFacturas;
    }

    public CmGlosa getCmGlosas() {
        return cmGlosas;
    }

    public void setCmGlosas(CmGlosa cmGlosas) {
        this.cmGlosas = cmGlosas;
    }

    public Integer getRadicadoGlosa() {
        return radicadoGlosa;
    }

    public void setRadicadoGlosa(Integer radicadoGlosa) {
        this.radicadoGlosa = radicadoGlosa;
    }

    public String getMotivoGlosa() {
        return motivoGlosa;
    }

    public void setMotivoGlosa(String motivoGlosa) {
        this.motivoGlosa = motivoGlosa;
    }

    public BigDecimal getValorPagadoEPS() {
        return valorPagadoEPS;
    }

    public void setValorPagadoEPS(BigDecimal valorPagadoEPS) {
        this.valorPagadoEPS = valorPagadoEPS;
    }

    public BigDecimal getPorcentajePagadoEPS() {
        return porcentajePagadoEPS;
    }

    public void setPorcentajePagadoEPS(BigDecimal porcentajePagadoEPS) {
        this.porcentajePagadoEPS = porcentajePagadoEPS;
    }

    public BigDecimal getValorAceptadoIPS() {
        return valorAceptadoIPS;
    }

    public void setValorAceptadoIPS(BigDecimal valorAceptadoIPS) {
        this.valorAceptadoIPS = valorAceptadoIPS;
    }

    public BigDecimal getPorcentajeAceptadoIPS() {
        return porcentajeAceptadoIPS;
    }

    public void setPorcentajeAceptadoIPS(BigDecimal porcentajeAceptadoIPS) {
        this.porcentajeAceptadoIPS = porcentajeAceptadoIPS;
    }

    public List<CmConceptoContable> getCmConceptoContableList() {
        return cmConceptoContableList;
    }

    public void setCmConceptoContableList(List<CmConceptoContable> cmConceptoContableList) {
        this.cmConceptoContableList = cmConceptoContableList;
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
        return "CmDetalle{" + "id=" + id + ", tipoDocumento=" + tipoDocumento + ", documento=" + documento + ", nombreCompletoAfiliado=" + nombreCompletoAfiliado + ", codigoServicio=" + codigoServicio + ", nombreServicio=" + nombreServicio + ", valorTotalDetalle=" + valorTotalDetalle + ", valorCopago=" + valorCopago + ", valorFacturado=" + valorFacturado + ", valorPagado=" + valorPagado + ", valorPendiente=" + valorPendiente + ", valorAceptadoIps=" + valorAceptadoIPS + ", observacion=" + observacion + ", cmFacturas=" + cmFacturas + ", cmGlosas=" + cmGlosas + '}';
    }

   
}
