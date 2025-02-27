/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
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
@Table(name = "re_recobros")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ReRecobros.findAll", query = "SELECT r FROM ReRecobros r"),
    @NamedQuery(name = "ReRecobros.findByIdReRecobros", query = "SELECT r FROM ReRecobros r WHERE r.idReRecobros = :idReRecobros"),
    @NamedQuery(name = "ReRecobros.findByNumRadica", query = "SELECT r FROM ReRecobros r WHERE r.numRadica = :numRadica"),
    @NamedQuery(name = "ReRecobros.findByItem", query = "SELECT r FROM ReRecobros r WHERE r.item = :item"),
    @NamedQuery(name = "ReRecobros.findByNumFactura", query = "SELECT r FROM ReRecobros r WHERE r.numFactura = :numFactura"),
    @NamedQuery(name = "ReRecobros.findByNumFacturaEntidad", query = "SELECT r FROM ReRecobros r WHERE r.numFacturaEntidad = :numFacturaEntidad"),
    @NamedQuery(name = "ReRecobros.findByContratoAfil", query = "SELECT r FROM ReRecobros r WHERE r.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "ReRecobros.findByTipoRecobro", query = "SELECT r FROM ReRecobros r WHERE r.tipoRecobro = :tipoRecobro"),
    @NamedQuery(name = "ReRecobros.findByCodGrupo", query = "SELECT r FROM ReRecobros r WHERE r.codGrupo = :codGrupo"),
    @NamedQuery(name = "ReRecobros.findByCodServicio", query = "SELECT r FROM ReRecobros r WHERE r.codServicio = :codServicio"),
    @NamedQuery(name = "ReRecobros.findByNomServicio", query = "SELECT r FROM ReRecobros r WHERE r.nomServicio = :nomServicio"),
    @NamedQuery(name = "ReRecobros.findByFecServicio", query = "SELECT r FROM ReRecobros r WHERE r.fecServicio = :fecServicio"),
    @NamedQuery(name = "ReRecobros.findByFecProceso", query = "SELECT r FROM ReRecobros r WHERE r.fecProceso = :fecProceso"),
    @NamedQuery(name = "ReRecobros.findByFecRecobro", query = "SELECT r FROM ReRecobros r WHERE r.fecRecobro = :fecRecobro"),
    @NamedQuery(name = "ReRecobros.findByValorRecobro", query = "SELECT r FROM ReRecobros r WHERE r.valorRecobro = :valorRecobro"),
    @NamedQuery(name = "ReRecobros.findByNumAutorizacion", query = "SELECT r FROM ReRecobros r WHERE r.numAutorizacion = :numAutorizacion"),
    @NamedQuery(name = "ReRecobros.findByNitIps", query = "SELECT r FROM ReRecobros r WHERE r.nitIps = :nitIps"),
    @NamedQuery(name = "ReRecobros.findByRazonSocial", query = "SELECT r FROM ReRecobros r WHERE r.razonSocial = :razonSocial"),
    @NamedQuery(name = "ReRecobros.findByContratoMunicipio", query = "SELECT r FROM ReRecobros r WHERE r.contratoMunicipio = :contratoMunicipio"),
    @NamedQuery(name = "ReRecobros.findByValorRecuperado", query = "SELECT r FROM ReRecobros r WHERE r.valorRecuperado = :valorRecuperado"),
    @NamedQuery(name = "ReRecobros.findByFechaRecuperacion", query = "SELECT r FROM ReRecobros r WHERE r.fechaRecuperacion = :fechaRecuperacion"),
    @NamedQuery(name = "ReRecobros.findByCantidad", query = "SELECT r FROM ReRecobros r WHERE r.cantidad = :cantidad"),
    @NamedQuery(name = "ReRecobros.findByEnviadoRecobro", query = "SELECT r FROM ReRecobros r WHERE r.enviadoRecobro = :enviadoRecobro"),
    @NamedQuery(name = "ReRecobros.findByNumEnvio", query = "SELECT r FROM ReRecobros r WHERE r.numEnvio = :numEnvio"),
    @NamedQuery(name = "ReRecobros.findByAuditoria", query = "SELECT r FROM ReRecobros r WHERE r.auditoria = :auditoria"),
    @NamedQuery(name = "ReRecobros.findByFecAuditoria", query = "SELECT r FROM ReRecobros r WHERE r.fecAuditoria = :fecAuditoria"),
    @NamedQuery(name = "ReRecobros.findByConciliado", query = "SELECT r FROM ReRecobros r WHERE r.conciliado = :conciliado"),
    @NamedQuery(name = "ReRecobros.findByClasificado", query = "SELECT r FROM ReRecobros r WHERE r.clasificado = :clasificado"),
    @NamedQuery(name = "ReRecobros.findByObservaciones", query = "SELECT r FROM ReRecobros r WHERE r.observaciones = :observaciones"),
    @NamedQuery(name = "ReRecobros.findByOrigenRecobro", query = "SELECT r FROM ReRecobros r WHERE r.origenRecobro = :origenRecobro"),
    @NamedQuery(name = "ReRecobros.findByCodMunicipio", query = "SELECT r FROM ReRecobros r WHERE r.codMunicipio = :codMunicipio")})
public class ReRecobros implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_re_recobros")
    private Integer idReRecobros;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_radica")
    private long numRadica;
    @Basic(optional = false)
    @NotNull
    @Column(name = "item")
    private int item;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "num_factura")
    private String numFactura;
    @Size(max = 20)
    @Column(name = "num_factura_entidad")
    private String numFacturaEntidad;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "tipo_recobro")
    private String tipoRecobro;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "cod_grupo")
    private String codGrupo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "cod_servicio")
    private String codServicio;
    @Size(max = 255)
    @Column(name = "nom_servicio")
    private String nomServicio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_servicio")
    @Temporal(TemporalType.DATE)
    private Date fecServicio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_proceso")
    @Temporal(TemporalType.DATE)
    private Date fecProceso;
    @Column(name = "fec_recobro")
    @Temporal(TemporalType.DATE)
    private Date fecRecobro;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_recobro")
    private long valorRecobro;
    @Column(name = "num_autorizacion")
    private Long numAutorizacion;
    @Size(max = 15)
    @Column(name = "nit_ips")
    private String nitIps;
    @Size(max = 250)
    @Column(name = "razon_social")
    private String razonSocial;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "contrato_municipio")
    private String contratoMunicipio;
    @Column(name = "valor_recuperado")
    private Long valorRecuperado;
    @Column(name = "fecha_recuperacion")
    @Temporal(TemporalType.DATE)
    private Date fechaRecuperacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cantidad")
    private int cantidad;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "enviado_recobro")
    private String enviadoRecobro;
    @Column(name = "num_envio")
    private Integer numEnvio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "auditoria")
    private String auditoria;
    @Column(name = "fec_auditoria")
    @Temporal(TemporalType.DATE)
    private Date fecAuditoria;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "conciliado")
    private String conciliado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "clasificado")
    private String clasificado;
    @Size(max = 550)
    @Column(name = "observaciones")
    private String observaciones;
    @Size(max = 100)
    @Column(name = "origen_recobro")
    private String origenRecobro;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "cod_municipio")
    private String codMunicipio;
    @OneToMany(mappedBy = "idReRecobros", fetch = FetchType.LAZY)
    private List<ReRecobrosDetalle> reRecobrosDetalleList;
    @JoinColumn(name = "id_municipio", referencedColumnName = "id_municipio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaMunicipios idMunicipio;

    public ReRecobros() {
    }

    public ReRecobros(Integer idReRecobros) {
        this.idReRecobros = idReRecobros;
    }

    public ReRecobros(Integer idReRecobros, long numRadica, int item, String numFactura, String contratoAfil, String tipoRecobro, String codGrupo, String codServicio, Date fecServicio, Date fecProceso, long valorRecobro, String contratoMunicipio, int cantidad, String enviadoRecobro, String auditoria, String conciliado, String clasificado, String codMunicipio) {
        this.idReRecobros = idReRecobros;
        this.numRadica = numRadica;
        this.item = item;
        this.numFactura = numFactura;
        this.contratoAfil = contratoAfil;
        this.tipoRecobro = tipoRecobro;
        this.codGrupo = codGrupo;
        this.codServicio = codServicio;
        this.fecServicio = fecServicio;
        this.fecProceso = fecProceso;
        this.valorRecobro = valorRecobro;
        this.contratoMunicipio = contratoMunicipio;
        this.cantidad = cantidad;
        this.enviadoRecobro = enviadoRecobro;
        this.auditoria = auditoria;
        this.conciliado = conciliado;
        this.clasificado = clasificado;
        this.codMunicipio = codMunicipio;
    }

    public Integer getIdReRecobros() {
        return idReRecobros;
    }

    public void setIdReRecobros(Integer idReRecobros) {
        this.idReRecobros = idReRecobros;
    }

    public long getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(long numRadica) {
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

    public String getNumFacturaEntidad() {
        return numFacturaEntidad;
    }

    public void setNumFacturaEntidad(String numFacturaEntidad) {
        this.numFacturaEntidad = numFacturaEntidad;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getTipoRecobro() {
        return tipoRecobro;
    }

    public void setTipoRecobro(String tipoRecobro) {
        this.tipoRecobro = tipoRecobro;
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

    public String getNomServicio() {
        return nomServicio;
    }

    public void setNomServicio(String nomServicio) {
        this.nomServicio = nomServicio;
    }

    public Date getFecServicio() {
        return fecServicio;
    }

    public void setFecServicio(Date fecServicio) {
        this.fecServicio = fecServicio;
    }

    public Date getFecProceso() {
        return fecProceso;
    }

    public void setFecProceso(Date fecProceso) {
        this.fecProceso = fecProceso;
    }

    public Date getFecRecobro() {
        return fecRecobro;
    }

    public void setFecRecobro(Date fecRecobro) {
        this.fecRecobro = fecRecobro;
    }

    public long getValorRecobro() {
        return valorRecobro;
    }

    public void setValorRecobro(long valorRecobro) {
        this.valorRecobro = valorRecobro;
    }

    public Long getNumAutorizacion() {
        return numAutorizacion;
    }

    public void setNumAutorizacion(Long numAutorizacion) {
        this.numAutorizacion = numAutorizacion;
    }

    public String getNitIps() {
        return nitIps;
    }

    public void setNitIps(String nitIps) {
        this.nitIps = nitIps;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getContratoMunicipio() {
        return contratoMunicipio;
    }

    public void setContratoMunicipio(String contratoMunicipio) {
        this.contratoMunicipio = contratoMunicipio;
    }

    public Long getValorRecuperado() {
        return valorRecuperado;
    }

    public void setValorRecuperado(Long valorRecuperado) {
        this.valorRecuperado = valorRecuperado;
    }

    public Date getFechaRecuperacion() {
        return fechaRecuperacion;
    }

    public void setFechaRecuperacion(Date fechaRecuperacion) {
        this.fechaRecuperacion = fechaRecuperacion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getEnviadoRecobro() {
        return enviadoRecobro;
    }

    public void setEnviadoRecobro(String enviadoRecobro) {
        this.enviadoRecobro = enviadoRecobro;
    }

    public Integer getNumEnvio() {
        return numEnvio;
    }

    public void setNumEnvio(Integer numEnvio) {
        this.numEnvio = numEnvio;
    }

    public String getAuditoria() {
        return auditoria;
    }

    public void setAuditoria(String auditoria) {
        this.auditoria = auditoria;
    }

    public Date getFecAuditoria() {
        return fecAuditoria;
    }

    public void setFecAuditoria(Date fecAuditoria) {
        this.fecAuditoria = fecAuditoria;
    }

    public String getConciliado() {
        return conciliado;
    }

    public void setConciliado(String conciliado) {
        this.conciliado = conciliado;
    }

    public String getClasificado() {
        return clasificado;
    }

    public void setClasificado(String clasificado) {
        this.clasificado = clasificado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getOrigenRecobro() {
        return origenRecobro;
    }

    public void setOrigenRecobro(String origenRecobro) {
        this.origenRecobro = origenRecobro;
    }

    public String getCodMunicipio() {
        return codMunicipio;
    }

    public void setCodMunicipio(String codMunicipio) {
        this.codMunicipio = codMunicipio;
    }

    @XmlTransient
    public List<ReRecobrosDetalle> getReRecobrosDetalleList() {
        return reRecobrosDetalleList;
    }

    public void setReRecobrosDetalleList(List<ReRecobrosDetalle> reRecobrosDetalleList) {
        this.reRecobrosDetalleList = reRecobrosDetalleList;
    }

    public MaMunicipios getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(MaMunicipios idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idReRecobros != null ? idReRecobros.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ReRecobros)) {
            return false;
        }
        ReRecobros other = (ReRecobros) object;
        if ((this.idReRecobros == null && other.idReRecobros != null) || (this.idReRecobros != null && !this.idReRecobros.equals(other.idReRecobros))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.ReRecobros[ idReRecobros=" + idReRecobros + " ]";
    }
    
}
