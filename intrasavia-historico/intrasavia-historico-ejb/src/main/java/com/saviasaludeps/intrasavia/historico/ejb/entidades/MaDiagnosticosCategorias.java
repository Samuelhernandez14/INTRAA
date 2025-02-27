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
@Table(name = "ma_diagnosticos_categorias")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaDiagnosticosCategorias.findAll", query = "SELECT m FROM MaDiagnosticosCategorias m"),
    @NamedQuery(name = "MaDiagnosticosCategorias.findByIdDxCategoria", query = "SELECT m FROM MaDiagnosticosCategorias m WHERE m.idDxCategoria = :idDxCategoria"),
    @NamedQuery(name = "MaDiagnosticosCategorias.findByCodDxCategoria", query = "SELECT m FROM MaDiagnosticosCategorias m WHERE m.codDxCategoria = :codDxCategoria"),
    @NamedQuery(name = "MaDiagnosticosCategorias.findByNomDxCategoria", query = "SELECT m FROM MaDiagnosticosCategorias m WHERE m.nomDxCategoria = :nomDxCategoria"),
    @NamedQuery(name = "MaDiagnosticosCategorias.findByCodDxCapitulo", query = "SELECT m FROM MaDiagnosticosCategorias m WHERE m.codDxCapitulo = :codDxCapitulo")})
public class MaDiagnosticosCategorias implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_dx_categoria")
    private Integer idDxCategoria;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 3)
    @Column(name = "cod_dx_categoria")
    private String codDxCategoria;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "nom_dx_categoria")
    private String nomDxCategoria;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "cod_dx_capitulo")
    private String codDxCapitulo;

    public MaDiagnosticosCategorias() {
    }

    public MaDiagnosticosCategorias(Integer idDxCategoria) {
        this.idDxCategoria = idDxCategoria;
    }

    public MaDiagnosticosCategorias(Integer idDxCategoria, String codDxCategoria, String nomDxCategoria, String codDxCapitulo) {
        this.idDxCategoria = idDxCategoria;
        this.codDxCategoria = codDxCategoria;
        this.nomDxCategoria = nomDxCategoria;
        this.codDxCapitulo = codDxCapitulo;
    }

    public Integer getIdDxCategoria() {
        return idDxCategoria;
    }

    public void setIdDxCategoria(Integer idDxCategoria) {
        this.idDxCategoria = idDxCategoria;
    }

    public String getCodDxCategoria() {
        return codDxCategoria;
    }

    public void setCodDxCategoria(String codDxCategoria) {
        this.codDxCategoria = codDxCategoria;
    }

    public String getNomDxCategoria() {
        return nomDxCategoria;
    }

    public void setNomDxCategoria(String nomDxCategoria) {
        this.nomDxCategoria = nomDxCategoria;
    }

    public String getCodDxCapitulo() {
        return codDxCapitulo;
    }

    public void setCodDxCapitulo(String codDxCapitulo) {
        this.codDxCapitulo = codDxCapitulo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDxCategoria != null ? idDxCategoria.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaDiagnosticosCategorias)) {
            return false;
        }
        MaDiagnosticosCategorias other = (MaDiagnosticosCategorias) object;
        if ((this.idDxCategoria == null && other.idDxCategoria != null) || (this.idDxCategoria != null && !this.idDxCategoria.equals(other.idDxCategoria))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaDiagnosticosCategorias[ idDxCategoria=" + idDxCategoria + " ]";
    }
    
}
