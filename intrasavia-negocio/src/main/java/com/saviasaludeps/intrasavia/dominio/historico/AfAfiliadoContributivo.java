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
public class AfAfiliadoContributivo implements Serializable {

    private Integer id;
    private String contratoAfil;
    private String tipoAfiliado;
    private String tipoTraslado;
    private String tipoCotizante;
    private String cotizantePrincipal;
    private String codTipoDocumentoAportante;
    private String documentoAportante;
    private Character digitoVerificacion;
    private String actividadEconomica;
    private String codTipoDocumentoCotizante;
    private String documentoCotizante;
    private String parentesco;
    private Date fecMovilidadContributivo;
    private String condicionBeneficiarioMayor18;
    private BigDecimal salario;
    private String estadoRegimenContributivo;
    private Integer codTipoDiscapacidad;
    private Float porcDiscapacidadContributivo;
    private Date fecMovilidadSubsidiado;
    private String obsContributivo;
    private String cargo;
    private String tipoContrato;
    private String administradoraRiesgoLaboral;
    private String fondoPension;
    private String codMunicipioDesempenaCargo;
    private String productorAgropecuario;
    private String viviendaPropia;
    private String nivelEducativo;
    private String ultimoAnoAprobado;
    private Date fecInicioLaboral;
    private BigDecimal upcAdicional;
    private BigDecimal valorIbc;
    private BigDecimal valorCotizacion;
    private AfAfiliado afiliado;

    public AfAfiliadoContributivo() {
    }

    public AfAfiliadoContributivo(Integer id) {
        this.id = id;
    }

    public AfAfiliadoContributivo(Integer id, String contratoAfil, String tipoAfiliado, String tipoTraslado, String tipoCotizante, String cotizantePrincipal, String codTipoDocumentoAportante, String documentoAportante, Character digitoVerificacion, String actividadEconomica, String codTipoDocumentoCotizante, String documentoCotizante, String parentesco, Date fecMovilidadContributivo, String condicionBeneficiarioMayor18, BigDecimal salario, String estadoRegimenContributivo, Integer codTipoDiscapacidad, Float porcDiscapacidadContributivo, Date fecMovilidadSubsidiado, String obsContributivo, String cargo, String tipoContrato, String administradoraRiesgoLaboral, String fondoPension, String codMunicipioDesempenaCargo, String productorAgropecuario, String viviendaPropia, String nivelEducativo, String ultimoAnoAprobado, Date fecInicioLaboral, BigDecimal upcAdicional, BigDecimal valorIbc, BigDecimal valorCotizacion, AfAfiliado afiliado) {
        this.id = id;
        this.contratoAfil = contratoAfil;
        this.tipoAfiliado = tipoAfiliado;
        this.tipoTraslado = tipoTraslado;
        this.tipoCotizante = tipoCotizante;
        this.cotizantePrincipal = cotizantePrincipal;
        this.codTipoDocumentoAportante = codTipoDocumentoAportante;
        this.documentoAportante = documentoAportante;
        this.digitoVerificacion = digitoVerificacion;
        this.actividadEconomica = actividadEconomica;
        this.codTipoDocumentoCotizante = codTipoDocumentoCotizante;
        this.documentoCotizante = documentoCotizante;
        this.parentesco = parentesco;
        this.fecMovilidadContributivo = fecMovilidadContributivo;
        this.condicionBeneficiarioMayor18 = condicionBeneficiarioMayor18;
        this.salario = salario;
        this.estadoRegimenContributivo = estadoRegimenContributivo;
        this.codTipoDiscapacidad = codTipoDiscapacidad;
        this.porcDiscapacidadContributivo = porcDiscapacidadContributivo;
        this.fecMovilidadSubsidiado = fecMovilidadSubsidiado;
        this.obsContributivo = obsContributivo;
        this.cargo = cargo;
        this.tipoContrato = tipoContrato;
        this.administradoraRiesgoLaboral = administradoraRiesgoLaboral;
        this.fondoPension = fondoPension;
        this.codMunicipioDesempenaCargo = codMunicipioDesempenaCargo;
        this.productorAgropecuario = productorAgropecuario;
        this.viviendaPropia = viviendaPropia;
        this.nivelEducativo = nivelEducativo;
        this.ultimoAnoAprobado = ultimoAnoAprobado;
        this.fecInicioLaboral = fecInicioLaboral;
        this.upcAdicional = upcAdicional;
        this.valorIbc = valorIbc;
        this.valorCotizacion = valorCotizacion;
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

    public String getTipoAfiliado() {
        return tipoAfiliado;
    }

    public void setTipoAfiliado(String tipoAfiliado) {
        this.tipoAfiliado = tipoAfiliado;
    }

    public String getTipoTraslado() {
        return tipoTraslado;
    }

    public void setTipoTraslado(String tipoTraslado) {
        this.tipoTraslado = tipoTraslado;
    }

    public String getTipoCotizante() {
        return tipoCotizante;
    }

    public void setTipoCotizante(String tipoCotizante) {
        this.tipoCotizante = tipoCotizante;
    }

    public String getCotizantePrincipal() {
        return cotizantePrincipal;
    }

    public void setCotizantePrincipal(String cotizantePrincipal) {
        this.cotizantePrincipal = cotizantePrincipal;
    }

    public String getCodTipoDocumentoAportante() {
        return codTipoDocumentoAportante;
    }

    public void setCodTipoDocumentoAportante(String codTipoDocumentoAportante) {
        this.codTipoDocumentoAportante = codTipoDocumentoAportante;
    }

    public String getDocumentoAportante() {
        return documentoAportante;
    }

    public void setDocumentoAportante(String documentoAportante) {
        this.documentoAportante = documentoAportante;
    }

    public Character getDigitoVerificacion() {
        return digitoVerificacion;
    }

    public void setDigitoVerificacion(Character digitoVerificacion) {
        this.digitoVerificacion = digitoVerificacion;
    }

    public String getActividadEconomica() {
        return actividadEconomica;
    }

    public void setActividadEconomica(String actividadEconomica) {
        this.actividadEconomica = actividadEconomica;
    }

    public String getCodTipoDocumentoCotizante() {
        return codTipoDocumentoCotizante;
    }

    public void setCodTipoDocumentoCotizante(String codTipoDocumentoCotizante) {
        this.codTipoDocumentoCotizante = codTipoDocumentoCotizante;
    }

    public String getDocumentoCotizante() {
        return documentoCotizante;
    }

    public void setDocumentoCotizante(String documentoCotizante) {
        this.documentoCotizante = documentoCotizante;
    }

    public String getParentesco() {
        return parentesco;
    }

    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
    }

    public Date getFecMovilidadContributivo() {
        return fecMovilidadContributivo;
    }

    public void setFecMovilidadContributivo(Date fecMovilidadContributivo) {
        this.fecMovilidadContributivo = fecMovilidadContributivo;
    }

    public String getCondicionBeneficiarioMayor18() {
        return condicionBeneficiarioMayor18;
    }

    public void setCondicionBeneficiarioMayor18(String condicionBeneficiarioMayor18) {
        this.condicionBeneficiarioMayor18 = condicionBeneficiarioMayor18;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public String getEstadoRegimenContributivo() {
        return estadoRegimenContributivo;
    }

    public void setEstadoRegimenContributivo(String estadoRegimenContributivo) {
        this.estadoRegimenContributivo = estadoRegimenContributivo;
    }

    public Integer getCodTipoDiscapacidad() {
        return codTipoDiscapacidad;
    }

    public void setCodTipoDiscapacidad(Integer codTipoDiscapacidad) {
        this.codTipoDiscapacidad = codTipoDiscapacidad;
    }

    public Float getPorcDiscapacidadContributivo() {
        return porcDiscapacidadContributivo;
    }

    public void setPorcDiscapacidadContributivo(Float porcDiscapacidadContributivo) {
        this.porcDiscapacidadContributivo = porcDiscapacidadContributivo;
    }

    public Date getFecMovilidadSubsidiado() {
        return fecMovilidadSubsidiado;
    }

    public void setFecMovilidadSubsidiado(Date fecMovilidadSubsidiado) {
        this.fecMovilidadSubsidiado = fecMovilidadSubsidiado;
    }

    public String getObsContributivo() {
        return obsContributivo;
    }

    public void setObsContributivo(String obsContributivo) {
        this.obsContributivo = obsContributivo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public String getAdministradoraRiesgoLaboral() {
        return administradoraRiesgoLaboral;
    }

    public void setAdministradoraRiesgoLaboral(String administradoraRiesgoLaboral) {
        this.administradoraRiesgoLaboral = administradoraRiesgoLaboral;
    }

    public String getFondoPension() {
        return fondoPension;
    }

    public void setFondoPension(String fondoPension) {
        this.fondoPension = fondoPension;
    }

    public String getCodMunicipioDesempenaCargo() {
        return codMunicipioDesempenaCargo;
    }

    public void setCodMunicipioDesempenaCargo(String codMunicipioDesempenaCargo) {
        this.codMunicipioDesempenaCargo = codMunicipioDesempenaCargo;
    }

    public String getProductorAgropecuario() {
        return productorAgropecuario;
    }

    public void setProductorAgropecuario(String productorAgropecuario) {
        this.productorAgropecuario = productorAgropecuario;
    }

    public String getViviendaPropia() {
        return viviendaPropia;
    }

    public void setViviendaPropia(String viviendaPropia) {
        this.viviendaPropia = viviendaPropia;
    }

    public String getNivelEducativo() {
        return nivelEducativo;
    }

    public void setNivelEducativo(String nivelEducativo) {
        this.nivelEducativo = nivelEducativo;
    }

    public String getUltimoAnoAprobado() {
        return ultimoAnoAprobado;
    }

    public void setUltimoAnoAprobado(String ultimoAnoAprobado) {
        this.ultimoAnoAprobado = ultimoAnoAprobado;
    }

    public Date getFecInicioLaboral() {
        return fecInicioLaboral;
    }

    public void setFecInicioLaboral(Date fecInicioLaboral) {
        this.fecInicioLaboral = fecInicioLaboral;
    }

    public BigDecimal getUpcAdicional() {
        return upcAdicional;
    }

    public void setUpcAdicional(BigDecimal upcAdicional) {
        this.upcAdicional = upcAdicional;
    }

    public BigDecimal getValorIbc() {
        return valorIbc;
    }

    public void setValorIbc(BigDecimal valorIbc) {
        this.valorIbc = valorIbc;
    }

    public BigDecimal getValorCotizacion() {
        return valorCotizacion;
    }

    public void setValorCotizacion(BigDecimal valorCotizacion) {
        this.valorCotizacion = valorCotizacion;
    }

    public AfAfiliado getAfiliado() {
        return afiliado;
    }

    public void setAfiliado(AfAfiliado afiliado) {
        this.afiliado = afiliado;
    }

    @Override
    public String toString() {
        return "AfAfiliadoContributivo{" + "id=" + id + ", contratoAfil=" + contratoAfil + ", tipoAfiliado=" + tipoAfiliado + ", tipoTraslado=" + tipoTraslado + ", tipoCotizante=" + tipoCotizante + ", cotizantePrincipal=" + cotizantePrincipal + ", codTipoDocumentoAportante=" + codTipoDocumentoAportante + ", documentoAportante=" + documentoAportante + ", digitoVerificacion=" + digitoVerificacion + ", actividadEconomica=" + actividadEconomica + ", codTipoDocumentoCotizante=" + codTipoDocumentoCotizante + ", documentoCotizante=" + documentoCotizante + ", parentesco=" + parentesco + ", fecMovilidadContributivo=" + fecMovilidadContributivo + ", condicionBeneficiarioMayor18=" + condicionBeneficiarioMayor18 + ", salario=" + salario + ", estadoRegimenContributivo=" + estadoRegimenContributivo + ", codTipoDiscapacidad=" + codTipoDiscapacidad + ", porcDiscapacidadContributivo=" + porcDiscapacidadContributivo + ", fecMovilidadSubsidiado=" + fecMovilidadSubsidiado + ", obsContributivo=" + obsContributivo + ", cargo=" + cargo + ", tipoContrato=" + tipoContrato + ", administradoraRiesgoLaboral=" + administradoraRiesgoLaboral + ", fondoPension=" + fondoPension + ", codMunicipioDesempenaCargo=" + codMunicipioDesempenaCargo + ", productorAgropecuario=" + productorAgropecuario + ", viviendaPropia=" + viviendaPropia + ", nivelEducativo=" + nivelEducativo + ", ultimoAnoAprobado=" + ultimoAnoAprobado + ", fecInicioLaboral=" + fecInicioLaboral + ", upcAdicional=" + upcAdicional + ", valorIbc=" + valorIbc + ", valorCotizacion=" + valorCotizacion + ", afiliado=" + afiliado + '}';
    }

    
}
