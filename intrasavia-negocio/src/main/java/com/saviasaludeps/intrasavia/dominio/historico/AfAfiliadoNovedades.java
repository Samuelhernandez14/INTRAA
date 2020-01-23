/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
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

public class AfAfiliadoNovedades implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer idAfAfiliadosNovedades;
    private String contratoAfil;
    private String estNovedad;
    private Date fecNovedad;
    private String nomUsuario;
    private String nomNovedad;
    private String nuevoValor;
    private String antiguoValor;
    private String obsNovedad;
    private Date fecAfiliacion;
    private Date fecCarnetizado;
    private Date fecRetiro;
    private String contratoMunicipio;
    private Date fecActivacion;
    private Date fecRadicacion;
    private Integer idMaTipoAnexo;
    private String migSomos;

   
    public AfAfiliadoNovedades() {
    }

    public AfAfiliadoNovedades(Integer idAfAfiliadosNovedades) {
        this.idAfAfiliadosNovedades = idAfAfiliadosNovedades;
    }

    public AfAfiliadoNovedades(Integer idAfAfiliadosNovedades, String contratoAfil, String estNovedad, Date fecNovedad, String nomUsuario) {
        this.idAfAfiliadosNovedades = idAfAfiliadosNovedades;
        this.contratoAfil = contratoAfil;
        this.estNovedad = estNovedad;
        this.fecNovedad = fecNovedad;
        this.nomUsuario = nomUsuario;
    }

    public Integer getIdAfAfiliadosNovedades() {
        return idAfAfiliadosNovedades;
    }

    public void setIdAfAfiliadosNovedades(Integer idAfAfiliadosNovedades) {
        this.idAfAfiliadosNovedades = idAfAfiliadosNovedades;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getEstNovedad() {
        return estNovedad;
    }

    public void setEstNovedad(String estNovedad) {
        this.estNovedad = estNovedad;
    }

    public Date getFecNovedad() {
        return fecNovedad;
    }

    public void setFecNovedad(Date fecNovedad) {
        this.fecNovedad = fecNovedad;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public String getNuevoValor() {
        return nuevoValor;
    }

    public void setNuevoValor(String nuevoValor) {
        this.nuevoValor = nuevoValor;
    }

    public String getAntiguoValor() {
        return antiguoValor;
    }

    public void setAntiguoValor(String antiguoValor) {
        this.antiguoValor = antiguoValor;
    }

    public String getObsNovedad() {
        return obsNovedad;
    }

    public void setObsNovedad(String obsNovedad) {
        this.obsNovedad = obsNovedad;
    }

    public Date getFecAfiliacion() {
        return fecAfiliacion;
    }

    public void setFecAfiliacion(Date fecAfiliacion) {
        this.fecAfiliacion = fecAfiliacion;
    }

    public Date getFecCarnetizado() {
        return fecCarnetizado;
    }

    public void setFecCarnetizado(Date fecCarnetizado) {
        this.fecCarnetizado = fecCarnetizado;
    }

    public Date getFecRetiro() {
        return fecRetiro;
    }

    public void setFecRetiro(Date fecRetiro) {
        this.fecRetiro = fecRetiro;
    }

    public String getContratoMunicipio() {
        return contratoMunicipio;
    }

    public void setContratoMunicipio(String contratoMunicipio) {
        this.contratoMunicipio = contratoMunicipio;
    }

    public Date getFecActivacion() {
        return fecActivacion;
    }

    public void setFecActivacion(Date fecActivacion) {
        this.fecActivacion = fecActivacion;
    }

    public Date getFecRadicacion() {
        return fecRadicacion;
    }

    public void setFecRadicacion(Date fecRadicacion) {
        this.fecRadicacion = fecRadicacion;
    }

    public Integer getIdMaTipoAnexo() {
        return idMaTipoAnexo;
    }

    public void setIdMaTipoAnexo(Integer idMaTipoAnexo) {
        this.idMaTipoAnexo = idMaTipoAnexo;
    }

    public String getMigSomos() {
        return migSomos;
    }

    public void setMigSomos(String migSomos) {
        this.migSomos = migSomos;
    }
    
    public String getNomNovedad() {
        return nomNovedad;
    }

    public void setNomNovedad(String nomNovedad) {
        this.nomNovedad = nomNovedad;
    }
    


    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAfAfiliadosNovedades != null ? idAfAfiliadosNovedades.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfAfiliadoNovedades)) {
            return false;
        }
        AfAfiliadoNovedades other = (AfAfiliadoNovedades) object;
        if ((this.idAfAfiliadosNovedades == null && other.idAfAfiliadosNovedades != null) || (this.idAfAfiliadosNovedades != null && !this.idAfAfiliadosNovedades.equals(other.idAfAfiliadosNovedades))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "AfAfiliadoNovedades{" + "idAfAfiliadosNovedades=" + idAfAfiliadosNovedades + ", contratoAfil=" + contratoAfil + ", estNovedad=" + estNovedad + ", fecNovedad=" + fecNovedad + ", nomUsuario=" + nomUsuario + ", nuevoValor=" + nuevoValor + ", antiguoValor=" + antiguoValor + ", obsNovedad=" + obsNovedad + ", fecAfiliacion=" + fecAfiliacion + ", fecCarnetizado=" + fecCarnetizado + ", fecRetiro=" + fecRetiro + ", contratoMunicipio=" + contratoMunicipio + ", fecActivacion=" + fecActivacion + ", fecRadicacion=" + fecRadicacion + ", idMaTipoAnexo=" + idMaTipoAnexo + ", migSomos=" + migSomos + '}';
    }

    
}
