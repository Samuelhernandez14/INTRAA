/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.administracion.bean;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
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
 * @author Fabian Coronel
 */
@Entity
@Table(name = "ma_diagnosticos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaDiagnosticos.findAll", query = "SELECT m FROM MaDiagnosticos m"),
    @NamedQuery(name = "MaDiagnosticos.findByIdDiagnostico", query = "SELECT m FROM MaDiagnosticos m WHERE m.idDiagnostico = :idDiagnostico"),
    @NamedQuery(name = "MaDiagnosticos.findByCodDiagnostico", query = "SELECT m FROM MaDiagnosticos m WHERE m.codDiagnostico = :codDiagnostico"),
    @NamedQuery(name = "MaDiagnosticos.findByNomDiagnostico", query = "SELECT m FROM MaDiagnosticos m WHERE m.nomDiagnostico = :nomDiagnostico"),
    @NamedQuery(name = "MaDiagnosticos.findByCodCategoria", query = "SELECT m FROM MaDiagnosticos m WHERE m.codCategoria = :codCategoria"),
    @NamedQuery(name = "MaDiagnosticos.findByAsterisco", query = "SELECT m FROM MaDiagnosticos m WHERE m.asterisco = :asterisco"),
    @NamedQuery(name = "MaDiagnosticos.findByDaga", query = "SELECT m FROM MaDiagnosticos m WHERE m.daga = :daga"),
    @NamedQuery(name = "MaDiagnosticos.findByEstado", query = "SELECT m FROM MaDiagnosticos m WHERE m.estado = :estado"),
    @NamedQuery(name = "MaDiagnosticos.findByCaInfantil", query = "SELECT m FROM MaDiagnosticos m WHERE m.caInfantil = :caInfantil")})
public class MaDiagnosticos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_diagnostico")
    private Integer idDiagnostico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "cod_diagnostico")
    private String codDiagnostico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1000)
    @Column(name = "nom_diagnostico")
    private String nomDiagnostico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 3)
    @Column(name = "cod_categoria")
    private String codCategoria;
    @Size(max = 10)
    @Column(name = "asterisco")
    private String asterisco;
    @Size(max = 10)
    @Column(name = "daga")
    private String daga;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "estado")
    private String estado;
    @Column(name = "ca_infantil")
    private Integer caInfantil;
    @OneToMany(mappedBy = "idDiagnostico")
    private List<AfAfiliadosAltoCosto> afAfiliadosAltoCostoList;

    public MaDiagnosticos() {
    }

    public MaDiagnosticos(Integer idDiagnostico) {
        this.idDiagnostico = idDiagnostico;
    }

    public MaDiagnosticos(Integer idDiagnostico, String codDiagnostico, String nomDiagnostico, String codCategoria, String estado) {
        this.idDiagnostico = idDiagnostico;
        this.codDiagnostico = codDiagnostico;
        this.nomDiagnostico = nomDiagnostico;
        this.codCategoria = codCategoria;
        this.estado = estado;
    }

    public Integer getIdDiagnostico() {
        return idDiagnostico;
    }

    public void setIdDiagnostico(Integer idDiagnostico) {
        this.idDiagnostico = idDiagnostico;
    }

    public String getCodDiagnostico() {
        return codDiagnostico;
    }

    public void setCodDiagnostico(String codDiagnostico) {
        this.codDiagnostico = codDiagnostico;
    }

    public String getNomDiagnostico() {
        return nomDiagnostico;
    }

    public void setNomDiagnostico(String nomDiagnostico) {
        this.nomDiagnostico = nomDiagnostico;
    }

    public String getCodCategoria() {
        return codCategoria;
    }

    public void setCodCategoria(String codCategoria) {
        this.codCategoria = codCategoria;
    }

    public String getAsterisco() {
        return asterisco;
    }

    public void setAsterisco(String asterisco) {
        this.asterisco = asterisco;
    }

    public String getDaga() {
        return daga;
    }

    public void setDaga(String daga) {
        this.daga = daga;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Integer getCaInfantil() {
        return caInfantil;
    }

    public void setCaInfantil(Integer caInfantil) {
        this.caInfantil = caInfantil;
    }

    @XmlTransient
    public List<AfAfiliadosAltoCosto> getAfAfiliadosAltoCostoList() {
        return afAfiliadosAltoCostoList;
    }

    public void setAfAfiliadosAltoCostoList(List<AfAfiliadosAltoCosto> afAfiliadosAltoCostoList) {
        this.afAfiliadosAltoCostoList = afAfiliadosAltoCostoList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDiagnostico != null ? idDiagnostico.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaDiagnosticos)) {
            return false;
        }
        MaDiagnosticos other = (MaDiagnosticos) object;
        if ((this.idDiagnostico == null && other.idDiagnostico != null) || (this.idDiagnostico != null && !this.idDiagnostico.equals(other.idDiagnostico))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.web.administracion.bean.MaDiagnosticos[ idDiagnostico=" + idDiagnostico + " ]";
    }
    
}
