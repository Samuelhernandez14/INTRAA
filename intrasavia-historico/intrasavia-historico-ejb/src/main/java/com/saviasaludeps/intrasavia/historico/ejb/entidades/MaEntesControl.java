/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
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
@Table(name = "ma_entes_control")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaEntesControl.findAll", query = "SELECT m FROM MaEntesControl m"),
    @NamedQuery(name = "MaEntesControl.findByIdEnteControl", query = "SELECT m FROM MaEntesControl m WHERE m.idEnteControl = :idEnteControl"),
    @NamedQuery(name = "MaEntesControl.findByNomEnteControl", query = "SELECT m FROM MaEntesControl m WHERE m.nomEnteControl = :nomEnteControl")})
public class MaEntesControl implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_ente_control")
    private Integer idEnteControl;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_ente_control")
    private String nomEnteControl;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEnteControl", fetch = FetchType.LAZY)
    private List<PqeCasos> pqeCasosList;

    public MaEntesControl() {
    }

    public MaEntesControl(Integer idEnteControl) {
        this.idEnteControl = idEnteControl;
    }

    public MaEntesControl(Integer idEnteControl, String nomEnteControl) {
        this.idEnteControl = idEnteControl;
        this.nomEnteControl = nomEnteControl;
    }

    public Integer getIdEnteControl() {
        return idEnteControl;
    }

    public void setIdEnteControl(Integer idEnteControl) {
        this.idEnteControl = idEnteControl;
    }

    public String getNomEnteControl() {
        return nomEnteControl;
    }

    public void setNomEnteControl(String nomEnteControl) {
        this.nomEnteControl = nomEnteControl;
    }

    @XmlTransient
    public List<PqeCasos> getPqeCasosList() {
        return pqeCasosList;
    }

    public void setPqeCasosList(List<PqeCasos> pqeCasosList) {
        this.pqeCasosList = pqeCasosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEnteControl != null ? idEnteControl.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaEntesControl)) {
            return false;
        }
        MaEntesControl other = (MaEntesControl) object;
        if ((this.idEnteControl == null && other.idEnteControl != null) || (this.idEnteControl != null && !this.idEnteControl.equals(other.idEnteControl))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaEntesControl[ idEnteControl=" + idEnteControl + " ]";
    }
    
}
