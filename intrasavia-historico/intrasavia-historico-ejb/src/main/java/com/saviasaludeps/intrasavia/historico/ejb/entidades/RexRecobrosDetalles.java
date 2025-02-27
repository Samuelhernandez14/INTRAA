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
@Table(name = "rex_recobros_detalles")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "RexRecobrosDetalles.findAll", query = "SELECT r FROM RexRecobrosDetalles r"),
    @NamedQuery(name = "RexRecobrosDetalles.findByIdRecobroDetalle", query = "SELECT r FROM RexRecobrosDetalles r WHERE r.idRecobroDetalle = :idRecobroDetalle"),
    @NamedQuery(name = "RexRecobrosDetalles.findByIdIps", query = "SELECT r FROM RexRecobrosDetalles r WHERE r.idIps = :idIps"),
    @NamedQuery(name = "RexRecobrosDetalles.findByNumRadica", query = "SELECT r FROM RexRecobrosDetalles r WHERE r.numRadica = :numRadica"),
    @NamedQuery(name = "RexRecobrosDetalles.findByItem", query = "SELECT r FROM RexRecobrosDetalles r WHERE r.item = :item"),
    @NamedQuery(name = "RexRecobrosDetalles.findByTipoRecobro", query = "SELECT r FROM RexRecobrosDetalles r WHERE r.tipoRecobro = :tipoRecobro"),
    @NamedQuery(name = "RexRecobrosDetalles.findByOrigenRecobro", query = "SELECT r FROM RexRecobrosDetalles r WHERE r.origenRecobro = :origenRecobro"),
    @NamedQuery(name = "RexRecobrosDetalles.findByPorcRecobro", query = "SELECT r FROM RexRecobrosDetalles r WHERE r.porcRecobro = :porcRecobro"),
    @NamedQuery(name = "RexRecobrosDetalles.findByNitIps", query = "SELECT r FROM RexRecobrosDetalles r WHERE r.nitIps = :nitIps"),
    @NamedQuery(name = "RexRecobrosDetalles.findByRazonSocial", query = "SELECT r FROM RexRecobrosDetalles r WHERE r.razonSocial = :razonSocial"),
    @NamedQuery(name = "RexRecobrosDetalles.findByPatologiaAltoCosto", query = "SELECT r FROM RexRecobrosDetalles r WHERE r.patologiaAltoCosto = :patologiaAltoCosto")})
public class RexRecobrosDetalles implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_recobro_detalle")
    private Integer idRecobroDetalle;
    @Column(name = "id_ips")
    private Integer idIps;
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
    @JoinColumn(name = "id_recobro", referencedColumnName = "id_recobro")
    @ManyToOne(fetch = FetchType.LAZY)
    private RexRecobros idRecobro;
    @JoinColumn(name = "id_patologia", referencedColumnName = "id_patologia")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MaPatologias idPatologia;

    public RexRecobrosDetalles() {
    }

    public RexRecobrosDetalles(Integer idRecobroDetalle) {
        this.idRecobroDetalle = idRecobroDetalle;
    }

    public RexRecobrosDetalles(Integer idRecobroDetalle, long numRadica, int item, String tipoRecobro) {
        this.idRecobroDetalle = idRecobroDetalle;
        this.numRadica = numRadica;
        this.item = item;
        this.tipoRecobro = tipoRecobro;
    }

    public Integer getIdRecobroDetalle() {
        return idRecobroDetalle;
    }

    public void setIdRecobroDetalle(Integer idRecobroDetalle) {
        this.idRecobroDetalle = idRecobroDetalle;
    }

    public Integer getIdIps() {
        return idIps;
    }

    public void setIdIps(Integer idIps) {
        this.idIps = idIps;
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

    public RexRecobros getIdRecobro() {
        return idRecobro;
    }

    public void setIdRecobro(RexRecobros idRecobro) {
        this.idRecobro = idRecobro;
    }

    public MaPatologias getIdPatologia() {
        return idPatologia;
    }

    public void setIdPatologia(MaPatologias idPatologia) {
        this.idPatologia = idPatologia;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idRecobroDetalle != null ? idRecobroDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof RexRecobrosDetalles)) {
            return false;
        }
        RexRecobrosDetalles other = (RexRecobrosDetalles) object;
        if ((this.idRecobroDetalle == null && other.idRecobroDetalle != null) || (this.idRecobroDetalle != null && !this.idRecobroDetalle.equals(other.idRecobroDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.RexRecobrosDetalles[ idRecobroDetalle=" + idRecobroDetalle + " ]";
    }
    
}
