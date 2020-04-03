/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jyperez
 */
@Entity
@Table(name = "prestadores")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Prestadores.findAll", query = "SELECT p FROM Prestadores p"),
    @NamedQuery(name = "Prestadores.findById", query = "SELECT p FROM Prestadores p WHERE p.id = :id"),
    @NamedQuery(name = "Prestadores.findByCodigoMinSalud", query = "SELECT p FROM Prestadores p WHERE p.codigoMinSalud = :codigoMinSalud"),
    @NamedQuery(name = "Prestadores.findByTipoDocumento", query = "SELECT p FROM Prestadores p WHERE p.tipoDocumento = :tipoDocumento"),
    @NamedQuery(name = "Prestadores.findByIdnumeroDocumento", query = "SELECT p FROM Prestadores p WHERE p.idnumeroDocumento = :idnumeroDocumento"),
    @NamedQuery(name = "Prestadores.findByDigitoDeVerificacion", query = "SELECT p FROM Prestadores p WHERE p.digitoDeVerificacion = :digitoDeVerificacion"),
    @NamedQuery(name = "Prestadores.findByNombreRazonSocial", query = "SELECT p FROM Prestadores p WHERE p.nombreRazonSocial = :nombreRazonSocial"),
    @NamedQuery(name = "Prestadores.findByNaturalezaJuridicaId", query = "SELECT p FROM Prestadores p WHERE p.naturalezaJuridicaId = :naturalezaJuridicaId"),
    @NamedQuery(name = "Prestadores.findByPrefijo", query = "SELECT p FROM Prestadores p WHERE p.prefijo = :prefijo"),
    @NamedQuery(name = "Prestadores.findByClasePrestadorId", query = "SELECT p FROM Prestadores p WHERE p.clasePrestadorId = :clasePrestadorId"),
    @NamedQuery(name = "Prestadores.findByCategoriaPrestador", query = "SELECT p FROM Prestadores p WHERE p.categoriaPrestador = :categoriaPrestador"),
    @NamedQuery(name = "Prestadores.findByNivelAtencion", query = "SELECT p FROM Prestadores p WHERE p.nivelAtencion = :nivelAtencion"),
    @NamedQuery(name = "Prestadores.findByTipDocumentoRepresentante", query = "SELECT p FROM Prestadores p WHERE p.tipDocumentoRepresentante = :tipDocumentoRepresentante"),
    @NamedQuery(name = "Prestadores.findByIdnumeroDocumentoRepresentante", query = "SELECT p FROM Prestadores p WHERE p.idnumeroDocumentoRepresentante = :idnumeroDocumentoRepresentante"),
    @NamedQuery(name = "Prestadores.findByDescTipoDocumento", query = "SELECT p FROM Prestadores p WHERE p.descTipoDocumento = :descTipoDocumento"),
    @NamedQuery(name = "Prestadores.findByDescNaturalezaJuridicaId", query = "SELECT p FROM Prestadores p WHERE p.descNaturalezaJuridicaId = :descNaturalezaJuridicaId"),
    @NamedQuery(name = "Prestadores.findByDescClasePrestadorId", query = "SELECT p FROM Prestadores p WHERE p.descClasePrestadorId = :descClasePrestadorId"),
    @NamedQuery(name = "Prestadores.findByDescNivelAtencion", query = "SELECT p FROM Prestadores p WHERE p.descNivelAtencion = :descNivelAtencion"),
    @NamedQuery(name = "Prestadores.findByDescCategoriaPrestador", query = "SELECT p FROM Prestadores p WHERE p.descCategoriaPrestador = :descCategoriaPrestador"),
    @NamedQuery(name = "Prestadores.findByDescTipDocumentoRepresentante", query = "SELECT p FROM Prestadores p WHERE p.descTipDocumentoRepresentante = :descTipDocumentoRepresentante"),
    @NamedQuery(name = "Prestadores.findByNombreRepresentanteLegal", query = "SELECT p FROM Prestadores p WHERE p.nombreRepresentanteLegal = :nombreRepresentanteLegal")})
public class Prestadores implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id")
    private Integer id;
    @Size(max = 16)
    @Column(name = "codigo_min_salud")
    private String codigoMinSalud;
    @Column(name = "tipo_documento")
    private Integer tipoDocumento;
    @Size(max = 16)
    @Column(name = "idnumero_documento")
    private String idnumeroDocumento;
    @Size(max = 8)
    @Column(name = "digito_de_verificacion")
    private String digitoDeVerificacion;
    @Size(max = 256)
    @Column(name = "nombre_razon_social")
    private String nombreRazonSocial;
    @Size(max = 16)
    @Column(name = "naturaleza_juridica_id")
    private String naturalezaJuridicaId;
    @Size(max = 8)
    @Column(name = "prefijo")
    private String prefijo;
    @Size(max = 8)
    @Column(name = "clase_prestador_id")
    private String clasePrestadorId;
    @Size(max = 16)
    @Column(name = "categoria_prestador")
    private String categoriaPrestador;
    @Size(max = 8)
    @Column(name = "nivel_atencion")
    private String nivelAtencion;
    @Size(max = 8)
    @Column(name = "tip_documento_representante")
    private String tipDocumentoRepresentante;
    @Size(max = 16)
    @Column(name = "idnumero_documento_representante")
    private String idnumeroDocumentoRepresentante;
    @Size(max = 32)
    @Column(name = "desc_tipo_documento")
    private String descTipoDocumento;
    @Size(max = 128)
    @Column(name = "desc_naturaleza_juridica_id")
    private String descNaturalezaJuridicaId;
    @Size(max = 128)
    @Column(name = "desc_clase_prestador_id")
    private String descClasePrestadorId;
    @Size(max = 64)
    @Column(name = "desc_nivel_atencion")
    private String descNivelAtencion;
    @Size(max = 128)
    @Column(name = "desc_categoria_prestador")
    private String descCategoriaPrestador;
    @Size(max = 8)
    @Column(name = "desc_tip_documento_representante")
    private String descTipDocumentoRepresentante;
    @Size(max = 256)
    @Column(name = "nombre_representante_legal")
    private String nombreRepresentanteLegal;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "prestadoresId")
    private List<PrestadorSedes> prestadorSedesList;

    public Prestadores() {
    }

    public Prestadores(Integer id) {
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

    @XmlTransient
    public List<PrestadorSedes> getPrestadorSedesList() {
        return prestadorSedesList;
    }

    public void setPrestadorSedesList(List<PrestadorSedes> prestadorSedesList) {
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
        if (!(object instanceof Prestadores)) {
            return false;
        }
        Prestadores other = (Prestadores) object;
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
