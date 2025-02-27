/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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
 * @author sgiraldov
 */
@Entity
@Table(name = "af_afiliados_datos_adicionales")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfAfiliadosDatosAdicionales.findAll", query = "SELECT a FROM AfAfiliadosDatosAdicionales a"),
    @NamedQuery(name = "AfAfiliadosDatosAdicionales.findByIdDatosAdicionales", query = "SELECT a FROM AfAfiliadosDatosAdicionales a WHERE a.idDatosAdicionales = :idDatosAdicionales"),
    @NamedQuery(name = "AfAfiliadosDatosAdicionales.findByContratoAfil", query = "SELECT a FROM AfAfiliadosDatosAdicionales a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfAfiliadosDatosAdicionales.findByCabildo", query = "SELECT a FROM AfAfiliadosDatosAdicionales a WHERE a.cabildo = :cabildo"),
    @NamedQuery(name = "AfAfiliadosDatosAdicionales.findByTelefono", query = "SELECT a FROM AfAfiliadosDatosAdicionales a WHERE a.telefono = :telefono"),
    @NamedQuery(name = "AfAfiliadosDatosAdicionales.findByDireccion", query = "SELECT a FROM AfAfiliadosDatosAdicionales a WHERE a.direccion = :direccion"),
    @NamedQuery(name = "AfAfiliadosDatosAdicionales.findByFcReg", query = "SELECT a FROM AfAfiliadosDatosAdicionales a WHERE a.fcReg = :fcReg"),
    @NamedQuery(name = "AfAfiliadosDatosAdicionales.findByCodMunicipioExpedicionDocAfil", query = "SELECT a FROM AfAfiliadosDatosAdicionales a WHERE a.codMunicipioExpedicionDocAfil = :codMunicipioExpedicionDocAfil"),
    @NamedQuery(name = "AfAfiliadosDatosAdicionales.findByFecExpedicionDocumentoAfil", query = "SELECT a FROM AfAfiliadosDatosAdicionales a WHERE a.fecExpedicionDocumentoAfil = :fecExpedicionDocumentoAfil"),
    @NamedQuery(name = "AfAfiliadosDatosAdicionales.findByEmbarazada", query = "SELECT a FROM AfAfiliadosDatosAdicionales a WHERE a.embarazada = :embarazada"),
    @NamedQuery(name = "AfAfiliadosDatosAdicionales.findByFecAproximadaParto", query = "SELECT a FROM AfAfiliadosDatosAdicionales a WHERE a.fecAproximadaParto = :fecAproximadaParto"),
    @NamedQuery(name = "AfAfiliadosDatosAdicionales.findByCelular", query = "SELECT a FROM AfAfiliadosDatosAdicionales a WHERE a.celular = :celular")})
public class AfAfiliadosDatosAdicionales implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_datos_adicionales")
    private Integer idDatosAdicionales;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Size(max = 50)
    @Column(name = "cabildo")
    private String cabildo;
    @Size(max = 20)
    @Column(name = "telefono")
    private String telefono;
    @Size(max = 50)
    @Column(name = "direccion")
    private String direccion;
    @Size(max = 10)
    @Column(name = "fc_reg")
    private String fcReg;
    @Size(max = 5)
    @Column(name = "cod_municipio_expedicion_doc_afil")
    private String codMunicipioExpedicionDocAfil;
    @Column(name = "fec_expedicion_documento_afil")
    @Temporal(TemporalType.DATE)
    private Date fecExpedicionDocumentoAfil;
    @Column(name = "embarazada")
    private Boolean embarazada;
    @Column(name = "fec_aproximada_parto")
    @Temporal(TemporalType.DATE)
    private Date fecAproximadaParto;
    @Size(max = 50)
    @Column(name = "celular")
    private String celular;
    @JoinColumn(name = "id_afiliado", referencedColumnName = "id_afiliado")
    @ManyToOne(fetch = FetchType.LAZY)
    private AfAfiliados idAfiliado;

    public AfAfiliadosDatosAdicionales() {
    }

    public AfAfiliadosDatosAdicionales(Integer idDatosAdicionales) {
        this.idDatosAdicionales = idDatosAdicionales;
    }

    public AfAfiliadosDatosAdicionales(Integer idDatosAdicionales, String contratoAfil) {
        this.idDatosAdicionales = idDatosAdicionales;
        this.contratoAfil = contratoAfil;
    }

    public Integer getIdDatosAdicionales() {
        return idDatosAdicionales;
    }

    public void setIdDatosAdicionales(Integer idDatosAdicionales) {
        this.idDatosAdicionales = idDatosAdicionales;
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

    public AfAfiliados getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(AfAfiliados idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDatosAdicionales != null ? idDatosAdicionales.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfAfiliadosDatosAdicionales)) {
            return false;
        }
        AfAfiliadosDatosAdicionales other = (AfAfiliadosDatosAdicionales) object;
        if ((this.idDatosAdicionales == null && other.idDatosAdicionales != null) || (this.idDatosAdicionales != null && !this.idDatosAdicionales.equals(other.idDatosAdicionales))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliadosDatosAdicionales[ idDatosAdicionales=" + idDatosAdicionales + " ]";
    }
    
}
