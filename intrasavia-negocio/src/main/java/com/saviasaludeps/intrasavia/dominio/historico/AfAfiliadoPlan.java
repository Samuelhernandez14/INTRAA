/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
public class AfAfiliadoPlan implements Serializable {

    private Integer id;
    private String contratoAfil;
    private String nomRegional;
    private String equ1149Estadoafil;
    private String descEstadoAfiliado;
    private String codHabilitacionIpsPrimaria;
    private String descCausa;
    private String codEps;
    private String entidadPensional;
    private String entidadAnterior;
    private String tipoUsuario;
    private String tipoContratoAfiliado;
    private String tipoAfiliado;
    private BigDecimal ingBaseCotizacion;
    private String parentesco;
    private String fechaAfiliacionEps;
    private Long tiempoAfil;
    private Long descuentoAfil;
    private String origenAfiliado;
    private String afiliadoMayor18Anios;
    private String modeloLiquidacion;
    private String modalidadDeCobro;
    private String subsidioParcial;
    private String obs;
    private String existeEnBdua;
    private String afiliadoAsociado;
    private Date fecVencimiento;
    private Date fecRegistroSistema;
    private Date fecRetiro;
    private Date fecActivacion;
    private Date fecVerificacion;
    private AfAfiliado afiliado;
    private CoIpsSede ipsSede;

    public AfAfiliadoPlan() {
    }

    public AfAfiliadoPlan(Integer id, String contratoAfil, String nomRegional, String equ1149Estadoafil, String descEstadoAfiliado, String codHabilitacionIpsPrimaria, String descCausa, String codEps, String entidadPensional, String entidadAnterior, String tipoUsuario, String tipoContratoAfiliado, String tipoAfiliado, BigDecimal ingBaseCotizacion, String parentesco, String fechaAfiliacionEps, Long tiempoAfil, Long descuentoAfil, String origenAfiliado, String afiliadoMayor18Anios, String modeloLiquidacion, String modalidadDeCobro, String subsidioParcial, String obs, String existeEnBdua, String afiliadoAsociado, Date fecVencimiento, Date fecRegistroSistema, Date fecRetiro, Date fecActivacion, Date fecVerificacion, AfAfiliado afiliado) {
        this.id = id;
        this.contratoAfil = contratoAfil;
        this.nomRegional = nomRegional;
        this.equ1149Estadoafil = equ1149Estadoafil;
        this.descEstadoAfiliado = descEstadoAfiliado;
        this.codHabilitacionIpsPrimaria = codHabilitacionIpsPrimaria;
        this.descCausa = descCausa;
        this.codEps = codEps;
        this.entidadPensional = entidadPensional;
        this.entidadAnterior = entidadAnterior;
        this.tipoUsuario = tipoUsuario;
        this.tipoContratoAfiliado = tipoContratoAfiliado;
        this.tipoAfiliado = tipoAfiliado;
        this.ingBaseCotizacion = ingBaseCotizacion;
        this.parentesco = parentesco;
        this.fechaAfiliacionEps = fechaAfiliacionEps;
        this.tiempoAfil = tiempoAfil;
        this.descuentoAfil = descuentoAfil;
        this.origenAfiliado = origenAfiliado;
        this.afiliadoMayor18Anios = afiliadoMayor18Anios;
        this.modeloLiquidacion = modeloLiquidacion;
        this.modalidadDeCobro = modalidadDeCobro;
        this.subsidioParcial = subsidioParcial;
        this.obs = obs;
        this.existeEnBdua = existeEnBdua;
        this.afiliadoAsociado = afiliadoAsociado;
        this.fecVencimiento = fecVencimiento;
        this.fecRegistroSistema = fecRegistroSistema;
        this.fecRetiro = fecRetiro;
        this.fecActivacion = fecActivacion;
        this.fecVerificacion = fecVerificacion;
        this.afiliado = afiliado;
    }
    
    

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getNomRegional() {
        return nomRegional;
    }

    public void setNomRegional(String nomRegional) {
        this.nomRegional = nomRegional;
    }

    public String getEqu1149Estadoafil() {
        return equ1149Estadoafil;
    }

    public void setEqu1149Estadoafil(String equ1149Estadoafil) {
        this.equ1149Estadoafil = equ1149Estadoafil;
    }

    public String getDescEstadoAfiliado() {
        return descEstadoAfiliado;
    }

    public void setDescEstadoAfiliado(String descEstadoAfiliado) {
        this.descEstadoAfiliado = descEstadoAfiliado;
    }

    public String getCodHabilitacionIpsPrimaria() {
        return codHabilitacionIpsPrimaria;
    }

    public void setCodHabilitacionIpsPrimaria(String codHabilitacionIpsPrimaria) {
        this.codHabilitacionIpsPrimaria = codHabilitacionIpsPrimaria;
    }

    public String getDescCausa() {
        return descCausa;
    }

    public void setDescCausa(String descCausa) {
        this.descCausa = descCausa;
    }

    public String getCodEps() {
        return codEps;
    }

    public void setCodEps(String codEps) {
        this.codEps = codEps;
    }

    public String getEntidadPensional() {
        return entidadPensional;
    }

    public void setEntidadPensional(String entidadPensional) {
        this.entidadPensional = entidadPensional;
    }

    public String getEntidadAnterior() {
        return entidadAnterior;
    }

    public void setEntidadAnterior(String entidadAnterior) {
        this.entidadAnterior = entidadAnterior;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public String getTipoContratoAfiliado() {
        return tipoContratoAfiliado;
    }

    public void setTipoContratoAfiliado(String tipoContratoAfiliado) {
        this.tipoContratoAfiliado = tipoContratoAfiliado;
    }

    public String getTipoAfiliado() {
        return tipoAfiliado;
    }

    public void setTipoAfiliado(String tipoAfiliado) {
        this.tipoAfiliado = tipoAfiliado;
    }

    public BigDecimal getIngBaseCotizacion() {
        return ingBaseCotizacion;
    }

    public void setIngBaseCotizacion(BigDecimal ingBaseCotizacion) {
        this.ingBaseCotizacion = ingBaseCotizacion;
    }

    public String getParentesco() {
        return parentesco;
    }

    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
    }

    public String getFechaAfiliacionEps() {
        return fechaAfiliacionEps;
    }

    public void setFechaAfiliacionEps(String fechaAfiliacionEps) {
        this.fechaAfiliacionEps = fechaAfiliacionEps;
    }

    public Long getTiempoAfil() {
        return tiempoAfil;
    }

    public void setTiempoAfil(Long tiempoAfil) {
        this.tiempoAfil = tiempoAfil;
    }

    public Long getDescuentoAfil() {
        return descuentoAfil;
    }

    public void setDescuentoAfil(Long descuentoAfil) {
        this.descuentoAfil = descuentoAfil;
    }

    public String getOrigenAfiliado() {
        return origenAfiliado;
    }

    public void setOrigenAfiliado(String origenAfiliado) {
        this.origenAfiliado = origenAfiliado;
    }

    public String getAfiliadoMayor18Anios() {
        return afiliadoMayor18Anios;
    }

    public void setAfiliadoMayor18Anios(String afiliadoMayor18Anios) {
        this.afiliadoMayor18Anios = afiliadoMayor18Anios;
    }

    public String getModeloLiquidacion() {
        return modeloLiquidacion;
    }

    public void setModeloLiquidacion(String modeloLiquidacion) {
        this.modeloLiquidacion = modeloLiquidacion;
    }

    public String getModalidadDeCobro() {
        return modalidadDeCobro;
    }

    public void setModalidadDeCobro(String modalidadDeCobro) {
        this.modalidadDeCobro = modalidadDeCobro;
    }

    public String getSubsidioParcial() {
        return subsidioParcial;
    }

    public void setSubsidioParcial(String subsidioParcial) {
        this.subsidioParcial = subsidioParcial;
    }

    public String getObs() {
        return obs;
    }

    public void setObs(String obs) {
        this.obs = obs;
    }

    public String getExisteEnBdua() {
        return existeEnBdua;
    }

    public void setExisteEnBdua(String existeEnBdua) {
        this.existeEnBdua = existeEnBdua;
    }

    public String getAfiliadoAsociado() {
        return afiliadoAsociado;
    }

    public void setAfiliadoAsociado(String afiliadoAsociado) {
        this.afiliadoAsociado = afiliadoAsociado;
    }

    public Date getFecVencimiento() {
        return fecVencimiento;
    }

    public void setFecVencimiento(Date fecVencimiento) {
        this.fecVencimiento = fecVencimiento;
    }

    public Date getFecRegistroSistema() {
        return fecRegistroSistema;
    }

    public void setFecRegistroSistema(Date fecRegistroSistema) {
        this.fecRegistroSistema = fecRegistroSistema;
    }

    public Date getFecRetiro() {
        return fecRetiro;
    }

    public void setFecRetiro(Date fecRetiro) {
        this.fecRetiro = fecRetiro;
    }

    public Date getFecActivacion() {
        return fecActivacion;
    }

    public void setFecActivacion(Date fecActivacion) {
        this.fecActivacion = fecActivacion;
    }

    public Date getFecVerificacion() {
        return fecVerificacion;
    }

    public void setFecVerificacion(Date fecVerificacion) {
        this.fecVerificacion = fecVerificacion;
    }

    public AfAfiliado getAfiliado() {
        return afiliado;
    }

    public void setAfiliado(AfAfiliado afiliado) {
        this.afiliado = afiliado;
    }

    public CoIpsSede getIpsSede() {
        return ipsSede;
    }

    public void setIpsSede(CoIpsSede ipsSede) {
        this.ipsSede = ipsSede;
    }

    @Override
    public String toString() {
        return "AfAfiliadoPlan{" + "id=" + id + ", contratoAfil=" + contratoAfil + ", nomRegional=" + nomRegional + ", equ1149Estadoafil=" + equ1149Estadoafil + ", descEstadoAfiliado=" + descEstadoAfiliado + ", codHabilitacionIpsPrimaria=" + codHabilitacionIpsPrimaria + ", descCausa=" + descCausa + ", codEps=" + codEps + ", entidadPensional=" + entidadPensional + ", entidadAnterior=" + entidadAnterior + ", tipoUsuario=" + tipoUsuario + ", tipoContratoAfiliado=" + tipoContratoAfiliado + ", tipoAfiliado=" + tipoAfiliado + ", ingBaseCotizacion=" + ingBaseCotizacion + ", parentesco=" + parentesco + ", fechaAfiliacionEps=" + fechaAfiliacionEps + ", tiempoAfil=" + tiempoAfil + ", descuentoAfil=" + descuentoAfil + ", origenAfiliado=" + origenAfiliado + ", afiliadoMayor18Anios=" + afiliadoMayor18Anios + ", modeloLiquidacion=" + modeloLiquidacion + ", modalidadDeCobro=" + modalidadDeCobro + ", subsidioParcial=" + subsidioParcial + ", obs=" + obs + ", existeEnBdua=" + existeEnBdua + ", afiliadoAsociado=" + afiliadoAsociado + ", fecVencimiento=" + fecVencimiento + ", fecRegistroSistema=" + fecRegistroSistema + ", fecRetiro=" + fecRetiro + ", fecActivacion=" + fecActivacion + ", fecVerificacion=" + fecVerificacion + ", afiliado=" + afiliado + '}';
    }
    
}
