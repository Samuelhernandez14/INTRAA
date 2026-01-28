/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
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
@Table(name = "fi_ordenes")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "FiOrdenes.findAll", query = "SELECT f FROM FiOrdenes f"),
    @NamedQuery(name = "FiOrdenes.findById", query = "SELECT f FROM FiOrdenes f WHERE f.id = :id"),
    @NamedQuery(name = "FiOrdenes.findByMaeTipoOrden", query = "SELECT f FROM FiOrdenes f WHERE f.maeTipoOrden = :maeTipoOrden"),
    @NamedQuery(name = "FiOrdenes.findByFechaOrden", query = "SELECT f FROM FiOrdenes f WHERE f.fechaOrden = :fechaOrden"),
    @NamedQuery(name = "FiOrdenes.findByMaeActaTipo", query = "SELECT f FROM FiOrdenes f WHERE f.maeActaTipo = :maeActaTipo"),
    @NamedQuery(name = "FiOrdenes.findByActaNumero", query = "SELECT f FROM FiOrdenes f WHERE f.actaNumero = :actaNumero"),
    @NamedQuery(name = "FiOrdenes.findByActaFecha", query = "SELECT f FROM FiOrdenes f WHERE f.actaFecha = :actaFecha"),
    @NamedQuery(name = "FiOrdenes.findByObjeto", query = "SELECT f FROM FiOrdenes f WHERE f.objeto = :objeto"),
    @NamedQuery(name = "FiOrdenes.findByObservacion", query = "SELECT f FROM FiOrdenes f WHERE f.observacion = :observacion"),
    @NamedQuery(name = "FiOrdenes.findBySubTotalSinIva", query = "SELECT f FROM FiOrdenes f WHERE f.subTotalSinIva = :subTotalSinIva"),
    @NamedQuery(name = "FiOrdenes.findByValorDescuento", query = "SELECT f FROM FiOrdenes f WHERE f.valorDescuento = :valorDescuento"),
    @NamedQuery(name = "FiOrdenes.findByValorAdicional", query = "SELECT f FROM FiOrdenes f WHERE f.valorAdicional = :valorAdicional"),
    @NamedQuery(name = "FiOrdenes.findBySubTotal", query = "SELECT f FROM FiOrdenes f WHERE f.subTotal = :subTotal"),
    @NamedQuery(name = "FiOrdenes.findByPorcentajeImpuestoConsumo", query = "SELECT f FROM FiOrdenes f WHERE f.porcentajeImpuestoConsumo = :porcentajeImpuestoConsumo"),
    @NamedQuery(name = "FiOrdenes.findByValorImpuestoConsumo", query = "SELECT f FROM FiOrdenes f WHERE f.valorImpuestoConsumo = :valorImpuestoConsumo"),
    @NamedQuery(name = "FiOrdenes.findByPorcentajeRetefuente", query = "SELECT f FROM FiOrdenes f WHERE f.porcentajeRetefuente = :porcentajeRetefuente"),
    @NamedQuery(name = "FiOrdenes.findByValorRetefuente", query = "SELECT f FROM FiOrdenes f WHERE f.valorRetefuente = :valorRetefuente"),
    @NamedQuery(name = "FiOrdenes.findByValorIva", query = "SELECT f FROM FiOrdenes f WHERE f.valorIva = :valorIva"),
    @NamedQuery(name = "FiOrdenes.findByTotal", query = "SELECT f FROM FiOrdenes f WHERE f.total = :total"),
    @NamedQuery(name = "FiOrdenes.findByAnticipo", query = "SELECT f FROM FiOrdenes f WHERE f.anticipo = :anticipo"),
    @NamedQuery(name = "FiOrdenes.findByPlazo", query = "SELECT f FROM FiOrdenes f WHERE f.plazo = :plazo"),
    @NamedQuery(name = "FiOrdenes.findBySolicito", query = "SELECT f FROM FiOrdenes f WHERE f.solicito = :solicito"),
    @NamedQuery(name = "FiOrdenes.findByReviso", query = "SELECT f FROM FiOrdenes f WHERE f.reviso = :reviso"),
    @NamedQuery(name = "FiOrdenes.findByAprobo", query = "SELECT f FROM FiOrdenes f WHERE f.aprobo = :aprobo"),
    @NamedQuery(name = "FiOrdenes.findByEstado", query = "SELECT f FROM FiOrdenes f WHERE f.estado = :estado"),
    @NamedQuery(name = "FiOrdenes.findByFechaHoraSolicita", query = "SELECT f FROM FiOrdenes f WHERE f.fechaHoraSolicita = :fechaHoraSolicita"),
    @NamedQuery(name = "FiOrdenes.findByFechaHoraRevisa", query = "SELECT f FROM FiOrdenes f WHERE f.fechaHoraRevisa = :fechaHoraRevisa"),
    @NamedQuery(name = "FiOrdenes.findByFechaHoraAprueba", query = "SELECT f FROM FiOrdenes f WHERE f.fechaHoraAprueba = :fechaHoraAprueba"),
    @NamedQuery(name = "FiOrdenes.findByUsuarioCrea", query = "SELECT f FROM FiOrdenes f WHERE f.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "FiOrdenes.findByTerminalCrea", query = "SELECT f FROM FiOrdenes f WHERE f.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "FiOrdenes.findByFechaHoraCrea", query = "SELECT f FROM FiOrdenes f WHERE f.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "FiOrdenes.findByUsuarioModifica", query = "SELECT f FROM FiOrdenes f WHERE f.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "FiOrdenes.findByTerminalModifica", query = "SELECT f FROM FiOrdenes f WHERE f.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "FiOrdenes.findByFechaHoraModifica", query = "SELECT f FROM FiOrdenes f WHERE f.fechaHoraModifica = :fechaHoraModifica")})
public class FiOrdenes implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_tipo_orden")
    private int maeTipoOrden;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_orden")
    @Temporal(TemporalType.DATE)
    private Date fechaOrden;
    @Column(name = "mae_acta_tipo")
    private Integer maeActaTipo;
    @Size(max = 8)
    @Column(name = "acta_numero")
    private String actaNumero;
    @Column(name = "acta_fecha")
    @Temporal(TemporalType.DATE)
    private Date actaFecha;
    @Size(max = 1024)
    @Column(name = "objeto")
    private String objeto;
    @Size(max = 41024)
    @Column(name = "observacion")
    private String observacion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "sub_total_sin_iva")
    private BigDecimal subTotalSinIva;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_descuento")
    private BigDecimal valorDescuento;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_adicional")
    private BigDecimal valorAdicional;
    @Basic(optional = false)
    @NotNull
    @Column(name = "sub_total")
    private BigDecimal subTotal;
    @Basic(optional = false)
    @NotNull
    @Column(name = "porcentaje_impuesto_consumo")
    private int porcentajeImpuestoConsumo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_impuesto_consumo")
    private BigDecimal valorImpuestoConsumo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "porcentaje_retefuente")
    private int porcentajeRetefuente;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_retefuente")
    private BigDecimal valorRetefuente;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_iva")
    private BigDecimal valorIva;
    @Basic(optional = false)
    @NotNull
    @Column(name = "total")
    private BigDecimal total;
    @Basic(optional = false)
    @NotNull
    @Column(name = "anticipo")
    private BigDecimal anticipo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "plazo")
    private int plazo;
    @Size(max = 128)
    @Column(name = "solicito")
    private String solicito;
    @Size(max = 128)
    @Column(name = "reviso")
    private String reviso;
    @Size(max = 128)
    @Column(name = "aprobo")
    private String aprobo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "estado")
    private int estado;
    @Column(name = "fecha_hora_solicita")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraSolicita;
    @Column(name = "fecha_hora_revisa")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraRevisa;
    @Column(name = "fecha_hora_aprueba")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraAprueba;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "terminal_crea")
    private String terminalCrea;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @Size(max = 128)
    @Column(name = "usuario_modifica")
    private String usuarioModifica;
    @Size(max = 16)
    @Column(name = "terminal_modifica")
    private String terminalModifica;
    @Column(name = "fecha_hora_modifica")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraModifica;
    @JoinColumn(name = "empresas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GnEmpresas empresasId;
    @JoinColumn(name = "areas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntAreas areasId;
    @JoinColumn(name = "solicita_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private IntPersonas solicitaId;
    @JoinColumn(name = "revisa_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private IntPersonas revisaId;
    @JoinColumn(name = "aprueba_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private IntPersonas apruebaId;
    @JoinColumn(name = "proveedores_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntProveedores proveedoresId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "fiOrdenesId", fetch = FetchType.LAZY)
    private List<FiOrdenDetalles> fiOrdenDetallesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "fiOrdenesId", fetch = FetchType.LAZY)
    private List<FiAdjuntos> fiAdjuntosList;

    public FiOrdenes() {
    }

    public FiOrdenes(Integer id) {
        this.id = id;
    }

    public FiOrdenes(Integer id, int maeTipoOrden, Date fechaOrden, BigDecimal subTotalSinIva, BigDecimal valorDescuento, BigDecimal valorAdicional, BigDecimal subTotal, int porcentajeImpuestoConsumo, BigDecimal valorImpuestoConsumo, int porcentajeRetefuente, BigDecimal valorRetefuente, BigDecimal valorIva, BigDecimal total, BigDecimal anticipo, int plazo, int estado, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.maeTipoOrden = maeTipoOrden;
        this.fechaOrden = fechaOrden;
        this.subTotalSinIva = subTotalSinIva;
        this.valorDescuento = valorDescuento;
        this.valorAdicional = valorAdicional;
        this.subTotal = subTotal;
        this.porcentajeImpuestoConsumo = porcentajeImpuestoConsumo;
        this.valorImpuestoConsumo = valorImpuestoConsumo;
        this.porcentajeRetefuente = porcentajeRetefuente;
        this.valorRetefuente = valorRetefuente;
        this.valorIva = valorIva;
        this.total = total;
        this.anticipo = anticipo;
        this.plazo = plazo;
        this.estado = estado;
        this.usuarioCrea = usuarioCrea;
        this.terminalCrea = terminalCrea;
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getMaeTipoOrden() {
        return maeTipoOrden;
    }

    public void setMaeTipoOrden(int maeTipoOrden) {
        this.maeTipoOrden = maeTipoOrden;
    }

    public Date getFechaOrden() {
        return fechaOrden;
    }

    public void setFechaOrden(Date fechaOrden) {
        this.fechaOrden = fechaOrden;
    }

    public Integer getMaeActaTipo() {
        return maeActaTipo;
    }

    public void setMaeActaTipo(Integer maeActaTipo) {
        this.maeActaTipo = maeActaTipo;
    }

    public String getActaNumero() {
        return actaNumero;
    }

    public void setActaNumero(String actaNumero) {
        this.actaNumero = actaNumero;
    }

    public Date getActaFecha() {
        return actaFecha;
    }

    public void setActaFecha(Date actaFecha) {
        this.actaFecha = actaFecha;
    }

    public String getObjeto() {
        return objeto;
    }

    public void setObjeto(String objeto) {
        this.objeto = objeto;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public BigDecimal getSubTotalSinIva() {
        return subTotalSinIva;
    }

    public void setSubTotalSinIva(BigDecimal subTotalSinIva) {
        this.subTotalSinIva = subTotalSinIva;
    }

    public BigDecimal getValorDescuento() {
        return valorDescuento;
    }

    public void setValorDescuento(BigDecimal valorDescuento) {
        this.valorDescuento = valorDescuento;
    }

    public BigDecimal getValorAdicional() {
        return valorAdicional;
    }

    public void setValorAdicional(BigDecimal valorAdicional) {
        this.valorAdicional = valorAdicional;
    }

    public BigDecimal getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(BigDecimal subTotal) {
        this.subTotal = subTotal;
    }

    public int getPorcentajeImpuestoConsumo() {
        return porcentajeImpuestoConsumo;
    }

    public void setPorcentajeImpuestoConsumo(int porcentajeImpuestoConsumo) {
        this.porcentajeImpuestoConsumo = porcentajeImpuestoConsumo;
    }

    public BigDecimal getValorImpuestoConsumo() {
        return valorImpuestoConsumo;
    }

    public void setValorImpuestoConsumo(BigDecimal valorImpuestoConsumo) {
        this.valorImpuestoConsumo = valorImpuestoConsumo;
    }

    public int getPorcentajeRetefuente() {
        return porcentajeRetefuente;
    }

    public void setPorcentajeRetefuente(int porcentajeRetefuente) {
        this.porcentajeRetefuente = porcentajeRetefuente;
    }

    public BigDecimal getValorRetefuente() {
        return valorRetefuente;
    }

    public void setValorRetefuente(BigDecimal valorRetefuente) {
        this.valorRetefuente = valorRetefuente;
    }

    public BigDecimal getValorIva() {
        return valorIva;
    }

    public void setValorIva(BigDecimal valorIva) {
        this.valorIva = valorIva;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public BigDecimal getAnticipo() {
        return anticipo;
    }

    public void setAnticipo(BigDecimal anticipo) {
        this.anticipo = anticipo;
    }

    public int getPlazo() {
        return plazo;
    }

    public void setPlazo(int plazo) {
        this.plazo = plazo;
    }

    public String getSolicito() {
        return solicito;
    }

    public void setSolicito(String solicito) {
        this.solicito = solicito;
    }

    public String getReviso() {
        return reviso;
    }

    public void setReviso(String reviso) {
        this.reviso = reviso;
    }

    public String getAprobo() {
        return aprobo;
    }

    public void setAprobo(String aprobo) {
        this.aprobo = aprobo;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public Date getFechaHoraSolicita() {
        return fechaHoraSolicita;
    }

    public void setFechaHoraSolicita(Date fechaHoraSolicita) {
        this.fechaHoraSolicita = fechaHoraSolicita;
    }

    public Date getFechaHoraRevisa() {
        return fechaHoraRevisa;
    }

    public void setFechaHoraRevisa(Date fechaHoraRevisa) {
        this.fechaHoraRevisa = fechaHoraRevisa;
    }

    public Date getFechaHoraAprueba() {
        return fechaHoraAprueba;
    }

    public void setFechaHoraAprueba(Date fechaHoraAprueba) {
        this.fechaHoraAprueba = fechaHoraAprueba;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public String getTerminalCrea() {
        return terminalCrea;
    }

    public void setTerminalCrea(String terminalCrea) {
        this.terminalCrea = terminalCrea;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    public String getTerminalModifica() {
        return terminalModifica;
    }

    public void setTerminalModifica(String terminalModifica) {
        this.terminalModifica = terminalModifica;
    }

    public Date getFechaHoraModifica() {
        return fechaHoraModifica;
    }

    public void setFechaHoraModifica(Date fechaHoraModifica) {
        this.fechaHoraModifica = fechaHoraModifica;
    }

    public GnEmpresas getEmpresasId() {
        return empresasId;
    }

    public void setEmpresasId(GnEmpresas empresasId) {
        this.empresasId = empresasId;
    }

    public IntAreas getAreasId() {
        return areasId;
    }

    public void setAreasId(IntAreas areasId) {
        this.areasId = areasId;
    }

    public IntPersonas getSolicitaId() {
        return solicitaId;
    }

    public void setSolicitaId(IntPersonas solicitaId) {
        this.solicitaId = solicitaId;
    }

    public IntPersonas getRevisaId() {
        return revisaId;
    }

    public void setRevisaId(IntPersonas revisaId) {
        this.revisaId = revisaId;
    }

    public IntPersonas getApruebaId() {
        return apruebaId;
    }

    public void setApruebaId(IntPersonas apruebaId) {
        this.apruebaId = apruebaId;
    }

    public IntProveedores getProveedoresId() {
        return proveedoresId;
    }

    public void setProveedoresId(IntProveedores proveedoresId) {
        this.proveedoresId = proveedoresId;
    }

    @XmlTransient
    public List<FiOrdenDetalles> getFiOrdenDetallesList() {
        return fiOrdenDetallesList;
    }

    public void setFiOrdenDetallesList(List<FiOrdenDetalles> fiOrdenDetallesList) {
        this.fiOrdenDetallesList = fiOrdenDetallesList;
    }

    @XmlTransient
    public List<FiAdjuntos> getFiAdjuntosList() {
        return fiAdjuntosList;
    }

    public void setFiAdjuntosList(List<FiAdjuntos> fiAdjuntosList) {
        this.fiAdjuntosList = fiAdjuntosList;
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
        if (!(object instanceof FiOrdenes)) {
            return false;
        }
        FiOrdenes other = (FiOrdenes) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.FiOrdenes[ id=" + id + " ]";
    }
    
}
