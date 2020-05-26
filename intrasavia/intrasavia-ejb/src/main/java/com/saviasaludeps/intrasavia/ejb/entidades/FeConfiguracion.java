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
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author drgiraldo
 */
@Entity
@Table(name = "fe_configuracion", catalog = "intra_savia", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "FeConfiguracion.findAll", query = "SELECT f FROM FeConfiguracion f")
    , @NamedQuery(name = "FeConfiguracion.findById", query = "SELECT f FROM FeConfiguracion f WHERE f.id = :id")
    , @NamedQuery(name = "FeConfiguracion.findBySincronizacionRips", query = "SELECT f FROM FeConfiguracion f WHERE f.sincronizacionRips = :sincronizacionRips")
    , @NamedQuery(name = "FeConfiguracion.findBySincronizacionSeres", query = "SELECT f FROM FeConfiguracion f WHERE f.sincronizacionSeres = :sincronizacionSeres")
    , @NamedQuery(name = "FeConfiguracion.findByBasesDatosId", query = "SELECT f FROM FeConfiguracion f WHERE f.basesDatosId = :basesDatosId")})
public class FeConfiguracion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "sincronizacion_rips")
    private int sincronizacionRips;
    @Basic(optional = false)
    @NotNull
    @Column(name = "sincronizacion_seres")
    private int sincronizacionSeres;
    @Basic(optional = false)
    @NotNull
    @Column(name = "bases_datos_id")
    private int basesDatosId;

    public FeConfiguracion() {
    }

    public FeConfiguracion(Integer id) {
        this.id = id;
    }

    public FeConfiguracion(Integer id, int sincronizacionRips, int sincronizacionSeres, int basesDatosId) {
        this.id = id;
        this.sincronizacionRips = sincronizacionRips;
        this.sincronizacionSeres = sincronizacionSeres;
        this.basesDatosId = basesDatosId;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getSincronizacionRips() {
        return sincronizacionRips;
    }

    public void setSincronizacionRips(int sincronizacionRips) {
        this.sincronizacionRips = sincronizacionRips;
    }

    public int getSincronizacionSeres() {
        return sincronizacionSeres;
    }

    public void setSincronizacionSeres(int sincronizacionSeres) {
        this.sincronizacionSeres = sincronizacionSeres;
    }

    public int getBasesDatosId() {
        return basesDatosId;
    }

    public void setBasesDatosId(int basesDatosId) {
        this.basesDatosId = basesDatosId;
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
        if (!(object instanceof FeConfiguracion)) {
            return false;
        }
        FeConfiguracion other = (FeConfiguracion) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.FeConfiguracion[ id=" + id + " ]";
    }
    
}
