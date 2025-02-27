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
@Table(name = "ma_tipos_usuarios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaTiposUsuarios.findAll", query = "SELECT m FROM MaTiposUsuarios m"),
    @NamedQuery(name = "MaTiposUsuarios.findByIdTipoUsuario", query = "SELECT m FROM MaTiposUsuarios m WHERE m.idTipoUsuario = :idTipoUsuario"),
    @NamedQuery(name = "MaTiposUsuarios.findByCodTipoUsuario", query = "SELECT m FROM MaTiposUsuarios m WHERE m.codTipoUsuario = :codTipoUsuario"),
    @NamedQuery(name = "MaTiposUsuarios.findByNomTipoUsuario", query = "SELECT m FROM MaTiposUsuarios m WHERE m.nomTipoUsuario = :nomTipoUsuario")})
public class MaTiposUsuarios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_tipo_usuario")
    private Integer idTipoUsuario;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cod_tipo_usuario")
    private int codTipoUsuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_tipo_usuario")
    private String nomTipoUsuario;

    public MaTiposUsuarios() {
    }

    public MaTiposUsuarios(Integer idTipoUsuario) {
        this.idTipoUsuario = idTipoUsuario;
    }

    public MaTiposUsuarios(Integer idTipoUsuario, int codTipoUsuario, String nomTipoUsuario) {
        this.idTipoUsuario = idTipoUsuario;
        this.codTipoUsuario = codTipoUsuario;
        this.nomTipoUsuario = nomTipoUsuario;
    }

    public Integer getIdTipoUsuario() {
        return idTipoUsuario;
    }

    public void setIdTipoUsuario(Integer idTipoUsuario) {
        this.idTipoUsuario = idTipoUsuario;
    }

    public int getCodTipoUsuario() {
        return codTipoUsuario;
    }

    public void setCodTipoUsuario(int codTipoUsuario) {
        this.codTipoUsuario = codTipoUsuario;
    }

    public String getNomTipoUsuario() {
        return nomTipoUsuario;
    }

    public void setNomTipoUsuario(String nomTipoUsuario) {
        this.nomTipoUsuario = nomTipoUsuario;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoUsuario != null ? idTipoUsuario.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaTiposUsuarios)) {
            return false;
        }
        MaTiposUsuarios other = (MaTiposUsuarios) object;
        if ((this.idTipoUsuario == null && other.idTipoUsuario != null) || (this.idTipoUsuario != null && !this.idTipoUsuario.equals(other.idTipoUsuario))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaTiposUsuarios[ idTipoUsuario=" + idTipoUsuario + " ]";
    }
    
}
