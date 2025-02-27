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
@Table(name = "ma_patologias_diagnosticos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaPatologiasDiagnosticos.findAll", query = "SELECT m FROM MaPatologiasDiagnosticos m"),
    @NamedQuery(name = "MaPatologiasDiagnosticos.findByIdPatologiaDiagnostico", query = "SELECT m FROM MaPatologiasDiagnosticos m WHERE m.idPatologiaDiagnostico = :idPatologiaDiagnostico"),
    @NamedQuery(name = "MaPatologiasDiagnosticos.findByIdPatologia", query = "SELECT m FROM MaPatologiasDiagnosticos m WHERE m.idPatologia = :idPatologia"),
    @NamedQuery(name = "MaPatologiasDiagnosticos.findByIdDiagnostico", query = "SELECT m FROM MaPatologiasDiagnosticos m WHERE m.idDiagnostico = :idDiagnostico"),
    @NamedQuery(name = "MaPatologiasDiagnosticos.findByCodDiagnostico", query = "SELECT m FROM MaPatologiasDiagnosticos m WHERE m.codDiagnostico = :codDiagnostico")})
public class MaPatologiasDiagnosticos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_patologia_diagnostico")
    private Integer idPatologiaDiagnostico;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_patologia")
    private int idPatologia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_diagnostico")
    private int idDiagnostico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "cod_diagnostico")
    private String codDiagnostico;

    public MaPatologiasDiagnosticos() {
    }

    public MaPatologiasDiagnosticos(Integer idPatologiaDiagnostico) {
        this.idPatologiaDiagnostico = idPatologiaDiagnostico;
    }

    public MaPatologiasDiagnosticos(Integer idPatologiaDiagnostico, int idPatologia, int idDiagnostico, String codDiagnostico) {
        this.idPatologiaDiagnostico = idPatologiaDiagnostico;
        this.idPatologia = idPatologia;
        this.idDiagnostico = idDiagnostico;
        this.codDiagnostico = codDiagnostico;
    }

    public Integer getIdPatologiaDiagnostico() {
        return idPatologiaDiagnostico;
    }

    public void setIdPatologiaDiagnostico(Integer idPatologiaDiagnostico) {
        this.idPatologiaDiagnostico = idPatologiaDiagnostico;
    }

    public int getIdPatologia() {
        return idPatologia;
    }

    public void setIdPatologia(int idPatologia) {
        this.idPatologia = idPatologia;
    }

    public int getIdDiagnostico() {
        return idDiagnostico;
    }

    public void setIdDiagnostico(int idDiagnostico) {
        this.idDiagnostico = idDiagnostico;
    }

    public String getCodDiagnostico() {
        return codDiagnostico;
    }

    public void setCodDiagnostico(String codDiagnostico) {
        this.codDiagnostico = codDiagnostico;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPatologiaDiagnostico != null ? idPatologiaDiagnostico.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaPatologiasDiagnosticos)) {
            return false;
        }
        MaPatologiasDiagnosticos other = (MaPatologiasDiagnosticos) object;
        if ((this.idPatologiaDiagnostico == null && other.idPatologiaDiagnostico != null) || (this.idPatologiaDiagnostico != null && !this.idPatologiaDiagnostico.equals(other.idPatologiaDiagnostico))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaPatologiasDiagnosticos[ idPatologiaDiagnostico=" + idPatologiaDiagnostico + " ]";
    }
    
}
