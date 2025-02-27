/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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
 * @author sgiraldov
 */
@Entity
@Table(name = "co_contratos_ips_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CoContratosIpsDetalle.findAll", query = "SELECT c FROM CoContratosIpsDetalle c"),
    @NamedQuery(name = "CoContratosIpsDetalle.findByIdContratoIpsDetalle", query = "SELECT c FROM CoContratosIpsDetalle c WHERE c.idContratoIpsDetalle = :idContratoIpsDetalle"),
    @NamedQuery(name = "CoContratosIpsDetalle.findByNumContrato", query = "SELECT c FROM CoContratosIpsDetalle c WHERE c.numContrato = :numContrato"),
    @NamedQuery(name = "CoContratosIpsDetalle.findByRegional", query = "SELECT c FROM CoContratosIpsDetalle c WHERE c.regional = :regional"),
    @NamedQuery(name = "CoContratosIpsDetalle.findByModeloContratado", query = "SELECT c FROM CoContratosIpsDetalle c WHERE c.modeloContratado = :modeloContratado"),
    @NamedQuery(name = "CoContratosIpsDetalle.findByCodServicio", query = "SELECT c FROM CoContratosIpsDetalle c WHERE c.codServicio = :codServicio"),
    @NamedQuery(name = "CoContratosIpsDetalle.findByGrupoServicio", query = "SELECT c FROM CoContratosIpsDetalle c WHERE c.grupoServicio = :grupoServicio"),
    @NamedQuery(name = "CoContratosIpsDetalle.findByFecInicial", query = "SELECT c FROM CoContratosIpsDetalle c WHERE c.fecInicial = :fecInicial"),
    @NamedQuery(name = "CoContratosIpsDetalle.findByFecFinal", query = "SELECT c FROM CoContratosIpsDetalle c WHERE c.fecFinal = :fecFinal"),
    @NamedQuery(name = "CoContratosIpsDetalle.findByPeriodoTarifa", query = "SELECT c FROM CoContratosIpsDetalle c WHERE c.periodoTarifa = :periodoTarifa"),
    @NamedQuery(name = "CoContratosIpsDetalle.findByValorBase", query = "SELECT c FROM CoContratosIpsDetalle c WHERE c.valorBase = :valorBase"),
    @NamedQuery(name = "CoContratosIpsDetalle.findByPorcVariacion", query = "SELECT c FROM CoContratosIpsDetalle c WHERE c.porcVariacion = :porcVariacion"),
    @NamedQuery(name = "CoContratosIpsDetalle.findByValorContratado", query = "SELECT c FROM CoContratosIpsDetalle c WHERE c.valorContratado = :valorContratado"),
    @NamedQuery(name = "CoContratosIpsDetalle.findByObsServicio", query = "SELECT c FROM CoContratosIpsDetalle c WHERE c.obsServicio = :obsServicio"),
    @NamedQuery(name = "CoContratosIpsDetalle.findByEstado", query = "SELECT c FROM CoContratosIpsDetalle c WHERE c.estado = :estado")})
public class CoContratosIpsDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_contrato_ips_detalle")
    private Integer idContratoIpsDetalle;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "num_contrato")
    private String numContrato;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "regional")
    private String regional;
    @Basic(optional = false)
    @NotNull
    @Column(name = "modelo_contratado")
    private int modeloContratado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "cod_servicio")
    private String codServicio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "grupo_servicio")
    private String grupoServicio;
    @Column(name = "fec_inicial")
    @Temporal(TemporalType.DATE)
    private Date fecInicial;
    @Column(name = "fec_final")
    @Temporal(TemporalType.DATE)
    private Date fecFinal;
    @Basic(optional = false)
    @NotNull
    @Column(name = "periodo_tarifa")
    private short periodoTarifa;
    @Column(name = "valor_base")
    private Long valorBase;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "porc_variacion")
    private BigDecimal porcVariacion;
    @Column(name = "valor_contratado")
    private Long valorContratado;
    @Size(max = 1024)
    @Column(name = "obs_servicio")
    private String obsServicio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "estado")
    private String estado;
    @JoinColumn(name = "id_manual_tarifario", referencedColumnName = "id_manual_tarifario")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaManualesTarifarios idManualTarifario;
    @JoinColumn(name = "id_contrato_ips", referencedColumnName = "id_contrato_ips")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoContratosIps idContratoIps;
    @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaServicios idServicio;

    public CoContratosIpsDetalle() {
    }

    public CoContratosIpsDetalle(Integer idContratoIpsDetalle) {
        this.idContratoIpsDetalle = idContratoIpsDetalle;
    }

    public CoContratosIpsDetalle(Integer idContratoIpsDetalle, String numContrato, String regional, int modeloContratado, String codServicio, String grupoServicio, short periodoTarifa, String estado) {
        this.idContratoIpsDetalle = idContratoIpsDetalle;
        this.numContrato = numContrato;
        this.regional = regional;
        this.modeloContratado = modeloContratado;
        this.codServicio = codServicio;
        this.grupoServicio = grupoServicio;
        this.periodoTarifa = periodoTarifa;
        this.estado = estado;
    }

    public Integer getIdContratoIpsDetalle() {
        return idContratoIpsDetalle;
    }

    public void setIdContratoIpsDetalle(Integer idContratoIpsDetalle) {
        this.idContratoIpsDetalle = idContratoIpsDetalle;
    }

    public String getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(String numContrato) {
        this.numContrato = numContrato;
    }

    public String getRegional() {
        return regional;
    }

    public void setRegional(String regional) {
        this.regional = regional;
    }

    public int getModeloContratado() {
        return modeloContratado;
    }

    public void setModeloContratado(int modeloContratado) {
        this.modeloContratado = modeloContratado;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getGrupoServicio() {
        return grupoServicio;
    }

    public void setGrupoServicio(String grupoServicio) {
        this.grupoServicio = grupoServicio;
    }

    public Date getFecInicial() {
        return fecInicial;
    }

    public void setFecInicial(Date fecInicial) {
        this.fecInicial = fecInicial;
    }

    public Date getFecFinal() {
        return fecFinal;
    }

    public void setFecFinal(Date fecFinal) {
        this.fecFinal = fecFinal;
    }

    public short getPeriodoTarifa() {
        return periodoTarifa;
    }

    public void setPeriodoTarifa(short periodoTarifa) {
        this.periodoTarifa = periodoTarifa;
    }

    public Long getValorBase() {
        return valorBase;
    }

    public void setValorBase(Long valorBase) {
        this.valorBase = valorBase;
    }

    public BigDecimal getPorcVariacion() {
        return porcVariacion;
    }

    public void setPorcVariacion(BigDecimal porcVariacion) {
        this.porcVariacion = porcVariacion;
    }

    public Long getValorContratado() {
        return valorContratado;
    }

    public void setValorContratado(Long valorContratado) {
        this.valorContratado = valorContratado;
    }

    public String getObsServicio() {
        return obsServicio;
    }

    public void setObsServicio(String obsServicio) {
        this.obsServicio = obsServicio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public MaManualesTarifarios getIdManualTarifario() {
        return idManualTarifario;
    }

    public void setIdManualTarifario(MaManualesTarifarios idManualTarifario) {
        this.idManualTarifario = idManualTarifario;
    }

    public CoContratosIps getIdContratoIps() {
        return idContratoIps;
    }

    public void setIdContratoIps(CoContratosIps idContratoIps) {
        this.idContratoIps = idContratoIps;
    }

    public MaServicios getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(MaServicios idServicio) {
        this.idServicio = idServicio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idContratoIpsDetalle != null ? idContratoIpsDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CoContratosIpsDetalle)) {
            return false;
        }
        CoContratosIpsDetalle other = (CoContratosIpsDetalle) object;
        if ((this.idContratoIpsDetalle == null && other.idContratoIpsDetalle != null) || (this.idContratoIpsDetalle != null && !this.idContratoIpsDetalle.equals(other.idContratoIpsDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CoContratosIpsDetalle[ idContratoIpsDetalle=" + idContratoIpsDetalle + " ]";
    }
    
}
