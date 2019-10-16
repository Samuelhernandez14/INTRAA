/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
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
 * @author Fabian Coronel
 */
@Entity
@Table(name = "cm_interfases_encabezados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmInterfasesEncabezados.findAll", query = "SELECT c FROM CmInterfasesEncabezados c"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByIdInterfaseEncabezado", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.idInterfaseEncabezado = :idInterfaseEncabezado"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByIdCarga", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.idCarga = :idCarga"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByIdRegistroDocumento", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.idRegistroDocumento = :idRegistroDocumento"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldNumeroInternoDocumento", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldNumeroInternoDocumento = :fldNumeroInternoDocumento"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldRutProveedo", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldRutProveedo = :fldRutProveedo"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldCodigoTipoDocumento", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldCodigoTipoDocumento = :fldCodigoTipoDocumento"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldNumeroDocumento", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldNumeroDocumento = :fldNumeroDocumento"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldFechaDocumento", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldFechaDocumento = :fldFechaDocumento"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldFechaPago", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldFechaPago = :fldFechaPago"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldMontoTotal", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldMontoTotal = :fldMontoTotal"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldCodigoTipoDocumentoOrigen", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldCodigoTipoDocumentoOrigen = :fldCodigoTipoDocumentoOrigen"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldNumeroDocumentoOrigen", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldNumeroDocumentoOrigen = :fldNumeroDocumentoOrigen"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldObservacion", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldObservacion = :fldObservacion"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldFechaContabilizacion", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldFechaContabilizacion = :fldFechaContabilizacion"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldNumeroContrato", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldNumeroContrato = :fldNumeroContrato"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldUsuarioEps", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldUsuarioEps = :fldUsuarioEps"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldCondicionPago", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldCondicionPago = :fldCondicionPago"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldMontoBase", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldMontoBase = :fldMontoBase"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldMontoIva", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldMontoIva = :fldMontoIva"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByIdEstado", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.idEstado = :idEstado"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldMontoDocumentoDebito", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldMontoDocumentoDebito = :fldMontoDocumentoDebito"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldRazonSocial", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldRazonSocial = :fldRazonSocial"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldDireccion", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldDireccion = :fldDireccion"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldPoblacion", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldPoblacion = :fldPoblacion"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldRegion", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldRegion = :fldRegion"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFldTipoId", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fldTipoId = :fldTipoId"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByRegimen", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.regimen = :regimen"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFecContableSap", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fecContableSap = :fecContableSap"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByObservacionSap", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.observacionSap = :observacionSap"),
    @NamedQuery(name = "CmInterfasesEncabezados.findByFecProceso", query = "SELECT c FROM CmInterfasesEncabezados c WHERE c.fecProceso = :fecProceso")})
public class CmInterfasesEncabezados implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_interfase_encabezado")
    private Integer idInterfaseEncabezado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_carga")
    private BigInteger idCarga;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "id_registro_documento")
    private String idRegistroDocumento;
    @Size(max = 20)
    @Column(name = "fld_numero_interno_documento")
    private String fldNumeroInternoDocumento;
    @Size(max = 20)
    @Column(name = "fld_rut_proveedo")
    private String fldRutProveedo;
    @Size(max = 2)
    @Column(name = "fld_codigo_tipo_documento")
    private String fldCodigoTipoDocumento;
    @Size(max = 20)
    @Column(name = "fld_numero_documento")
    private String fldNumeroDocumento;
    @Column(name = "fld_fecha_documento")
    @Temporal(TemporalType.DATE)
    private Date fldFechaDocumento;
    @Column(name = "fld_fecha_pago")
    @Temporal(TemporalType.DATE)
    private Date fldFechaPago;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "fld_monto_total")
    private BigDecimal fldMontoTotal;
    @Size(max = 2)
    @Column(name = "fld_codigo_tipo_documento_origen")
    private String fldCodigoTipoDocumentoOrigen;
    @Size(max = 20)
    @Column(name = "fld_numero_documento_origen")
    private String fldNumeroDocumentoOrigen;
    @Size(max = 1000)
    @Column(name = "fld_observacion")
    private String fldObservacion;
    @Column(name = "fld_fecha_contabilizacion")
    @Temporal(TemporalType.DATE)
    private Date fldFechaContabilizacion;
    @Size(max = 20)
    @Column(name = "fld_numero_contrato")
    private String fldNumeroContrato;
    @Size(max = 20)
    @Column(name = "fld_usuario_eps")
    private String fldUsuarioEps;
    @Size(max = 3)
    @Column(name = "fld_condicion_pago")
    private String fldCondicionPago;
    @Column(name = "fld_monto_base")
    private BigDecimal fldMontoBase;
    @Column(name = "fld_monto_iva")
    private BigDecimal fldMontoIva;
    @Column(name = "id_estado")
    private Character idEstado;
    @Size(max = 20)
    @Column(name = "fld_monto_documento_debito")
    private String fldMontoDocumentoDebito;
    @Size(max = 200)
    @Column(name = "fld_razon_social")
    private String fldRazonSocial;
    @Size(max = 100)
    @Column(name = "fld_direccion")
    private String fldDireccion;
    @Size(max = 3)
    @Column(name = "fld_poblacion")
    private String fldPoblacion;
    @Size(max = 2)
    @Column(name = "fld_region")
    private String fldRegion;
    @Size(max = 3)
    @Column(name = "fld_tipo_id")
    private String fldTipoId;
    @Column(name = "regimen")
    private Character regimen;
    @Column(name = "fec_contable_sap")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecContableSap;
    @Size(max = 2147483647)
    @Column(name = "observacion_sap")
    private String observacionSap;
    @Column(name = "fec_proceso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecProceso;

    public CmInterfasesEncabezados() {
    }

    public CmInterfasesEncabezados(Integer idInterfaseEncabezado) {
        this.idInterfaseEncabezado = idInterfaseEncabezado;
    }

    public CmInterfasesEncabezados(Integer idInterfaseEncabezado, BigInteger idCarga, String idRegistroDocumento) {
        this.idInterfaseEncabezado = idInterfaseEncabezado;
        this.idCarga = idCarga;
        this.idRegistroDocumento = idRegistroDocumento;
    }

    public Integer getIdInterfaseEncabezado() {
        return idInterfaseEncabezado;
    }

    public void setIdInterfaseEncabezado(Integer idInterfaseEncabezado) {
        this.idInterfaseEncabezado = idInterfaseEncabezado;
    }

    public BigInteger getIdCarga() {
        return idCarga;
    }

    public void setIdCarga(BigInteger idCarga) {
        this.idCarga = idCarga;
    }

    public String getIdRegistroDocumento() {
        return idRegistroDocumento;
    }

    public void setIdRegistroDocumento(String idRegistroDocumento) {
        this.idRegistroDocumento = idRegistroDocumento;
    }

    public String getFldNumeroInternoDocumento() {
        return fldNumeroInternoDocumento;
    }

    public void setFldNumeroInternoDocumento(String fldNumeroInternoDocumento) {
        this.fldNumeroInternoDocumento = fldNumeroInternoDocumento;
    }

    public String getFldRutProveedo() {
        return fldRutProveedo;
    }

    public void setFldRutProveedo(String fldRutProveedo) {
        this.fldRutProveedo = fldRutProveedo;
    }

    public String getFldCodigoTipoDocumento() {
        return fldCodigoTipoDocumento;
    }

    public void setFldCodigoTipoDocumento(String fldCodigoTipoDocumento) {
        this.fldCodigoTipoDocumento = fldCodigoTipoDocumento;
    }

    public String getFldNumeroDocumento() {
        return fldNumeroDocumento;
    }

    public void setFldNumeroDocumento(String fldNumeroDocumento) {
        this.fldNumeroDocumento = fldNumeroDocumento;
    }

    public Date getFldFechaDocumento() {
        return fldFechaDocumento;
    }

    public void setFldFechaDocumento(Date fldFechaDocumento) {
        this.fldFechaDocumento = fldFechaDocumento;
    }

    public Date getFldFechaPago() {
        return fldFechaPago;
    }

    public void setFldFechaPago(Date fldFechaPago) {
        this.fldFechaPago = fldFechaPago;
    }

    public BigDecimal getFldMontoTotal() {
        return fldMontoTotal;
    }

    public void setFldMontoTotal(BigDecimal fldMontoTotal) {
        this.fldMontoTotal = fldMontoTotal;
    }

    public String getFldCodigoTipoDocumentoOrigen() {
        return fldCodigoTipoDocumentoOrigen;
    }

    public void setFldCodigoTipoDocumentoOrigen(String fldCodigoTipoDocumentoOrigen) {
        this.fldCodigoTipoDocumentoOrigen = fldCodigoTipoDocumentoOrigen;
    }

    public String getFldNumeroDocumentoOrigen() {
        return fldNumeroDocumentoOrigen;
    }

    public void setFldNumeroDocumentoOrigen(String fldNumeroDocumentoOrigen) {
        this.fldNumeroDocumentoOrigen = fldNumeroDocumentoOrigen;
    }

    public String getFldObservacion() {
        return fldObservacion;
    }

    public void setFldObservacion(String fldObservacion) {
        this.fldObservacion = fldObservacion;
    }

    public Date getFldFechaContabilizacion() {
        return fldFechaContabilizacion;
    }

    public void setFldFechaContabilizacion(Date fldFechaContabilizacion) {
        this.fldFechaContabilizacion = fldFechaContabilizacion;
    }

    public String getFldNumeroContrato() {
        return fldNumeroContrato;
    }

    public void setFldNumeroContrato(String fldNumeroContrato) {
        this.fldNumeroContrato = fldNumeroContrato;
    }

    public String getFldUsuarioEps() {
        return fldUsuarioEps;
    }

    public void setFldUsuarioEps(String fldUsuarioEps) {
        this.fldUsuarioEps = fldUsuarioEps;
    }

    public String getFldCondicionPago() {
        return fldCondicionPago;
    }

    public void setFldCondicionPago(String fldCondicionPago) {
        this.fldCondicionPago = fldCondicionPago;
    }

    public BigDecimal getFldMontoBase() {
        return fldMontoBase;
    }

    public void setFldMontoBase(BigDecimal fldMontoBase) {
        this.fldMontoBase = fldMontoBase;
    }

    public BigDecimal getFldMontoIva() {
        return fldMontoIva;
    }

    public void setFldMontoIva(BigDecimal fldMontoIva) {
        this.fldMontoIva = fldMontoIva;
    }

    public Character getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(Character idEstado) {
        this.idEstado = idEstado;
    }

    public String getFldMontoDocumentoDebito() {
        return fldMontoDocumentoDebito;
    }

    public void setFldMontoDocumentoDebito(String fldMontoDocumentoDebito) {
        this.fldMontoDocumentoDebito = fldMontoDocumentoDebito;
    }

    public String getFldRazonSocial() {
        return fldRazonSocial;
    }

    public void setFldRazonSocial(String fldRazonSocial) {
        this.fldRazonSocial = fldRazonSocial;
    }

    public String getFldDireccion() {
        return fldDireccion;
    }

    public void setFldDireccion(String fldDireccion) {
        this.fldDireccion = fldDireccion;
    }

    public String getFldPoblacion() {
        return fldPoblacion;
    }

    public void setFldPoblacion(String fldPoblacion) {
        this.fldPoblacion = fldPoblacion;
    }

    public String getFldRegion() {
        return fldRegion;
    }

    public void setFldRegion(String fldRegion) {
        this.fldRegion = fldRegion;
    }

    public String getFldTipoId() {
        return fldTipoId;
    }

    public void setFldTipoId(String fldTipoId) {
        this.fldTipoId = fldTipoId;
    }

    public Character getRegimen() {
        return regimen;
    }

    public void setRegimen(Character regimen) {
        this.regimen = regimen;
    }

    public Date getFecContableSap() {
        return fecContableSap;
    }

    public void setFecContableSap(Date fecContableSap) {
        this.fecContableSap = fecContableSap;
    }

    public String getObservacionSap() {
        return observacionSap;
    }

    public void setObservacionSap(String observacionSap) {
        this.observacionSap = observacionSap;
    }

    public Date getFecProceso() {
        return fecProceso;
    }

    public void setFecProceso(Date fecProceso) {
        this.fecProceso = fecProceso;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idInterfaseEncabezado != null ? idInterfaseEncabezado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmInterfasesEncabezados)) {
            return false;
        }
        CmInterfasesEncabezados other = (CmInterfasesEncabezados) object;
        if ((this.idInterfaseEncabezado == null && other.idInterfaseEncabezado != null) || (this.idInterfaseEncabezado != null && !this.idInterfaseEncabezado.equals(other.idInterfaseEncabezado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmInterfasesEncabezados[ idInterfaseEncabezado=" + idInterfaseEncabezado + " ]";
    }
    
}
