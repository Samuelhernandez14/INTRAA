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
@Table(name = "ma_destinos_usuario")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaDestinosUsuario.findAll", query = "SELECT m FROM MaDestinosUsuario m"),
    @NamedQuery(name = "MaDestinosUsuario.findByIdDestinoUsuario", query = "SELECT m FROM MaDestinosUsuario m WHERE m.idDestinoUsuario = :idDestinoUsuario"),
    @NamedQuery(name = "MaDestinosUsuario.findByCodDestinoUsuario", query = "SELECT m FROM MaDestinosUsuario m WHERE m.codDestinoUsuario = :codDestinoUsuario"),
    @NamedQuery(name = "MaDestinosUsuario.findByNomDestinoUsuario", query = "SELECT m FROM MaDestinosUsuario m WHERE m.nomDestinoUsuario = :nomDestinoUsuario")})
public class MaDestinosUsuario implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_destino_usuario")
    private Integer idDestinoUsuario;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cod_destino_usuario")
    private int codDestinoUsuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_destino_usuario")
    private String nomDestinoUsuario;
    @OneToMany(mappedBy = "idDestinoUsuario", fetch = FetchType.LAZY)
    private List<CmRipsUrgencias> cmRipsUrgenciasList;

    public MaDestinosUsuario() {
    }

    public MaDestinosUsuario(Integer idDestinoUsuario) {
        this.idDestinoUsuario = idDestinoUsuario;
    }

    public MaDestinosUsuario(Integer idDestinoUsuario, int codDestinoUsuario, String nomDestinoUsuario) {
        this.idDestinoUsuario = idDestinoUsuario;
        this.codDestinoUsuario = codDestinoUsuario;
        this.nomDestinoUsuario = nomDestinoUsuario;
    }

    public Integer getIdDestinoUsuario() {
        return idDestinoUsuario;
    }

    public void setIdDestinoUsuario(Integer idDestinoUsuario) {
        this.idDestinoUsuario = idDestinoUsuario;
    }

    public int getCodDestinoUsuario() {
        return codDestinoUsuario;
    }

    public void setCodDestinoUsuario(int codDestinoUsuario) {
        this.codDestinoUsuario = codDestinoUsuario;
    }

    public String getNomDestinoUsuario() {
        return nomDestinoUsuario;
    }

    public void setNomDestinoUsuario(String nomDestinoUsuario) {
        this.nomDestinoUsuario = nomDestinoUsuario;
    }

    @XmlTransient
    public List<CmRipsUrgencias> getCmRipsUrgenciasList() {
        return cmRipsUrgenciasList;
    }

    public void setCmRipsUrgenciasList(List<CmRipsUrgencias> cmRipsUrgenciasList) {
        this.cmRipsUrgenciasList = cmRipsUrgenciasList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDestinoUsuario != null ? idDestinoUsuario.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaDestinosUsuario)) {
            return false;
        }
        MaDestinosUsuario other = (MaDestinosUsuario) object;
        if ((this.idDestinoUsuario == null && other.idDestinoUsuario != null) || (this.idDestinoUsuario != null && !this.idDestinoUsuario.equals(other.idDestinoUsuario))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaDestinosUsuario[ idDestinoUsuario=" + idDestinoUsuario + " ]";
    }
    
}
