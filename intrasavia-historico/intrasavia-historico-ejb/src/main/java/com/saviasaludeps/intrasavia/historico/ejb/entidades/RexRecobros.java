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
@Table(name = "rex_recobros")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "RexRecobros.findAll", query = "SELECT r FROM RexRecobros r"),
    @NamedQuery(name = "RexRecobros.findByIdRecobro", query = "SELECT r FROM RexRecobros r WHERE r.idRecobro = :idRecobro"),
    @NamedQuery(name = "RexRecobros.findByIdAfiliado", query = "SELECT r FROM RexRecobros r WHERE r.idAfiliado = :idAfiliado"),
    @NamedQuery(name = "RexRecobros.findByIdAnexo4", query = "SELECT r FROM RexRecobros r WHERE r.idAnexo4 = :idAnexo4"),
    @NamedQuery(name = "RexRecobros.findByIdIps", query = "SELECT r FROM RexRecobros r WHERE r.idIps = :idIps"),
    @NamedQuery(name = "RexRecobros.findByNumRadica", query = "SELECT r FROM RexRecobros r WHERE r.numRadica = :numRadica"),
    @NamedQuery(name = "RexRecobros.findByItem", query = "SELECT r FROM RexRecobros r WHERE r.item = :item"),
    @NamedQuery(name = "RexRecobros.findByNumFactura", query = "SELECT r FROM RexRecobros r WHERE r.numFactura = :numFactura"),
    @NamedQuery(name = "RexRecobros.findByNumFacturaEntidad", query = "SELECT r FROM RexRecobros r WHERE r.numFacturaEntidad = :numFacturaEntidad"),
    @NamedQuery(name = "RexRecobros.findByContratoAfil", query = "SELECT r FROM RexRecobros r WHERE r.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "RexRecobros.findByTipoRecobro", query = "SELECT r FROM RexRecobros r WHERE r.tipoRecobro = :tipoRecobro"),
    @NamedQuery(name = "RexRecobros.findByCodGrupo", query = "SELECT r FROM RexRecobros r WHERE r.codGrupo = :codGrupo"),
    @NamedQuery(name = "RexRecobros.findByCodServicio", query = "SELECT r FROM RexRecobros r WHERE r.codServicio = :codServicio"),
    @NamedQuery(name = "RexRecobros.findByNomServicio", query = "SELECT r FROM RexRecobros r WHERE r.nomServicio = :nomServicio"),
    @NamedQuery(name = "RexRecobros.findByFecServicio", query = "SELECT r FROM RexRecobros r WHERE r.fecServicio = :fecServicio"),
    @NamedQuery(name = "RexRecobros.findByFecProceso", query = "SELECT r FROM RexRecobros r WHERE r.fecProceso = :fecProceso"),
    @NamedQuery(name = "RexRecobros.findByFecRecobro", query = "SELECT r FROM RexRecobros r WHERE r.fecRecobro = :fecRecobro"),
    @NamedQuery(name = "RexRecobros.findByValorRecobro", query = "SELECT r FROM RexRecobros r WHERE r.valorRecobro = :valorRecobro"),
    @NamedQuery(name = "RexRecobros.findByNumAutorizacion", query = "SELECT r FROM RexRecobros r WHERE r.numAutorizacion = :numAutorizacion"),
    @NamedQuery(name = "RexRecobros.findByNitIps", query = "SELECT r FROM RexRecobros r WHERE r.nitIps = :nitIps"),
    @NamedQuery(name = "RexRecobros.findByRazonSocial", query = "SELECT r FROM RexRecobros r WHERE r.razonSocial = :razonSocial"),
    @NamedQuery(name = "RexRecobros.findByContratoMunicipio", query = "SELECT r FROM RexRecobros r WHERE r.contratoMunicipio = :contratoMunicipio"),
    @NamedQuery(name = "RexRecobros.findByValorRecuperado", query = "SELECT r FROM RexRecobros r WHERE r.valorRecuperado = :valorRecuperado"),
    @NamedQuery(name = "RexRecobros.findByFechaRecuperacion", query = "SELECT r FROM RexRecobros r WHERE r.fechaRecuperacion = :fechaRecuperacion"),
    @NamedQuery(name = "RexRecobros.findByCantidad", query = "SELECT r FROM RexRecobros r WHERE r.cantidad = :cantidad"),
    @NamedQuery(name = "RexRecobros.findByEnviadoRecobro", query = "SELECT r FROM RexRecobros r WHERE r.enviadoRecobro = :enviadoRecobro"),
    @NamedQuery(name = "RexRecobros.findByNumEnvio", query = "SELECT r FROM RexRecobros r WHERE r.numEnvio = :numEnvio"),
    @NamedQuery(name = "RexRecobros.findByAuditoria", query = "SELECT r FROM RexRecobros r WHERE r.auditoria = :auditoria"),
    @NamedQuery(name = "RexRecobros.findByFecAuditoria", query = "SELECT r FROM RexRecobros r WHERE r.fecAuditoria = :fecAuditoria"),
    @NamedQuery(name = "RexRecobros.findByConciliado", query = "SELECT r FROM RexRecobros r WHERE r.conciliado = :conciliado"),
    @NamedQuery(name = "RexRecobros.findByClasificado", query = "SELECT r FROM RexRecobros r WHERE r.clasificado = :clasificado"),
    @NamedQuery(name = "RexRecobros.findByObservaciones", query = "SELECT r FROM RexRecobros r WHERE r.observaciones = :observaciones"),
    @NamedQuery(name = "RexRecobros.findByOrigenRecobro", query = "SELECT r FROM RexRecobros r WHERE r.origenRecobro = :origenRecobro"),
    @NamedQuery(name = "RexRecobros.findByCodMunicipio", query = "SELECT r FROM RexRecobros r WHERE r.codMunicipio = :codMunicipio")})
public class RexRecobros implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_recobro")
    private Integer idRecobro;
    @Column(name = "id_afiliado")
    private Integer idAfiliado;
    @Column(name = "id_anexo4")
    private Integer idAnexo4;
    @Column(name = "id_ips")
    private Integer idIps;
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
    @JoinColumn(name = "id_municipio", referencedColumnName = "id_municipio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaMunicipios idMunicipio;
    @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaServicios idServicio;
    @OneToMany(mappedBy = "idRecobro", fetch = FetchType.LAZY)
    private List<RexRecobrosDetalles> rexRecobrosDetallesList;

    public RexRecobros() {
    }

    public RexRecobros(Integer idRecobro) {
        this.idRecobro = idRecobro;
    }

    public RexRecobros(Integer idRecobro, long numRadica, int item, String numFactura, String contratoAfil, String tipoRecobro, String codGrupo, String codServicio, Date fecServicio, Date fecProceso, long valorRecobro, String contratoMunicipio, int cantidad, String enviadoRecobro, String auditoria, String conciliado, String clasificado, String codMunicipio) {
        this.idRecobro = idRecobro;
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

    public Integer getIdRecobro() {
        return idRecobro;
    }

    public void setIdRecobro(Integer idRecobro) {
        this.idRecobro = idRecobro;
    }

    public Integer getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(Integer idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public Integer getIdAnexo4() {
        return idAnexo4;
    }

    public void setIdAnexo4(Integer idAnexo4) {
        this.idAnexo4 = idAnexo4;
    }

    public Integer getIdIps() {
        return idIps;
    }

    public void setIdIps(Integer idIps) {
        this.idIps = idIps;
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

    public MaMunicipios getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(MaMunicipios idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public MaServicios getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(MaServicios idServicio) {
        this.idServicio = idServicio;
    }

    @XmlTransient
    public List<RexRecobrosDetalles> getRexRecobrosDetallesList() {
        return rexRecobrosDetallesList;
    }

    public void setRexRecobrosDetallesList(List<RexRecobrosDetalles> rexRecobrosDetallesList) {
        this.rexRecobrosDetallesList = rexRecobrosDetallesList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idRecobro != null ? idRecobro.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof RexRecobros)) {
            return false;
        }
        RexRecobros other = (RexRecobros) object;
        if ((this.idRecobro == null && other.idRecobro != null) || (this.idRecobro != null && !this.idRecobro.equals(other.idRecobro))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.RexRecobros[ idRecobro=" + idRecobro + " ]";
    }
    
}
