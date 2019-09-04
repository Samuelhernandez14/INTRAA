/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class CrContactoFallido extends Auditoria{

    private Integer id;
    private long numContactoFallido;
    private String contratoAfil;
    private String codTipoDocumento;
    private String documentoAfiliado;
    private String nombreAfiliado;
    private String codHabilitacionSede;
    private String otraIps;
    private String nombreReporta;
    private String codDaneCiudadReprota;
    private String codDaneDepartamentoReporta;
    private String codMunicipioReporta;
    private String telefono;
    private String vinculo;
    private Date fechaLlamada;
    private Date fechaEvento;
    private String nombreUsuario;
    private String obsContactoFallido;
    private AfAfiliado afiliado;
    private CoIpsSede ipsSede;
    private MaMunicipio municipio;
    private CrContacto contacto;

    public CrContactoFallido() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public long getNumContactoFallido() {
        return numContactoFallido;
    }

    public void setNumContactoFallido(long numContactoFallido) {
        this.numContactoFallido = numContactoFallido;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getCodTipoDocumento() {
        return codTipoDocumento;
    }

    public void setCodTipoDocumento(String codTipoDocumento) {
        this.codTipoDocumento = codTipoDocumento;
    }

    public String getDocumentoAfiliado() {
        return documentoAfiliado;
    }

    public void setDocumentoAfiliado(String documentoAfiliado) {
        this.documentoAfiliado = documentoAfiliado;
    }

    public String getNombreAfiliado() {
        return nombreAfiliado;
    }

    public void setNombreAfiliado(String nombreAfiliado) {
        this.nombreAfiliado = nombreAfiliado;
    }

    public String getCodHabilitacionSede() {
        return codHabilitacionSede;
    }

    public void setCodHabilitacionSede(String codHabilitacionSede) {
        this.codHabilitacionSede = codHabilitacionSede;
    }

    public String getOtraIps() {
        return otraIps;
    }

    public void setOtraIps(String otraIps) {
        this.otraIps = otraIps;
    }

    public String getNombreReporta() {
        return nombreReporta;
    }

    public void setNombreReporta(String nombreReporta) {
        this.nombreReporta = nombreReporta;
    }

    public String getCodDaneCiudadReprota() {
        return codDaneCiudadReprota;
    }

    public void setCodDaneCiudadReprota(String codDaneCiudadReprota) {
        this.codDaneCiudadReprota = codDaneCiudadReprota;
    }

    public String getCodDaneDepartamentoReporta() {
        return codDaneDepartamentoReporta;
    }

    public void setCodDaneDepartamentoReporta(String codDaneDepartamentoReporta) {
        this.codDaneDepartamentoReporta = codDaneDepartamentoReporta;
    }

    public String getCodMunicipioReporta() {
        return codMunicipioReporta;
    }

    public void setCodMunicipioReporta(String codMunicipioReporta) {
        this.codMunicipioReporta = codMunicipioReporta;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getVinculo() {
        return vinculo;
    }

    public void setVinculo(String vinculo) {
        this.vinculo = vinculo;
    }

    public Date getFechaLlamada() {
        return fechaLlamada;
    }

    public void setFechaLlamada(Date fechaLlamada) {
        this.fechaLlamada = fechaLlamada;
    }

    public Date getFechaEvento() {
        return fechaEvento;
    }

    public void setFechaEvento(Date fechaEvento) {
        this.fechaEvento = fechaEvento;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getObsContactoFallido() {
        return obsContactoFallido;
    }

    public void setObsContactoFallido(String obsContactoFallido) {
        this.obsContactoFallido = obsContactoFallido;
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

    public MaMunicipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(MaMunicipio municipio) {
        this.municipio = municipio;
    }

    public CrContacto getContacto() {
        return contacto;
    }

    public void setContacto(CrContacto contacto) {
        this.contacto = contacto;
    }

    
    
    @Override
    public String toString() {
        return "CrContactoFallido{" + "id=" + id + ", numContactoFallido=" + numContactoFallido + ", contratoAfil=" + contratoAfil + ", codTipoDocumento=" + codTipoDocumento + ", documentoAfiliado=" + documentoAfiliado + ", nombreAfiliado=" + nombreAfiliado + ", codHabilitacionSede=" + codHabilitacionSede + ", otraIps=" + otraIps + ", nombreReporta=" + nombreReporta + ", codDaneCiudadReprota=" + codDaneCiudadReprota + ", codDaneDepartamentoReporta=" + codDaneDepartamentoReporta + ", codMunicipioReporta=" + codMunicipioReporta + ", telefono=" + telefono + ", vinculo=" + vinculo + ", fechaLlamada=" + fechaLlamada + ", fechaEvento=" + fechaEvento + ", nombreUsuario=" + nombreUsuario + ", obsContactoFallido=" + obsContactoFallido + ", afiliado=" + afiliado + ", ipsSede=" + ipsSede + ", municipio=" + municipio + ", contacto=" + contacto + '}';
    }

    
    
}
