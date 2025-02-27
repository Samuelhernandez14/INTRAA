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
@Table(name = "ma_actos_quirurgicos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaActosQuirurgicos.findAll", query = "SELECT m FROM MaActosQuirurgicos m"),
    @NamedQuery(name = "MaActosQuirurgicos.findByIdActoQuirurgico", query = "SELECT m FROM MaActosQuirurgicos m WHERE m.idActoQuirurgico = :idActoQuirurgico"),
    @NamedQuery(name = "MaActosQuirurgicos.findByCodActoQuirurgico", query = "SELECT m FROM MaActosQuirurgicos m WHERE m.codActoQuirurgico = :codActoQuirurgico"),
    @NamedQuery(name = "MaActosQuirurgicos.findByNomActoQuirurgico", query = "SELECT m FROM MaActosQuirurgicos m WHERE m.nomActoQuirurgico = :nomActoQuirurgico")})
public class MaActosQuirurgicos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_acto_quirurgico")
    private Integer idActoQuirurgico;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cod_acto_quirurgico")
    private int codActoQuirurgico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_acto_quirurgico")
    private String nomActoQuirurgico;

    public MaActosQuirurgicos() {
    }

    public MaActosQuirurgicos(Integer idActoQuirurgico) {
        this.idActoQuirurgico = idActoQuirurgico;
    }

    public MaActosQuirurgicos(Integer idActoQuirurgico, int codActoQuirurgico, String nomActoQuirurgico) {
        this.idActoQuirurgico = idActoQuirurgico;
        this.codActoQuirurgico = codActoQuirurgico;
        this.nomActoQuirurgico = nomActoQuirurgico;
    }

    public Integer getIdActoQuirurgico() {
        return idActoQuirurgico;
    }

    public void setIdActoQuirurgico(Integer idActoQuirurgico) {
        this.idActoQuirurgico = idActoQuirurgico;
    }

    public int getCodActoQuirurgico() {
        return codActoQuirurgico;
    }

    public void setCodActoQuirurgico(int codActoQuirurgico) {
        this.codActoQuirurgico = codActoQuirurgico;
    }

    public String getNomActoQuirurgico() {
        return nomActoQuirurgico;
    }

    public void setNomActoQuirurgico(String nomActoQuirurgico) {
        this.nomActoQuirurgico = nomActoQuirurgico;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idActoQuirurgico != null ? idActoQuirurgico.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaActosQuirurgicos)) {
            return false;
        }
        MaActosQuirurgicos other = (MaActosQuirurgicos) object;
        if ((this.idActoQuirurgico == null && other.idActoQuirurgico != null) || (this.idActoQuirurgico != null && !this.idActoQuirurgico.equals(other.idActoQuirurgico))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaActosQuirurgicos[ idActoQuirurgico=" + idActoQuirurgico + " ]";
    }
    
}
