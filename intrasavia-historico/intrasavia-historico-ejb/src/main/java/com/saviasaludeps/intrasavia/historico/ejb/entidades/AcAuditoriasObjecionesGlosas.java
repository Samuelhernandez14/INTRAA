/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigInteger;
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
@Table(name = "ac_auditorias_objeciones_glosas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AcAuditoriasObjecionesGlosas.findAll", query = "SELECT a FROM AcAuditoriasObjecionesGlosas a"),
    @NamedQuery(name = "AcAuditoriasObjecionesGlosas.findByIdObjecionGlosa", query = "SELECT a FROM AcAuditoriasObjecionesGlosas a WHERE a.idObjecionGlosa = :idObjecionGlosa"),
    @NamedQuery(name = "AcAuditoriasObjecionesGlosas.findByConsecutivoGlosa", query = "SELECT a FROM AcAuditoriasObjecionesGlosas a WHERE a.consecutivoGlosa = :consecutivoGlosa"),
    @NamedQuery(name = "AcAuditoriasObjecionesGlosas.findByNumAuditoria", query = "SELECT a FROM AcAuditoriasObjecionesGlosas a WHERE a.numAuditoria = :numAuditoria"),
    @NamedQuery(name = "AcAuditoriasObjecionesGlosas.findByConsecutivoProcedimiento", query = "SELECT a FROM AcAuditoriasObjecionesGlosas a WHERE a.consecutivoProcedimiento = :consecutivoProcedimiento"),
    @NamedQuery(name = "AcAuditoriasObjecionesGlosas.findByMedicoTratante", query = "SELECT a FROM AcAuditoriasObjecionesGlosas a WHERE a.medicoTratante = :medicoTratante"),
    @NamedQuery(name = "AcAuditoriasObjecionesGlosas.findByObjecion", query = "SELECT a FROM AcAuditoriasObjecionesGlosas a WHERE a.objecion = :objecion"),
    @NamedQuery(name = "AcAuditoriasObjecionesGlosas.findByFactura", query = "SELECT a FROM AcAuditoriasObjecionesGlosas a WHERE a.factura = :factura"),
    @NamedQuery(name = "AcAuditoriasObjecionesGlosas.findByValor", query = "SELECT a FROM AcAuditoriasObjecionesGlosas a WHERE a.valor = :valor"),
    @NamedQuery(name = "AcAuditoriasObjecionesGlosas.findByFecProcesoObjecion", query = "SELECT a FROM AcAuditoriasObjecionesGlosas a WHERE a.fecProcesoObjecion = :fecProcesoObjecion")})
public class AcAuditoriasObjecionesGlosas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_objecion_glosa")
    private Integer idObjecionGlosa;
    @Basic(optional = false)
    @NotNull
    @Column(name = "consecutivo_glosa")
    private BigInteger consecutivoGlosa;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_auditoria")
    private long numAuditoria;
    @Basic(optional = false)
    @NotNull
    @Column(name = "consecutivo_procedimiento")
    private BigInteger consecutivoProcedimiento;
    @Size(max = 200)
    @Column(name = "medico_tratante")
    private String medicoTratante;
    @Size(max = 2000)
    @Column(name = "objecion")
    private String objecion;
    @Size(max = 20)
    @Column(name = "factura")
    private String factura;
    @Size(max = 20)
    @Column(name = "valor")
    private String valor;
    @Column(name = "fec_proceso_objecion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecProcesoObjecion;
    @JoinColumn(name = "id_auditoria", referencedColumnName = "id_auditoria")
    @ManyToOne(fetch = FetchType.LAZY)
    private AcAuditorias idAuditoria;
    @JoinColumn(name = "id_procedimiento", referencedColumnName = "id_procedimiento")
    @ManyToOne(fetch = FetchType.LAZY)
    private AcAuditoriasProcedimientos idProcedimiento;

    public AcAuditoriasObjecionesGlosas() {
    }

    public AcAuditoriasObjecionesGlosas(Integer idObjecionGlosa) {
        this.idObjecionGlosa = idObjecionGlosa;
    }

    public AcAuditoriasObjecionesGlosas(Integer idObjecionGlosa, BigInteger consecutivoGlosa, long numAuditoria, BigInteger consecutivoProcedimiento) {
        this.idObjecionGlosa = idObjecionGlosa;
        this.consecutivoGlosa = consecutivoGlosa;
        this.numAuditoria = numAuditoria;
        this.consecutivoProcedimiento = consecutivoProcedimiento;
    }

    public Integer getIdObjecionGlosa() {
        return idObjecionGlosa;
    }

    public void setIdObjecionGlosa(Integer idObjecionGlosa) {
        this.idObjecionGlosa = idObjecionGlosa;
    }

    public BigInteger getConsecutivoGlosa() {
        return consecutivoGlosa;
    }

    public void setConsecutivoGlosa(BigInteger consecutivoGlosa) {
        this.consecutivoGlosa = consecutivoGlosa;
    }

    public long getNumAuditoria() {
        return numAuditoria;
    }

    public void setNumAuditoria(long numAuditoria) {
        this.numAuditoria = numAuditoria;
    }

    public BigInteger getConsecutivoProcedimiento() {
        return consecutivoProcedimiento;
    }

    public void setConsecutivoProcedimiento(BigInteger consecutivoProcedimiento) {
        this.consecutivoProcedimiento = consecutivoProcedimiento;
    }

    public String getMedicoTratante() {
        return medicoTratante;
    }

    public void setMedicoTratante(String medicoTratante) {
        this.medicoTratante = medicoTratante;
    }

    public String getObjecion() {
        return objecion;
    }

    public void setObjecion(String objecion) {
        this.objecion = objecion;
    }

    public String getFactura() {
        return factura;
    }

    public void setFactura(String factura) {
        this.factura = factura;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public Date getFecProcesoObjecion() {
        return fecProcesoObjecion;
    }

    public void setFecProcesoObjecion(Date fecProcesoObjecion) {
        this.fecProcesoObjecion = fecProcesoObjecion;
    }

    public AcAuditorias getIdAuditoria() {
        return idAuditoria;
    }

    public void setIdAuditoria(AcAuditorias idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    public AcAuditoriasProcedimientos getIdProcedimiento() {
        return idProcedimiento;
    }

    public void setIdProcedimiento(AcAuditoriasProcedimientos idProcedimiento) {
        this.idProcedimiento = idProcedimiento;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idObjecionGlosa != null ? idObjecionGlosa.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AcAuditoriasObjecionesGlosas)) {
            return false;
        }
        AcAuditoriasObjecionesGlosas other = (AcAuditoriasObjecionesGlosas) object;
        if ((this.idObjecionGlosa == null && other.idObjecionGlosa != null) || (this.idObjecionGlosa != null && !this.idObjecionGlosa.equals(other.idObjecionGlosa))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AcAuditoriasObjecionesGlosas[ idObjecionGlosa=" + idObjecionGlosa + " ]";
    }
    
}
