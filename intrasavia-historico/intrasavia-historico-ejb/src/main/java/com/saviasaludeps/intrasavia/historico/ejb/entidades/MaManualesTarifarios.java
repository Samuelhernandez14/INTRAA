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
@Table(name = "ma_manuales_tarifarios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaManualesTarifarios.findAll", query = "SELECT m FROM MaManualesTarifarios m"),
    @NamedQuery(name = "MaManualesTarifarios.findByIdManualTarifario", query = "SELECT m FROM MaManualesTarifarios m WHERE m.idManualTarifario = :idManualTarifario"),
    @NamedQuery(name = "MaManualesTarifarios.findByNomManualTarifario", query = "SELECT m FROM MaManualesTarifarios m WHERE m.nomManualTarifario = :nomManualTarifario")})
public class MaManualesTarifarios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_manual_tarifario")
    private Integer idManualTarifario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_manual_tarifario")
    private String nomManualTarifario;
    @OneToMany(mappedBy = "idManualTarifario", fetch = FetchType.LAZY)
    private List<CoContratosIpsDetalle> coContratosIpsDetalleList;

    public MaManualesTarifarios() {
    }

    public MaManualesTarifarios(Integer idManualTarifario) {
        this.idManualTarifario = idManualTarifario;
    }

    public MaManualesTarifarios(Integer idManualTarifario, String nomManualTarifario) {
        this.idManualTarifario = idManualTarifario;
        this.nomManualTarifario = nomManualTarifario;
    }

    public Integer getIdManualTarifario() {
        return idManualTarifario;
    }

    public void setIdManualTarifario(Integer idManualTarifario) {
        this.idManualTarifario = idManualTarifario;
    }

    public String getNomManualTarifario() {
        return nomManualTarifario;
    }

    public void setNomManualTarifario(String nomManualTarifario) {
        this.nomManualTarifario = nomManualTarifario;
    }

    @XmlTransient
    public List<CoContratosIpsDetalle> getCoContratosIpsDetalleList() {
        return coContratosIpsDetalleList;
    }

    public void setCoContratosIpsDetalleList(List<CoContratosIpsDetalle> coContratosIpsDetalleList) {
        this.coContratosIpsDetalleList = coContratosIpsDetalleList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idManualTarifario != null ? idManualTarifario.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaManualesTarifarios)) {
            return false;
        }
        MaManualesTarifarios other = (MaManualesTarifarios) object;
        if ((this.idManualTarifario == null && other.idManualTarifario != null) || (this.idManualTarifario != null && !this.idManualTarifario.equals(other.idManualTarifario))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaManualesTarifarios[ idManualTarifario=" + idManualTarifario + " ]";
    }
    
}
