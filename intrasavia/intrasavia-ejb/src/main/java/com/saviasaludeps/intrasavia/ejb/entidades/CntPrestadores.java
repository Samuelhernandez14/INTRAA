/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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
 * @author sgiraldov
 */
@Entity
@Table(name = "cnt_prestadores")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CntPrestadores.findAll", query = "SELECT c FROM CntPrestadores c"),
    @NamedQuery(name = "CntPrestadores.findById", query = "SELECT c FROM CntPrestadores c WHERE c.id = :id"),
    @NamedQuery(name = "CntPrestadores.findByCodigoMinSalud", query = "SELECT c FROM CntPrestadores c WHERE c.codigoMinSalud = :codigoMinSalud"),
    @NamedQuery(name = "CntPrestadores.findByTipoDocumento", query = "SELECT c FROM CntPrestadores c WHERE c.tipoDocumento = :tipoDocumento"),
    @NamedQuery(name = "CntPrestadores.findByIdnumeroDocumento", query = "SELECT c FROM CntPrestadores c WHERE c.idnumeroDocumento = :idnumeroDocumento"),
    @NamedQuery(name = "CntPrestadores.findByDigitoDeVerificacion", query = "SELECT c FROM CntPrestadores c WHERE c.digitoDeVerificacion = :digitoDeVerificacion"),
    @NamedQuery(name = "CntPrestadores.findByNombreRazonSocial", query = "SELECT c FROM CntPrestadores c WHERE c.nombreRazonSocial = :nombreRazonSocial"),
    @NamedQuery(name = "CntPrestadores.findByNaturalezaJuridicaId", query = "SELECT c FROM CntPrestadores c WHERE c.naturalezaJuridicaId = :naturalezaJuridicaId"),
    @NamedQuery(name = "CntPrestadores.findByPrefijo", query = "SELECT c FROM CntPrestadores c WHERE c.prefijo = :prefijo"),
    @NamedQuery(name = "CntPrestadores.findByClasePrestadorId", query = "SELECT c FROM CntPrestadores c WHERE c.clasePrestadorId = :clasePrestadorId"),
    @NamedQuery(name = "CntPrestadores.findByCategoriaPrestador", query = "SELECT c FROM CntPrestadores c WHERE c.categoriaPrestador = :categoriaPrestador"),
    @NamedQuery(name = "CntPrestadores.findByNivelAtencion", query = "SELECT c FROM CntPrestadores c WHERE c.nivelAtencion = :nivelAtencion"),
    @NamedQuery(name = "CntPrestadores.findByTipDocumentoRepresentante", query = "SELECT c FROM CntPrestadores c WHERE c.tipDocumentoRepresentante = :tipDocumentoRepresentante"),
    @NamedQuery(name = "CntPrestadores.findByIdnumeroDocumentoRepresentante", query = "SELECT c FROM CntPrestadores c WHERE c.idnumeroDocumentoRepresentante = :idnumeroDocumentoRepresentante"),
    @NamedQuery(name = "CntPrestadores.findByDescTipoDocumento", query = "SELECT c FROM CntPrestadores c WHERE c.descTipoDocumento = :descTipoDocumento"),
    @NamedQuery(name = "CntPrestadores.findByDescNaturalezaJuridicaId", query = "SELECT c FROM CntPrestadores c WHERE c.descNaturalezaJuridicaId = :descNaturalezaJuridicaId"),
    @NamedQuery(name = "CntPrestadores.findByDescClasePrestadorId", query = "SELECT c FROM CntPrestadores c WHERE c.descClasePrestadorId = :descClasePrestadorId"),
    @NamedQuery(name = "CntPrestadores.findByDescNivelAtencion", query = "SELECT c FROM CntPrestadores c WHERE c.descNivelAtencion = :descNivelAtencion"),
    @NamedQuery(name = "CntPrestadores.findByDescCategoriaPrestador", query = "SELECT c FROM CntPrestadores c WHERE c.descCategoriaPrestador = :descCategoriaPrestador"),
    @NamedQuery(name = "CntPrestadores.findByDescTipDocumentoRepresentante", query = "SELECT c FROM CntPrestadores c WHERE c.descTipDocumentoRepresentante = :descTipDocumentoRepresentante"),
    @NamedQuery(name = "CntPrestadores.findByNombreRepresentanteLegal", query = "SELECT c FROM CntPrestadores c WHERE c.nombreRepresentanteLegal = :nombreRepresentanteLegal")})
public class CntPrestadores implements Serializable {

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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cntPrestadoresId", fetch = FetchType.LAZY)
    private List<CntPrestadorSedes> cntPrestadorSedesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cntPrestadoresId", fetch = FetchType.LAZY)
    private List<CmFacturas> cmFacturasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cntPrestadoresId", fetch = FetchType.LAZY)
    private List<CmConciliaciones> cmConciliacionesList;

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

    @XmlTransient
    public List<CntPrestadorSedes> getCntPrestadorSedesList() {
        return cntPrestadorSedesList;
    }

    public void setCntPrestadorSedesList(List<CntPrestadorSedes> cntPrestadorSedesList) {
        this.cntPrestadorSedesList = cntPrestadorSedesList;
    }

    @XmlTransient
    public List<CmFacturas> getCmFacturasList() {
        return cmFacturasList;
    }

    public void setCmFacturasList(List<CmFacturas> cmFacturasList) {
        this.cmFacturasList = cmFacturasList;
    }

    @XmlTransient
    public List<CmConciliaciones> getCmConciliacionesList() {
        return cmConciliacionesList;
    }

    public void setCmConciliacionesList(List<CmConciliaciones> cmConciliacionesList) {
        this.cmConciliacionesList = cmConciliacionesList;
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
        return "com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores[ id=" + id + " ]";
    }
    
}
