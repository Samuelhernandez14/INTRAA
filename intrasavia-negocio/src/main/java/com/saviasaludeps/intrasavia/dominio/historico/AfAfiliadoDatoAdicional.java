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
public class AfAfiliadoDatoAdicional implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String contratoAfil;
    private String cabildo;
    private String telefono;
    private String direccion;
    private String fcReg;
    private String codMunicipioExpedicionDocAfil;
    private Date fecExpedicionDocumentoAfil;
    private Boolean embarazada;
    private Date fecAproximadaParto;
    private String celular;
    private AfAfiliado afiliado;

    public AfAfiliadoDatoAdicional() {
    }

    public AfAfiliadoDatoAdicional(Integer id, String contratoAfil, String cabildo, String telefono, String direccion, String fcReg, String codMunicipioExpedicionDocAfil, Date fecExpedicionDocumentoAfil, Boolean embarazada, Date fecAproximadaParto, String celular, AfAfiliado afiliado) {
        this.id = id;
        this.contratoAfil = contratoAfil;
        this.cabildo = cabildo;
        this.telefono = telefono;
        this.direccion = direccion;
        this.fcReg = fcReg;
        this.codMunicipioExpedicionDocAfil = codMunicipioExpedicionDocAfil;
        this.fecExpedicionDocumentoAfil = fecExpedicionDocumentoAfil;
        this.embarazada = embarazada;
        this.fecAproximadaParto = fecAproximadaParto;
        this.celular = celular;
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

    public String getCabildo() {
        return cabildo;
    }

    public void setCabildo(String cabildo) {
        this.cabildo = cabildo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getFcReg() {
        return fcReg;
    }

    public void setFcReg(String fcReg) {
        this.fcReg = fcReg;
    }

    public String getCodMunicipioExpedicionDocAfil() {
        return codMunicipioExpedicionDocAfil;
    }

    public void setCodMunicipioExpedicionDocAfil(String codMunicipioExpedicionDocAfil) {
        this.codMunicipioExpedicionDocAfil = codMunicipioExpedicionDocAfil;
    }

    public Date getFecExpedicionDocumentoAfil() {
        return fecExpedicionDocumentoAfil;
    }

    public void setFecExpedicionDocumentoAfil(Date fecExpedicionDocumentoAfil) {
        this.fecExpedicionDocumentoAfil = fecExpedicionDocumentoAfil;
    }

    public Boolean getEmbarazada() {
        return embarazada;
    }

    public void setEmbarazada(Boolean embarazada) {
        this.embarazada = embarazada;
    }

    public Date getFecAproximadaParto() {
        return fecAproximadaParto;
    }

    public void setFecAproximadaParto(Date fecAproximadaParto) {
        this.fecAproximadaParto = fecAproximadaParto;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public AfAfiliado getAfiliado() {
        return afiliado;
    }

    public void setAfiliado(AfAfiliado afiliado) {
        this.afiliado = afiliado;
    }

    @Override
    public String toString() {
        return "AfAfiliadoDatoAdicional{" + "id=" + id + ", contratoAfil=" + contratoAfil + ", cabildo=" + cabildo + ", telefono=" + telefono + ", direccion=" + direccion + ", fcReg=" + fcReg + ", codMunicipioExpedicionDocAfil=" + codMunicipioExpedicionDocAfil + ", fecExpedicionDocumentoAfil=" + fecExpedicionDocumentoAfil + ", embarazada=" + embarazada + ", fecAproximadaParto=" + fecAproximadaParto + ", celular=" + celular + ", Afiliado=" + afiliado + '}';
    }

    
    
}
