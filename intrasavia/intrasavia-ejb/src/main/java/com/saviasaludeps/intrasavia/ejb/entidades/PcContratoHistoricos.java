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
@Table(name = "pc_contrato_historicos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PcContratoHistoricos.findAll", query = "SELECT p FROM PcContratoHistoricos p"),
    @NamedQuery(name = "PcContratoHistoricos.findById", query = "SELECT p FROM PcContratoHistoricos p WHERE p.id = :id"),
    @NamedQuery(name = "PcContratoHistoricos.findByMaeTipoEspecificacion", query = "SELECT p FROM PcContratoHistoricos p WHERE p.maeTipoEspecificacion = :maeTipoEspecificacion"),
    @NamedQuery(name = "PcContratoHistoricos.findByNombre", query = "SELECT p FROM PcContratoHistoricos p WHERE p.nombre = :nombre"),
    @NamedQuery(name = "PcContratoHistoricos.findByEncabezado", query = "SELECT p FROM PcContratoHistoricos p WHERE p.encabezado = :encabezado"),
    @NamedQuery(name = "PcContratoHistoricos.findByFechaInicio", query = "SELECT p FROM PcContratoHistoricos p WHERE p.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "PcContratoHistoricos.findByFechaFin", query = "SELECT p FROM PcContratoHistoricos p WHERE p.fechaFin = :fechaFin"),
    @NamedQuery(name = "PcContratoHistoricos.findByValor", query = "SELECT p FROM PcContratoHistoricos p WHERE p.valor = :valor"),
    @NamedQuery(name = "PcContratoHistoricos.findByUsuarioCrea", query = "SELECT p FROM PcContratoHistoricos p WHERE p.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "PcContratoHistoricos.findByTerminalCrea", query = "SELECT p FROM PcContratoHistoricos p WHERE p.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "PcContratoHistoricos.findByFechaHoraCrea", query = "SELECT p FROM PcContratoHistoricos p WHERE p.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "PcContratoHistoricos.findByUsuarioModifica", query = "SELECT p FROM PcContratoHistoricos p WHERE p.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "PcContratoHistoricos.findByTerminalModifica", query = "SELECT p FROM PcContratoHistoricos p WHERE p.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "PcContratoHistoricos.findByFechaHoraModifica", query = "SELECT p FROM PcContratoHistoricos p WHERE p.fechaHoraModifica = :fechaHoraModifica")})
public class PcContratoHistoricos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_tipo_especificacion")
    private int maeTipoEspecificacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 4096)
    @Column(name = "encabezado")
    private String encabezado;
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
    @Column(name = "valor")
    private BigDecimal valor;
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
    @JoinColumn(name = "pc_contratos_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private PcContratos pcContratosId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "pcContratoHistoricosId", fetch = FetchType.LAZY)
    private List<PcContratoItems> pcContratoItemsList;

    public PcContratoHistoricos() {
    }

    public PcContratoHistoricos(Integer id) {
        this.id = id;
    }

    public PcContratoHistoricos(Integer id, int maeTipoEspecificacion, String nombre, String encabezado, Date fechaInicio, Date fechaFin, BigDecimal valor, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.maeTipoEspecificacion = maeTipoEspecificacion;
        this.nombre = nombre;
        this.encabezado = encabezado;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.valor = valor;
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

    public int getMaeTipoEspecificacion() {
        return maeTipoEspecificacion;
    }

    public void setMaeTipoEspecificacion(int maeTipoEspecificacion) {
        this.maeTipoEspecificacion = maeTipoEspecificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEncabezado() {
        return encabezado;
    }

    public void setEncabezado(String encabezado) {
        this.encabezado = encabezado;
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

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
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

    public PcContratos getPcContratosId() {
        return pcContratosId;
    }

    public void setPcContratosId(PcContratos pcContratosId) {
        this.pcContratosId = pcContratosId;
    }

    @XmlTransient
    public List<PcContratoItems> getPcContratoItemsList() {
        return pcContratoItemsList;
    }

    public void setPcContratoItemsList(List<PcContratoItems> pcContratoItemsList) {
        this.pcContratoItemsList = pcContratoItemsList;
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
        if (!(object instanceof PcContratoHistoricos)) {
            return false;
        }
        PcContratoHistoricos other = (PcContratoHistoricos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.PcContratoHistoricos[ id=" + id + " ]";
    }
    
}
