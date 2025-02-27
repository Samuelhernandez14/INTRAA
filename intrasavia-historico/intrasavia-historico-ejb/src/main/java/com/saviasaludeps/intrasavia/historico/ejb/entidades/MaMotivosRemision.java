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
@Table(name = "ma_motivos_remision")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaMotivosRemision.findAll", query = "SELECT m FROM MaMotivosRemision m"),
    @NamedQuery(name = "MaMotivosRemision.findByIdMotivoRemision", query = "SELECT m FROM MaMotivosRemision m WHERE m.idMotivoRemision = :idMotivoRemision"),
    @NamedQuery(name = "MaMotivosRemision.findByCodMotivoRemision", query = "SELECT m FROM MaMotivosRemision m WHERE m.codMotivoRemision = :codMotivoRemision"),
    @NamedQuery(name = "MaMotivosRemision.findByNomMotivoRemision", query = "SELECT m FROM MaMotivosRemision m WHERE m.nomMotivoRemision = :nomMotivoRemision")})
public class MaMotivosRemision implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_motivo_remision")
    private Integer idMotivoRemision;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "cod_motivo_remision")
    private String codMotivoRemision;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_motivo_remision")
    private String nomMotivoRemision;

    public MaMotivosRemision() {
    }

    public MaMotivosRemision(Integer idMotivoRemision) {
        this.idMotivoRemision = idMotivoRemision;
    }

    public MaMotivosRemision(Integer idMotivoRemision, String codMotivoRemision, String nomMotivoRemision) {
        this.idMotivoRemision = idMotivoRemision;
        this.codMotivoRemision = codMotivoRemision;
        this.nomMotivoRemision = nomMotivoRemision;
    }

    public Integer getIdMotivoRemision() {
        return idMotivoRemision;
    }

    public void setIdMotivoRemision(Integer idMotivoRemision) {
        this.idMotivoRemision = idMotivoRemision;
    }

    public String getCodMotivoRemision() {
        return codMotivoRemision;
    }

    public void setCodMotivoRemision(String codMotivoRemision) {
        this.codMotivoRemision = codMotivoRemision;
    }

    public String getNomMotivoRemision() {
        return nomMotivoRemision;
    }

    public void setNomMotivoRemision(String nomMotivoRemision) {
        this.nomMotivoRemision = nomMotivoRemision;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMotivoRemision != null ? idMotivoRemision.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaMotivosRemision)) {
            return false;
        }
        MaMotivosRemision other = (MaMotivosRemision) object;
        if ((this.idMotivoRemision == null && other.idMotivoRemision != null) || (this.idMotivoRemision != null && !this.idMotivoRemision.equals(other.idMotivoRemision))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaMotivosRemision[ idMotivoRemision=" + idMotivoRemision + " ]";
    }
    
}
