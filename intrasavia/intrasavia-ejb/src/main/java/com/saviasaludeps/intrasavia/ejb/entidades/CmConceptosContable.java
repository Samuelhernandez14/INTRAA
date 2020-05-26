/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author drgiraldo
 */
@Entity
@Table(name = "cm_conceptos_contable", catalog = "intra_savia", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmConceptosContable.findAll", query = "SELECT c FROM CmConceptosContable c")
    , @NamedQuery(name = "CmConceptosContable.findById", query = "SELECT c FROM CmConceptosContable c WHERE c.id = :id")
    , @NamedQuery(name = "CmConceptosContable.findByIdConcepto", query = "SELECT c FROM CmConceptosContable c WHERE c.idConcepto = :idConcepto")
    , @NamedQuery(name = "CmConceptosContable.findByNombreConcepto", query = "SELECT c FROM CmConceptosContable c WHERE c.nombreConcepto = :nombreConcepto")
    , @NamedQuery(name = "CmConceptosContable.findByProncentaje", query = "SELECT c FROM CmConceptosContable c WHERE c.proncentaje = :proncentaje")
    , @NamedQuery(name = "CmConceptosContable.findByConsecutivoitem", query = "SELECT c FROM CmConceptosContable c WHERE c.consecutivoitem = :consecutivoitem")
    , @NamedQuery(name = "CmConceptosContable.findByMinicipioAfiliado", query = "SELECT c FROM CmConceptosContable c WHERE c.minicipioAfiliado = :minicipioAfiliado")
    , @NamedQuery(name = "CmConceptosContable.findByFechaHoraCrea", query = "SELECT c FROM CmConceptosContable c WHERE c.fechaHoraCrea = :fechaHoraCrea")})
public class CmConceptosContable implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "id_concepto")
    private Integer idConcepto;
    @Size(max = 45)
    @Column(name = "nombre_concepto")
    private String nombreConcepto;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "proncentaje")
    private BigDecimal proncentaje;
    @Size(max = 16)
    @Column(name = "Consecutivo_item")
    private String consecutivoitem;
    @Size(max = 512)
    @Column(name = "minicipio_afiliado")
    private String minicipioAfiliado;
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;

    public CmConceptosContable() {
    }

    public CmConceptosContable(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(Integer idConcepto) {
        this.idConcepto = idConcepto;
    }

    public String getNombreConcepto() {
        return nombreConcepto;
    }

    public void setNombreConcepto(String nombreConcepto) {
        this.nombreConcepto = nombreConcepto;
    }

    public BigDecimal getProncentaje() {
        return proncentaje;
    }

    public void setProncentaje(BigDecimal proncentaje) {
        this.proncentaje = proncentaje;
    }

    public String getConsecutivoitem() {
        return consecutivoitem;
    }

    public void setConsecutivoitem(String consecutivoitem) {
        this.consecutivoitem = consecutivoitem;
    }

    public String getMinicipioAfiliado() {
        return minicipioAfiliado;
    }

    public void setMinicipioAfiliado(String minicipioAfiliado) {
        this.minicipioAfiliado = minicipioAfiliado;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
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
        if (!(object instanceof CmConceptosContable)) {
            return false;
        }
        CmConceptosContable other = (CmConceptosContable) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.CmConceptosContable[ id=" + id + " ]";
    }
    
}
