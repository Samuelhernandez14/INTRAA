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
@Table(name = "ma_tipos_servicios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaTiposServicios.findAll", query = "SELECT m FROM MaTiposServicios m"),
    @NamedQuery(name = "MaTiposServicios.findByIdTipoServicio", query = "SELECT m FROM MaTiposServicios m WHERE m.idTipoServicio = :idTipoServicio"),
    @NamedQuery(name = "MaTiposServicios.findByCodTipoServicio", query = "SELECT m FROM MaTiposServicios m WHERE m.codTipoServicio = :codTipoServicio"),
    @NamedQuery(name = "MaTiposServicios.findByNomTipoServicio", query = "SELECT m FROM MaTiposServicios m WHERE m.nomTipoServicio = :nomTipoServicio")})
public class MaTiposServicios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_tipo_servicio")
    private Integer idTipoServicio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cod_tipo_servicio")
    private int codTipoServicio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_tipo_servicio")
    private String nomTipoServicio;

    public MaTiposServicios() {
    }

    public MaTiposServicios(Integer idTipoServicio) {
        this.idTipoServicio = idTipoServicio;
    }

    public MaTiposServicios(Integer idTipoServicio, int codTipoServicio, String nomTipoServicio) {
        this.idTipoServicio = idTipoServicio;
        this.codTipoServicio = codTipoServicio;
        this.nomTipoServicio = nomTipoServicio;
    }

    public Integer getIdTipoServicio() {
        return idTipoServicio;
    }

    public void setIdTipoServicio(Integer idTipoServicio) {
        this.idTipoServicio = idTipoServicio;
    }

    public int getCodTipoServicio() {
        return codTipoServicio;
    }

    public void setCodTipoServicio(int codTipoServicio) {
        this.codTipoServicio = codTipoServicio;
    }

    public String getNomTipoServicio() {
        return nomTipoServicio;
    }

    public void setNomTipoServicio(String nomTipoServicio) {
        this.nomTipoServicio = nomTipoServicio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoServicio != null ? idTipoServicio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaTiposServicios)) {
            return false;
        }
        MaTiposServicios other = (MaTiposServicios) object;
        if ((this.idTipoServicio == null && other.idTipoServicio != null) || (this.idTipoServicio != null && !this.idTipoServicio.equals(other.idTipoServicio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaTiposServicios[ idTipoServicio=" + idTipoServicio + " ]";
    }
    
}
