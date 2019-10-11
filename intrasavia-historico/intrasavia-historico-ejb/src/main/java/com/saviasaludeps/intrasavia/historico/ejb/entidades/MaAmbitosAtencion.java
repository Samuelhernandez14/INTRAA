/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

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
@Table(name = "ma_ambitos_atencion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaAmbitosAtencion.findAll", query = "SELECT m FROM MaAmbitosAtencion m"),
    @NamedQuery(name = "MaAmbitosAtencion.findByIdAmbitoAtencion", query = "SELECT m FROM MaAmbitosAtencion m WHERE m.idAmbitoAtencion = :idAmbitoAtencion"),
    @NamedQuery(name = "MaAmbitosAtencion.findByCodAmbitoAtencion", query = "SELECT m FROM MaAmbitosAtencion m WHERE m.codAmbitoAtencion = :codAmbitoAtencion"),
    @NamedQuery(name = "MaAmbitosAtencion.findByNomAmbitoAtencion", query = "SELECT m FROM MaAmbitosAtencion m WHERE m.nomAmbitoAtencion = :nomAmbitoAtencion"),
    @NamedQuery(name = "MaAmbitosAtencion.findByNomAbreviatura", query = "SELECT m FROM MaAmbitosAtencion m WHERE m.nomAbreviatura = :nomAbreviatura")})
public class MaAmbitosAtencion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_ambito_atencion")
    private Integer idAmbitoAtencion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cod_ambito_atencion")
    private int codAmbitoAtencion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_ambito_atencion")
    private String nomAmbitoAtencion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "nom_abreviatura")
    private String nomAbreviatura;
    @OneToMany(mappedBy = "idAmbitoAtencion")
    private List<CmRespuestasGlosasDetalles> cmRespuestasGlosasDetallesList;
    @OneToMany(mappedBy = "idAmbitoAtencion")
    private List<CmCuentasMedicasDetalles> cmCuentasMedicasDetallesList;

    public MaAmbitosAtencion() {
    }

    public MaAmbitosAtencion(Integer idAmbitoAtencion) {
        this.idAmbitoAtencion = idAmbitoAtencion;
    }

    public MaAmbitosAtencion(Integer idAmbitoAtencion, int codAmbitoAtencion, String nomAmbitoAtencion, String nomAbreviatura) {
        this.idAmbitoAtencion = idAmbitoAtencion;
        this.codAmbitoAtencion = codAmbitoAtencion;
        this.nomAmbitoAtencion = nomAmbitoAtencion;
        this.nomAbreviatura = nomAbreviatura;
    }

    public Integer getIdAmbitoAtencion() {
        return idAmbitoAtencion;
    }

    public void setIdAmbitoAtencion(Integer idAmbitoAtencion) {
        this.idAmbitoAtencion = idAmbitoAtencion;
    }

    public int getCodAmbitoAtencion() {
        return codAmbitoAtencion;
    }

    public void setCodAmbitoAtencion(int codAmbitoAtencion) {
        this.codAmbitoAtencion = codAmbitoAtencion;
    }

    public String getNomAmbitoAtencion() {
        return nomAmbitoAtencion;
    }

    public void setNomAmbitoAtencion(String nomAmbitoAtencion) {
        this.nomAmbitoAtencion = nomAmbitoAtencion;
    }

    public String getNomAbreviatura() {
        return nomAbreviatura;
    }

    public void setNomAbreviatura(String nomAbreviatura) {
        this.nomAbreviatura = nomAbreviatura;
    }

    @XmlTransient
    public List<CmRespuestasGlosasDetalles> getCmRespuestasGlosasDetallesList() {
        return cmRespuestasGlosasDetallesList;
    }

    public void setCmRespuestasGlosasDetallesList(List<CmRespuestasGlosasDetalles> cmRespuestasGlosasDetallesList) {
        this.cmRespuestasGlosasDetallesList = cmRespuestasGlosasDetallesList;
    }

    @XmlTransient
    public List<CmCuentasMedicasDetalles> getCmCuentasMedicasDetallesList() {
        return cmCuentasMedicasDetallesList;
    }

    public void setCmCuentasMedicasDetallesList(List<CmCuentasMedicasDetalles> cmCuentasMedicasDetallesList) {
        this.cmCuentasMedicasDetallesList = cmCuentasMedicasDetallesList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAmbitoAtencion != null ? idAmbitoAtencion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaAmbitosAtencion)) {
            return false;
        }
        MaAmbitosAtencion other = (MaAmbitosAtencion) object;
        if ((this.idAmbitoAtencion == null && other.idAmbitoAtencion != null) || (this.idAmbitoAtencion != null && !this.idAmbitoAtencion.equals(other.idAmbitoAtencion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaAmbitosAtencion[ idAmbitoAtencion=" + idAmbitoAtencion + " ]";
    }
    
}
