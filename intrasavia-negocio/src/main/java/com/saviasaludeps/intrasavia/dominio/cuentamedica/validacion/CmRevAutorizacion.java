/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.cuentamedica.validacion;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 *
 * @author rpalacios
 */
public class CmRevAutorizacion implements Serializable {

    private Integer id;
    private String ipsNit;
    private String ipsRazonSocial;
    private String ipsSede;
    private String ipsHabilitacion;
    private String ipsTipoContrato;
    private String ipsContrato;
    private String afiliadoTipoDocumento;
    private String afiliadoDocumento;
    private String afiliadoNombresApellidos;
    private String nua;
    private Date fechaSolicitud;
    private Date fechaAutorizacion;
    private String regimen;
    private String causa;
    private String ambito;
    private String ubicacion;
    private String diagnostico;
    private int cantidadPermitida;
    private int cantidadRecibida;
    private List<CmRevTecnologia> listaRevTecnologias;
    private List<CmRevEntrega> listacmRevEntregas;

    public CmRevAutorizacion() {
    }

    public CmRevAutorizacion(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIpsNit() {
        return ipsNit;
    }

    public void setIpsNit(String ipsNit) {
        this.ipsNit = ipsNit;
    }

    public String getIpsRazonSocial() {
        return ipsRazonSocial;
    }

    public void setIpsRazonSocial(String ipsRazonSocial) {
        this.ipsRazonSocial = ipsRazonSocial;
    }

    public String getIpsSede() {
        return ipsSede;
    }

    public void setIpsSede(String ipsSede) {
        this.ipsSede = ipsSede;
    }

    public String getIpsHabilitacion() {
        return ipsHabilitacion;
    }

    public void setIpsHabilitacion(String ipsHabilitacion) {
        this.ipsHabilitacion = ipsHabilitacion;
    }

    public String getIpsTipoContrato() {
        return ipsTipoContrato;
    }

    public void setIpsTipoContrato(String ipsTipoContrato) {
        this.ipsTipoContrato = ipsTipoContrato;
    }

    public String getIpsContrato() {
        return ipsContrato;
    }

    public void setIpsContrato(String ipsContrato) {
        this.ipsContrato = ipsContrato;
    }

    public String getAfiliadoTipoDocumento() {
        return afiliadoTipoDocumento;
    }

    public void setAfiliadoTipoDocumento(String afiliadoTipoDocumento) {
        this.afiliadoTipoDocumento = afiliadoTipoDocumento;
    }

    public String getAfiliadoDocumento() {
        return afiliadoDocumento;
    }

    public void setAfiliadoDocumento(String afiliadoDocumento) {
        this.afiliadoDocumento = afiliadoDocumento;
    }

    public String getAfiliadoNombresApellidos() {
        return afiliadoNombresApellidos;
    }

    public void setAfiliadoNombresApellidos(String afiliadoNombresApellidos) {
        this.afiliadoNombresApellidos = afiliadoNombresApellidos;
    }

    public String getNua() {
        return nua;
    }

    public void setNua(String nua) {
        this.nua = nua;
    }

    public Date getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(Date fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public Date getFechaAutorizacion() {
        return fechaAutorizacion;
    }

    public void setFechaAutorizacion(Date fechaAutorizacion) {
        this.fechaAutorizacion = fechaAutorizacion;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public String getCausa() {
        return causa;
    }

    public void setCausa(String causa) {
        this.causa = causa;
    }

    public String getAmbito() {
        return ambito;
    }

    public void setAmbito(String ambito) {
        this.ambito = ambito;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public int getCantidadPermitida() {
        return cantidadPermitida;
    }

    public void setCantidadPermitida(int cantidadPermitida) {
        this.cantidadPermitida = cantidadPermitida;
    }

    public int getCantidadRecibida() {
        return cantidadRecibida;
    }

    public void setCantidadRecibida(int cantidadRecibida) {
        this.cantidadRecibida = cantidadRecibida;
    }

    public List<CmRevTecnologia> getListaRevTecnologias() {
        return listaRevTecnologias;
    }

    public void setListaRevTecnologias(List<CmRevTecnologia> listaRevTecnologias) {
        this.listaRevTecnologias = listaRevTecnologias;
    }

    public List<CmRevEntrega> getListacmRevEntregas() {
        return listacmRevEntregas;
    }

    public void setListacmRevEntregas(List<CmRevEntrega> listacmRevEntregas) {
        this.listacmRevEntregas = listacmRevEntregas;
    }

    @Override
    public String toString() {
        return "CmRevFactura{" + "id=" + id + ", ipsNit=" + ipsNit + ", ipsRazonSocial=" + ipsRazonSocial + ", ipsSede=" + ipsSede + ", ipsHabilitacion=" + ipsHabilitacion + ", ipsTipoContrato=" + ipsTipoContrato + ", ipsContrato=" + ipsContrato + ", afiliadoTipoDocumento=" + afiliadoTipoDocumento + ", afiliadoDocumento=" + afiliadoDocumento + ", afiliadoNombresApellidos=" + afiliadoNombresApellidos + ", nua=" + nua + ", fechaSolicitud=" + fechaSolicitud + ", fechaAutorizacion=" + fechaAutorizacion + ", regimen=" + regimen + ", causa=" + causa + ", ambito=" + ambito + ", ubicacion=" + ubicacion + ", diagnostico=" + diagnostico + ", cantidadPermitida=" + cantidadPermitida + ", cantidadRecibida=" + cantidadRecibida + '}';
    }
    
}
