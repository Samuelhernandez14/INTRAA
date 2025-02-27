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
@Table(name = "cm_conciliaciones_detalles_item")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmConciliacionesDetallesItem.findAll", query = "SELECT c FROM CmConciliacionesDetallesItem c"),
    @NamedQuery(name = "CmConciliacionesDetallesItem.findByIdConciliacionDetalleItem", query = "SELECT c FROM CmConciliacionesDetallesItem c WHERE c.idConciliacionDetalleItem = :idConciliacionDetalleItem"),
    @NamedQuery(name = "CmConciliacionesDetallesItem.findByNumConciliacion", query = "SELECT c FROM CmConciliacionesDetallesItem c WHERE c.numConciliacion = :numConciliacion"),
    @NamedQuery(name = "CmConciliacionesDetallesItem.findByNumRadica", query = "SELECT c FROM CmConciliacionesDetallesItem c WHERE c.numRadica = :numRadica"),
    @NamedQuery(name = "CmConciliacionesDetallesItem.findByItem", query = "SELECT c FROM CmConciliacionesDetallesItem c WHERE c.item = :item"),
    @NamedQuery(name = "CmConciliacionesDetallesItem.findByValGlosaAceptadaEpsItem", query = "SELECT c FROM CmConciliacionesDetallesItem c WHERE c.valGlosaAceptadaEpsItem = :valGlosaAceptadaEpsItem"),
    @NamedQuery(name = "CmConciliacionesDetallesItem.findByValGlosaAceptadaIpsItem", query = "SELECT c FROM CmConciliacionesDetallesItem c WHERE c.valGlosaAceptadaIpsItem = :valGlosaAceptadaIpsItem"),
    @NamedQuery(name = "CmConciliacionesDetallesItem.findByObserNivelItem", query = "SELECT c FROM CmConciliacionesDetallesItem c WHERE c.obserNivelItem = :obserNivelItem")})
public class CmConciliacionesDetallesItem implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_conciliacion_detalle_item")
    private Integer idConciliacionDetalleItem;
    @Column(name = "num_conciliacion")
    private Long numConciliacion;
    @Column(name = "num_radica")
    private Long numRadica;
    @Column(name = "item")
    private Integer item;
    @Column(name = "val_glosa_aceptada_eps_item")
    private Long valGlosaAceptadaEpsItem;
    @Column(name = "val_glosa_aceptada_ips_item")
    private Long valGlosaAceptadaIpsItem;
    @Size(max = 5000)
    @Column(name = "obser_nivel_item")
    private String obserNivelItem;
    @JoinColumn(name = "id_conciliacion_detalle", referencedColumnName = "id_cm_conciliacion_detalle")
    @ManyToOne(fetch = FetchType.LAZY)
    private CmConciliacionesDetalles idConciliacionDetalle;
    @JoinColumn(name = "id_detalle_glosa", referencedColumnName = "id_detalle_glosa")
    @ManyToOne(fetch = FetchType.LAZY)
    private CmDetallesGlosas idDetalleGlosa;

    public CmConciliacionesDetallesItem() {
    }

    public CmConciliacionesDetallesItem(Integer idConciliacionDetalleItem) {
        this.idConciliacionDetalleItem = idConciliacionDetalleItem;
    }

    public Integer getIdConciliacionDetalleItem() {
        return idConciliacionDetalleItem;
    }

    public void setIdConciliacionDetalleItem(Integer idConciliacionDetalleItem) {
        this.idConciliacionDetalleItem = idConciliacionDetalleItem;
    }

    public Long getNumConciliacion() {
        return numConciliacion;
    }

    public void setNumConciliacion(Long numConciliacion) {
        this.numConciliacion = numConciliacion;
    }

    public Long getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(Long numRadica) {
        this.numRadica = numRadica;
    }

    public Integer getItem() {
        return item;
    }

    public void setItem(Integer item) {
        this.item = item;
    }

    public Long getValGlosaAceptadaEpsItem() {
        return valGlosaAceptadaEpsItem;
    }

    public void setValGlosaAceptadaEpsItem(Long valGlosaAceptadaEpsItem) {
        this.valGlosaAceptadaEpsItem = valGlosaAceptadaEpsItem;
    }

    public Long getValGlosaAceptadaIpsItem() {
        return valGlosaAceptadaIpsItem;
    }

    public void setValGlosaAceptadaIpsItem(Long valGlosaAceptadaIpsItem) {
        this.valGlosaAceptadaIpsItem = valGlosaAceptadaIpsItem;
    }

    public String getObserNivelItem() {
        return obserNivelItem;
    }

    public void setObserNivelItem(String obserNivelItem) {
        this.obserNivelItem = obserNivelItem;
    }

    public CmConciliacionesDetalles getIdConciliacionDetalle() {
        return idConciliacionDetalle;
    }

    public void setIdConciliacionDetalle(CmConciliacionesDetalles idConciliacionDetalle) {
        this.idConciliacionDetalle = idConciliacionDetalle;
    }

    public CmDetallesGlosas getIdDetalleGlosa() {
        return idDetalleGlosa;
    }

    public void setIdDetalleGlosa(CmDetallesGlosas idDetalleGlosa) {
        this.idDetalleGlosa = idDetalleGlosa;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idConciliacionDetalleItem != null ? idConciliacionDetalleItem.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmConciliacionesDetallesItem)) {
            return false;
        }
        CmConciliacionesDetallesItem other = (CmConciliacionesDetallesItem) object;
        if ((this.idConciliacionDetalleItem == null && other.idConciliacionDetalleItem != null) || (this.idConciliacionDetalleItem != null && !this.idConciliacionDetalleItem.equals(other.idConciliacionDetalleItem))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmConciliacionesDetallesItem[ idConciliacionDetalleItem=" + idConciliacionDetalleItem + " ]";
    }
    
}
