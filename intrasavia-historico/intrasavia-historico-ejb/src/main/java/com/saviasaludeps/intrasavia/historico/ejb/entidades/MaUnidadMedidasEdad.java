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
@Table(name = "ma_unidad_medidas_edad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaUnidadMedidasEdad.findAll", query = "SELECT m FROM MaUnidadMedidasEdad m"),
    @NamedQuery(name = "MaUnidadMedidasEdad.findByIdUnidadMedidaEdad", query = "SELECT m FROM MaUnidadMedidasEdad m WHERE m.idUnidadMedidaEdad = :idUnidadMedidaEdad"),
    @NamedQuery(name = "MaUnidadMedidasEdad.findByCodUnidadMedidaEdad", query = "SELECT m FROM MaUnidadMedidasEdad m WHERE m.codUnidadMedidaEdad = :codUnidadMedidaEdad"),
    @NamedQuery(name = "MaUnidadMedidasEdad.findByNomUnidadMedidaEdad", query = "SELECT m FROM MaUnidadMedidasEdad m WHERE m.nomUnidadMedidaEdad = :nomUnidadMedidaEdad")})
public class MaUnidadMedidasEdad implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_unidad_medida_edad")
    private Integer idUnidadMedidaEdad;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cod_unidad_medida_edad")
    private int codUnidadMedidaEdad;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_unidad_medida_edad")
    private String nomUnidadMedidaEdad;

    public MaUnidadMedidasEdad() {
    }

    public MaUnidadMedidasEdad(Integer idUnidadMedidaEdad) {
        this.idUnidadMedidaEdad = idUnidadMedidaEdad;
    }

    public MaUnidadMedidasEdad(Integer idUnidadMedidaEdad, int codUnidadMedidaEdad, String nomUnidadMedidaEdad) {
        this.idUnidadMedidaEdad = idUnidadMedidaEdad;
        this.codUnidadMedidaEdad = codUnidadMedidaEdad;
        this.nomUnidadMedidaEdad = nomUnidadMedidaEdad;
    }

    public Integer getIdUnidadMedidaEdad() {
        return idUnidadMedidaEdad;
    }

    public void setIdUnidadMedidaEdad(Integer idUnidadMedidaEdad) {
        this.idUnidadMedidaEdad = idUnidadMedidaEdad;
    }

    public int getCodUnidadMedidaEdad() {
        return codUnidadMedidaEdad;
    }

    public void setCodUnidadMedidaEdad(int codUnidadMedidaEdad) {
        this.codUnidadMedidaEdad = codUnidadMedidaEdad;
    }

    public String getNomUnidadMedidaEdad() {
        return nomUnidadMedidaEdad;
    }

    public void setNomUnidadMedidaEdad(String nomUnidadMedidaEdad) {
        this.nomUnidadMedidaEdad = nomUnidadMedidaEdad;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUnidadMedidaEdad != null ? idUnidadMedidaEdad.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaUnidadMedidasEdad)) {
            return false;
        }
        MaUnidadMedidasEdad other = (MaUnidadMedidasEdad) object;
        if ((this.idUnidadMedidaEdad == null && other.idUnidadMedidaEdad != null) || (this.idUnidadMedidaEdad != null && !this.idUnidadMedidaEdad.equals(other.idUnidadMedidaEdad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaUnidadMedidasEdad[ idUnidadMedidaEdad=" + idUnidadMedidaEdad + " ]";
    }
    
}
