/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "cm_interfases_detalles")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmInterfasesDetalles.findAll", query = "SELECT c FROM CmInterfasesDetalles c"),
    @NamedQuery(name = "CmInterfasesDetalles.findByIdInterfaseDetalle", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.idInterfaseDetalle = :idInterfaseDetalle"),
    @NamedQuery(name = "CmInterfasesDetalles.findByIdRegistro", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.idRegistro = :idRegistro"),
    @NamedQuery(name = "CmInterfasesDetalles.findByIdRegistroDocumento", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.idRegistroDocumento = :idRegistroDocumento"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldCodigoEmpresa", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldCodigoEmpresa = :fldCodigoEmpresa"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldNumeroInterdoDocumento", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldNumeroInterdoDocumento = :fldNumeroInterdoDocumento"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldItemConcepto", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldItemConcepto = :fldItemConcepto"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldCodigoConcepto", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldCodigoConcepto = :fldCodigoConcepto"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldGlosa", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldGlosa = :fldGlosa"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldAfectoExento", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldAfectoExento = :fldAfectoExento"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldMontoContable", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldMontoContable = :fldMontoContable"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldCodigoCentroCostoConcepto", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldCodigoCentroCostoConcepto = :fldCodigoCentroCostoConcepto"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldCodigoMoneda", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldCodigoMoneda = :fldCodigoMoneda"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldCodigoCuentaContable", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldCodigoCuentaContable = :fldCodigoCuentaContable"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldAuxCodIden", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldAuxCodIden = :fldAuxCodIden"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldCon1Ana", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldCon1Ana = :fldCon1Ana"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldCon3Ana", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldCon3Ana = :fldCon3Ana"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldCon4Ana", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldCon4Ana = :fldCon4Ana"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldCon2Ana", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldCon2Ana = :fldCon2Ana"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldCon5Ana", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldCon5Ana = :fldCon5Ana"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldClaseConcepto", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldClaseConcepto = :fldClaseConcepto"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldCodigoConceptoOrigen", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldCodigoConceptoOrigen = :fldCodigoConceptoOrigen"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldTsConcepto", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldTsConcepto = :fldTsConcepto"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldUsuarioEps", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldUsuarioEps = :fldUsuarioEps"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldMontoBase", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldMontoBase = :fldMontoBase"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldMontoIva", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldMontoIva = :fldMontoIva"),
    @NamedQuery(name = "CmInterfasesDetalles.findByFldEstadoItem", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.fldEstadoItem = :fldEstadoItem"),
    @NamedQuery(name = "CmInterfasesDetalles.findByIdCarga", query = "SELECT c FROM CmInterfasesDetalles c WHERE c.idCarga = :idCarga")})
public class CmInterfasesDetalles implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_interfase_detalle")
    private Integer idInterfaseDetalle;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "id_registro")
    private String idRegistro;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "id_registro_documento")
    private String idRegistroDocumento;
    @Column(name = "fld_codigo_empresa")
    private Integer fldCodigoEmpresa;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "fld_numero_interdo_documento")
    private String fldNumeroInterdoDocumento;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fld_item_concepto")
    private int fldItemConcepto;
    @Column(name = "fld_codigo_concepto")
    private BigInteger fldCodigoConcepto;
    @Size(max = 100)
    @Column(name = "fld_glosa")
    private String fldGlosa;
    @Column(name = "fld_afecto_exento")
    private Character fldAfectoExento;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "fld_monto_contable")
    private BigDecimal fldMontoContable;
    @Size(max = 10)
    @Column(name = "fld_codigo_centro_costo_concepto")
    private String fldCodigoCentroCostoConcepto;
    @Column(name = "fld_codigo_moneda")
    private Character fldCodigoMoneda;
    @Size(max = 20)
    @Column(name = "fld_codigo_cuenta_contable")
    private String fldCodigoCuentaContable;
    @Column(name = "fld_aux_cod_iden")
    private Character fldAuxCodIden;
    @Size(max = 20)
    @Column(name = "fld_con_1_ana")
    private String fldCon1Ana;
    @Column(name = "fld_con_3_ana")
    private Character fldCon3Ana;
    @Column(name = "fld_con_4_ana")
    private Character fldCon4Ana;
    @Column(name = "fld_con_2_ana")
    private Character fldCon2Ana;
    @Column(name = "fld_con_5_ana")
    private Character fldCon5Ana;
    @Column(name = "fld_clase_concepto")
    private Character fldClaseConcepto;
    @Column(name = "fld_codigo_concepto_origen")
    private Character fldCodigoConceptoOrigen;
    @Column(name = "fld_ts_concepto")
    private Character fldTsConcepto;
    @Size(max = 20)
    @Column(name = "fld_usuario_eps")
    private String fldUsuarioEps;
    @Column(name = "fld_monto_base")
    private BigDecimal fldMontoBase;
    @Column(name = "fld_monto_iva")
    private BigDecimal fldMontoIva;
    @Column(name = "fld_estado_item")
    private Character fldEstadoItem;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_carga")
    private BigInteger idCarga;

    public CmInterfasesDetalles() {
    }

    public CmInterfasesDetalles(Integer idInterfaseDetalle) {
        this.idInterfaseDetalle = idInterfaseDetalle;
    }

    public CmInterfasesDetalles(Integer idInterfaseDetalle, String idRegistro, String idRegistroDocumento, String fldNumeroInterdoDocumento, int fldItemConcepto, BigInteger idCarga) {
        this.idInterfaseDetalle = idInterfaseDetalle;
        this.idRegistro = idRegistro;
        this.idRegistroDocumento = idRegistroDocumento;
        this.fldNumeroInterdoDocumento = fldNumeroInterdoDocumento;
        this.fldItemConcepto = fldItemConcepto;
        this.idCarga = idCarga;
    }

    public Integer getIdInterfaseDetalle() {
        return idInterfaseDetalle;
    }

    public void setIdInterfaseDetalle(Integer idInterfaseDetalle) {
        this.idInterfaseDetalle = idInterfaseDetalle;
    }

    public String getIdRegistro() {
        return idRegistro;
    }

    public void setIdRegistro(String idRegistro) {
        this.idRegistro = idRegistro;
    }

    public String getIdRegistroDocumento() {
        return idRegistroDocumento;
    }

    public void setIdRegistroDocumento(String idRegistroDocumento) {
        this.idRegistroDocumento = idRegistroDocumento;
    }

    public Integer getFldCodigoEmpresa() {
        return fldCodigoEmpresa;
    }

    public void setFldCodigoEmpresa(Integer fldCodigoEmpresa) {
        this.fldCodigoEmpresa = fldCodigoEmpresa;
    }

    public String getFldNumeroInterdoDocumento() {
        return fldNumeroInterdoDocumento;
    }

    public void setFldNumeroInterdoDocumento(String fldNumeroInterdoDocumento) {
        this.fldNumeroInterdoDocumento = fldNumeroInterdoDocumento;
    }

    public int getFldItemConcepto() {
        return fldItemConcepto;
    }

    public void setFldItemConcepto(int fldItemConcepto) {
        this.fldItemConcepto = fldItemConcepto;
    }

    public BigInteger getFldCodigoConcepto() {
        return fldCodigoConcepto;
    }

    public void setFldCodigoConcepto(BigInteger fldCodigoConcepto) {
        this.fldCodigoConcepto = fldCodigoConcepto;
    }

    public String getFldGlosa() {
        return fldGlosa;
    }

    public void setFldGlosa(String fldGlosa) {
        this.fldGlosa = fldGlosa;
    }

    public Character getFldAfectoExento() {
        return fldAfectoExento;
    }

    public void setFldAfectoExento(Character fldAfectoExento) {
        this.fldAfectoExento = fldAfectoExento;
    }

    public BigDecimal getFldMontoContable() {
        return fldMontoContable;
    }

    public void setFldMontoContable(BigDecimal fldMontoContable) {
        this.fldMontoContable = fldMontoContable;
    }

    public String getFldCodigoCentroCostoConcepto() {
        return fldCodigoCentroCostoConcepto;
    }

    public void setFldCodigoCentroCostoConcepto(String fldCodigoCentroCostoConcepto) {
        this.fldCodigoCentroCostoConcepto = fldCodigoCentroCostoConcepto;
    }

    public Character getFldCodigoMoneda() {
        return fldCodigoMoneda;
    }

    public void setFldCodigoMoneda(Character fldCodigoMoneda) {
        this.fldCodigoMoneda = fldCodigoMoneda;
    }

    public String getFldCodigoCuentaContable() {
        return fldCodigoCuentaContable;
    }

    public void setFldCodigoCuentaContable(String fldCodigoCuentaContable) {
        this.fldCodigoCuentaContable = fldCodigoCuentaContable;
    }

    public Character getFldAuxCodIden() {
        return fldAuxCodIden;
    }

    public void setFldAuxCodIden(Character fldAuxCodIden) {
        this.fldAuxCodIden = fldAuxCodIden;
    }

    public String getFldCon1Ana() {
        return fldCon1Ana;
    }

    public void setFldCon1Ana(String fldCon1Ana) {
        this.fldCon1Ana = fldCon1Ana;
    }

    public Character getFldCon3Ana() {
        return fldCon3Ana;
    }

    public void setFldCon3Ana(Character fldCon3Ana) {
        this.fldCon3Ana = fldCon3Ana;
    }

    public Character getFldCon4Ana() {
        return fldCon4Ana;
    }

    public void setFldCon4Ana(Character fldCon4Ana) {
        this.fldCon4Ana = fldCon4Ana;
    }

    public Character getFldCon2Ana() {
        return fldCon2Ana;
    }

    public void setFldCon2Ana(Character fldCon2Ana) {
        this.fldCon2Ana = fldCon2Ana;
    }

    public Character getFldCon5Ana() {
        return fldCon5Ana;
    }

    public void setFldCon5Ana(Character fldCon5Ana) {
        this.fldCon5Ana = fldCon5Ana;
    }

    public Character getFldClaseConcepto() {
        return fldClaseConcepto;
    }

    public void setFldClaseConcepto(Character fldClaseConcepto) {
        this.fldClaseConcepto = fldClaseConcepto;
    }

    public Character getFldCodigoConceptoOrigen() {
        return fldCodigoConceptoOrigen;
    }

    public void setFldCodigoConceptoOrigen(Character fldCodigoConceptoOrigen) {
        this.fldCodigoConceptoOrigen = fldCodigoConceptoOrigen;
    }

    public Character getFldTsConcepto() {
        return fldTsConcepto;
    }

    public void setFldTsConcepto(Character fldTsConcepto) {
        this.fldTsConcepto = fldTsConcepto;
    }

    public String getFldUsuarioEps() {
        return fldUsuarioEps;
    }

    public void setFldUsuarioEps(String fldUsuarioEps) {
        this.fldUsuarioEps = fldUsuarioEps;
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

    public Character getFldEstadoItem() {
        return fldEstadoItem;
    }

    public void setFldEstadoItem(Character fldEstadoItem) {
        this.fldEstadoItem = fldEstadoItem;
    }

    public BigInteger getIdCarga() {
        return idCarga;
    }

    public void setIdCarga(BigInteger idCarga) {
        this.idCarga = idCarga;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idInterfaseDetalle != null ? idInterfaseDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmInterfasesDetalles)) {
            return false;
        }
        CmInterfasesDetalles other = (CmInterfasesDetalles) object;
        if ((this.idInterfaseDetalle == null && other.idInterfaseDetalle != null) || (this.idInterfaseDetalle != null && !this.idInterfaseDetalle.equals(other.idInterfaseDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmInterfasesDetalles[ idInterfaseDetalle=" + idInterfaseDetalle + " ]";
    }
    
}
