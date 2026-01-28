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
@Table(name = "pc_contratos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PcContratos.findAll", query = "SELECT p FROM PcContratos p"),
    @NamedQuery(name = "PcContratos.findById", query = "SELECT p FROM PcContratos p WHERE p.id = :id"),
    @NamedQuery(name = "PcContratos.findByNumero", query = "SELECT p FROM PcContratos p WHERE p.numero = :numero"),
    @NamedQuery(name = "PcContratos.findByTipoContrato", query = "SELECT p FROM PcContratos p WHERE p.tipoContrato = :tipoContrato"),
    @NamedQuery(name = "PcContratos.findByObjeto", query = "SELECT p FROM PcContratos p WHERE p.objeto = :objeto"),
    @NamedQuery(name = "PcContratos.findByFechaInicio", query = "SELECT p FROM PcContratos p WHERE p.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "PcContratos.findByFechaFin", query = "SELECT p FROM PcContratos p WHERE p.fechaFin = :fechaFin"),
    @NamedQuery(name = "PcContratos.findByValorTotal", query = "SELECT p FROM PcContratos p WHERE p.valorTotal = :valorTotal"),
    @NamedQuery(name = "PcContratos.findByDescripcion", query = "SELECT p FROM PcContratos p WHERE p.descripcion = :descripcion"),
    @NamedQuery(name = "PcContratos.findByEstado", query = "SELECT p FROM PcContratos p WHERE p.estado = :estado"),
    @NamedQuery(name = "PcContratos.findByUsuarioCrea", query = "SELECT p FROM PcContratos p WHERE p.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "PcContratos.findByTerminalCrea", query = "SELECT p FROM PcContratos p WHERE p.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "PcContratos.findByFechaHoraCrea", query = "SELECT p FROM PcContratos p WHERE p.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "PcContratos.findByUsuarioModifica", query = "SELECT p FROM PcContratos p WHERE p.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "PcContratos.findByTerminalModifica", query = "SELECT p FROM PcContratos p WHERE p.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "PcContratos.findByFechaHoraModifica", query = "SELECT p FROM PcContratos p WHERE p.fechaHoraModifica = :fechaHoraModifica")})
public class PcContratos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "numero")
    private String numero;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "tipo_contrato")
    private String tipoContrato;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2048)
    @Column(name = "objeto")
    private String objeto;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_inicio")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_fin")
    @Temporal(TemporalType.DATE)
    private Date fechaFin;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor_total")
    private BigDecimal valorTotal;
    @Size(max = 2048)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "estado")
    private int estado;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "pcContratosId", fetch = FetchType.LAZY)
    private List<PcContratoHistoricos> pcContratoHistoricosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "pcContratosId", fetch = FetchType.LAZY)
    private List<PcContratoSupervisiones> pcContratoSupervisionesList;
    @OneToMany(mappedBy = "pcContratosId", fetch = FetchType.LAZY)
    private List<GpProyectos> gpProyectosList;
    @OneToMany(mappedBy = "pcContratosId", fetch = FetchType.LAZY)
    private List<Proyectos> proyectosList;
    @JoinColumn(name = "gn_empresas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GnEmpresas gnEmpresasId;
    @JoinColumn(name = "int_proveedores_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntProveedores intProveedoresId;
    @JoinColumn(name = "int_personas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntPersonas intPersonasId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "pcContratosId", fetch = FetchType.LAZY)
    private List<PcContratoPagos> pcContratoPagosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "pcContratosId", fetch = FetchType.LAZY)
    private List<PcContratoAdjuntos> pcContratoAdjuntosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "pcContratosId", fetch = FetchType.LAZY)
    private List<PcContratoObligaciones> pcContratoObligacionesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "pcContratosId", fetch = FetchType.LAZY)
    private List<PcContratoSupervisores> pcContratoSupervisoresList;

    public PcContratos() {
    }

    public PcContratos(Integer id) {
        this.id = id;
    }

    public PcContratos(Integer id, String numero, String tipoContrato, String objeto, Date fechaInicio, Date fechaFin, BigDecimal valorTotal, int estado, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.numero = numero;
        this.tipoContrato = tipoContrato;
        this.objeto = objeto;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.valorTotal = valorTotal;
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

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public String getObjeto() {
        return objeto;
    }

    public void setObjeto(String objeto) {
        this.objeto = objeto;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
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
    public List<PcContratoHistoricos> getPcContratoHistoricosList() {
        return pcContratoHistoricosList;
    }

    public void setPcContratoHistoricosList(List<PcContratoHistoricos> pcContratoHistoricosList) {
        this.pcContratoHistoricosList = pcContratoHistoricosList;
    }

    @XmlTransient
    public List<PcContratoSupervisiones> getPcContratoSupervisionesList() {
        return pcContratoSupervisionesList;
    }

    public void setPcContratoSupervisionesList(List<PcContratoSupervisiones> pcContratoSupervisionesList) {
        this.pcContratoSupervisionesList = pcContratoSupervisionesList;
    }

    @XmlTransient
    public List<GpProyectos> getGpProyectosList() {
        return gpProyectosList;
    }

    public void setGpProyectosList(List<GpProyectos> gpProyectosList) {
        this.gpProyectosList = gpProyectosList;
    }

    @XmlTransient
    public List<Proyectos> getProyectosList() {
        return proyectosList;
    }

    public void setProyectosList(List<Proyectos> proyectosList) {
        this.proyectosList = proyectosList;
    }

    public GnEmpresas getGnEmpresasId() {
        return gnEmpresasId;
    }

    public void setGnEmpresasId(GnEmpresas gnEmpresasId) {
        this.gnEmpresasId = gnEmpresasId;
    }

    public IntProveedores getIntProveedoresId() {
        return intProveedoresId;
    }

    public void setIntProveedoresId(IntProveedores intProveedoresId) {
        this.intProveedoresId = intProveedoresId;
    }

    public IntPersonas getIntPersonasId() {
        return intPersonasId;
    }

    public void setIntPersonasId(IntPersonas intPersonasId) {
        this.intPersonasId = intPersonasId;
    }

    @XmlTransient
    public List<PcContratoPagos> getPcContratoPagosList() {
        return pcContratoPagosList;
    }

    public void setPcContratoPagosList(List<PcContratoPagos> pcContratoPagosList) {
        this.pcContratoPagosList = pcContratoPagosList;
    }

    @XmlTransient
    public List<PcContratoAdjuntos> getPcContratoAdjuntosList() {
        return pcContratoAdjuntosList;
    }

    public void setPcContratoAdjuntosList(List<PcContratoAdjuntos> pcContratoAdjuntosList) {
        this.pcContratoAdjuntosList = pcContratoAdjuntosList;
    }

    @XmlTransient
    public List<PcContratoObligaciones> getPcContratoObligacionesList() {
        return pcContratoObligacionesList;
    }

    public void setPcContratoObligacionesList(List<PcContratoObligaciones> pcContratoObligacionesList) {
        this.pcContratoObligacionesList = pcContratoObligacionesList;
    }

    @XmlTransient
    public List<PcContratoSupervisores> getPcContratoSupervisoresList() {
        return pcContratoSupervisoresList;
    }

    public void setPcContratoSupervisoresList(List<PcContratoSupervisores> pcContratoSupervisoresList) {
        this.pcContratoSupervisoresList = pcContratoSupervisoresList;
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
        if (!(object instanceof PcContratos)) {
            return false;
        }
        PcContratos other = (PcContratos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.PcContratos[ id=" + id + " ]";
    }
    
}
