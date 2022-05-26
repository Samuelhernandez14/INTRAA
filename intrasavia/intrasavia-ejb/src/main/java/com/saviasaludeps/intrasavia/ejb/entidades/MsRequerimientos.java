/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "ms_requerimientos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MsRequerimientos.findAll", query = "SELECT m FROM MsRequerimientos m"),
    @NamedQuery(name = "MsRequerimientos.findById", query = "SELECT m FROM MsRequerimientos m WHERE m.id = :id"),
    @NamedQuery(name = "MsRequerimientos.findByMaePrioridadId", query = "SELECT m FROM MsRequerimientos m WHERE m.maePrioridadId = :maePrioridadId"),
    @NamedQuery(name = "MsRequerimientos.findByMaePrioridadCodigo", query = "SELECT m FROM MsRequerimientos m WHERE m.maePrioridadCodigo = :maePrioridadCodigo"),
    @NamedQuery(name = "MsRequerimientos.findByMaePrioridadValor", query = "SELECT m FROM MsRequerimientos m WHERE m.maePrioridadValor = :maePrioridadValor"),
    @NamedQuery(name = "MsRequerimientos.findByMsAnsActualesId", query = "SELECT m FROM MsRequerimientos m WHERE m.msAnsActualesId = :msAnsActualesId")})
public class MsRequerimientos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_prioridad_id")
    private int maePrioridadId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "mae_prioridad_codigo")
    private String maePrioridadCodigo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "mae_prioridad_valor")
    private String maePrioridadValor;
    @Basic(optional = false)
    @NotNull
    @Column(name = "ms_ans_actuales_id")
    private int msAnsActualesId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "msRequerimientosId")
    private List<MsRequerimientoHistoricos> msRequerimientoHistoricosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "msTiketsId")
    private List<MsTiketAdjuntos> msTiketAdjuntosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "msRequerimientosId")
    private List<MsRequerimientoEstados> msRequerimientoEstadosList;
    @JoinColumn(name = "ms_categorias_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private MsCategorias msCategoriasId;
    @JoinColumn(name = "ms_solicitudes_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private MsSolicitudes msSolicitudesId;
    @JoinColumn(name = "ms_sub_grupos_soporte_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private MsSubGruposSoporte msSubGruposSoporteId;

    public MsRequerimientos() {
    }

    public MsRequerimientos(Integer id) {
        this.id = id;
    }

    public MsRequerimientos(Integer id, int maePrioridadId, String maePrioridadCodigo, String maePrioridadValor, int msAnsActualesId) {
        this.id = id;
        this.maePrioridadId = maePrioridadId;
        this.maePrioridadCodigo = maePrioridadCodigo;
        this.maePrioridadValor = maePrioridadValor;
        this.msAnsActualesId = msAnsActualesId;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getMaePrioridadId() {
        return maePrioridadId;
    }

    public void setMaePrioridadId(int maePrioridadId) {
        this.maePrioridadId = maePrioridadId;
    }

    public String getMaePrioridadCodigo() {
        return maePrioridadCodigo;
    }

    public void setMaePrioridadCodigo(String maePrioridadCodigo) {
        this.maePrioridadCodigo = maePrioridadCodigo;
    }

    public String getMaePrioridadValor() {
        return maePrioridadValor;
    }

    public void setMaePrioridadValor(String maePrioridadValor) {
        this.maePrioridadValor = maePrioridadValor;
    }

    public int getMsAnsActualesId() {
        return msAnsActualesId;
    }

    public void setMsAnsActualesId(int msAnsActualesId) {
        this.msAnsActualesId = msAnsActualesId;
    }

    @XmlTransient
    public List<MsRequerimientoHistoricos> getMsRequerimientoHistoricosList() {
        return msRequerimientoHistoricosList;
    }

    public void setMsRequerimientoHistoricosList(List<MsRequerimientoHistoricos> msRequerimientoHistoricosList) {
        this.msRequerimientoHistoricosList = msRequerimientoHistoricosList;
    }

    @XmlTransient
    public List<MsTiketAdjuntos> getMsTiketAdjuntosList() {
        return msTiketAdjuntosList;
    }

    public void setMsTiketAdjuntosList(List<MsTiketAdjuntos> msTiketAdjuntosList) {
        this.msTiketAdjuntosList = msTiketAdjuntosList;
    }

    @XmlTransient
    public List<MsRequerimientoEstados> getMsRequerimientoEstadosList() {
        return msRequerimientoEstadosList;
    }

    public void setMsRequerimientoEstadosList(List<MsRequerimientoEstados> msRequerimientoEstadosList) {
        this.msRequerimientoEstadosList = msRequerimientoEstadosList;
    }

    public MsCategorias getMsCategoriasId() {
        return msCategoriasId;
    }

    public void setMsCategoriasId(MsCategorias msCategoriasId) {
        this.msCategoriasId = msCategoriasId;
    }

    public MsSolicitudes getMsSolicitudesId() {
        return msSolicitudesId;
    }

    public void setMsSolicitudesId(MsSolicitudes msSolicitudesId) {
        this.msSolicitudesId = msSolicitudesId;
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
        if (!(object instanceof MsRequerimientos)) {
            return false;
        }
        MsRequerimientos other = (MsRequerimientos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MsRequerimientos[ id=" + id + " ]";
    }
    
}
