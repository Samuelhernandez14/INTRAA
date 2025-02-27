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
@Table(name = "ma_tipos_documentos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaTiposDocumentos.findAll", query = "SELECT m FROM MaTiposDocumentos m"),
    @NamedQuery(name = "MaTiposDocumentos.findByIdTipoDocumento", query = "SELECT m FROM MaTiposDocumentos m WHERE m.idTipoDocumento = :idTipoDocumento"),
    @NamedQuery(name = "MaTiposDocumentos.findByCodTipoDocumento", query = "SELECT m FROM MaTiposDocumentos m WHERE m.codTipoDocumento = :codTipoDocumento"),
    @NamedQuery(name = "MaTiposDocumentos.findByNomTipoDocumento", query = "SELECT m FROM MaTiposDocumentos m WHERE m.nomTipoDocumento = :nomTipoDocumento"),
    @NamedQuery(name = "MaTiposDocumentos.findByAltTipoDocumento", query = "SELECT m FROM MaTiposDocumentos m WHERE m.altTipoDocumento = :altTipoDocumento"),
    @NamedQuery(name = "MaTiposDocumentos.findBySomos", query = "SELECT m FROM MaTiposDocumentos m WHERE m.somos = :somos"),
    @NamedQuery(name = "MaTiposDocumentos.findByLonTipoDocumento", query = "SELECT m FROM MaTiposDocumentos m WHERE m.lonTipoDocumento = :lonTipoDocumento")})
public class MaTiposDocumentos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_tipo_documento")
    private Integer idTipoDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "cod_tipo_documento")
    private String codTipoDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_tipo_documento")
    private String nomTipoDocumento;
    @Column(name = "alt_tipo_documento")
    private Integer altTipoDocumento;
    @Column(name = "somos")
    private Integer somos;
    @Basic(optional = false)
    @NotNull
    @Column(name = "lon_tipo_documento")
    private int lonTipoDocumento;
    @OneToMany(mappedBy = "idTipoDocumento", fetch = FetchType.LAZY)
    private List<AfAfiliados> afAfiliadosList;

    public MaTiposDocumentos() {
    }

    public MaTiposDocumentos(Integer idTipoDocumento) {
        this.idTipoDocumento = idTipoDocumento;
    }

    public MaTiposDocumentos(Integer idTipoDocumento, String codTipoDocumento, String nomTipoDocumento, int lonTipoDocumento) {
        this.idTipoDocumento = idTipoDocumento;
        this.codTipoDocumento = codTipoDocumento;
        this.nomTipoDocumento = nomTipoDocumento;
        this.lonTipoDocumento = lonTipoDocumento;
    }

    public Integer getIdTipoDocumento() {
        return idTipoDocumento;
    }

    public void setIdTipoDocumento(Integer idTipoDocumento) {
        this.idTipoDocumento = idTipoDocumento;
    }

    public String getCodTipoDocumento() {
        return codTipoDocumento;
    }

    public void setCodTipoDocumento(String codTipoDocumento) {
        this.codTipoDocumento = codTipoDocumento;
    }

    public String getNomTipoDocumento() {
        return nomTipoDocumento;
    }

    public void setNomTipoDocumento(String nomTipoDocumento) {
        this.nomTipoDocumento = nomTipoDocumento;
    }

    public Integer getAltTipoDocumento() {
        return altTipoDocumento;
    }

    public void setAltTipoDocumento(Integer altTipoDocumento) {
        this.altTipoDocumento = altTipoDocumento;
    }

    public Integer getSomos() {
        return somos;
    }

    public void setSomos(Integer somos) {
        this.somos = somos;
    }

    public int getLonTipoDocumento() {
        return lonTipoDocumento;
    }

    public void setLonTipoDocumento(int lonTipoDocumento) {
        this.lonTipoDocumento = lonTipoDocumento;
    }

    @XmlTransient
    public List<AfAfiliados> getAfAfiliadosList() {
        return afAfiliadosList;
    }

    public void setAfAfiliadosList(List<AfAfiliados> afAfiliadosList) {
        this.afAfiliadosList = afAfiliadosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoDocumento != null ? idTipoDocumento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaTiposDocumentos)) {
            return false;
        }
        MaTiposDocumentos other = (MaTiposDocumentos) object;
        if ((this.idTipoDocumento == null && other.idTipoDocumento != null) || (this.idTipoDocumento != null && !this.idTipoDocumento.equals(other.idTipoDocumento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaTiposDocumentos[ idTipoDocumento=" + idTipoDocumento + " ]";
    }
    
}
