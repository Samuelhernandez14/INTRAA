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
@Table(name = "ma_barrios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaBarrios.findAll", query = "SELECT m FROM MaBarrios m"),
    @NamedQuery(name = "MaBarrios.findByIdBarrio", query = "SELECT m FROM MaBarrios m WHERE m.idBarrio = :idBarrio"),
    @NamedQuery(name = "MaBarrios.findByCodBarrio", query = "SELECT m FROM MaBarrios m WHERE m.codBarrio = :codBarrio"),
    @NamedQuery(name = "MaBarrios.findByCodDepartamento", query = "SELECT m FROM MaBarrios m WHERE m.codDepartamento = :codDepartamento"),
    @NamedQuery(name = "MaBarrios.findByCodMunicipio", query = "SELECT m FROM MaBarrios m WHERE m.codMunicipio = :codMunicipio"),
    @NamedQuery(name = "MaBarrios.findByCodigoBarrio", query = "SELECT m FROM MaBarrios m WHERE m.codigoBarrio = :codigoBarrio"),
    @NamedQuery(name = "MaBarrios.findByNomBarrio", query = "SELECT m FROM MaBarrios m WHERE m.nomBarrio = :nomBarrio")})
public class MaBarrios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_barrio")
    private Integer idBarrio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 9)
    @Column(name = "cod_barrio")
    private String codBarrio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "cod_departamento")
    private String codDepartamento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 3)
    @Column(name = "cod_municipio")
    private String codMunicipio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 4)
    @Column(name = "codigo_barrio")
    private String codigoBarrio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_barrio")
    private String nomBarrio;

    public MaBarrios() {
    }

    public MaBarrios(Integer idBarrio) {
        this.idBarrio = idBarrio;
    }

    public MaBarrios(Integer idBarrio, String codBarrio, String codDepartamento, String codMunicipio, String codigoBarrio, String nomBarrio) {
        this.idBarrio = idBarrio;
        this.codBarrio = codBarrio;
        this.codDepartamento = codDepartamento;
        this.codMunicipio = codMunicipio;
        this.codigoBarrio = codigoBarrio;
        this.nomBarrio = nomBarrio;
    }

    public Integer getIdBarrio() {
        return idBarrio;
    }

    public void setIdBarrio(Integer idBarrio) {
        this.idBarrio = idBarrio;
    }

    public String getCodBarrio() {
        return codBarrio;
    }

    public void setCodBarrio(String codBarrio) {
        this.codBarrio = codBarrio;
    }

    public String getCodDepartamento() {
        return codDepartamento;
    }

    public void setCodDepartamento(String codDepartamento) {
        this.codDepartamento = codDepartamento;
    }

    public String getCodMunicipio() {
        return codMunicipio;
    }

    public void setCodMunicipio(String codMunicipio) {
        this.codMunicipio = codMunicipio;
    }

    public String getCodigoBarrio() {
        return codigoBarrio;
    }

    public void setCodigoBarrio(String codigoBarrio) {
        this.codigoBarrio = codigoBarrio;
    }

    public String getNomBarrio() {
        return nomBarrio;
    }

    public void setNomBarrio(String nomBarrio) {
        this.nomBarrio = nomBarrio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idBarrio != null ? idBarrio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaBarrios)) {
            return false;
        }
        MaBarrios other = (MaBarrios) object;
        if ((this.idBarrio == null && other.idBarrio != null) || (this.idBarrio != null && !this.idBarrio.equals(other.idBarrio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaBarrios[ idBarrio=" + idBarrio + " ]";
    }
    
}
