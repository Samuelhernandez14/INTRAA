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
@Table(name = "ma_estados_salida")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaEstadosSalida.findAll", query = "SELECT m FROM MaEstadosSalida m"),
    @NamedQuery(name = "MaEstadosSalida.findByIdEstadoSalida", query = "SELECT m FROM MaEstadosSalida m WHERE m.idEstadoSalida = :idEstadoSalida"),
    @NamedQuery(name = "MaEstadosSalida.findByCodEstadoSalida", query = "SELECT m FROM MaEstadosSalida m WHERE m.codEstadoSalida = :codEstadoSalida"),
    @NamedQuery(name = "MaEstadosSalida.findByNomEstadoSalida", query = "SELECT m FROM MaEstadosSalida m WHERE m.nomEstadoSalida = :nomEstadoSalida")})
public class MaEstadosSalida implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_estado_salida")
    private Integer idEstadoSalida;
    @Size(max = 1)
    @Column(name = "cod_estado_salida")
    private String codEstadoSalida;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_estado_salida")
    private String nomEstadoSalida;
    @OneToMany(mappedBy = "idEstadoSalida", fetch = FetchType.LAZY)
    private List<CmRipsUrgencias> cmRipsUrgenciasList;

    public MaEstadosSalida() {
    }

    public MaEstadosSalida(Integer idEstadoSalida) {
        this.idEstadoSalida = idEstadoSalida;
    }

    public MaEstadosSalida(Integer idEstadoSalida, String nomEstadoSalida) {
        this.idEstadoSalida = idEstadoSalida;
        this.nomEstadoSalida = nomEstadoSalida;
    }

    public Integer getIdEstadoSalida() {
        return idEstadoSalida;
    }

    public void setIdEstadoSalida(Integer idEstadoSalida) {
        this.idEstadoSalida = idEstadoSalida;
    }

    public String getCodEstadoSalida() {
        return codEstadoSalida;
    }

    public void setCodEstadoSalida(String codEstadoSalida) {
        this.codEstadoSalida = codEstadoSalida;
    }

    public String getNomEstadoSalida() {
        return nomEstadoSalida;
    }

    public void setNomEstadoSalida(String nomEstadoSalida) {
        this.nomEstadoSalida = nomEstadoSalida;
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
        hash += (idEstadoSalida != null ? idEstadoSalida.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaEstadosSalida)) {
            return false;
        }
        MaEstadosSalida other = (MaEstadosSalida) object;
        if ((this.idEstadoSalida == null && other.idEstadoSalida != null) || (this.idEstadoSalida != null && !this.idEstadoSalida.equals(other.idEstadoSalida))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaEstadosSalida[ idEstadoSalida=" + idEstadoSalida + " ]";
    }
    
}
