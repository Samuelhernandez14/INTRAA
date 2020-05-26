/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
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
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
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
 * @author drgiraldo
 */
@Entity
@Table(name = "cm_conceptos_contables", catalog = "intra_savia", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmConceptosContables.findAll", query = "SELECT c FROM CmConceptosContables c")
    , @NamedQuery(name = "CmConceptosContables.findById", query = "SELECT c FROM CmConceptosContables c WHERE c.id = :id")
    , @NamedQuery(name = "CmConceptosContables.findByIdConcepto", query = "SELECT c FROM CmConceptosContables c WHERE c.idConcepto = :idConcepto")
    , @NamedQuery(name = "CmConceptosContables.findByNombreConcepto", query = "SELECT c FROM CmConceptosContables c WHERE c.nombreConcepto = :nombreConcepto")
    , @NamedQuery(name = "CmConceptosContables.findByPorcentaje", query = "SELECT c FROM CmConceptosContables c WHERE c.porcentaje = :porcentaje")
    , @NamedQuery(name = "CmConceptosContables.findByCodigoMunicipio", query = "SELECT c FROM CmConceptosContables c WHERE c.codigoMunicipio = :codigoMunicipio")
    , @NamedQuery(name = "CmConceptosContables.findByMunicipioAfiliado", query = "SELECT c FROM CmConceptosContables c WHERE c.municipioAfiliado = :municipioAfiliado")
    , @NamedQuery(name = "CmConceptosContables.findByUsuarioCrea", query = "SELECT c FROM CmConceptosContables c WHERE c.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "CmConceptosContables.findByTerminalCrea", query = "SELECT c FROM CmConceptosContables c WHERE c.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "CmConceptosContables.findByFechaHoraCrea", query = "SELECT c FROM CmConceptosContables c WHERE c.fechaHoraCrea = :fechaHoraCrea")})
public class CmConceptosContables implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_concepto")
    private int idConcepto;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "nombre_concepto")
    private String nombreConcepto;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "porcentaje")
    private BigDecimal porcentaje;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 32)
    @Column(name = "codigo_municipio")
    private String codigoMunicipio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "municipio_afiliado")
    private String municipioAfiliado;
    @Size(max = 128)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Size(max = 16)
    @Column(name = "terminal_crea")
    private String terminalCrea;
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cmConceptosContablesId")
    private List<CmDetalles> cmDetallesList;

    public CmConceptosContables() {
    }

    public CmConceptosContables(Integer id) {
        this.id = id;
    }

    public CmConceptosContables(Integer id, int idConcepto, String nombreConcepto, BigDecimal porcentaje, String codigoMunicipio, String municipioAfiliado) {
        this.id = id;
        this.idConcepto = idConcepto;
        this.nombreConcepto = nombreConcepto;
        this.porcentaje = porcentaje;
        this.codigoMunicipio = codigoMunicipio;
        this.municipioAfiliado = municipioAfiliado;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(int idConcepto) {
        this.idConcepto = idConcepto;
    }

    public String getNombreConcepto() {
        return nombreConcepto;
    }

    public void setNombreConcepto(String nombreConcepto) {
        this.nombreConcepto = nombreConcepto;
    }

    public BigDecimal getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(BigDecimal porcentaje) {
        this.porcentaje = porcentaje;
    }

    public String getCodigoMunicipio() {
        return codigoMunicipio;
    }

    public void setCodigoMunicipio(String codigoMunicipio) {
        this.codigoMunicipio = codigoMunicipio;
    }

    public String getMunicipioAfiliado() {
        return municipioAfiliado;
    }

    public void setMunicipioAfiliado(String municipioAfiliado) {
        this.municipioAfiliado = municipioAfiliado;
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

    @XmlTransient
    public List<CmDetalles> getCmDetallesList() {
        return cmDetallesList;
    }

    public void setCmDetallesList(List<CmDetalles> cmDetallesList) {
        this.cmDetallesList = cmDetallesList;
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
        if (!(object instanceof CmConceptosContables)) {
            return false;
        }
        CmConceptosContables other = (CmConceptosContables) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.CmConceptosContables[ id=" + id + " ]";
    }
    
}
