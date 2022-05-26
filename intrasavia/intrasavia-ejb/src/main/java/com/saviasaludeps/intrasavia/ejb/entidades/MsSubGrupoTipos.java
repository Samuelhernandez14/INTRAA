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
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "ms_sub_grupo_tipos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MsSubGrupoTipos.findAll", query = "SELECT m FROM MsSubGrupoTipos m"),
    @NamedQuery(name = "MsSubGrupoTipos.findById", query = "SELECT m FROM MsSubGrupoTipos m WHERE m.id = :id"),
    @NamedQuery(name = "MsSubGrupoTipos.findByMaeTipoSolicitudId", query = "SELECT m FROM MsSubGrupoTipos m WHERE m.maeTipoSolicitudId = :maeTipoSolicitudId"),
    @NamedQuery(name = "MsSubGrupoTipos.findByMaeTipoSolicitudNombre", query = "SELECT m FROM MsSubGrupoTipos m WHERE m.maeTipoSolicitudNombre = :maeTipoSolicitudNombre"),
    @NamedQuery(name = "MsSubGrupoTipos.findByMaeTipoSolicitudValor", query = "SELECT m FROM MsSubGrupoTipos m WHERE m.maeTipoSolicitudValor = :maeTipoSolicitudValor")})
public class MsSubGrupoTipos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_tipo_solicitud_id")
    private int maeTipoSolicitudId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "mae_tipo_solicitud_nombre")
    private String maeTipoSolicitudNombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "mae_tipo_solicitud_valor")
    private String maeTipoSolicitudValor;
    @JoinColumn(name = "ms_sub_grupos_soporte_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private MsSubGruposSoporte msSubGruposSoporteId;

    public MsSubGrupoTipos() {
    }

    public MsSubGrupoTipos(Integer id) {
        this.id = id;
    }

    public MsSubGrupoTipos(Integer id, int maeTipoSolicitudId, String maeTipoSolicitudNombre, String maeTipoSolicitudValor) {
        this.id = id;
        this.maeTipoSolicitudId = maeTipoSolicitudId;
        this.maeTipoSolicitudNombre = maeTipoSolicitudNombre;
        this.maeTipoSolicitudValor = maeTipoSolicitudValor;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getMaeTipoSolicitudId() {
        return maeTipoSolicitudId;
    }

    public void setMaeTipoSolicitudId(int maeTipoSolicitudId) {
        this.maeTipoSolicitudId = maeTipoSolicitudId;
    }

    public String getMaeTipoSolicitudNombre() {
        return maeTipoSolicitudNombre;
    }

    public void setMaeTipoSolicitudNombre(String maeTipoSolicitudNombre) {
        this.maeTipoSolicitudNombre = maeTipoSolicitudNombre;
    }

    public String getMaeTipoSolicitudValor() {
        return maeTipoSolicitudValor;
    }

    public void setMaeTipoSolicitudValor(String maeTipoSolicitudValor) {
        this.maeTipoSolicitudValor = maeTipoSolicitudValor;
    }

    public MsSubGruposSoporte getMsSubGruposSoporteId() {
        return msSubGruposSoporteId;
    }

    public void setMsSubGruposSoporteId(MsSubGruposSoporte msSubGruposSoporteId) {
        this.msSubGruposSoporteId = msSubGruposSoporteId;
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
        if (!(object instanceof MsSubGrupoTipos)) {
            return false;
        }
        MsSubGrupoTipos other = (MsSubGrupoTipos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MsSubGrupoTipos[ id=" + id + " ]";
    }
    
}
