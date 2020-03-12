/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author rpalacios
 */
@Entity
@Table(name = "cm_rev_autorizaciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmRevAutorizaciones.findAll", query = "SELECT c FROM CmRevAutorizaciones c")
    , @NamedQuery(name = "CmRevAutorizaciones.findById", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.id = :id")
    , @NamedQuery(name = "CmRevAutorizaciones.findByIpsNit", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.ipsNit = :ipsNit")
    , @NamedQuery(name = "CmRevAutorizaciones.findByIpsRazonSocial", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.ipsRazonSocial = :ipsRazonSocial")
    , @NamedQuery(name = "CmRevAutorizaciones.findByIpsSede", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.ipsSede = :ipsSede")
    , @NamedQuery(name = "CmRevAutorizaciones.findByIpsHabilitacion", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.ipsHabilitacion = :ipsHabilitacion")
    , @NamedQuery(name = "CmRevAutorizaciones.findByIpsTipoContrato", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.ipsTipoContrato = :ipsTipoContrato")
    , @NamedQuery(name = "CmRevAutorizaciones.findByIpsContrato", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.ipsContrato = :ipsContrato")
    , @NamedQuery(name = "CmRevAutorizaciones.findByAfiliadoTipoDocumento", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.afiliadoTipoDocumento = :afiliadoTipoDocumento")
    , @NamedQuery(name = "CmRevAutorizaciones.findByAfiliadoDocumento", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.afiliadoDocumento = :afiliadoDocumento")
    , @NamedQuery(name = "CmRevAutorizaciones.findByAfiliadoNombresApellidos", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.afiliadoNombresApellidos = :afiliadoNombresApellidos")
    , @NamedQuery(name = "CmRevAutorizaciones.findByNua", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.nua = :nua")
    , @NamedQuery(name = "CmRevAutorizaciones.findByFechaSolicitud", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.fechaSolicitud = :fechaSolicitud")
    , @NamedQuery(name = "CmRevAutorizaciones.findByFechaAutorizacion", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.fechaAutorizacion = :fechaAutorizacion")
    , @NamedQuery(name = "CmRevAutorizaciones.findByRegimen", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.regimen = :regimen")
    , @NamedQuery(name = "CmRevAutorizaciones.findByCausa", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.causa = :causa")
    , @NamedQuery(name = "CmRevAutorizaciones.findByAmbito", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.ambito = :ambito")
    , @NamedQuery(name = "CmRevAutorizaciones.findByUbicacion", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.ubicacion = :ubicacion")
    , @NamedQuery(name = "CmRevAutorizaciones.findByDiagnostico", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.diagnostico = :diagnostico")
    , @NamedQuery(name = "CmRevAutorizaciones.findByCantidadPermitida", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.cantidadPermitida = :cantidadPermitida")
    , @NamedQuery(name = "CmRevAutorizaciones.findByCantidadRecibida", query = "SELECT c FROM CmRevAutorizaciones c WHERE c.cantidadRecibida = :cantidadRecibida")})
public class CmRevAutorizaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "ips_nit")
    private String ipsNit;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 512)
    @Column(name = "ips_razon_social")
    private String ipsRazonSocial;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 512)
    @Column(name = "ips_sede")
    private String ipsSede;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "ips_habilitacion")
    private String ipsHabilitacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "ips_tipo_contrato")
    private String ipsTipoContrato;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "ips_contrato")
    private String ipsContrato;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "afiliado_tipo_documento")
    private String afiliadoTipoDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "afiliado_documento")
    private String afiliadoDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 256)
    @Column(name = "afiliado_nombres_apellidos")
    private String afiliadoNombresApellidos;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "nua")
    private String nua;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_solicitud")
    @Temporal(TemporalType.DATE)
    private Date fechaSolicitud;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_autorizacion")
    @Temporal(TemporalType.DATE)
    private Date fechaAutorizacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 32)
    @Column(name = "regimen")
    private String regimen;
    @Size(max = 64)
    @Column(name = "causa")
    private String causa;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 32)
    @Column(name = "ambito")
    private String ambito;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 32)
    @Column(name = "ubicacion")
    private String ubicacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2048)
    @Column(name = "diagnostico")
    private String diagnostico;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cantidad_permitida")
    private int cantidadPermitida;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cantidad_recibida")
    private int cantidadRecibida;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cmRevAutorizacionesId")
    private List<CmRevEntregas> cmRevEntregasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cmRevAutorizacionesId")
    private List<CmRevTecnologias> cmRevTecnologiasList;

    public CmRevAutorizaciones() {
    }

    public CmRevAutorizaciones(Integer id) {
        this.id = id;
    }

    public CmRevAutorizaciones(Integer id, String ipsNit, String ipsRazonSocial, String ipsSede, String ipsHabilitacion, String ipsTipoContrato, String ipsContrato, String afiliadoTipoDocumento, String afiliadoDocumento, String afiliadoNombresApellidos, String nua, Date fechaSolicitud, Date fechaAutorizacion, String regimen, String ambito, String ubicacion, String diagnostico, int cantidadPermitida, int cantidadRecibida) {
        this.id = id;
        this.ipsNit = ipsNit;
        this.ipsRazonSocial = ipsRazonSocial;
        this.ipsSede = ipsSede;
        this.ipsHabilitacion = ipsHabilitacion;
        this.ipsTipoContrato = ipsTipoContrato;
        this.ipsContrato = ipsContrato;
        this.afiliadoTipoDocumento = afiliadoTipoDocumento;
        this.afiliadoDocumento = afiliadoDocumento;
        this.afiliadoNombresApellidos = afiliadoNombresApellidos;
        this.nua = nua;
        this.fechaSolicitud = fechaSolicitud;
        this.fechaAutorizacion = fechaAutorizacion;
        this.regimen = regimen;
        this.ambito = ambito;
        this.ubicacion = ubicacion;
        this.diagnostico = diagnostico;
        this.cantidadPermitida = cantidadPermitida;
        this.cantidadRecibida = cantidadRecibida;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIpsNit() {
        return ipsNit;
    }

    public void setIpsNit(String ipsNit) {
        this.ipsNit = ipsNit;
    }

    public String getIpsRazonSocial() {
        return ipsRazonSocial;
    }

    public void setIpsRazonSocial(String ipsRazonSocial) {
        this.ipsRazonSocial = ipsRazonSocial;
    }

    public String getIpsSede() {
        return ipsSede;
    }

    public void setIpsSede(String ipsSede) {
        this.ipsSede = ipsSede;
    }

    public String getIpsHabilitacion() {
        return ipsHabilitacion;
    }

    public void setIpsHabilitacion(String ipsHabilitacion) {
        this.ipsHabilitacion = ipsHabilitacion;
    }

    public String getIpsTipoContrato() {
        return ipsTipoContrato;
    }

    public void setIpsTipoContrato(String ipsTipoContrato) {
        this.ipsTipoContrato = ipsTipoContrato;
    }

    public String getIpsContrato() {
        return ipsContrato;
    }

    public void setIpsContrato(String ipsContrato) {
        this.ipsContrato = ipsContrato;
    }

    public String getAfiliadoTipoDocumento() {
        return afiliadoTipoDocumento;
    }

    public void setAfiliadoTipoDocumento(String afiliadoTipoDocumento) {
        this.afiliadoTipoDocumento = afiliadoTipoDocumento;
    }

    public String getAfiliadoDocumento() {
        return afiliadoDocumento;
    }

    public void setAfiliadoDocumento(String afiliadoDocumento) {
        this.afiliadoDocumento = afiliadoDocumento;
    }

    public String getAfiliadoNombresApellidos() {
        return afiliadoNombresApellidos;
    }

    public void setAfiliadoNombresApellidos(String afiliadoNombresApellidos) {
        this.afiliadoNombresApellidos = afiliadoNombresApellidos;
    }

    public String getNua() {
        return nua;
    }

    public void setNua(String nua) {
        this.nua = nua;
    }

    public Date getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(Date fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public Date getFechaAutorizacion() {
        return fechaAutorizacion;
    }

    public void setFechaAutorizacion(Date fechaAutorizacion) {
        this.fechaAutorizacion = fechaAutorizacion;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public String getCausa() {
        return causa;
    }

    public void setCausa(String causa) {
        this.causa = causa;
    }

    public String getAmbito() {
        return ambito;
    }

    public void setAmbito(String ambito) {
        this.ambito = ambito;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public int getCantidadPermitida() {
        return cantidadPermitida;
    }

    public void setCantidadPermitida(int cantidadPermitida) {
        this.cantidadPermitida = cantidadPermitida;
    }

    public int getCantidadRecibida() {
        return cantidadRecibida;
    }

    public void setCantidadRecibida(int cantidadRecibida) {
        this.cantidadRecibida = cantidadRecibida;
    }

    @XmlTransient
    public List<CmRevEntregas> getCmRevEntregasList() {
        return cmRevEntregasList;
    }

    public void setCmRevEntregasList(List<CmRevEntregas> cmRevEntregasList) {
        this.cmRevEntregasList = cmRevEntregasList;
    }

    @XmlTransient
    public List<CmRevTecnologias> getCmRevTecnologiasList() {
        return cmRevTecnologiasList;
    }

    public void setCmRevTecnologiasList(List<CmRevTecnologias> cmRevTecnologiasList) {
        this.cmRevTecnologiasList = cmRevTecnologiasList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmRevAutorizaciones)) {
            return false;
        }
        CmRevAutorizaciones other = (CmRevAutorizaciones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.CmRevAutorizaciones[ id=" + id + " ]";
    }
    
}
