/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class CmCuentaMedicaDetalle extends Auditoria{

    private Integer id;
    private CmCuentaMedica cuentaMedica;
    private BigInteger numRadica;
    private int item;
    private String numFactura;
    private Integer orden;
    private Integer idAfiliado;
    private String contratoAfil;
    private Integer idServicio;
    private String codGrupo;
    private String codServicio;
    private Date fecPrestacion;
    private BigDecimal costoServicio;
    private BigDecimal valorUnitario;
    private BigDecimal valorCobradoIps;
    private BigDecimal valorCopago;
    private BigDecimal valorCopagoSistema;
    private BigDecimal valorAPagar;
    private Integer cantServicio;
    private Integer idAutorizacion;
    private String autorizacionSistema;
    private String autorizacionRegistrada;
    private Integer idAmbitoAtencion;
    private Integer codAmbitoAtencion;
    private String crefi;
    private BigDecimal pagoGlosas;
    private Integer idUsuario;
    private String usuario;
    private BigDecimal noPagoGlosa;
    private Integer idFinalidad;
    private Short codFinalidad;
    private BigDecimal valorIva;
    private BigDecimal valorGravable;
    private String docAfiliadoItem;
    private Integer idTipoDocAfiliadoItem;
    private String codTipoDocAfiliadoItem;
    private String archivoRips;
    private String descServicioRips;
    private String descripcionServicio;
    private List<CmDetalleGlosa> cmDetallesGlosasList;
    private List<CmDetalleDiagnostico> cmDetallesDiagnosticosList;
    private CmConceptoContable conceptoContable;

    public CmCuentaMedicaDetalle() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public CmCuentaMedica getCuentaMedica() {
        return cuentaMedica;
    }

    public void setCuentaMedica(CmCuentaMedica cuentaMedica) {
        this.cuentaMedica = cuentaMedica;
    }
   
    public BigInteger getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(BigInteger numRadica) {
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

    public Integer getOrden() {
        return orden;
    }

    public void setOrden(Integer orden) {
        this.orden = orden;
    }

    public Integer getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(Integer idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public Integer getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(Integer idServicio) {
        this.idServicio = idServicio;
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

    public Date getFecPrestacion() {
        return fecPrestacion;
    }

    public void setFecPrestacion(Date fecPrestacion) {
        this.fecPrestacion = fecPrestacion;
    }

    public BigDecimal getCostoServicio() {
        return costoServicio;
    }

    public void setCostoServicio(BigDecimal costoServicio) {
        this.costoServicio = costoServicio;
    }

    public BigDecimal getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(BigDecimal valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public BigDecimal getValorCobradoIps() {
        return valorCobradoIps;
    }

    public void setValorCobradoIps(BigDecimal valorCobradoIps) {
        this.valorCobradoIps = valorCobradoIps;
    }

    public BigDecimal getValorCopago() {
        return valorCopago;
    }

    public void setValorCopago(BigDecimal valorCopago) {
        this.valorCopago = valorCopago;
    }

    public BigDecimal getValorCopagoSistema() {
        return valorCopagoSistema;
    }

    public void setValorCopagoSistema(BigDecimal valorCopagoSistema) {
        this.valorCopagoSistema = valorCopagoSistema;
    }

    public BigDecimal getValorAPagar() {
        return valorAPagar;
    }

    public void setValorAPagar(BigDecimal valorAPagar) {
        this.valorAPagar = valorAPagar;
    }

    public Integer getCantServicio() {
        return cantServicio;
    }

    public void setCantServicio(Integer cantServicio) {
        this.cantServicio = cantServicio;
    }

    public Integer getIdAutorizacion() {
        return idAutorizacion;
    }

    public void setIdAutorizacion(Integer idAutorizacion) {
        this.idAutorizacion = idAutorizacion;
    }

    public String getAutorizacionSistema() {
        return autorizacionSistema;
    }

    public void setAutorizacionSistema(String autorizacionSistema) {
        this.autorizacionSistema = autorizacionSistema;
    }

    public String getAutorizacionRegistrada() {
        return autorizacionRegistrada;
    }

    public void setAutorizacionRegistrada(String autorizacionRegistrada) {
        this.autorizacionRegistrada = autorizacionRegistrada;
    }

    public Integer getIdAmbitoAtencion() {
        return idAmbitoAtencion;
    }

    public void setIdAmbitoAtencion(Integer idAmbitoAtencion) {
        this.idAmbitoAtencion = idAmbitoAtencion;
    }

    public Integer getCodAmbitoAtencion() {
        return codAmbitoAtencion;
    }

    public void setCodAmbitoAtencion(Integer codAmbitoAtencion) {
        this.codAmbitoAtencion = codAmbitoAtencion;
    }

    public String getCrefi() {
        return crefi;
    }

    public void setCrefi(String crefi) {
        this.crefi = crefi;
    }

    public BigDecimal getPagoGlosas() {
        return pagoGlosas;
    }

    public void setPagoGlosas(BigDecimal pagoGlosas) {
        this.pagoGlosas = pagoGlosas;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public BigDecimal getNoPagoGlosa() {
        return noPagoGlosa;
    }

    public void setNoPagoGlosa(BigDecimal noPagoGlosa) {
        this.noPagoGlosa = noPagoGlosa;
    }

    public Integer getIdFinalidad() {
        return idFinalidad;
    }

    public void setIdFinalidad(Integer idFinalidad) {
        this.idFinalidad = idFinalidad;
    }

    public Short getCodFinalidad() {
        return codFinalidad;
    }

    public void setCodFinalidad(Short codFinalidad) {
        this.codFinalidad = codFinalidad;
    }

    public BigDecimal getValorIva() {
        return valorIva;
    }

    public void setValorIva(BigDecimal valorIva) {
        this.valorIva = valorIva;
    }

    public BigDecimal getValorGravable() {
        return valorGravable;
    }

    public void setValorGravable(BigDecimal valorGravable) {
        this.valorGravable = valorGravable;
    }

    public String getDocAfiliadoItem() {
        return docAfiliadoItem;
    }

    public void setDocAfiliadoItem(String docAfiliadoItem) {
        this.docAfiliadoItem = docAfiliadoItem;
    }

    public Integer getIdTipoDocAfiliadoItem() {
        return idTipoDocAfiliadoItem;
    }

    public void setIdTipoDocAfiliadoItem(Integer idTipoDocAfiliadoItem) {
        this.idTipoDocAfiliadoItem = idTipoDocAfiliadoItem;
    }

    public String getCodTipoDocAfiliadoItem() {
        return codTipoDocAfiliadoItem;
    }

    public void setCodTipoDocAfiliadoItem(String codTipoDocAfiliadoItem) {
        this.codTipoDocAfiliadoItem = codTipoDocAfiliadoItem;
    }

    public String getArchivoRips() {
        return archivoRips;
    }

    public void setArchivoRips(String archivoRips) {
        this.archivoRips = archivoRips;
    }

    public String getDescServicioRips() {
        return descServicioRips;
    }

    public void setDescServicioRips(String descServicioRips) {
        this.descServicioRips = descServicioRips;
    }

    public String getDescripcionServicio() {
        return descripcionServicio;
    }

    public void setDescripcionServicio(String descripcionServicio) {
        this.descripcionServicio = descripcionServicio;
    }

    public List<CmDetalleGlosa> getCmDetallesGlosasList() {
        return cmDetallesGlosasList;
    }

    public void setCmDetallesGlosasList(List<CmDetalleGlosa> cmDetallesGlosasList) {
        this.cmDetallesGlosasList = cmDetallesGlosasList;
    }

    public List<CmDetalleDiagnostico> getCmDetallesDiagnosticosList() {
        return cmDetallesDiagnosticosList;
    }

    public void setCmDetallesDiagnosticosList(List<CmDetalleDiagnostico> cmDetallesDiagnosticosList) {
        this.cmDetallesDiagnosticosList = cmDetallesDiagnosticosList;
    }

    public CmConceptoContable getConceptoContable() {
        return conceptoContable;
    }

    public void setConceptoContable(CmConceptoContable conceptoContable) {
        this.conceptoContable = conceptoContable;
    }

    @Override
    public String toString() {
        return "CmCuentaMedicaDetalle{" + "id=" + id + ", numRadica=" + numRadica + ", item=" + item + ", numFactura=" + numFactura + ", orden=" + orden + ", idAfiliado=" + idAfiliado + ", contratoAfil=" + contratoAfil + ", idServicio=" + idServicio + ", codGrupo=" + codGrupo + ", codServicio=" + codServicio + ", fecPrestacion=" + fecPrestacion + ", costoServicio=" + costoServicio + ", valorUnitario=" + valorUnitario + ", valorCobradoIps=" + valorCobradoIps + ", valorCopago=" + valorCopago + ", valorCopagoSistema=" + valorCopagoSistema + ", valorAPagar=" + valorAPagar + ", cantServicio=" + cantServicio + ", idAutorizacion=" + idAutorizacion + ", autorizacionSistema=" + autorizacionSistema + ", autorizacionRegistrada=" + autorizacionRegistrada + ", idAmbitoAtencion=" + idAmbitoAtencion + ", codAmbitoAtencion=" + codAmbitoAtencion + ", crefi=" + crefi + ", pagoGlosas=" + pagoGlosas + ", idUsuario=" + idUsuario + ", usuario=" + usuario + ", noPagoGlosa=" + noPagoGlosa + ", idFinalidad=" + idFinalidad + ", codFinalidad=" + codFinalidad + ", valorIva=" + valorIva + ", valorGravable=" + valorGravable + ", docAfiliadoItem=" + docAfiliadoItem + ", idTipoDocAfiliadoItem=" + idTipoDocAfiliadoItem + ", codTipoDocAfiliadoItem=" + codTipoDocAfiliadoItem + ", archivoRips=" + archivoRips + ", descServicioRips=" + descServicioRips + ", descripcionServicio=" + descripcionServicio + ", cmDetallesGlosasList=" + cmDetallesGlosasList + ", cmDetallesDiagnosticosList=" + cmDetallesDiagnosticosList + ", conceptoContable=" + conceptoContable + '}';
    }
    
}
