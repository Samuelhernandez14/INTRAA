/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "af_afiliados_alto_costo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfAfiliadosAltoCosto.findAll", query = "SELECT a FROM AfAfiliadosAltoCosto a"),
    @NamedQuery(name = "AfAfiliadosAltoCosto.findByIdAfiliadoAltoCosto", query = "SELECT a FROM AfAfiliadosAltoCosto a WHERE a.idAfiliadoAltoCosto = :idAfiliadoAltoCosto"),
    @NamedQuery(name = "AfAfiliadosAltoCosto.findByContratoAfil", query = "SELECT a FROM AfAfiliadosAltoCosto a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfAfiliadosAltoCosto.findByPatologia", query = "SELECT a FROM AfAfiliadosAltoCosto a WHERE a.patologia = :patologia"),
    @NamedQuery(name = "AfAfiliadosAltoCosto.findByFecIngresoAltoCosto", query = "SELECT a FROM AfAfiliadosAltoCosto a WHERE a.fecIngresoAltoCosto = :fecIngresoAltoCosto")})
public class AfAfiliadosAltoCosto implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_afiliado_alto_costo")
    private Integer idAfiliadoAltoCosto;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Size(max = 100)
    @Column(name = "patologia")
    private String patologia;
    @Column(name = "fec_ingreso_alto_costo")
    @Temporal(TemporalType.DATE)
    private Date fecIngresoAltoCosto;
    @JoinColumn(name = "id_diagnostico", referencedColumnName = "id_diagnostico")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaDiagnosticos idDiagnostico;
    @JoinColumn(name = "id_municipio", referencedColumnName = "id_municipio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaMunicipios idMunicipio;
    @JoinColumn(name = "id_afiliado", referencedColumnName = "id_afiliado")
    @ManyToOne(fetch = FetchType.LAZY)
    private AfAfiliados idAfiliado;

    public AfAfiliadosAltoCosto() {
    }

    public AfAfiliadosAltoCosto(Integer idAfiliadoAltoCosto) {
        this.idAfiliadoAltoCosto = idAfiliadoAltoCosto;
    }

    public AfAfiliadosAltoCosto(Integer idAfiliadoAltoCosto, String contratoAfil) {
        this.idAfiliadoAltoCosto = idAfiliadoAltoCosto;
        this.contratoAfil = contratoAfil;
    }

    public Integer getIdAfiliadoAltoCosto() {
        return idAfiliadoAltoCosto;
    }

    public void setIdAfiliadoAltoCosto(Integer idAfiliadoAltoCosto) {
        this.idAfiliadoAltoCosto = idAfiliadoAltoCosto;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getPatologia() {
        return patologia;
    }

    public void setPatologia(String patologia) {
        this.patologia = patologia;
    }

    public Date getFecIngresoAltoCosto() {
        return fecIngresoAltoCosto;
    }

    public void setFecIngresoAltoCosto(Date fecIngresoAltoCosto) {
        this.fecIngresoAltoCosto = fecIngresoAltoCosto;
    }

    public MaDiagnosticos getIdDiagnostico() {
        return idDiagnostico;
    }

    public void setIdDiagnostico(MaDiagnosticos idDiagnostico) {
        this.idDiagnostico = idDiagnostico;
    }

    public MaMunicipios getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(MaMunicipios idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public AfAfiliados getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(AfAfiliados idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAfiliadoAltoCosto != null ? idAfiliadoAltoCosto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfAfiliadosAltoCosto)) {
            return false;
        }
        AfAfiliadosAltoCosto other = (AfAfiliadosAltoCosto) object;
        if ((this.idAfiliadoAltoCosto == null && other.idAfiliadoAltoCosto != null) || (this.idAfiliadoAltoCosto != null && !this.idAfiliadoAltoCosto.equals(other.idAfiliadoAltoCosto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliadosAltoCosto[ idAfiliadoAltoCosto=" + idAfiliadoAltoCosto + " ]";
    }
    
}
