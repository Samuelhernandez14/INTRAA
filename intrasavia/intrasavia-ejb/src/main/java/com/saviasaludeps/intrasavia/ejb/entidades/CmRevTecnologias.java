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
 * @author rpalacios
 */
@Entity
@Table(name = "cm_rev_tecnologias")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmRevTecnologias.findAll", query = "SELECT c FROM CmRevTecnologias c")
    , @NamedQuery(name = "CmRevTecnologias.findById", query = "SELECT c FROM CmRevTecnologias c WHERE c.id = :id")
    , @NamedQuery(name = "CmRevTecnologias.findByTecnologiaCodigo", query = "SELECT c FROM CmRevTecnologias c WHERE c.tecnologiaCodigo = :tecnologiaCodigo")
    , @NamedQuery(name = "CmRevTecnologias.findByTecnologiaNombre", query = "SELECT c FROM CmRevTecnologias c WHERE c.tecnologiaNombre = :tecnologiaNombre")
    , @NamedQuery(name = "CmRevTecnologias.findByServicioCodigo", query = "SELECT c FROM CmRevTecnologias c WHERE c.servicioCodigo = :servicioCodigo")
    , @NamedQuery(name = "CmRevTecnologias.findByServiciosNombre", query = "SELECT c FROM CmRevTecnologias c WHERE c.serviciosNombre = :serviciosNombre")
    , @NamedQuery(name = "CmRevTecnologias.findByCantidadSolicitada", query = "SELECT c FROM CmRevTecnologias c WHERE c.cantidadSolicitada = :cantidadSolicitada")
    , @NamedQuery(name = "CmRevTecnologias.findByCantidadAprobada", query = "SELECT c FROM CmRevTecnologias c WHERE c.cantidadAprobada = :cantidadAprobada")
    , @NamedQuery(name = "CmRevTecnologias.findByDuracionTratamiento", query = "SELECT c FROM CmRevTecnologias c WHERE c.duracionTratamiento = :duracionTratamiento")})
public class CmRevTecnologias implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "tecnologia_codigo")
    private String tecnologiaCodigo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "tecnologia_nombre")
    private String tecnologiaNombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "servicio_codigo")
    private String servicioCodigo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "servicios_nombre")
    private String serviciosNombre;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cantidad_solicitada")
    private int cantidadSolicitada;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cantidad_aprobada")
    private int cantidadAprobada;
    @Basic(optional = false)
    @NotNull
    @Column(name = "duracion_tratamiento")
    private int duracionTratamiento;
    @JoinColumn(name = "cm_rev_autorizaciones_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private CmRevAutorizaciones cmRevAutorizacionesId;

    public CmRevTecnologias() {
    }

    public CmRevTecnologias(Integer id) {
        this.id = id;
    }

    public CmRevTecnologias(Integer id, String tecnologiaCodigo, String tecnologiaNombre, String servicioCodigo, String serviciosNombre, int cantidadSolicitada, int cantidadAprobada, int duracionTratamiento) {
        this.id = id;
        this.tecnologiaCodigo = tecnologiaCodigo;
        this.tecnologiaNombre = tecnologiaNombre;
        this.servicioCodigo = servicioCodigo;
        this.serviciosNombre = serviciosNombre;
        this.cantidadSolicitada = cantidadSolicitada;
        this.cantidadAprobada = cantidadAprobada;
        this.duracionTratamiento = duracionTratamiento;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTecnologiaCodigo() {
        return tecnologiaCodigo;
    }

    public void setTecnologiaCodigo(String tecnologiaCodigo) {
        this.tecnologiaCodigo = tecnologiaCodigo;
    }

    public String getTecnologiaNombre() {
        return tecnologiaNombre;
    }

    public void setTecnologiaNombre(String tecnologiaNombre) {
        this.tecnologiaNombre = tecnologiaNombre;
    }

    public String getServicioCodigo() {
        return servicioCodigo;
    }

    public void setServicioCodigo(String servicioCodigo) {
        this.servicioCodigo = servicioCodigo;
    }

    public String getServiciosNombre() {
        return serviciosNombre;
    }

    public void setServiciosNombre(String serviciosNombre) {
        this.serviciosNombre = serviciosNombre;
    }

    public int getCantidadSolicitada() {
        return cantidadSolicitada;
    }

    public void setCantidadSolicitada(int cantidadSolicitada) {
        this.cantidadSolicitada = cantidadSolicitada;
    }

    public int getCantidadAprobada() {
        return cantidadAprobada;
    }

    public void setCantidadAprobada(int cantidadAprobada) {
        this.cantidadAprobada = cantidadAprobada;
    }

    public int getDuracionTratamiento() {
        return duracionTratamiento;
    }

    public void setDuracionTratamiento(int duracionTratamiento) {
        this.duracionTratamiento = duracionTratamiento;
    }

    public CmRevAutorizaciones getCmRevAutorizacionesId() {
        return cmRevAutorizacionesId;
    }

    public void setCmRevAutorizacionesId(CmRevAutorizaciones cmRevAutorizacionesId) {
        this.cmRevAutorizacionesId = cmRevAutorizacionesId;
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
        if (!(object instanceof CmRevTecnologias)) {
            return false;
        }
        CmRevTecnologias other = (CmRevTecnologias) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.CmRevTecnologias[ id=" + id + " ]";
    }
    
}
