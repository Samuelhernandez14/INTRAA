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
@Table(name = "cm_facturas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmFacturas.findAll", query = "SELECT c FROM CmFacturas c"),
    @NamedQuery(name = "CmFacturas.findById", query = "SELECT c FROM CmFacturas c WHERE c.id = :id"),
    @NamedQuery(name = "CmFacturas.findByNit", query = "SELECT c FROM CmFacturas c WHERE c.nit = :nit"),
    @NamedQuery(name = "CmFacturas.findByIps", query = "SELECT c FROM CmFacturas c WHERE c.ips = :ips"),
    @NamedQuery(name = "CmFacturas.findByNumeroRadicado", query = "SELECT c FROM CmFacturas c WHERE c.numeroRadicado = :numeroRadicado"),
    @NamedQuery(name = "CmFacturas.findByFechaRadicacion", query = "SELECT c FROM CmFacturas c WHERE c.fechaRadicacion = :fechaRadicacion"),
    @NamedQuery(name = "CmFacturas.findByNumeroFacturado", query = "SELECT c FROM CmFacturas c WHERE c.numeroFacturado = :numeroFacturado"),
    @NamedQuery(name = "CmFacturas.findByFechaPrestacion", query = "SELECT c FROM CmFacturas c WHERE c.fechaPrestacion = :fechaPrestacion"),
    @NamedQuery(name = "CmFacturas.findByTipoContrato", query = "SELECT c FROM CmFacturas c WHERE c.tipoContrato = :tipoContrato"),
    @NamedQuery(name = "CmFacturas.findByRegimen", query = "SELECT c FROM CmFacturas c WHERE c.regimen = :regimen"),
    @NamedQuery(name = "CmFacturas.findByValorFactura", query = "SELECT c FROM CmFacturas c WHERE c.valorFactura = :valorFactura"),
    @NamedQuery(name = "CmFacturas.findByEstadoFactura", query = "SELECT c FROM CmFacturas c WHERE c.estadoFactura = :estadoFactura"),
    @NamedQuery(name = "CmFacturas.findByMultiusuario", query = "SELECT c FROM CmFacturas c WHERE c.multiusuario = :multiusuario"),
    @NamedQuery(name = "CmFacturas.findByValorInicialGlosa", query = "SELECT c FROM CmFacturas c WHERE c.valorInicialGlosa = :valorInicialGlosa"),
    @NamedQuery(name = "CmFacturas.findByValorPendienteActual", query = "SELECT c FROM CmFacturas c WHERE c.valorPendienteActual = :valorPendienteActual"),
    @NamedQuery(name = "CmFacturas.findByUsuarioGestiona", query = "SELECT c FROM CmFacturas c WHERE c.usuarioGestiona = :usuarioGestiona"),
    @NamedQuery(name = "CmFacturas.findByMarcacion", query = "SELECT c FROM CmFacturas c WHERE c.marcacion = :marcacion"),
    @NamedQuery(name = "CmFacturas.findByFechaMarcacion", query = "SELECT c FROM CmFacturas c WHERE c.fechaMarcacion = :fechaMarcacion"),
    @NamedQuery(name = "CmFacturas.findByFechaVencimiento", query = "SELECT c FROM CmFacturas c WHERE c.fechaVencimiento = :fechaVencimiento"),
    @NamedQuery(name = "CmFacturas.findByTipoAuditoria", query = "SELECT c FROM CmFacturas c WHERE c.tipoAuditoria = :tipoAuditoria"),
    @NamedQuery(name = "CmFacturas.findByHistorialProceso", query = "SELECT c FROM CmFacturas c WHERE c.historialProceso = :historialProceso"),
    @NamedQuery(name = "CmFacturas.findByUsuarioCrea", query = "SELECT c FROM CmFacturas c WHERE c.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "CmFacturas.findByTerminalCrea", query = "SELECT c FROM CmFacturas c WHERE c.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "CmFacturas.findByFechaHoraCrea", query = "SELECT c FROM CmFacturas c WHERE c.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "CmFacturas.findByUsuarioModifica", query = "SELECT c FROM CmFacturas c WHERE c.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "CmFacturas.findByTerminalModifica", query = "SELECT c FROM CmFacturas c WHERE c.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "CmFacturas.findByFechaHoraModifica", query = "SELECT c FROM CmFacturas c WHERE c.fechaHoraModifica = :fechaHoraModifica")})
public class CmFacturas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 13)
    @Column(name = "nit")
    private String nit;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "ips")
    private String ips;
    @Basic(optional = false)
    @NotNull
    @Column(name = "numero_radicado")
    private int numeroRadicado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_radicacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRadicacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 28)
    @Column(name = "numero_facturado")
    private String numeroFacturado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_prestacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaPrestacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "tipo_contrato")
    private String tipoContrato;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "regimen")
    private String regimen;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_factura")
    private BigDecimal valorFactura;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "estado_factura")
    private String estadoFactura;
    @Basic(optional = false)
    @NotNull
    @Column(name = "multiusuario")
    private boolean multiusuario;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_inicial_glosa")
    private BigDecimal valorInicialGlosa;
    @Column(name = "valor_pendiente_actual")
    private BigDecimal valorPendienteActual;
    @Size(max = 45)
    @Column(name = "usuario_gestiona")
    private String usuarioGestiona;
    @Basic(optional = false)
    @NotNull
    @Column(name = "marcacion")
    private int marcacion;
    @Column(name = "fecha_marcacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaMarcacion;
    @Column(name = "fecha_vencimiento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaVencimiento;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo_auditoria")
    private int tipoAuditoria;
    @Size(max = 512)
    @Column(name = "historial_proceso")
    private String historialProceso;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "terminal_crea")
    private String terminalCrea;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @Size(max = 45)
    @Column(name = "usuario_modifica")
    private String usuarioModifica;
    @Size(max = 45)
    @Column(name = "terminal_modifica")
    private String terminalModifica;
    @Column(name = "fecha_hora_modifica")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraModifica;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cmFacturasId", fetch = FetchType.LAZY)
    private List<CmGlosaRespuestas> cmGlosaRespuestasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cmFacturasId", fetch = FetchType.LAZY)
    private List<CmDetalles> cmDetallesList;
    @JoinColumn(name = "cnt_prestadores_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private CntPrestadores cntPrestadoresId;
    @JoinColumn(name = "empresas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Empresas empresasId;

    public CmFacturas() {
    }

    public CmFacturas(Integer id) {
        this.id = id;
    }

    public CmFacturas(Integer id, String nit, String ips, int numeroRadicado, Date fechaRadicacion, String numeroFacturado, Date fechaPrestacion, String tipoContrato, String regimen, BigDecimal valorFactura, String estadoFactura, boolean multiusuario, BigDecimal valorInicialGlosa, int marcacion, int tipoAuditoria, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nit = nit;
        this.ips = ips;
        this.numeroRadicado = numeroRadicado;
        this.fechaRadicacion = fechaRadicacion;
        this.numeroFacturado = numeroFacturado;
        this.fechaPrestacion = fechaPrestacion;
        this.tipoContrato = tipoContrato;
        this.regimen = regimen;
        this.valorFactura = valorFactura;
        this.estadoFactura = estadoFactura;
        this.multiusuario = multiusuario;
        this.valorInicialGlosa = valorInicialGlosa;
        this.marcacion = marcacion;
        this.tipoAuditoria = tipoAuditoria;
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

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getIps() {
        return ips;
    }

    public void setIps(String ips) {
        this.ips = ips;
    }

    public int getNumeroRadicado() {
        return numeroRadicado;
    }

    public void setNumeroRadicado(int numeroRadicado) {
        this.numeroRadicado = numeroRadicado;
    }

    public Date getFechaRadicacion() {
        return fechaRadicacion;
    }

    public void setFechaRadicacion(Date fechaRadicacion) {
        this.fechaRadicacion = fechaRadicacion;
    }

    public String getNumeroFacturado() {
        return numeroFacturado;
    }

    public void setNumeroFacturado(String numeroFacturado) {
        this.numeroFacturado = numeroFacturado;
    }

    public Date getFechaPrestacion() {
        return fechaPrestacion;
    }

    public void setFechaPrestacion(Date fechaPrestacion) {
        this.fechaPrestacion = fechaPrestacion;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public BigDecimal getValorFactura() {
        return valorFactura;
    }

    public void setValorFactura(BigDecimal valorFactura) {
        this.valorFactura = valorFactura;
    }

    public String getEstadoFactura() {
        return estadoFactura;
    }

    public void setEstadoFactura(String estadoFactura) {
        this.estadoFactura = estadoFactura;
    }

    public boolean getMultiusuario() {
        return multiusuario;
    }

    public void setMultiusuario(boolean multiusuario) {
        this.multiusuario = multiusuario;
    }

    public BigDecimal getValorInicialGlosa() {
        return valorInicialGlosa;
    }

    public void setValorInicialGlosa(BigDecimal valorInicialGlosa) {
        this.valorInicialGlosa = valorInicialGlosa;
    }

    public BigDecimal getValorPendienteActual() {
        return valorPendienteActual;
    }

    public void setValorPendienteActual(BigDecimal valorPendienteActual) {
        this.valorPendienteActual = valorPendienteActual;
    }

    public String getUsuarioGestiona() {
        return usuarioGestiona;
    }

    public void setUsuarioGestiona(String usuarioGestiona) {
        this.usuarioGestiona = usuarioGestiona;
    }

    public int getMarcacion() {
        return marcacion;
    }

    public void setMarcacion(int marcacion) {
        this.marcacion = marcacion;
    }

    public Date getFechaMarcacion() {
        return fechaMarcacion;
    }

    public void setFechaMarcacion(Date fechaMarcacion) {
        this.fechaMarcacion = fechaMarcacion;
    }

    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public int getTipoAuditoria() {
        return tipoAuditoria;
    }

    public void setTipoAuditoria(int tipoAuditoria) {
        this.tipoAuditoria = tipoAuditoria;
    }

    public String getHistorialProceso() {
        return historialProceso;
    }

    public void setHistorialProceso(String historialProceso) {
        this.historialProceso = historialProceso;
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

    @XmlTransient
    public List<CmGlosaRespuestas> getCmGlosaRespuestasList() {
        return cmGlosaRespuestasList;
    }

    public void setCmGlosaRespuestasList(List<CmGlosaRespuestas> cmGlosaRespuestasList) {
        this.cmGlosaRespuestasList = cmGlosaRespuestasList;
    }

    @XmlTransient
    public List<CmDetalles> getCmDetallesList() {
        return cmDetallesList;
    }

    public void setCmDetallesList(List<CmDetalles> cmDetallesList) {
        this.cmDetallesList = cmDetallesList;
    }

    public CntPrestadores getCntPrestadoresId() {
        return cntPrestadoresId;
    }

    public void setCntPrestadoresId(CntPrestadores cntPrestadoresId) {
        this.cntPrestadoresId = cntPrestadoresId;
    }

    public Empresas getEmpresasId() {
        return empresasId;
    }

    public void setEmpresasId(Empresas empresasId) {
        this.empresasId = empresasId;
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
        if (!(object instanceof CmFacturas)) {
            return false;
        }
        CmFacturas other = (CmFacturas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.CmFacturas[ id=" + id + " ]";
    }
    
}
