/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "ms_requerimiento_estados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MsRequerimientoEstados.findAll", query = "SELECT m FROM MsRequerimientoEstados m"),
    @NamedQuery(name = "MsRequerimientoEstados.findById", query = "SELECT m FROM MsRequerimientoEstados m WHERE m.id = :id")})
public class MsRequerimientoEstados implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @JoinColumn(name = "ms_requerimientos_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private MsRequerimientos msRequerimientosId;

    public MsRequerimientoEstados() {
    }

    public MsRequerimientoEstados(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public MsRequerimientos getMsRequerimientosId() {
        return msRequerimientosId;
    }

    public void setMsRequerimientosId(MsRequerimientos msRequerimientosId) {
        this.msRequerimientosId = msRequerimientosId;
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
        if (!(object instanceof MsRequerimientoEstados)) {
            return false;
        }
        MsRequerimientoEstados other = (MsRequerimientoEstados) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MsRequerimientoEstados[ id=" + id + " ]";
    }
    
}
