package com.saviasaludeps.intrasavia.dominio.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.List;

public class CntPrestador extends Auditoria {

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
    private List<CntPrestadorSede> listaPrestadorSedes;

    public CntPrestador() {
    }

    public CntPrestador(Integer id) {
        this.id = id;
    }

    public CntPrestador(Integer id, String nombreRazonSocial) {
        this.id = id;
        this.nombreRazonSocial = nombreRazonSocial;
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

    public List<CntPrestadorSede> getListaPrestadorSedes() {
        return listaPrestadorSedes;
    }

    public void setListaPrestadorSedes(List<CntPrestadorSede> listaPrestadorSedes) {
        this.listaPrestadorSedes = listaPrestadorSedes;
    }

    @Override
    public String toString() {
        return "CntPrestador{" + "id=" + id + ", codigoMinSalud=" + codigoMinSalud + ", tipoDocumento=" + tipoDocumento + ", idnumeroDocumento=" + idnumeroDocumento + ", digitoDeVerificacion=" + digitoDeVerificacion + ", nombreRazonSocial=" + nombreRazonSocial + ", naturalezaJuridicaId=" + naturalezaJuridicaId + ", prefijo=" + prefijo + ", clasePrestadorId=" + clasePrestadorId + ", categoriaPrestador=" + categoriaPrestador + ", nivelAtencion=" + nivelAtencion + ", tipDocumentoRepresentante=" + tipDocumentoRepresentante + ", idnumeroDocumentoRepresentante=" + idnumeroDocumentoRepresentante + ", descTipoDocumento=" + descTipoDocumento + ", descNaturalezaJuridicaId=" + descNaturalezaJuridicaId + ", descClasePrestadorId=" + descClasePrestadorId + ", descNivelAtencion=" + descNivelAtencion + ", descCategoriaPrestador=" + descCategoriaPrestador + ", descTipDocumentoRepresentante=" + descTipDocumentoRepresentante + ", nombreRepresentanteLegal=" + nombreRepresentanteLegal + '}';
    }
    
}
