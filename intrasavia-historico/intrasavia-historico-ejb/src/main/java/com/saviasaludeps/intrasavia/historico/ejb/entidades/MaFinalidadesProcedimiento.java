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
@Table(name = "ma_finalidades_procedimiento")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaFinalidadesProcedimiento.findAll", query = "SELECT m FROM MaFinalidadesProcedimiento m"),
    @NamedQuery(name = "MaFinalidadesProcedimiento.findByIdFinalidadProcedimiento", query = "SELECT m FROM MaFinalidadesProcedimiento m WHERE m.idFinalidadProcedimiento = :idFinalidadProcedimiento"),
    @NamedQuery(name = "MaFinalidadesProcedimiento.findByCodFinalidadProcedimiento", query = "SELECT m FROM MaFinalidadesProcedimiento m WHERE m.codFinalidadProcedimiento = :codFinalidadProcedimiento"),
    @NamedQuery(name = "MaFinalidadesProcedimiento.findByNomFinalidadProcedimiento", query = "SELECT m FROM MaFinalidadesProcedimiento m WHERE m.nomFinalidadProcedimiento = :nomFinalidadProcedimiento")})
public class MaFinalidadesProcedimiento implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_finalidad_procedimiento")
    private Integer idFinalidadProcedimiento;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cod_finalidad_procedimiento")
    private int codFinalidadProcedimiento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_finalidad_procedimiento")
    private String nomFinalidadProcedimiento;

    public MaFinalidadesProcedimiento() {
    }

    public MaFinalidadesProcedimiento(Integer idFinalidadProcedimiento) {
        this.idFinalidadProcedimiento = idFinalidadProcedimiento;
    }

    public MaFinalidadesProcedimiento(Integer idFinalidadProcedimiento, int codFinalidadProcedimiento, String nomFinalidadProcedimiento) {
        this.idFinalidadProcedimiento = idFinalidadProcedimiento;
        this.codFinalidadProcedimiento = codFinalidadProcedimiento;
        this.nomFinalidadProcedimiento = nomFinalidadProcedimiento;
    }

    public Integer getIdFinalidadProcedimiento() {
        return idFinalidadProcedimiento;
    }

    public void setIdFinalidadProcedimiento(Integer idFinalidadProcedimiento) {
        this.idFinalidadProcedimiento = idFinalidadProcedimiento;
    }

    public int getCodFinalidadProcedimiento() {
        return codFinalidadProcedimiento;
    }

    public void setCodFinalidadProcedimiento(int codFinalidadProcedimiento) {
        this.codFinalidadProcedimiento = codFinalidadProcedimiento;
    }

    public String getNomFinalidadProcedimiento() {
        return nomFinalidadProcedimiento;
    }

    public void setNomFinalidadProcedimiento(String nomFinalidadProcedimiento) {
        this.nomFinalidadProcedimiento = nomFinalidadProcedimiento;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idFinalidadProcedimiento != null ? idFinalidadProcedimiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaFinalidadesProcedimiento)) {
            return false;
        }
        MaFinalidadesProcedimiento other = (MaFinalidadesProcedimiento) object;
        if ((this.idFinalidadProcedimiento == null && other.idFinalidadProcedimiento != null) || (this.idFinalidadProcedimiento != null && !this.idFinalidadProcedimiento.equals(other.idFinalidadProcedimiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaFinalidadesProcedimiento[ idFinalidadProcedimiento=" + idFinalidadProcedimiento + " ]";
    }
    
}
