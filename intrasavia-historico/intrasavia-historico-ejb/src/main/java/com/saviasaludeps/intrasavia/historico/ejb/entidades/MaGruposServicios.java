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
@Table(name = "ma_grupos_servicios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaGruposServicios.findAll", query = "SELECT m FROM MaGruposServicios m"),
    @NamedQuery(name = "MaGruposServicios.findByIdGrupoServicio", query = "SELECT m FROM MaGruposServicios m WHERE m.idGrupoServicio = :idGrupoServicio"),
    @NamedQuery(name = "MaGruposServicios.findByNomGrupoServicio", query = "SELECT m FROM MaGruposServicios m WHERE m.nomGrupoServicio = :nomGrupoServicio")})
public class MaGruposServicios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_grupo_servicio")
    private Integer idGrupoServicio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_grupo_servicio")
    private String nomGrupoServicio;

    public MaGruposServicios() {
    }

    public MaGruposServicios(Integer idGrupoServicio) {
        this.idGrupoServicio = idGrupoServicio;
    }

    public MaGruposServicios(Integer idGrupoServicio, String nomGrupoServicio) {
        this.idGrupoServicio = idGrupoServicio;
        this.nomGrupoServicio = nomGrupoServicio;
    }

    public Integer getIdGrupoServicio() {
        return idGrupoServicio;
    }

    public void setIdGrupoServicio(Integer idGrupoServicio) {
        this.idGrupoServicio = idGrupoServicio;
    }

    public String getNomGrupoServicio() {
        return nomGrupoServicio;
    }

    public void setNomGrupoServicio(String nomGrupoServicio) {
        this.nomGrupoServicio = nomGrupoServicio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idGrupoServicio != null ? idGrupoServicio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaGruposServicios)) {
            return false;
        }
        MaGruposServicios other = (MaGruposServicios) object;
        if ((this.idGrupoServicio == null && other.idGrupoServicio != null) || (this.idGrupoServicio != null && !this.idGrupoServicio.equals(other.idGrupoServicio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaGruposServicios[ idGrupoServicio=" + idGrupoServicio + " ]";
    }
    
}
