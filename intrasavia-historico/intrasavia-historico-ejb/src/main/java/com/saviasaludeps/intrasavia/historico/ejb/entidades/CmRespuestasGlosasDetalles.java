/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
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
@Entity
@Table(name = "cm_respuestas_glosas_detalles")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findAll", query = "SELECT c FROM CmRespuestasGlosasDetalles c"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByIdRespuestaGlosaDetalle", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.idRespuestaGlosaDetalle = :idRespuestaGlosaDetalle"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByNumRadicaGlosa", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.numRadicaGlosa = :numRadicaGlosa"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByItemGlosa", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.itemGlosa = :itemGlosa"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByItem", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.item = :item"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByIdAfiliado", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.idAfiliado = :idAfiliado"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByContratoAfil", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByIdServicio", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.idServicio = :idServicio"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByCodGrupo", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.codGrupo = :codGrupo"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByCodServicio", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.codServicio = :codServicio"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByDescServicio", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.descServicio = :descServicio"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByFecPrestacion", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.fecPrestacion = :fecPrestacion"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByValorAceptadoEpsRespuestaGlosa", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.valorAceptadoEpsRespuestaGlosa = :valorAceptadoEpsRespuestaGlosa"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByValorAceptadoIpsRespuestaGlosa", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.valorAceptadoIpsRespuestaGlosa = :valorAceptadoIpsRespuestaGlosa"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByCantServicio", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.cantServicio = :cantServicio"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByNumFactura", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.numFactura = :numFactura"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByAutorizacionDetectadaSistema", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.autorizacionDetectadaSistema = :autorizacionDetectadaSistema"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByAutorizacionRegistrada", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.autorizacionRegistrada = :autorizacionRegistrada"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByIdAmbitoAtencion", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.idAmbitoAtencion = :idAmbitoAtencion"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByCrefi", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.crefi = :crefi"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByIdUsuario", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.idUsuario = :idUsuario"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByNomUsuario", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.nomUsuario = :nomUsuario"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByEstadoItem", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.estadoItem = :estadoItem"),
    @NamedQuery(name = "CmRespuestasGlosasDetalles.findByObsGlosaDetalle", query = "SELECT c FROM CmRespuestasGlosasDetalles c WHERE c.obsGlosaDetalle = :obsGlosaDetalle")})
public class CmRespuestasGlosasDetalles implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_respuesta_glosa_detalle")
    private Integer idRespuestaGlosaDetalle;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_radica_glosa")
    private BigInteger numRadicaGlosa;
    @Basic(optional = false)
    @NotNull
    @Column(name = "item_glosa")
    private int itemGlosa;
    @Basic(optional = false)
    @NotNull
    @Column(name = "item")
    private int item;
    @Column(name = "id_afiliado")
    private Integer idAfiliado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Column(name = "id_servicio")
    private Integer idServicio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "cod_grupo")
    private String codGrupo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 18)
    @Column(name = "cod_servicio")
    private String codServicio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 260)
    @Column(name = "desc_servicio")
    private String descServicio;
    @Column(name = "fec_prestacion")
    @Temporal(TemporalType.DATE)
    private Date fecPrestacion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_aceptado_eps_respuesta_glosa")
    private BigDecimal valorAceptadoEpsRespuestaGlosa;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_aceptado_ips_respuesta_glosa")
    private BigDecimal valorAceptadoIpsRespuestaGlosa;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cant_servicio")
    private int cantServicio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "num_factura")
    private String numFactura;
    @Column(name = "autorizacion_detectada_sistema")
    private BigInteger autorizacionDetectadaSistema;
    @Column(name = "autorizacion_registrada")
    private BigInteger autorizacionRegistrada;
    @Column(name = "id_ambito_atencion")
    private Integer idAmbitoAtencion;
    @Size(max = 6)
    @Column(name = "crefi")
    private String crefi;
    @Column(name = "id_usuario")
    private Integer idUsuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 40)
    @Column(name = "nom_usuario")
    private String nomUsuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "estado_item")
    private String estadoItem;
    @Size(max = 6000)
    @Column(name = "obs_glosa_detalle")
    private String obsGlosaDetalle;
    @JoinColumn(name = "id_respuesta_glosa", referencedColumnName = "id_respuestas_glosas")
    @ManyToOne
    private CmRespuestasGlosas idRespuestaGlosa;

    public CmRespuestasGlosasDetalles() {
    }

    public CmRespuestasGlosasDetalles(Integer idRespuestaGlosaDetalle) {
        this.idRespuestaGlosaDetalle = idRespuestaGlosaDetalle;
    }

    public CmRespuestasGlosasDetalles(Integer idRespuestaGlosaDetalle, BigInteger numRadicaGlosa, int itemGlosa, int item, String contratoAfil, String codGrupo, String codServicio, String descServicio, BigDecimal valorAceptadoEpsRespuestaGlosa, BigDecimal valorAceptadoIpsRespuestaGlosa, int cantServicio, String numFactura, String nomUsuario, String estadoItem) {
        this.idRespuestaGlosaDetalle = idRespuestaGlosaDetalle;
        this.numRadicaGlosa = numRadicaGlosa;
        this.itemGlosa = itemGlosa;
        this.item = item;
        this.contratoAfil = contratoAfil;
        this.codGrupo = codGrupo;
        this.codServicio = codServicio;
        this.descServicio = descServicio;
        this.valorAceptadoEpsRespuestaGlosa = valorAceptadoEpsRespuestaGlosa;
        this.valorAceptadoIpsRespuestaGlosa = valorAceptadoIpsRespuestaGlosa;
        this.cantServicio = cantServicio;
        this.numFactura = numFactura;
        this.nomUsuario = nomUsuario;
        this.estadoItem = estadoItem;
    }

    public Integer getIdRespuestaGlosaDetalle() {
        return idRespuestaGlosaDetalle;
    }

    public void setIdRespuestaGlosaDetalle(Integer idRespuestaGlosaDetalle) {
        this.idRespuestaGlosaDetalle = idRespuestaGlosaDetalle;
    }

    public BigInteger getNumRadicaGlosa() {
        return numRadicaGlosa;
    }

    public void setNumRadicaGlosa(BigInteger numRadicaGlosa) {
        this.numRadicaGlosa = numRadicaGlosa;
    }

    public int getItemGlosa() {
        return itemGlosa;
    }

    public void setItemGlosa(int itemGlosa) {
        this.itemGlosa = itemGlosa;
    }

    public int getItem() {
        return item;
    }

    public void setItem(int item) {
        this.item = item;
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

    public String getDescServicio() {
        return descServicio;
    }

    public void setDescServicio(String descServicio) {
        this.descServicio = descServicio;
    }

    public Date getFecPrestacion() {
        return fecPrestacion;
    }

    public void setFecPrestacion(Date fecPrestacion) {
        this.fecPrestacion = fecPrestacion;
    }

    public BigDecimal getValorAceptadoEpsRespuestaGlosa() {
        return valorAceptadoEpsRespuestaGlosa;
    }

    public void setValorAceptadoEpsRespuestaGlosa(BigDecimal valorAceptadoEpsRespuestaGlosa) {
        this.valorAceptadoEpsRespuestaGlosa = valorAceptadoEpsRespuestaGlosa;
    }

    public BigDecimal getValorAceptadoIpsRespuestaGlosa() {
        return valorAceptadoIpsRespuestaGlosa;
    }

    public void setValorAceptadoIpsRespuestaGlosa(BigDecimal valorAceptadoIpsRespuestaGlosa) {
        this.valorAceptadoIpsRespuestaGlosa = valorAceptadoIpsRespuestaGlosa;
    }

    public int getCantServicio() {
        return cantServicio;
    }

    public void setCantServicio(int cantServicio) {
        this.cantServicio = cantServicio;
    }

    public String getNumFactura() {
        return numFactura;
    }

    public void setNumFactura(String numFactura) {
        this.numFactura = numFactura;
    }

    public BigInteger getAutorizacionDetectadaSistema() {
        return autorizacionDetectadaSistema;
    }

    public void setAutorizacionDetectadaSistema(BigInteger autorizacionDetectadaSistema) {
        this.autorizacionDetectadaSistema = autorizacionDetectadaSistema;
    }

    public BigInteger getAutorizacionRegistrada() {
        return autorizacionRegistrada;
    }

    public void setAutorizacionRegistrada(BigInteger autorizacionRegistrada) {
        this.autorizacionRegistrada = autorizacionRegistrada;
    }

    public Integer getIdAmbitoAtencion() {
        return idAmbitoAtencion;
    }

    public void setIdAmbitoAtencion(Integer idAmbitoAtencion) {
        this.idAmbitoAtencion = idAmbitoAtencion;
    }

    public String getCrefi() {
        return crefi;
    }

    public void setCrefi(String crefi) {
        this.crefi = crefi;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public String getEstadoItem() {
        return estadoItem;
    }

    public void setEstadoItem(String estadoItem) {
        this.estadoItem = estadoItem;
    }

    public String getObsGlosaDetalle() {
        return obsGlosaDetalle;
    }

    public void setObsGlosaDetalle(String obsGlosaDetalle) {
        this.obsGlosaDetalle = obsGlosaDetalle;
    }

    public CmRespuestasGlosas getIdRespuestaGlosa() {
        return idRespuestaGlosa;
    }

    public void setIdRespuestaGlosa(CmRespuestasGlosas idRespuestaGlosa) {
        this.idRespuestaGlosa = idRespuestaGlosa;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idRespuestaGlosaDetalle != null ? idRespuestaGlosaDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmRespuestasGlosasDetalles)) {
            return false;
        }
        CmRespuestasGlosasDetalles other = (CmRespuestasGlosasDetalles) object;
        if ((this.idRespuestaGlosaDetalle == null && other.idRespuestaGlosaDetalle != null) || (this.idRespuestaGlosaDetalle != null && !this.idRespuestaGlosaDetalle.equals(other.idRespuestaGlosaDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmRespuestasGlosasDetalles[ idRespuestaGlosaDetalle=" + idRespuestaGlosaDetalle + " ]";
    }
    
}
