/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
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
@Table(name = "re_detalle_aval")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ReDetalleAval.findAll", query = "SELECT r FROM ReDetalleAval r"),
    @NamedQuery(name = "ReDetalleAval.findByIdDetalleAval", query = "SELECT r FROM ReDetalleAval r WHERE r.idDetalleAval = :idDetalleAval"),
    @NamedQuery(name = "ReDetalleAval.findByTipoPrestacion", query = "SELECT r FROM ReDetalleAval r WHERE r.tipoPrestacion = :tipoPrestacion"),
    @NamedQuery(name = "ReDetalleAval.findByNumAval", query = "SELECT r FROM ReDetalleAval r WHERE r.numAval = :numAval"),
    @NamedQuery(name = "ReDetalleAval.findByNumEnvio", query = "SELECT r FROM ReDetalleAval r WHERE r.numEnvio = :numEnvio"),
    @NamedQuery(name = "ReDetalleAval.findByNumRecobro", query = "SELECT r FROM ReDetalleAval r WHERE r.numRecobro = :numRecobro"),
    @NamedQuery(name = "ReDetalleAval.findByValorRecobro", query = "SELECT r FROM ReDetalleAval r WHERE r.valorRecobro = :valorRecobro"),
    @NamedQuery(name = "ReDetalleAval.findByValorTotalObjeciones", query = "SELECT r FROM ReDetalleAval r WHERE r.valorTotalObjeciones = :valorTotalObjeciones"),
    @NamedQuery(name = "ReDetalleAval.findByValorNoAcuerdo", query = "SELECT r FROM ReDetalleAval r WHERE r.valorNoAcuerdo = :valorNoAcuerdo"),
    @NamedQuery(name = "ReDetalleAval.findByValorAceptadoSssa", query = "SELECT r FROM ReDetalleAval r WHERE r.valorAceptadoSssa = :valorAceptadoSssa"),
    @NamedQuery(name = "ReDetalleAval.findByValorEnSap", query = "SELECT r FROM ReDetalleAval r WHERE r.valorEnSap = :valorEnSap"),
    @NamedQuery(name = "ReDetalleAval.findBySapNumDocumento", query = "SELECT r FROM ReDetalleAval r WHERE r.sapNumDocumento = :sapNumDocumento"),
    @NamedQuery(name = "ReDetalleAval.findBySapCompensacion", query = "SELECT r FROM ReDetalleAval r WHERE r.sapCompensacion = :sapCompensacion"),
    @NamedQuery(name = "ReDetalleAval.findByFecDocumento", query = "SELECT r FROM ReDetalleAval r WHERE r.fecDocumento = :fecDocumento"),
    @NamedQuery(name = "ReDetalleAval.findByFecCompensacion", query = "SELECT r FROM ReDetalleAval r WHERE r.fecCompensacion = :fecCompensacion"),
    @NamedQuery(name = "ReDetalleAval.findByDifCuentamedicaSap", query = "SELECT r FROM ReDetalleAval r WHERE r.difCuentamedicaSap = :difCuentamedicaSap"),
    @NamedQuery(name = "ReDetalleAval.findByObservacion", query = "SELECT r FROM ReDetalleAval r WHERE r.observacion = :observacion"),
    @NamedQuery(name = "ReDetalleAval.findByTipoId", query = "SELECT r FROM ReDetalleAval r WHERE r.tipoId = :tipoId"),
    @NamedQuery(name = "ReDetalleAval.findByNumeroId", query = "SELECT r FROM ReDetalleAval r WHERE r.numeroId = :numeroId"),
    @NamedQuery(name = "ReDetalleAval.findByApellido1", query = "SELECT r FROM ReDetalleAval r WHERE r.apellido1 = :apellido1"),
    @NamedQuery(name = "ReDetalleAval.findByApellido2", query = "SELECT r FROM ReDetalleAval r WHERE r.apellido2 = :apellido2"),
    @NamedQuery(name = "ReDetalleAval.findByNombre1", query = "SELECT r FROM ReDetalleAval r WHERE r.nombre1 = :nombre1"),
    @NamedQuery(name = "ReDetalleAval.findByNombre2", query = "SELECT r FROM ReDetalleAval r WHERE r.nombre2 = :nombre2"),
    @NamedQuery(name = "ReDetalleAval.findByValorAceptadoEps", query = "SELECT r FROM ReDetalleAval r WHERE r.valorAceptadoEps = :valorAceptadoEps")})
public class ReDetalleAval implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_detalle_aval")
    private Integer idDetalleAval;
    @Size(max = 50)
    @Column(name = "tipo_prestacion")
    private String tipoPrestacion;
    @Size(max = 50)
    @Column(name = "num_aval")
    private String numAval;
    @Size(max = 50)
    @Column(name = "num_envio")
    private String numEnvio;
    @Size(max = 50)
    @Column(name = "num_recobro")
    private String numRecobro;
    @Column(name = "valor_recobro")
    private Long valorRecobro;
    @Column(name = "valor_total_objeciones")
    private Long valorTotalObjeciones;
    @Column(name = "valor_no_acuerdo")
    private Long valorNoAcuerdo;
    @Column(name = "valor_aceptado_sssa")
    private Long valorAceptadoSssa;
    @Column(name = "valor_en_sap")
    private Long valorEnSap;
    @Size(max = 50)
    @Column(name = "sap_num_documento")
    private String sapNumDocumento;
    @Size(max = 50)
    @Column(name = "sap_compensacion")
    private String sapCompensacion;
    @Column(name = "fec_documento")
    @Temporal(TemporalType.DATE)
    private Date fecDocumento;
    @Column(name = "fec_compensacion")
    @Temporal(TemporalType.DATE)
    private Date fecCompensacion;
    @Column(name = "dif_cuentamedica_sap")
    private Long difCuentamedicaSap;
    @Size(max = 50)
    @Column(name = "observacion")
    private String observacion;
    @Size(max = 50)
    @Column(name = "tipo_id")
    private String tipoId;
    @Size(max = 50)
    @Column(name = "numero_id")
    private String numeroId;
    @Size(max = 50)
    @Column(name = "apellido1")
    private String apellido1;
    @Size(max = 50)
    @Column(name = "apellido2")
    private String apellido2;
    @Size(max = 50)
    @Column(name = "nombre1")
    private String nombre1;
    @Size(max = 50)
    @Column(name = "nombre2")
    private String nombre2;
    @Column(name = "valor_aceptado_eps")
    private Long valorAceptadoEps;

    public ReDetalleAval() {
    }

    public ReDetalleAval(Integer idDetalleAval) {
        this.idDetalleAval = idDetalleAval;
    }

    public Integer getIdDetalleAval() {
        return idDetalleAval;
    }

    public void setIdDetalleAval(Integer idDetalleAval) {
        this.idDetalleAval = idDetalleAval;
    }

    public String getTipoPrestacion() {
        return tipoPrestacion;
    }

    public void setTipoPrestacion(String tipoPrestacion) {
        this.tipoPrestacion = tipoPrestacion;
    }

    public String getNumAval() {
        return numAval;
    }

    public void setNumAval(String numAval) {
        this.numAval = numAval;
    }

    public String getNumEnvio() {
        return numEnvio;
    }

    public void setNumEnvio(String numEnvio) {
        this.numEnvio = numEnvio;
    }

    public String getNumRecobro() {
        return numRecobro;
    }

    public void setNumRecobro(String numRecobro) {
        this.numRecobro = numRecobro;
    }

    public Long getValorRecobro() {
        return valorRecobro;
    }

    public void setValorRecobro(Long valorRecobro) {
        this.valorRecobro = valorRecobro;
    }

    public Long getValorTotalObjeciones() {
        return valorTotalObjeciones;
    }

    public void setValorTotalObjeciones(Long valorTotalObjeciones) {
        this.valorTotalObjeciones = valorTotalObjeciones;
    }

    public Long getValorNoAcuerdo() {
        return valorNoAcuerdo;
    }

    public void setValorNoAcuerdo(Long valorNoAcuerdo) {
        this.valorNoAcuerdo = valorNoAcuerdo;
    }

    public Long getValorAceptadoSssa() {
        return valorAceptadoSssa;
    }

    public void setValorAceptadoSssa(Long valorAceptadoSssa) {
        this.valorAceptadoSssa = valorAceptadoSssa;
    }

    public Long getValorEnSap() {
        return valorEnSap;
    }

    public void setValorEnSap(Long valorEnSap) {
        this.valorEnSap = valorEnSap;
    }

    public String getSapNumDocumento() {
        return sapNumDocumento;
    }

    public void setSapNumDocumento(String sapNumDocumento) {
        this.sapNumDocumento = sapNumDocumento;
    }

    public String getSapCompensacion() {
        return sapCompensacion;
    }

    public void setSapCompensacion(String sapCompensacion) {
        this.sapCompensacion = sapCompensacion;
    }

    public Date getFecDocumento() {
        return fecDocumento;
    }

    public void setFecDocumento(Date fecDocumento) {
        this.fecDocumento = fecDocumento;
    }

    public Date getFecCompensacion() {
        return fecCompensacion;
    }

    public void setFecCompensacion(Date fecCompensacion) {
        this.fecCompensacion = fecCompensacion;
    }

    public Long getDifCuentamedicaSap() {
        return difCuentamedicaSap;
    }

    public void setDifCuentamedicaSap(Long difCuentamedicaSap) {
        this.difCuentamedicaSap = difCuentamedicaSap;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getTipoId() {
        return tipoId;
    }

    public void setTipoId(String tipoId) {
        this.tipoId = tipoId;
    }

    public String getNumeroId() {
        return numeroId;
    }

    public void setNumeroId(String numeroId) {
        this.numeroId = numeroId;
    }

    public String getApellido1() {
        return apellido1;
    }

    public void setApellido1(String apellido1) {
        this.apellido1 = apellido1;
    }

    public String getApellido2() {
        return apellido2;
    }

    public void setApellido2(String apellido2) {
        this.apellido2 = apellido2;
    }

    public String getNombre1() {
        return nombre1;
    }

    public void setNombre1(String nombre1) {
        this.nombre1 = nombre1;
    }

    public String getNombre2() {
        return nombre2;
    }

    public void setNombre2(String nombre2) {
        this.nombre2 = nombre2;
    }

    public Long getValorAceptadoEps() {
        return valorAceptadoEps;
    }

    public void setValorAceptadoEps(Long valorAceptadoEps) {
        this.valorAceptadoEps = valorAceptadoEps;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDetalleAval != null ? idDetalleAval.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ReDetalleAval)) {
            return false;
        }
        ReDetalleAval other = (ReDetalleAval) object;
        if ((this.idDetalleAval == null && other.idDetalleAval != null) || (this.idDetalleAval != null && !this.idDetalleAval.equals(other.idDetalleAval))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.ReDetalleAval[ idDetalleAval=" + idDetalleAval + " ]";
    }
    
}
