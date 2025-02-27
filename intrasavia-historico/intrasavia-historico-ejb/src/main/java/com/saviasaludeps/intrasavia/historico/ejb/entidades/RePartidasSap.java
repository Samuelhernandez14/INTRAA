/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "re_partidas_sap")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "RePartidasSap.findAll", query = "SELECT r FROM RePartidasSap r"),
    @NamedQuery(name = "RePartidasSap.findByIdPartidasSap", query = "SELECT r FROM RePartidasSap r WHERE r.idPartidasSap = :idPartidasSap"),
    @NamedQuery(name = "RePartidasSap.findByPartida", query = "SELECT r FROM RePartidasSap r WHERE r.partida = :partida"),
    @NamedQuery(name = "RePartidasSap.findByLibmayor", query = "SELECT r FROM RePartidasSap r WHERE r.libmayor = :libmayor"),
    @NamedQuery(name = "RePartidasSap.findByCliente", query = "SELECT r FROM RePartidasSap r WHERE r.cliente = :cliente"),
    @NamedQuery(name = "RePartidasSap.findByClaveref1", query = "SELECT r FROM RePartidasSap r WHERE r.claveref1 = :claveref1"),
    @NamedQuery(name = "RePartidasSap.findByClaveref3", query = "SELECT r FROM RePartidasSap r WHERE r.claveref3 = :claveref3"),
    @NamedQuery(name = "RePartidasSap.findByReferencia", query = "SELECT r FROM RePartidasSap r WHERE r.referencia = :referencia"),
    @NamedQuery(name = "RePartidasSap.findByAsignacion", query = "SELECT r FROM RePartidasSap r WHERE r.asignacion = :asignacion"),
    @NamedQuery(name = "RePartidasSap.findByNumDocumento", query = "SELECT r FROM RePartidasSap r WHERE r.numDocumento = :numDocumento"),
    @NamedQuery(name = "RePartidasSap.findByClase", query = "SELECT r FROM RePartidasSap r WHERE r.clase = :clase"),
    @NamedQuery(name = "RePartidasSap.findByFecDocumento", query = "SELECT r FROM RePartidasSap r WHERE r.fecDocumento = :fecDocumento"),
    @NamedQuery(name = "RePartidasSap.findByFecContable", query = "SELECT r FROM RePartidasSap r WHERE r.fecContable = :fecContable"),
    @NamedQuery(name = "RePartidasSap.findByIo", query = "SELECT r FROM RePartidasSap r WHERE r.io = :io"),
    @NamedQuery(name = "RePartidasSap.findByImporte", query = "SELECT r FROM RePartidasSap r WHERE r.importe = :importe"),
    @NamedQuery(name = "RePartidasSap.findByDocComprobante", query = "SELECT r FROM RePartidasSap r WHERE r.docComprobante = :docComprobante"),
    @NamedQuery(name = "RePartidasSap.findByFecCompensacion", query = "SELECT r FROM RePartidasSap r WHERE r.fecCompensacion = :fecCompensacion"),
    @NamedQuery(name = "RePartidasSap.findByTexto", query = "SELECT r FROM RePartidasSap r WHERE r.texto = :texto"),
    @NamedQuery(name = "RePartidasSap.findByBp", query = "SELECT r FROM RePartidasSap r WHERE r.bp = :bp"),
    @NamedQuery(name = "RePartidasSap.findByVenceNeto", query = "SELECT r FROM RePartidasSap r WHERE r.venceNeto = :venceNeto")})
public class RePartidasSap implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_partidas_sap")
    private Integer idPartidasSap;
    @Size(max = 50)
    @Column(name = "partida")
    private String partida;
    @Size(max = 50)
    @Column(name = "Lib_mayor")
    private String libmayor;
    @Size(max = 50)
    @Column(name = "Cliente")
    private String cliente;
    @Size(max = 50)
    @Column(name = "Clave_ref_1")
    private String claveref1;
    @Size(max = 50)
    @Column(name = "Clave_ref_3")
    private String claveref3;
    @Size(max = 50)
    @Column(name = "Referencia")
    private String referencia;
    @Size(max = 50)
    @Column(name = "asignacion")
    private String asignacion;
    @Size(max = 50)
    @Column(name = "num_documento")
    private String numDocumento;
    @Size(max = 50)
    @Column(name = "clase")
    private String clase;
    @Size(max = 50)
    @Column(name = "fec_documento")
    private String fecDocumento;
    @Size(max = 50)
    @Column(name = "fec_contable")
    private String fecContable;
    @Size(max = 50)
    @Column(name = "io")
    private String io;
    @Size(max = 50)
    @Column(name = "Importe")
    private String importe;
    @Size(max = 50)
    @Column(name = "doc_comprobante")
    private String docComprobante;
    @Size(max = 50)
    @Column(name = "fec_compensacion")
    private String fecCompensacion;
    @Size(max = 50)
    @Column(name = "texto")
    private String texto;
    @Size(max = 50)
    @Column(name = "bp")
    private String bp;
    @Size(max = 50)
    @Column(name = "vence_neto")
    private String venceNeto;

    public RePartidasSap() {
    }

    public RePartidasSap(Integer idPartidasSap) {
        this.idPartidasSap = idPartidasSap;
    }

    public Integer getIdPartidasSap() {
        return idPartidasSap;
    }

    public void setIdPartidasSap(Integer idPartidasSap) {
        this.idPartidasSap = idPartidasSap;
    }

    public String getPartida() {
        return partida;
    }

    public void setPartida(String partida) {
        this.partida = partida;
    }

    public String getLibmayor() {
        return libmayor;
    }

    public void setLibmayor(String libmayor) {
        this.libmayor = libmayor;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getClaveref1() {
        return claveref1;
    }

    public void setClaveref1(String claveref1) {
        this.claveref1 = claveref1;
    }

    public String getClaveref3() {
        return claveref3;
    }

    public void setClaveref3(String claveref3) {
        this.claveref3 = claveref3;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getAsignacion() {
        return asignacion;
    }

    public void setAsignacion(String asignacion) {
        this.asignacion = asignacion;
    }

    public String getNumDocumento() {
        return numDocumento;
    }

    public void setNumDocumento(String numDocumento) {
        this.numDocumento = numDocumento;
    }

    public String getClase() {
        return clase;
    }

    public void setClase(String clase) {
        this.clase = clase;
    }

    public String getFecDocumento() {
        return fecDocumento;
    }

    public void setFecDocumento(String fecDocumento) {
        this.fecDocumento = fecDocumento;
    }

    public String getFecContable() {
        return fecContable;
    }

    public void setFecContable(String fecContable) {
        this.fecContable = fecContable;
    }

    public String getIo() {
        return io;
    }

    public void setIo(String io) {
        this.io = io;
    }

    public String getImporte() {
        return importe;
    }

    public void setImporte(String importe) {
        this.importe = importe;
    }

    public String getDocComprobante() {
        return docComprobante;
    }

    public void setDocComprobante(String docComprobante) {
        this.docComprobante = docComprobante;
    }

    public String getFecCompensacion() {
        return fecCompensacion;
    }

    public void setFecCompensacion(String fecCompensacion) {
        this.fecCompensacion = fecCompensacion;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public String getBp() {
        return bp;
    }

    public void setBp(String bp) {
        this.bp = bp;
    }

    public String getVenceNeto() {
        return venceNeto;
    }

    public void setVenceNeto(String venceNeto) {
        this.venceNeto = venceNeto;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPartidasSap != null ? idPartidasSap.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof RePartidasSap)) {
            return false;
        }
        RePartidasSap other = (RePartidasSap) object;
        if ((this.idPartidasSap == null && other.idPartidasSap != null) || (this.idPartidasSap != null && !this.idPartidasSap.equals(other.idPartidasSap))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.RePartidasSap[ idPartidasSap=" + idPartidasSap + " ]";
    }
    
}
