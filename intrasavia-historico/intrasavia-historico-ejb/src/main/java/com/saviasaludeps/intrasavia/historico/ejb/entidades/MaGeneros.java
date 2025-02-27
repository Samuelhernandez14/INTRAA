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
@Table(name = "ma_generos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaGeneros.findAll", query = "SELECT m FROM MaGeneros m"),
    @NamedQuery(name = "MaGeneros.findByIdGenero", query = "SELECT m FROM MaGeneros m WHERE m.idGenero = :idGenero"),
    @NamedQuery(name = "MaGeneros.findByCodGenero", query = "SELECT m FROM MaGeneros m WHERE m.codGenero = :codGenero"),
    @NamedQuery(name = "MaGeneros.findByNomGenero", query = "SELECT m FROM MaGeneros m WHERE m.nomGenero = :nomGenero"),
    @NamedQuery(name = "MaGeneros.findByCodCuentas", query = "SELECT m FROM MaGeneros m WHERE m.codCuentas = :codCuentas")})
public class MaGeneros implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_genero")
    private Integer idGenero;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "cod_genero")
    private String codGenero;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_genero")
    private String nomGenero;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cod_cuentas")
    private int codCuentas;

    public MaGeneros() {
    }

    public MaGeneros(Integer idGenero) {
        this.idGenero = idGenero;
    }

    public MaGeneros(Integer idGenero, String codGenero, String nomGenero, int codCuentas) {
        this.idGenero = idGenero;
        this.codGenero = codGenero;
        this.nomGenero = nomGenero;
        this.codCuentas = codCuentas;
    }

    public Integer getIdGenero() {
        return idGenero;
    }

    public void setIdGenero(Integer idGenero) {
        this.idGenero = idGenero;
    }

    public String getCodGenero() {
        return codGenero;
    }

    public void setCodGenero(String codGenero) {
        this.codGenero = codGenero;
    }

    public String getNomGenero() {
        return nomGenero;
    }

    public void setNomGenero(String nomGenero) {
        this.nomGenero = nomGenero;
    }

    public int getCodCuentas() {
        return codCuentas;
    }

    public void setCodCuentas(int codCuentas) {
        this.codCuentas = codCuentas;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idGenero != null ? idGenero.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaGeneros)) {
            return false;
        }
        MaGeneros other = (MaGeneros) object;
        if ((this.idGenero == null && other.idGenero != null) || (this.idGenero != null && !this.idGenero.equals(other.idGenero))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaGeneros[ idGenero=" + idGenero + " ]";
    }
    
}
