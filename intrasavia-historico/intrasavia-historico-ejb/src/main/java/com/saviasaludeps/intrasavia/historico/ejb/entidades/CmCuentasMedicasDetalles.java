/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "cm_cuentas_medicas_detalles")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmCuentasMedicasDetalles.findAll", query = "SELECT c FROM CmCuentasMedicasDetalles c"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByIdCuentaMedicaDetalle", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.idCuentaMedicaDetalle = :idCuentaMedicaDetalle"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByNumRadica", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.numRadica = :numRadica"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByItem", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.item = :item"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByNumFactura", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.numFactura = :numFactura"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByOrden", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.orden = :orden"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByIdAfiliado", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.idAfiliado = :idAfiliado"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByContratoAfil", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByIdServicio", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.idServicio = :idServicio"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByCodGrupo", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.codGrupo = :codGrupo"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByCodServicio", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.codServicio = :codServicio"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByFecPrestacion", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.fecPrestacion = :fecPrestacion"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByCostoServicio", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.costoServicio = :costoServicio"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByValorUnitario", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.valorUnitario = :valorUnitario"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByValorCobradoIps", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.valorCobradoIps = :valorCobradoIps"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByValorCopago", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.valorCopago = :valorCopago"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByValorCopagoSistema", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.valorCopagoSistema = :valorCopagoSistema"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByValorAPagar", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.valorAPagar = :valorAPagar"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByCantServicio", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.cantServicio = :cantServicio"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByAutorizacionSistema", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.autorizacionSistema = :autorizacionSistema"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByAutorizacionRegistrada", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.autorizacionRegistrada = :autorizacionRegistrada"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByIdAmbitoAtencion", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.idAmbitoAtencion = :idAmbitoAtencion"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByCodAmbitoAtencion", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.codAmbitoAtencion = :codAmbitoAtencion"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByCrefi", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.crefi = :crefi"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByPagoGlosas", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.pagoGlosas = :pagoGlosas"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByIdUsuario", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.idUsuario = :idUsuario"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByUsuario", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.usuario = :usuario"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByNoPagoGlosa", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.noPagoGlosa = :noPagoGlosa"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByIdFinalidad", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.idFinalidad = :idFinalidad"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByCodFinalidad", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.codFinalidad = :codFinalidad"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByValorIva", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.valorIva = :valorIva"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByValorGravable", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.valorGravable = :valorGravable"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByDocAfiliadoItem", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.docAfiliadoItem = :docAfiliadoItem"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByIdTipoDocAfiliadoItem", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.idTipoDocAfiliadoItem = :idTipoDocAfiliadoItem"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByCodTipoDocAfiliadoItem", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.codTipoDocAfiliadoItem = :codTipoDocAfiliadoItem"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByArchivoRips", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.archivoRips = :archivoRips"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByDescServicioRips", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.descServicioRips = :descServicioRips"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByDescripcionServicio", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.descripcionServicio = :descripcionServicio"),
    @NamedQuery(name = "CmCuentasMedicasDetalles.findByCodServicio2", query = "SELECT c FROM CmCuentasMedicasDetalles c WHERE c.codServicio2 = :codServicio2")})
public class CmCuentasMedicasDetalles implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_cuenta_medica_detalle")
    private Integer idCuentaMedicaDetalle;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_radica")
    private BigInteger numRadica;
    @Basic(optional = false)
    @NotNull
    @Column(name = "item")
    private int item;
    @Size(max = 20)
    @Column(name = "num_factura")
    private String numFactura;
    @Column(name = "orden")
    private Integer orden;
    @Column(name = "id_afiliado")
    private Integer idAfiliado;
    @Size(max = 20)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Column(name = "id_servicio")
    private Integer idServicio;
    @Size(max = 18)
    @Column(name = "cod_grupo")
    private String codGrupo;
    @Size(max = 50)
    @Column(name = "cod_servicio")
    private String codServicio;
    @Column(name = "fec_prestacion")
    @Temporal(TemporalType.DATE)
    private Date fecPrestacion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "costo_servicio")
    private BigDecimal costoServicio;
    @Column(name = "valor_unitario")
    private BigDecimal valorUnitario;
    @Column(name = "valor_cobrado_ips")
    private BigDecimal valorCobradoIps;
    @Column(name = "valor_copago")
    private BigDecimal valorCopago;
    @Column(name = "valor_copago_sistema")
    private BigDecimal valorCopagoSistema;
    @Column(name = "valor_a_pagar")
    private BigDecimal valorAPagar;
    @Column(name = "cant_servicio")
    private Integer cantServicio;
    @Size(max = 20)
    @Column(name = "autorizacion_sistema")
    private String autorizacionSistema;
    @Size(max = 20)
    @Column(name = "autorizacion_registrada")
    private String autorizacionRegistrada;
    @Column(name = "id_ambito_atencion")
    private Integer idAmbitoAtencion;
    @Column(name = "cod_ambito_atencion")
    private Integer codAmbitoAtencion;
    @Size(max = 6)
    @Column(name = "crefi")
    private String crefi;
    @Column(name = "pago_glosas")
    private BigDecimal pagoGlosas;
    @Column(name = "id_usuario")
    private Integer idUsuario;
    @Size(max = 50)
    @Column(name = "usuario")
    private String usuario;
    @Column(name = "no_pago_glosa")
    private BigDecimal noPagoGlosa;
    @Column(name = "id_finalidad")
    private Integer idFinalidad;
    @Column(name = "cod_finalidad")
    private Short codFinalidad;
    @Column(name = "valor_iva")
    private BigDecimal valorIva;
    @Column(name = "valor_gravable")
    private BigDecimal valorGravable;
    @Size(max = 20)
    @Column(name = "doc_afiliado_item")
    private String docAfiliadoItem;
    @Column(name = "id_tipo_doc_afiliado_item")
    private Integer idTipoDocAfiliadoItem;
    @Size(max = 3)
    @Column(name = "cod_tipo_doc_afiliado_item")
    private String codTipoDocAfiliadoItem;
    @Size(max = 2)
    @Column(name = "archivo_rips")
    private String archivoRips;
    @Size(max = 500)
    @Column(name = "desc_servicio_rips")
    private String descServicioRips;
    @Size(max = 300)
    @Column(name = "descripcion_servicio")
    private String descripcionServicio;
    @Size(max = 10)
    @Column(name = "cod_servicio2")
    private String codServicio2;
    @OneToMany(mappedBy = "idCuentaMedicaDetalle", fetch = FetchType.LAZY)
    private List<CmDetallesDiagnosticos> cmDetallesDiagnosticosList;
    @JoinColumn(name = "id_autorizacion", referencedColumnName = "id_anexo4")
    @ManyToOne(fetch = FetchType.LAZY)
    private AuAnexo4 idAutorizacion;
    @JoinColumn(name = "id_concepto_contable", referencedColumnName = "id_concepto_contable")
    @ManyToOne(fetch = FetchType.LAZY)
    private CmConceptosContables idConceptoContable;
    @JoinColumn(name = "id_cuenta_medica", referencedColumnName = "id_cuenta_medica")
    @ManyToOne(fetch = FetchType.LAZY)
    private CmCuentasMedicas idCuentaMedica;
    @OneToMany(mappedBy = "idCuentaMedicaDetalle", fetch = FetchType.LAZY)
    private List<CmDetallesGlosas> cmDetallesGlosasList;

    public CmCuentasMedicasDetalles() {
    }

    public CmCuentasMedicasDetalles(Integer idCuentaMedicaDetalle) {
        this.idCuentaMedicaDetalle = idCuentaMedicaDetalle;
    }

    public CmCuentasMedicasDetalles(Integer idCuentaMedicaDetalle, BigInteger numRadica, int item) {
        this.idCuentaMedicaDetalle = idCuentaMedicaDetalle;
        this.numRadica = numRadica;
        this.item = item;
    }

    public Integer getIdCuentaMedicaDetalle() {
        return idCuentaMedicaDetalle;
    }

    public void setIdCuentaMedicaDetalle(Integer idCuentaMedicaDetalle) {
        this.idCuentaMedicaDetalle = idCuentaMedicaDetalle;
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

    public String getCodServicio2() {
        return codServicio2;
    }

    public void setCodServicio2(String codServicio2) {
        this.codServicio2 = codServicio2;
    }

    @XmlTransient
    public List<CmDetallesDiagnosticos> getCmDetallesDiagnosticosList() {
        return cmDetallesDiagnosticosList;
    }

    public void setCmDetallesDiagnosticosList(List<CmDetallesDiagnosticos> cmDetallesDiagnosticosList) {
        this.cmDetallesDiagnosticosList = cmDetallesDiagnosticosList;
    }

    public AuAnexo4 getIdAutorizacion() {
        return idAutorizacion;
    }

    public void setIdAutorizacion(AuAnexo4 idAutorizacion) {
        this.idAutorizacion = idAutorizacion;
    }

    public CmConceptosContables getIdConceptoContable() {
        return idConceptoContable;
    }

    public void setIdConceptoContable(CmConceptosContables idConceptoContable) {
        this.idConceptoContable = idConceptoContable;
    }

    public CmCuentasMedicas getIdCuentaMedica() {
        return idCuentaMedica;
    }

    public void setIdCuentaMedica(CmCuentasMedicas idCuentaMedica) {
        this.idCuentaMedica = idCuentaMedica;
    }

    @XmlTransient
    public List<CmDetallesGlosas> getCmDetallesGlosasList() {
        return cmDetallesGlosasList;
    }

    public void setCmDetallesGlosasList(List<CmDetallesGlosas> cmDetallesGlosasList) {
        this.cmDetallesGlosasList = cmDetallesGlosasList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCuentaMedicaDetalle != null ? idCuentaMedicaDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmCuentasMedicasDetalles)) {
            return false;
        }
        CmCuentasMedicasDetalles other = (CmCuentasMedicasDetalles) object;
        if ((this.idCuentaMedicaDetalle == null && other.idCuentaMedicaDetalle != null) || (this.idCuentaMedicaDetalle != null && !this.idCuentaMedicaDetalle.equals(other.idCuentaMedicaDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmCuentasMedicasDetalles[ idCuentaMedicaDetalle=" + idCuentaMedicaDetalle + " ]";
    }
    
}
