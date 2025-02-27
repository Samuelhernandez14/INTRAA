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
@Table(name = "ma_tipos_medicamentos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaTiposMedicamentos.findAll", query = "SELECT m FROM MaTiposMedicamentos m"),
    @NamedQuery(name = "MaTiposMedicamentos.findByIdTipoMedicamento", query = "SELECT m FROM MaTiposMedicamentos m WHERE m.idTipoMedicamento = :idTipoMedicamento"),
    @NamedQuery(name = "MaTiposMedicamentos.findByCodTipoMedicamento", query = "SELECT m FROM MaTiposMedicamentos m WHERE m.codTipoMedicamento = :codTipoMedicamento"),
    @NamedQuery(name = "MaTiposMedicamentos.findByNomTipoMedicamento", query = "SELECT m FROM MaTiposMedicamentos m WHERE m.nomTipoMedicamento = :nomTipoMedicamento")})
public class MaTiposMedicamentos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_tipo_medicamento")
    private Integer idTipoMedicamento;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cod_tipo_medicamento")
    private int codTipoMedicamento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_tipo_medicamento")
    private String nomTipoMedicamento;

    public MaTiposMedicamentos() {
    }

    public MaTiposMedicamentos(Integer idTipoMedicamento) {
        this.idTipoMedicamento = idTipoMedicamento;
    }

    public MaTiposMedicamentos(Integer idTipoMedicamento, int codTipoMedicamento, String nomTipoMedicamento) {
        this.idTipoMedicamento = idTipoMedicamento;
        this.codTipoMedicamento = codTipoMedicamento;
        this.nomTipoMedicamento = nomTipoMedicamento;
    }

    public Integer getIdTipoMedicamento() {
        return idTipoMedicamento;
    }

    public void setIdTipoMedicamento(Integer idTipoMedicamento) {
        this.idTipoMedicamento = idTipoMedicamento;
    }

    public int getCodTipoMedicamento() {
        return codTipoMedicamento;
    }

    public void setCodTipoMedicamento(int codTipoMedicamento) {
        this.codTipoMedicamento = codTipoMedicamento;
    }

    public String getNomTipoMedicamento() {
        return nomTipoMedicamento;
    }

    public void setNomTipoMedicamento(String nomTipoMedicamento) {
        this.nomTipoMedicamento = nomTipoMedicamento;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoMedicamento != null ? idTipoMedicamento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaTiposMedicamentos)) {
            return false;
        }
        MaTiposMedicamentos other = (MaTiposMedicamentos) object;
        if ((this.idTipoMedicamento == null && other.idTipoMedicamento != null) || (this.idTipoMedicamento != null && !this.idTipoMedicamento.equals(other.idTipoMedicamento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaTiposMedicamentos[ idTipoMedicamento=" + idTipoMedicamento + " ]";
    }
    
}
