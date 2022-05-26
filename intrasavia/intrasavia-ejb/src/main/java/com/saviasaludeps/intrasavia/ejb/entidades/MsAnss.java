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
@Table(name = "ms_anss")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MsAnss.findAll", query = "SELECT m FROM MsAnss m"),
    @NamedQuery(name = "MsAnss.findById", query = "SELECT m FROM MsAnss m WHERE m.id = :id"),
    @NamedQuery(name = "MsAnss.findByMaePrioridadId", query = "SELECT m FROM MsAnss m WHERE m.maePrioridadId = :maePrioridadId"),
    @NamedQuery(name = "MsAnss.findByMaePrioridadCodigo", query = "SELECT m FROM MsAnss m WHERE m.maePrioridadCodigo = :maePrioridadCodigo"),
    @NamedQuery(name = "MsAnss.findByMaePrioridadValor", query = "SELECT m FROM MsAnss m WHERE m.maePrioridadValor = :maePrioridadValor"),
    @NamedQuery(name = "MsAnss.findByNombre", query = "SELECT m FROM MsAnss m WHERE m.nombre = :nombre"),
    @NamedQuery(name = "MsAnss.findByObjetivo", query = "SELECT m FROM MsAnss m WHERE m.objetivo = :objetivo")})
public class MsAnss implements Serializable {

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
    @Size(min = 1, max = 64)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1024)
    @Column(name = "objetivo")
    private String objetivo;
    @JoinColumn(name = "ms_grupos_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private MsSubGruposSoporte msGruposId;

    public MsAnss() {
    }

    public MsAnss(Integer id) {
        this.id = id;
    }

    public MsAnss(Integer id, int maePrioridadId, String maePrioridadCodigo, String maePrioridadValor, String nombre, String objetivo) {
        this.id = id;
        this.maePrioridadId = maePrioridadId;
        this.maePrioridadCodigo = maePrioridadCodigo;
        this.maePrioridadValor = maePrioridadValor;
        this.nombre = nombre;
        this.objetivo = objetivo;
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

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public MsSubGruposSoporte getMsGruposId() {
        return msGruposId;
    }

    public void setMsGruposId(MsSubGruposSoporte msGruposId) {
        this.msGruposId = msGruposId;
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
        if (!(object instanceof MsAnss)) {
            return false;
        }
        MsAnss other = (MsAnss) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MsAnss[ id=" + id + " ]";
    }
    
}
