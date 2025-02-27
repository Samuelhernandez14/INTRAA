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
@Table(name = "cm_respuestas_glosas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmRespuestasGlosas.findAll", query = "SELECT c FROM CmRespuestasGlosas c"),
    @NamedQuery(name = "CmRespuestasGlosas.findByIdRespuestasGlosas", query = "SELECT c FROM CmRespuestasGlosas c WHERE c.idRespuestasGlosas = :idRespuestasGlosas"),
    @NamedQuery(name = "CmRespuestasGlosas.findByNumRadicaGlosa", query = "SELECT c FROM CmRespuestasGlosas c WHERE c.numRadicaGlosa = :numRadicaGlosa"),
    @NamedQuery(name = "CmRespuestasGlosas.findByNumRadica", query = "SELECT c FROM CmRespuestasGlosas c WHERE c.numRadica = :numRadica"),
    @NamedQuery(name = "CmRespuestasGlosas.findByValorRespuestaGlosa", query = "SELECT c FROM CmRespuestasGlosas c WHERE c.valorRespuestaGlosa = :valorRespuestaGlosa"),
    @NamedQuery(name = "CmRespuestasGlosas.findByValorAceptadoEpsRespuestaGlosa", query = "SELECT c FROM CmRespuestasGlosas c WHERE c.valorAceptadoEpsRespuestaGlosa = :valorAceptadoEpsRespuestaGlosa"),
    @NamedQuery(name = "CmRespuestasGlosas.findByValorAceptadoIpsRespuestaGlosa", query = "SELECT c FROM CmRespuestasGlosas c WHERE c.valorAceptadoIpsRespuestaGlosa = :valorAceptadoIpsRespuestaGlosa"),
    @NamedQuery(name = "CmRespuestasGlosas.findByFecCobroGlosa", query = "SELECT c FROM CmRespuestasGlosas c WHERE c.fecCobroGlosa = :fecCobroGlosa"),
    @NamedQuery(name = "CmRespuestasGlosas.findByFecRadicacionRespuestaGlosa", query = "SELECT c FROM CmRespuestasGlosas c WHERE c.fecRadicacionRespuestaGlosa = :fecRadicacionRespuestaGlosa"),
    @NamedQuery(name = "CmRespuestasGlosas.findByFecProcesoRespuestaGlosa", query = "SELECT c FROM CmRespuestasGlosas c WHERE c.fecProcesoRespuestaGlosa = :fecProcesoRespuestaGlosa"),
    @NamedQuery(name = "CmRespuestasGlosas.findByFecContableRespuestaGlosa", query = "SELECT c FROM CmRespuestasGlosas c WHERE c.fecContableRespuestaGlosa = :fecContableRespuestaGlosa"),
    @NamedQuery(name = "CmRespuestasGlosas.findByDocumentoRespuestaGlosa", query = "SELECT c FROM CmRespuestasGlosas c WHERE c.documentoRespuestaGlosa = :documentoRespuestaGlosa"),
    @NamedQuery(name = "CmRespuestasGlosas.findByEstadoRespuestaGlosa", query = "SELECT c FROM CmRespuestasGlosas c WHERE c.estadoRespuestaGlosa = :estadoRespuestaGlosa"),
    @NamedQuery(name = "CmRespuestasGlosas.findByObsRespuestaGlosa", query = "SELECT c FROM CmRespuestasGlosas c WHERE c.obsRespuestaGlosa = :obsRespuestaGlosa")})
public class CmRespuestasGlosas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_respuestas_glosas")
    private Integer idRespuestasGlosas;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_radica_glosa")
    private BigInteger numRadicaGlosa;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_radica")
    private BigInteger numRadica;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "valor_respuesta_glosa")
    private BigDecimal valorRespuestaGlosa;
    @Column(name = "valor_aceptado_eps_respuesta_glosa")
    private BigDecimal valorAceptadoEpsRespuestaGlosa;
    @Column(name = "valor_aceptado_ips_respuesta_glosa")
    private BigDecimal valorAceptadoIpsRespuestaGlosa;
    @Column(name = "fec_cobro_glosa")
    @Temporal(TemporalType.DATE)
    private Date fecCobroGlosa;
    @Column(name = "fec_radicacion_respuesta_glosa")
    @Temporal(TemporalType.DATE)
    private Date fecRadicacionRespuestaGlosa;
    @Column(name = "fec_proceso_respuesta_glosa")
    @Temporal(TemporalType.DATE)
    private Date fecProcesoRespuestaGlosa;
    @Column(name = "fec_contable_respuesta_glosa")
    @Temporal(TemporalType.DATE)
    private Date fecContableRespuestaGlosa;
    @Size(max = 20)
    @Column(name = "documento_respuesta_glosa")
    private String documentoRespuestaGlosa;
    @Size(max = 50)
    @Column(name = "estado_respuesta_glosa")
    private String estadoRespuestaGlosa;
    @Size(max = 500)
    @Column(name = "obs_respuesta_glosa")
    private String obsRespuestaGlosa;
    @JoinColumn(name = "id_cuenta_medica", referencedColumnName = "id_cuenta_medica")
    @ManyToOne(fetch = FetchType.LAZY)
    private CmCuentasMedicas idCuentaMedica;
    @OneToMany(mappedBy = "idRespuestaGlosa", fetch = FetchType.LAZY)
    private List<CmRespuestasGlosasDetalles> cmRespuestasGlosasDetallesList;

    public CmRespuestasGlosas() {
    }

    public CmRespuestasGlosas(Integer idRespuestasGlosas) {
        this.idRespuestasGlosas = idRespuestasGlosas;
    }

    public CmRespuestasGlosas(Integer idRespuestasGlosas, BigInteger numRadicaGlosa, BigInteger numRadica) {
        this.idRespuestasGlosas = idRespuestasGlosas;
        this.numRadicaGlosa = numRadicaGlosa;
        this.numRadica = numRadica;
    }

    public Integer getIdRespuestasGlosas() {
        return idRespuestasGlosas;
    }

    public void setIdRespuestasGlosas(Integer idRespuestasGlosas) {
        this.idRespuestasGlosas = idRespuestasGlosas;
    }

    public BigInteger getNumRadicaGlosa() {
        return numRadicaGlosa;
    }

    public void setNumRadicaGlosa(BigInteger numRadicaGlosa) {
        this.numRadicaGlosa = numRadicaGlosa;
    }

    public BigInteger getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(BigInteger numRadica) {
        this.numRadica = numRadica;
    }

    public BigDecimal getValorRespuestaGlosa() {
        return valorRespuestaGlosa;
    }

    public void setValorRespuestaGlosa(BigDecimal valorRespuestaGlosa) {
        this.valorRespuestaGlosa = valorRespuestaGlosa;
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

    public Date getFecCobroGlosa() {
        return fecCobroGlosa;
    }

    public void setFecCobroGlosa(Date fecCobroGlosa) {
        this.fecCobroGlosa = fecCobroGlosa;
    }

    public Date getFecRadicacionRespuestaGlosa() {
        return fecRadicacionRespuestaGlosa;
    }

    public void setFecRadicacionRespuestaGlosa(Date fecRadicacionRespuestaGlosa) {
        this.fecRadicacionRespuestaGlosa = fecRadicacionRespuestaGlosa;
    }

    public Date getFecProcesoRespuestaGlosa() {
        return fecProcesoRespuestaGlosa;
    }

    public void setFecProcesoRespuestaGlosa(Date fecProcesoRespuestaGlosa) {
        this.fecProcesoRespuestaGlosa = fecProcesoRespuestaGlosa;
    }

    public Date getFecContableRespuestaGlosa() {
        return fecContableRespuestaGlosa;
    }

    public void setFecContableRespuestaGlosa(Date fecContableRespuestaGlosa) {
        this.fecContableRespuestaGlosa = fecContableRespuestaGlosa;
    }

    public String getDocumentoRespuestaGlosa() {
        return documentoRespuestaGlosa;
    }

    public void setDocumentoRespuestaGlosa(String documentoRespuestaGlosa) {
        this.documentoRespuestaGlosa = documentoRespuestaGlosa;
    }

    public String getEstadoRespuestaGlosa() {
        return estadoRespuestaGlosa;
    }

    public void setEstadoRespuestaGlosa(String estadoRespuestaGlosa) {
        this.estadoRespuestaGlosa = estadoRespuestaGlosa;
    }

    public String getObsRespuestaGlosa() {
        return obsRespuestaGlosa;
    }

    public void setObsRespuestaGlosa(String obsRespuestaGlosa) {
        this.obsRespuestaGlosa = obsRespuestaGlosa;
    }

    public CmCuentasMedicas getIdCuentaMedica() {
        return idCuentaMedica;
    }

    public void setIdCuentaMedica(CmCuentasMedicas idCuentaMedica) {
        this.idCuentaMedica = idCuentaMedica;
    }

    @XmlTransient
    public List<CmRespuestasGlosasDetalles> getCmRespuestasGlosasDetallesList() {
        return cmRespuestasGlosasDetallesList;
    }

    public void setCmRespuestasGlosasDetallesList(List<CmRespuestasGlosasDetalles> cmRespuestasGlosasDetallesList) {
        this.cmRespuestasGlosasDetallesList = cmRespuestasGlosasDetallesList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idRespuestasGlosas != null ? idRespuestasGlosas.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmRespuestasGlosas)) {
            return false;
        }
        CmRespuestasGlosas other = (CmRespuestasGlosas) object;
        if ((this.idRespuestasGlosas == null && other.idRespuestasGlosas != null) || (this.idRespuestasGlosas != null && !this.idRespuestasGlosas.equals(other.idRespuestasGlosas))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmRespuestasGlosas[ idRespuestasGlosas=" + idRespuestasGlosas + " ]";
    }
    
}
