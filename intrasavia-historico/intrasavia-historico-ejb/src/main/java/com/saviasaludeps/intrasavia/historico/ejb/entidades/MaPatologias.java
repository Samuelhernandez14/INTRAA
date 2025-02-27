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
@Table(name = "ma_patologias")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaPatologias.findAll", query = "SELECT m FROM MaPatologias m"),
    @NamedQuery(name = "MaPatologias.findByIdPatologia", query = "SELECT m FROM MaPatologias m WHERE m.idPatologia = :idPatologia"),
    @NamedQuery(name = "MaPatologias.findByNomPatologia", query = "SELECT m FROM MaPatologias m WHERE m.nomPatologia = :nomPatologia"),
    @NamedQuery(name = "MaPatologias.findByCodSomos", query = "SELECT m FROM MaPatologias m WHERE m.codSomos = :codSomos"),
    @NamedQuery(name = "MaPatologias.findByAltoCosto", query = "SELECT m FROM MaPatologias m WHERE m.altoCosto = :altoCosto"),
    @NamedQuery(name = "MaPatologias.findByNomPrograma", query = "SELECT m FROM MaPatologias m WHERE m.nomPrograma = :nomPrograma")})
public class MaPatologias implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_patologia")
    private Integer idPatologia;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_patologia")
    private String nomPatologia;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 3)
    @Column(name = "cod_somos")
    private String codSomos;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "alto_costo")
    private String altoCosto;
    @Size(max = 100)
    @Column(name = "nom_programa")
    private String nomPrograma;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idPatologia", fetch = FetchType.LAZY)
    private List<RexRecobrosDetalles> rexRecobrosDetallesList;

    public MaPatologias() {
    }

    public MaPatologias(Integer idPatologia) {
        this.idPatologia = idPatologia;
    }

    public MaPatologias(Integer idPatologia, String nomPatologia, String codSomos, String altoCosto) {
        this.idPatologia = idPatologia;
        this.nomPatologia = nomPatologia;
        this.codSomos = codSomos;
        this.altoCosto = altoCosto;
    }

    public Integer getIdPatologia() {
        return idPatologia;
    }

    public void setIdPatologia(Integer idPatologia) {
        this.idPatologia = idPatologia;
    }

    public String getNomPatologia() {
        return nomPatologia;
    }

    public void setNomPatologia(String nomPatologia) {
        this.nomPatologia = nomPatologia;
    }

    public String getCodSomos() {
        return codSomos;
    }

    public void setCodSomos(String codSomos) {
        this.codSomos = codSomos;
    }

    public String getAltoCosto() {
        return altoCosto;
    }

    public void setAltoCosto(String altoCosto) {
        this.altoCosto = altoCosto;
    }

    public String getNomPrograma() {
        return nomPrograma;
    }

    public void setNomPrograma(String nomPrograma) {
        this.nomPrograma = nomPrograma;
    }

    @XmlTransient
    public List<RexRecobrosDetalles> getRexRecobrosDetallesList() {
        return rexRecobrosDetallesList;
    }

    public void setRexRecobrosDetallesList(List<RexRecobrosDetalles> rexRecobrosDetallesList) {
        this.rexRecobrosDetallesList = rexRecobrosDetallesList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPatologia != null ? idPatologia.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaPatologias)) {
            return false;
        }
        MaPatologias other = (MaPatologias) object;
        if ((this.idPatologia == null && other.idPatologia != null) || (this.idPatologia != null && !this.idPatologia.equals(other.idPatologia))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaPatologias[ idPatologia=" + idPatologia + " ]";
    }
    
}
