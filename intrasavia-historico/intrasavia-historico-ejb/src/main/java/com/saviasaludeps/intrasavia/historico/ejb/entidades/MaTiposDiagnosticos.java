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
@Table(name = "ma_tipos_diagnosticos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaTiposDiagnosticos.findAll", query = "SELECT m FROM MaTiposDiagnosticos m"),
    @NamedQuery(name = "MaTiposDiagnosticos.findByIdTipoDiagnostico", query = "SELECT m FROM MaTiposDiagnosticos m WHERE m.idTipoDiagnostico = :idTipoDiagnostico"),
    @NamedQuery(name = "MaTiposDiagnosticos.findByCodTipoDiagnostico", query = "SELECT m FROM MaTiposDiagnosticos m WHERE m.codTipoDiagnostico = :codTipoDiagnostico"),
    @NamedQuery(name = "MaTiposDiagnosticos.findByNomTipoDiagnostico", query = "SELECT m FROM MaTiposDiagnosticos m WHERE m.nomTipoDiagnostico = :nomTipoDiagnostico")})
public class MaTiposDiagnosticos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_tipo_diagnostico")
    private Integer idTipoDiagnostico;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cod_tipo_diagnostico")
    private int codTipoDiagnostico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_tipo_diagnostico")
    private String nomTipoDiagnostico;

    public MaTiposDiagnosticos() {
    }

    public MaTiposDiagnosticos(Integer idTipoDiagnostico) {
        this.idTipoDiagnostico = idTipoDiagnostico;
    }

    public MaTiposDiagnosticos(Integer idTipoDiagnostico, int codTipoDiagnostico, String nomTipoDiagnostico) {
        this.idTipoDiagnostico = idTipoDiagnostico;
        this.codTipoDiagnostico = codTipoDiagnostico;
        this.nomTipoDiagnostico = nomTipoDiagnostico;
    }

    public Integer getIdTipoDiagnostico() {
        return idTipoDiagnostico;
    }

    public void setIdTipoDiagnostico(Integer idTipoDiagnostico) {
        this.idTipoDiagnostico = idTipoDiagnostico;
    }

    public int getCodTipoDiagnostico() {
        return codTipoDiagnostico;
    }

    public void setCodTipoDiagnostico(int codTipoDiagnostico) {
        this.codTipoDiagnostico = codTipoDiagnostico;
    }

    public String getNomTipoDiagnostico() {
        return nomTipoDiagnostico;
    }

    public void setNomTipoDiagnostico(String nomTipoDiagnostico) {
        this.nomTipoDiagnostico = nomTipoDiagnostico;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoDiagnostico != null ? idTipoDiagnostico.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaTiposDiagnosticos)) {
            return false;
        }
        MaTiposDiagnosticos other = (MaTiposDiagnosticos) object;
        if ((this.idTipoDiagnostico == null && other.idTipoDiagnostico != null) || (this.idTipoDiagnostico != null && !this.idTipoDiagnostico.equals(other.idTipoDiagnostico))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaTiposDiagnosticos[ idTipoDiagnostico=" + idTipoDiagnostico + " ]";
    }
    
}
