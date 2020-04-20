/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.List;

/**
 *
 * @author jyperez
 */
public class CntPrestadores extends Auditoria {

    private Integer id;
    private String codigoMinSalud;
    private Integer tipoDocumento;
    private String idnumeroDocumento;
    private String digitoDeVerificacion;
    private String nombreRazonSocial;
    private String naturalezaJuridicaId;
    private String prefijo;
    private String clasePrestadorId;
    private String categoriaPrestador;
    private String nivelAtencion;
    private String tipDocumentoRepresentante;
    private String idnumeroDocumentoRepresentante;
    private String descTipoDocumento;
    private String descNaturalezaJuridicaId;
    private String descClasePrestadorId;
    private String descNivelAtencion;
    private String descCategoriaPrestador;
    private String descTipDocumentoRepresentante;
    private String nombreRepresentanteLegal;
    private List<CntPrestadorSedes> prestadorSedesList;

    public CntPrestadores() {
    }

    public CntPrestadores(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigoMinSalud() {
        return codigoMinSalud;
    }

    public void setCodigoMinSalud(String codigoMinSalud) {
        this.codigoMinSalud = codigoMinSalud;
    }

    public Integer getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(Integer tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getIdnumeroDocumento() {
        return idnumeroDocumento;
    }

    public void setIdnumeroDocumento(String idnumeroDocumento) {
        this.idnumeroDocumento = idnumeroDocumento;
    }

    public String getDigitoDeVerificacion() {
        return digitoDeVerificacion;
    }

    public void setDigitoDeVerificacion(String digitoDeVerificacion) {
        this.digitoDeVerificacion = digitoDeVerificacion;
    }

    public String getNombreRazonSocial() {
        return nombreRazonSocial;
    }

    public void setNombreRazonSocial(String nombreRazonSocial) {
        this.nombreRazonSocial = nombreRazonSocial;
    }

    public String getNaturalezaJuridicaId() {
        return naturalezaJuridicaId;
    }

    public void setNaturalezaJuridicaId(String naturalezaJuridicaId) {
        this.naturalezaJuridicaId = naturalezaJuridicaId;
    }

    public String getPrefijo() {
        return prefijo;
    }

    public void setPrefijo(String prefijo) {
        this.prefijo = prefijo;
    }

    public String getClasePrestadorId() {
        return clasePrestadorId;
    }

    public void setClasePrestadorId(String clasePrestadorId) {
        this.clasePrestadorId = clasePrestadorId;
    }

    public String getCategoriaPrestador() {
        return categoriaPrestador;
    }

    public void setCategoriaPrestador(String categoriaPrestador) {
        this.categoriaPrestador = categoriaPrestador;
    }

    public String getNivelAtencion() {
        return nivelAtencion;
    }

    public void setNivelAtencion(String nivelAtencion) {
        this.nivelAtencion = nivelAtencion;
    }

    public String getTipDocumentoRepresentante() {
        return tipDocumentoRepresentante;
    }

    public void setTipDocumentoRepresentante(String tipDocumentoRepresentante) {
        this.tipDocumentoRepresentante = tipDocumentoRepresentante;
    }

    public String getIdnumeroDocumentoRepresentante() {
        return idnumeroDocumentoRepresentante;
    }

    public void setIdnumeroDocumentoRepresentante(String idnumeroDocumentoRepresentante) {
        this.idnumeroDocumentoRepresentante = idnumeroDocumentoRepresentante;
    }

    public String getDescTipoDocumento() {
        return descTipoDocumento;
    }

    public void setDescTipoDocumento(String descTipoDocumento) {
        this.descTipoDocumento = descTipoDocumento;
    }

    public String getDescNaturalezaJuridicaId() {
        return descNaturalezaJuridicaId;
    }

    public void setDescNaturalezaJuridicaId(String descNaturalezaJuridicaId) {
        this.descNaturalezaJuridicaId = descNaturalezaJuridicaId;
    }

    public String getDescClasePrestadorId() {
        return descClasePrestadorId;
    }

    public void setDescClasePrestadorId(String descClasePrestadorId) {
        this.descClasePrestadorId = descClasePrestadorId;
    }

    public String getDescNivelAtencion() {
        return descNivelAtencion;
    }

    public void setDescNivelAtencion(String descNivelAtencion) {
        this.descNivelAtencion = descNivelAtencion;
    }

    public String getDescCategoriaPrestador() {
        return descCategoriaPrestador;
    }

    public void setDescCategoriaPrestador(String descCategoriaPrestador) {
        this.descCategoriaPrestador = descCategoriaPrestador;
    }

    public String getDescTipDocumentoRepresentante() {
        return descTipDocumentoRepresentante;
    }

    public void setDescTipDocumentoRepresentante(String descTipDocumentoRepresentante) {
        this.descTipDocumentoRepresentante = descTipDocumentoRepresentante;
    }

    public String getNombreRepresentanteLegal() {
        return nombreRepresentanteLegal;
    }

    public void setNombreRepresentanteLegal(String nombreRepresentanteLegal) {
        this.nombreRepresentanteLegal = nombreRepresentanteLegal;
    }

    public List<CntPrestadorSedes> getPrestadorSedesList() {
        return prestadorSedesList;
    }

    public void setPrestadorSedesList(List<CntPrestadorSedes> prestadorSedesList) {
        this.prestadorSedesList = prestadorSedesList;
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
        if (!(object instanceof CntPrestadores)) {
            return false;
        }
        CntPrestadores other = (CntPrestadores) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.Prestadores[ id=" + id + " ]";
    }
    
}
