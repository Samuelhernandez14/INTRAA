/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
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
@Table(name = "ma_servicios_habilitados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaServiciosHabilitados.findAll", query = "SELECT m FROM MaServiciosHabilitados m"),
    @NamedQuery(name = "MaServiciosHabilitados.findByIdServicioHabilitado", query = "SELECT m FROM MaServiciosHabilitados m WHERE m.idServicioHabilitado = :idServicioHabilitado"),
    @NamedQuery(name = "MaServiciosHabilitados.findByNomServicioHabilitado", query = "SELECT m FROM MaServiciosHabilitados m WHERE m.nomServicioHabilitado = :nomServicioHabilitado"),
    @NamedQuery(name = "MaServiciosHabilitados.findByCodServicioHabilitado", query = "SELECT m FROM MaServiciosHabilitados m WHERE m.codServicioHabilitado = :codServicioHabilitado"),
    @NamedQuery(name = "MaServiciosHabilitados.findBySomServicioHabilitado", query = "SELECT m FROM MaServiciosHabilitados m WHERE m.somServicioHabilitado = :somServicioHabilitado")})
public class MaServiciosHabilitados implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_servicio_habilitado")
    private Integer idServicioHabilitado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_servicio_habilitado")
    private String nomServicioHabilitado;
    @Column(name = "cod_servicio_habilitado")
    private Integer codServicioHabilitado;
    @Column(name = "som_servicio_habilitado")
    private Integer somServicioHabilitado;
    @OneToMany(mappedBy = "idMaServicioHabilitado", fetch = FetchType.LAZY)
    private List<CoContratosIpsServiciosHabilitados> coContratosIpsServiciosHabilitadosList;

    public MaServiciosHabilitados() {
    }

    public MaServiciosHabilitados(Integer idServicioHabilitado) {
        this.idServicioHabilitado = idServicioHabilitado;
    }

    public MaServiciosHabilitados(Integer idServicioHabilitado, String nomServicioHabilitado) {
        this.idServicioHabilitado = idServicioHabilitado;
        this.nomServicioHabilitado = nomServicioHabilitado;
    }

    public Integer getIdServicioHabilitado() {
        return idServicioHabilitado;
    }

    public void setIdServicioHabilitado(Integer idServicioHabilitado) {
        this.idServicioHabilitado = idServicioHabilitado;
    }

    public String getNomServicioHabilitado() {
        return nomServicioHabilitado;
    }

    public void setNomServicioHabilitado(String nomServicioHabilitado) {
        this.nomServicioHabilitado = nomServicioHabilitado;
    }

    public Integer getCodServicioHabilitado() {
        return codServicioHabilitado;
    }

    public void setCodServicioHabilitado(Integer codServicioHabilitado) {
        this.codServicioHabilitado = codServicioHabilitado;
    }

    public Integer getSomServicioHabilitado() {
        return somServicioHabilitado;
    }

    public void setSomServicioHabilitado(Integer somServicioHabilitado) {
        this.somServicioHabilitado = somServicioHabilitado;
    }

    @XmlTransient
    public List<CoContratosIpsServiciosHabilitados> getCoContratosIpsServiciosHabilitadosList() {
        return coContratosIpsServiciosHabilitadosList;
    }

    public void setCoContratosIpsServiciosHabilitadosList(List<CoContratosIpsServiciosHabilitados> coContratosIpsServiciosHabilitadosList) {
        this.coContratosIpsServiciosHabilitadosList = coContratosIpsServiciosHabilitadosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idServicioHabilitado != null ? idServicioHabilitado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaServiciosHabilitados)) {
            return false;
        }
        MaServiciosHabilitados other = (MaServiciosHabilitados) object;
        if ((this.idServicioHabilitado == null && other.idServicioHabilitado != null) || (this.idServicioHabilitado != null && !this.idServicioHabilitado.equals(other.idServicioHabilitado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaServiciosHabilitados[ idServicioHabilitado=" + idServicioHabilitado + " ]";
    }
    
}
