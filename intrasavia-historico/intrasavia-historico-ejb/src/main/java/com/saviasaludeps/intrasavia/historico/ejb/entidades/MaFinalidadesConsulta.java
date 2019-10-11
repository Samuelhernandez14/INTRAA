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
@Table(name = "ma_finalidades_consulta")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaFinalidadesConsulta.findAll", query = "SELECT m FROM MaFinalidadesConsulta m"),
    @NamedQuery(name = "MaFinalidadesConsulta.findByIdFinalidadConsulta", query = "SELECT m FROM MaFinalidadesConsulta m WHERE m.idFinalidadConsulta = :idFinalidadConsulta"),
    @NamedQuery(name = "MaFinalidadesConsulta.findByCodFinalidadConsulta", query = "SELECT m FROM MaFinalidadesConsulta m WHERE m.codFinalidadConsulta = :codFinalidadConsulta"),
    @NamedQuery(name = "MaFinalidadesConsulta.findByNomFinalidadConsulta", query = "SELECT m FROM MaFinalidadesConsulta m WHERE m.nomFinalidadConsulta = :nomFinalidadConsulta")})
public class MaFinalidadesConsulta implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_finalidad_consulta")
    private Integer idFinalidadConsulta;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "cod_finalidad_consulta")
    private String codFinalidadConsulta;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_finalidad_consulta")
    private String nomFinalidadConsulta;
    @OneToMany(mappedBy = "idFinalidad")
    private List<CmCuentasMedicasDetalles> cmCuentasMedicasDetallesList;

    public MaFinalidadesConsulta() {
    }

    public MaFinalidadesConsulta(Integer idFinalidadConsulta) {
        this.idFinalidadConsulta = idFinalidadConsulta;
    }

    public MaFinalidadesConsulta(Integer idFinalidadConsulta, String codFinalidadConsulta, String nomFinalidadConsulta) {
        this.idFinalidadConsulta = idFinalidadConsulta;
        this.codFinalidadConsulta = codFinalidadConsulta;
        this.nomFinalidadConsulta = nomFinalidadConsulta;
    }

    public Integer getIdFinalidadConsulta() {
        return idFinalidadConsulta;
    }

    public void setIdFinalidadConsulta(Integer idFinalidadConsulta) {
        this.idFinalidadConsulta = idFinalidadConsulta;
    }

    public String getCodFinalidadConsulta() {
        return codFinalidadConsulta;
    }

    public void setCodFinalidadConsulta(String codFinalidadConsulta) {
        this.codFinalidadConsulta = codFinalidadConsulta;
    }

    public String getNomFinalidadConsulta() {
        return nomFinalidadConsulta;
    }

    public void setNomFinalidadConsulta(String nomFinalidadConsulta) {
        this.nomFinalidadConsulta = nomFinalidadConsulta;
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
        hash += (idFinalidadConsulta != null ? idFinalidadConsulta.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaFinalidadesConsulta)) {
            return false;
        }
        MaFinalidadesConsulta other = (MaFinalidadesConsulta) object;
        if ((this.idFinalidadConsulta == null && other.idFinalidadConsulta != null) || (this.idFinalidadConsulta != null && !this.idFinalidadConsulta.equals(other.idFinalidadConsulta))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaFinalidadesConsulta[ idFinalidadConsulta=" + idFinalidadConsulta + " ]";
    }
    
}
