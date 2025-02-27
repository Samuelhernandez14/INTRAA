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
@Table(name = "ma_causas_externas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaCausasExternas.findAll", query = "SELECT m FROM MaCausasExternas m"),
    @NamedQuery(name = "MaCausasExternas.findByIdCausaExterna", query = "SELECT m FROM MaCausasExternas m WHERE m.idCausaExterna = :idCausaExterna"),
    @NamedQuery(name = "MaCausasExternas.findByCodCausaExterna", query = "SELECT m FROM MaCausasExternas m WHERE m.codCausaExterna = :codCausaExterna"),
    @NamedQuery(name = "MaCausasExternas.findByNomCausaExterna", query = "SELECT m FROM MaCausasExternas m WHERE m.nomCausaExterna = :nomCausaExterna"),
    @NamedQuery(name = "MaCausasExternas.findBySomCausaExterna", query = "SELECT m FROM MaCausasExternas m WHERE m.somCausaExterna = :somCausaExterna")})
public class MaCausasExternas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_causa_externa")
    private Integer idCausaExterna;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "cod_causa_externa")
    private String codCausaExterna;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_causa_externa")
    private String nomCausaExterna;
    @Size(max = 2)
    @Column(name = "som_causa_externa")
    private String somCausaExterna;

    public MaCausasExternas() {
    }

    public MaCausasExternas(Integer idCausaExterna) {
        this.idCausaExterna = idCausaExterna;
    }

    public MaCausasExternas(Integer idCausaExterna, String codCausaExterna, String nomCausaExterna) {
        this.idCausaExterna = idCausaExterna;
        this.codCausaExterna = codCausaExterna;
        this.nomCausaExterna = nomCausaExterna;
    }

    public Integer getIdCausaExterna() {
        return idCausaExterna;
    }

    public void setIdCausaExterna(Integer idCausaExterna) {
        this.idCausaExterna = idCausaExterna;
    }

    public String getCodCausaExterna() {
        return codCausaExterna;
    }

    public void setCodCausaExterna(String codCausaExterna) {
        this.codCausaExterna = codCausaExterna;
    }

    public String getNomCausaExterna() {
        return nomCausaExterna;
    }

    public void setNomCausaExterna(String nomCausaExterna) {
        this.nomCausaExterna = nomCausaExterna;
    }

    public String getSomCausaExterna() {
        return somCausaExterna;
    }

    public void setSomCausaExterna(String somCausaExterna) {
        this.somCausaExterna = somCausaExterna;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCausaExterna != null ? idCausaExterna.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaCausasExternas)) {
            return false;
        }
        MaCausasExternas other = (MaCausasExternas) object;
        if ((this.idCausaExterna == null && other.idCausaExterna != null) || (this.idCausaExterna != null && !this.idCausaExterna.equals(other.idCausaExterna))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaCausasExternas[ idCausaExterna=" + idCausaExterna + " ]";
    }
    
}
