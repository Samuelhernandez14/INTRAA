/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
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
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "re_recobros_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ReRecobrosDetalle.findAll", query = "SELECT r FROM ReRecobrosDetalle r"),
    @NamedQuery(name = "ReRecobrosDetalle.findByIdReDetalleRecobros", query = "SELECT r FROM ReRecobrosDetalle r WHERE r.idReDetalleRecobros = :idReDetalleRecobros"),
    @NamedQuery(name = "ReRecobrosDetalle.findByNumRadica", query = "SELECT r FROM ReRecobrosDetalle r WHERE r.numRadica = :numRadica"),
    @NamedQuery(name = "ReRecobrosDetalle.findByItem", query = "SELECT r FROM ReRecobrosDetalle r WHERE r.item = :item"),
    @NamedQuery(name = "ReRecobrosDetalle.findByTipoRecobro", query = "SELECT r FROM ReRecobrosDetalle r WHERE r.tipoRecobro = :tipoRecobro"),
    @NamedQuery(name = "ReRecobrosDetalle.findByOrigenRecobro", query = "SELECT r FROM ReRecobrosDetalle r WHERE r.origenRecobro = :origenRecobro"),
    @NamedQuery(name = "ReRecobrosDetalle.findByPorcRecobro", query = "SELECT r FROM ReRecobrosDetalle r WHERE r.porcRecobro = :porcRecobro"),
    @NamedQuery(name = "ReRecobrosDetalle.findByNitIps", query = "SELECT r FROM ReRecobrosDetalle r WHERE r.nitIps = :nitIps"),
    @NamedQuery(name = "ReRecobrosDetalle.findByRazonSocial", query = "SELECT r FROM ReRecobrosDetalle r WHERE r.razonSocial = :razonSocial"),
    @NamedQuery(name = "ReRecobrosDetalle.findByPatologiaAltoCosto", query = "SELECT r FROM ReRecobrosDetalle r WHERE r.patologiaAltoCosto = :patologiaAltoCosto")})
public class ReRecobrosDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_re_detalle_recobros")
    private Integer idReDetalleRecobros;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_radica")
    private long numRadica;
    @Basic(optional = false)
    @NotNull
    @Column(name = "item")
    private int item;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "tipo_recobro")
    private String tipoRecobro;
    @Size(max = 100)
    @Column(name = "origen_recobro")
    private String origenRecobro;
    @Column(name = "porc_recobro")
    private Long porcRecobro;
    @Size(max = 15)
    @Column(name = "nit_ips")
    private String nitIps;
    @Size(max = 250)
    @Column(name = "razon_social")
    private String razonSocial;
    @Size(max = 100)
    @Column(name = "patologia_alto_costo")
    private String patologiaAltoCosto;
    @JoinColumn(name = "id_re_recobros", referencedColumnName = "id_re_recobros")
    @ManyToOne(fetch = FetchType.LAZY)
    private ReRecobros idReRecobros;

    public ReRecobrosDetalle() {
    }

    public ReRecobrosDetalle(Integer idReDetalleRecobros) {
        this.idReDetalleRecobros = idReDetalleRecobros;
    }

    public ReRecobrosDetalle(Integer idReDetalleRecobros, long numRadica, int item, String tipoRecobro) {
        this.idReDetalleRecobros = idReDetalleRecobros;
        this.numRadica = numRadica;
        this.item = item;
        this.tipoRecobro = tipoRecobro;
    }

    public Integer getIdReDetalleRecobros() {
        return idReDetalleRecobros;
    }

    public void setIdReDetalleRecobros(Integer idReDetalleRecobros) {
        this.idReDetalleRecobros = idReDetalleRecobros;
    }

    public long getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(long numRadica) {
        this.numRadica = numRadica;
    }

    public int getItem() {
        return item;
    }

    public void setItem(int item) {
        this.item = item;
    }

    public String getTipoRecobro() {
        return tipoRecobro;
    }

    public void setTipoRecobro(String tipoRecobro) {
        this.tipoRecobro = tipoRecobro;
    }

    public String getOrigenRecobro() {
        return origenRecobro;
    }

    public void setOrigenRecobro(String origenRecobro) {
        this.origenRecobro = origenRecobro;
    }

    public Long getPorcRecobro() {
        return porcRecobro;
    }

    public void setPorcRecobro(Long porcRecobro) {
        this.porcRecobro = porcRecobro;
    }

    public String getNitIps() {
        return nitIps;
    }

    public void setNitIps(String nitIps) {
        this.nitIps = nitIps;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getPatologiaAltoCosto() {
        return patologiaAltoCosto;
    }

    public void setPatologiaAltoCosto(String patologiaAltoCosto) {
        this.patologiaAltoCosto = patologiaAltoCosto;
    }

    public ReRecobros getIdReRecobros() {
        return idReRecobros;
    }

    public void setIdReRecobros(ReRecobros idReRecobros) {
        this.idReRecobros = idReRecobros;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idReDetalleRecobros != null ? idReDetalleRecobros.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ReRecobrosDetalle)) {
            return false;
        }
        ReRecobrosDetalle other = (ReRecobrosDetalle) object;
        if ((this.idReDetalleRecobros == null && other.idReDetalleRecobros != null) || (this.idReDetalleRecobros != null && !this.idReDetalleRecobros.equals(other.idReDetalleRecobros))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.ReRecobrosDetalle[ idReDetalleRecobros=" + idReDetalleRecobros + " ]";
    }
    
}
