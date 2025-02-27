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
@Table(name = "ma_diagnosticos_capitulos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaDiagnosticosCapitulos.findAll", query = "SELECT m FROM MaDiagnosticosCapitulos m"),
    @NamedQuery(name = "MaDiagnosticosCapitulos.findByIdDxCapitulo", query = "SELECT m FROM MaDiagnosticosCapitulos m WHERE m.idDxCapitulo = :idDxCapitulo"),
    @NamedQuery(name = "MaDiagnosticosCapitulos.findByCodDxCapitulo", query = "SELECT m FROM MaDiagnosticosCapitulos m WHERE m.codDxCapitulo = :codDxCapitulo"),
    @NamedQuery(name = "MaDiagnosticosCapitulos.findByNomDxCapitulo", query = "SELECT m FROM MaDiagnosticosCapitulos m WHERE m.nomDxCapitulo = :nomDxCapitulo")})
public class MaDiagnosticosCapitulos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_dx_capitulo")
    private Integer idDxCapitulo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "cod_dx_capitulo")
    private String codDxCapitulo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "nom_dx_capitulo")
    private String nomDxCapitulo;

    public MaDiagnosticosCapitulos() {
    }

    public MaDiagnosticosCapitulos(Integer idDxCapitulo) {
        this.idDxCapitulo = idDxCapitulo;
    }

    public MaDiagnosticosCapitulos(Integer idDxCapitulo, String codDxCapitulo, String nomDxCapitulo) {
        this.idDxCapitulo = idDxCapitulo;
        this.codDxCapitulo = codDxCapitulo;
        this.nomDxCapitulo = nomDxCapitulo;
    }

    public Integer getIdDxCapitulo() {
        return idDxCapitulo;
    }

    public void setIdDxCapitulo(Integer idDxCapitulo) {
        this.idDxCapitulo = idDxCapitulo;
    }

    public String getCodDxCapitulo() {
        return codDxCapitulo;
    }

    public void setCodDxCapitulo(String codDxCapitulo) {
        this.codDxCapitulo = codDxCapitulo;
    }

    public String getNomDxCapitulo() {
        return nomDxCapitulo;
    }

    public void setNomDxCapitulo(String nomDxCapitulo) {
        this.nomDxCapitulo = nomDxCapitulo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDxCapitulo != null ? idDxCapitulo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaDiagnosticosCapitulos)) {
            return false;
        }
        MaDiagnosticosCapitulos other = (MaDiagnosticosCapitulos) object;
        if ((this.idDxCapitulo == null && other.idDxCapitulo != null) || (this.idDxCapitulo != null && !this.idDxCapitulo.equals(other.idDxCapitulo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaDiagnosticosCapitulos[ idDxCapitulo=" + idDxCapitulo + " ]";
    }
    
}
