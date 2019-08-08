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

/**
 *
 * @author Fabian Coronel
 */
public class AfAfiliadoPortabilidad implements Serializable {

    private Integer id;
    private String contratoAfil;
    private String codIps;
    private String nomIps;
    private String descPortabilidad;
    private Integer periodo;
    private Integer prorroga;
    private Date fecSolicitud;
    private Date fecIngreso;
    private String obsPortabilidad;
    private String codMunicipioPortabilidad;
    private String medioComunicacion;
    private String estadoTramite;
    private String telContacto;
    private String tel2Contacto;
    private String email;
    private String acudiente;
    private AfAfiliado afiliado;

    public AfAfiliadoPortabilidad() {
    }

    public AfAfiliadoPortabilidad(Integer id, String contratoAfil, String codIps, String nomIps, String descPortabilidad, Integer periodo, Integer prorroga, Date fecSolicitud, Date fecIngreso, String obsPortabilidad, String codMunicipioPortabilidad, String medioComunicacion, String estadoTramite, String telContacto, String tel2Contacto, String email, String acudiente, AfAfiliado afiliado) {
        this.id = id;
        this.contratoAfil = contratoAfil;
        this.codIps = codIps;
        this.nomIps = nomIps;
        this.descPortabilidad = descPortabilidad;
        this.periodo = periodo;
        this.prorroga = prorroga;
        this.fecSolicitud = fecSolicitud;
        this.fecIngreso = fecIngreso;
        this.obsPortabilidad = obsPortabilidad;
        this.codMunicipioPortabilidad = codMunicipioPortabilidad;
        this.medioComunicacion = medioComunicacion;
        this.estadoTramite = estadoTramite;
        this.telContacto = telContacto;
        this.tel2Contacto = tel2Contacto;
        this.email = email;
        this.acudiente = acudiente;
        this.afiliado = afiliado;
    }
    
    

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getCodIps() {
        return codIps;
    }

    public void setCodIps(String codIps) {
        this.codIps = codIps;
    }

    public String getNomIps() {
        return nomIps;
    }

    public void setNomIps(String nomIps) {
        this.nomIps = nomIps;
    }

    public String getDescPortabilidad() {
        return descPortabilidad;
    }

    public void setDescPortabilidad(String descPortabilidad) {
        this.descPortabilidad = descPortabilidad;
    }

    public Integer getPeriodo() {
        return periodo;
    }

    public void setPeriodo(Integer periodo) {
        this.periodo = periodo;
    }

    public Integer getProrroga() {
        return prorroga;
    }

    public void setProrroga(Integer prorroga) {
        this.prorroga = prorroga;
    }

    public Date getFecSolicitud() {
        return fecSolicitud;
    }

    public void setFecSolicitud(Date fecSolicitud) {
        this.fecSolicitud = fecSolicitud;
    }

    public Date getFecIngreso() {
        return fecIngreso;
    }

    public void setFecIngreso(Date fecIngreso) {
        this.fecIngreso = fecIngreso;
    }

    public String getObsPortabilidad() {
        return obsPortabilidad;
    }

    public void setObsPortabilidad(String obsPortabilidad) {
        this.obsPortabilidad = obsPortabilidad;
    }

    public String getCodMunicipioPortabilidad() {
        return codMunicipioPortabilidad;
    }

    public void setCodMunicipioPortabilidad(String codMunicipioPortabilidad) {
        this.codMunicipioPortabilidad = codMunicipioPortabilidad;
    }

    public String getMedioComunicacion() {
        return medioComunicacion;
    }

    public void setMedioComunicacion(String medioComunicacion) {
        this.medioComunicacion = medioComunicacion;
    }

    public String getEstadoTramite() {
        return estadoTramite;
    }

    public void setEstadoTramite(String estadoTramite) {
        this.estadoTramite = estadoTramite;
    }

    public String getTelContacto() {
        return telContacto;
    }

    public void setTelContacto(String telContacto) {
        this.telContacto = telContacto;
    }

    public String getTel2Contacto() {
        return tel2Contacto;
    }

    public void setTel2Contacto(String tel2Contacto) {
        this.tel2Contacto = tel2Contacto;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAcudiente() {
        return acudiente;
    }

    public void setAcudiente(String acudiente) {
        this.acudiente = acudiente;
    }

    public AfAfiliado getAfiliado() {
        return afiliado;
    }

    public void setAfiliado(AfAfiliado afiliado) {
        this.afiliado = afiliado;
    }

    @Override
    public String toString() {
        return "AfAfiliadoPortabilidad{" + "id=" + id + ", contratoAfil=" + contratoAfil + ", codIps=" + codIps + ", nomIps=" + nomIps + ", descPortabilidad=" + descPortabilidad + ", periodo=" + periodo + ", prorroga=" + prorroga + ", fecSolicitud=" + fecSolicitud + ", fecIngreso=" + fecIngreso + ", obsPortabilidad=" + obsPortabilidad + ", codMunicipioPortabilidad=" + codMunicipioPortabilidad + ", medioComunicacion=" + medioComunicacion + ", estadoTramite=" + estadoTramite + ", telContacto=" + telContacto + ", tel2Contacto=" + tel2Contacto + ", email=" + email + ", acudiente=" + acudiente + ", afiliado=" + afiliado + '}';
    }
    
    
}
