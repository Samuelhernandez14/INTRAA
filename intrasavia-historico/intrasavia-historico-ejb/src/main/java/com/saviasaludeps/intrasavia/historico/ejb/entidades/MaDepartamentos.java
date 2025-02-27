/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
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
@Table(name = "ma_departamentos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaDepartamentos.findAll", query = "SELECT m FROM MaDepartamentos m"),
    @NamedQuery(name = "MaDepartamentos.findByIdDepartamento", query = "SELECT m FROM MaDepartamentos m WHERE m.idDepartamento = :idDepartamento"),
    @NamedQuery(name = "MaDepartamentos.findByCodDepartamento", query = "SELECT m FROM MaDepartamentos m WHERE m.codDepartamento = :codDepartamento"),
    @NamedQuery(name = "MaDepartamentos.findByNomDepartamento", query = "SELECT m FROM MaDepartamentos m WHERE m.nomDepartamento = :nomDepartamento")})
public class MaDepartamentos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_departamento")
    private Integer idDepartamento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "cod_departamento")
    private String codDepartamento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_departamento")
    private String nomDepartamento;
    @OneToMany(mappedBy = "idDepartamento", fetch = FetchType.LAZY)
    private List<MaMunicipios> maMunicipiosList;

    public MaDepartamentos() {
    }

    public MaDepartamentos(Integer idDepartamento) {
        this.idDepartamento = idDepartamento;
    }

    public MaDepartamentos(Integer idDepartamento, String codDepartamento, String nomDepartamento) {
        this.idDepartamento = idDepartamento;
        this.codDepartamento = codDepartamento;
        this.nomDepartamento = nomDepartamento;
    }

    public Integer getIdDepartamento() {
        return idDepartamento;
    }

    public void setIdDepartamento(Integer idDepartamento) {
        this.idDepartamento = idDepartamento;
    }

    public String getCodDepartamento() {
        return codDepartamento;
    }

    public void setCodDepartamento(String codDepartamento) {
        this.codDepartamento = codDepartamento;
    }

    public String getNomDepartamento() {
        return nomDepartamento;
    }

    public void setNomDepartamento(String nomDepartamento) {
        this.nomDepartamento = nomDepartamento;
    }

    @XmlTransient
    public List<MaMunicipios> getMaMunicipiosList() {
        return maMunicipiosList;
    }

    public void setMaMunicipiosList(List<MaMunicipios> maMunicipiosList) {
        this.maMunicipiosList = maMunicipiosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDepartamento != null ? idDepartamento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaDepartamentos)) {
            return false;
        }
        MaDepartamentos other = (MaDepartamentos) object;
        if ((this.idDepartamento == null && other.idDepartamento != null) || (this.idDepartamento != null && !this.idDepartamento.equals(other.idDepartamento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaDepartamentos[ idDepartamento=" + idDepartamento + " ]";
    }
    
}
