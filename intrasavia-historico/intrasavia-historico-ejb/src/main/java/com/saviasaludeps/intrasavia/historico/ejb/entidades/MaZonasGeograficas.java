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
@Table(name = "ma_zonas_geograficas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaZonasGeograficas.findAll", query = "SELECT m FROM MaZonasGeograficas m"),
    @NamedQuery(name = "MaZonasGeograficas.findByIdZonaGeografica", query = "SELECT m FROM MaZonasGeograficas m WHERE m.idZonaGeografica = :idZonaGeografica"),
    @NamedQuery(name = "MaZonasGeograficas.findByCodZonaGeografica", query = "SELECT m FROM MaZonasGeograficas m WHERE m.codZonaGeografica = :codZonaGeografica"),
    @NamedQuery(name = "MaZonasGeograficas.findByNomZonaGeografica", query = "SELECT m FROM MaZonasGeograficas m WHERE m.nomZonaGeografica = :nomZonaGeografica")})
public class MaZonasGeograficas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_zona_geografica")
    private Integer idZonaGeografica;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "cod_zona_geografica")
    private String codZonaGeografica;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_zona_geografica")
    private String nomZonaGeografica;

    public MaZonasGeograficas() {
    }

    public MaZonasGeograficas(Integer idZonaGeografica) {
        this.idZonaGeografica = idZonaGeografica;
    }

    public MaZonasGeograficas(Integer idZonaGeografica, String codZonaGeografica, String nomZonaGeografica) {
        this.idZonaGeografica = idZonaGeografica;
        this.codZonaGeografica = codZonaGeografica;
        this.nomZonaGeografica = nomZonaGeografica;
    }

    public Integer getIdZonaGeografica() {
        return idZonaGeografica;
    }

    public void setIdZonaGeografica(Integer idZonaGeografica) {
        this.idZonaGeografica = idZonaGeografica;
    }

    public String getCodZonaGeografica() {
        return codZonaGeografica;
    }

    public void setCodZonaGeografica(String codZonaGeografica) {
        this.codZonaGeografica = codZonaGeografica;
    }

    public String getNomZonaGeografica() {
        return nomZonaGeografica;
    }

    public void setNomZonaGeografica(String nomZonaGeografica) {
        this.nomZonaGeografica = nomZonaGeografica;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idZonaGeografica != null ? idZonaGeografica.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaZonasGeograficas)) {
            return false;
        }
        MaZonasGeograficas other = (MaZonasGeograficas) object;
        if ((this.idZonaGeografica == null && other.idZonaGeografica != null) || (this.idZonaGeografica != null && !this.idZonaGeografica.equals(other.idZonaGeografica))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaZonasGeograficas[ idZonaGeografica=" + idZonaGeografica + " ]";
    }
    
}
