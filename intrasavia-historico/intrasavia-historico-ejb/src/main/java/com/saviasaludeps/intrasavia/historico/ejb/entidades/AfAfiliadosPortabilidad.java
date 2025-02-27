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
@Table(name = "af_afiliados_portabilidad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfAfiliadosPortabilidad.findAll", query = "SELECT a FROM AfAfiliadosPortabilidad a"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByIdPortabilidad", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.idPortabilidad = :idPortabilidad"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByContratoAfil", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByCodIps", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.codIps = :codIps"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByNomIps", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.nomIps = :nomIps"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByDescPortabilidad", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.descPortabilidad = :descPortabilidad"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByPeriodo", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.periodo = :periodo"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByProrroga", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.prorroga = :prorroga"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByFecSolicitud", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.fecSolicitud = :fecSolicitud"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByFecIngreso", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.fecIngreso = :fecIngreso"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByFecFinaliza", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.fecFinaliza = :fecFinaliza"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByObsPortabilidad", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.obsPortabilidad = :obsPortabilidad"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByCodMunicipioPortabilidad", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.codMunicipioPortabilidad = :codMunicipioPortabilidad"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByMedioComunicacion", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.medioComunicacion = :medioComunicacion"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByEstadoTramite", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.estadoTramite = :estadoTramite"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByTelContacto", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.telContacto = :telContacto"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByTel2Contacto", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.tel2Contacto = :tel2Contacto"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByEmail", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.email = :email"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByAcudiente", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.acudiente = :acudiente"),
    @NamedQuery(name = "AfAfiliadosPortabilidad.findByEstadoVigencia", query = "SELECT a FROM AfAfiliadosPortabilidad a WHERE a.estadoVigencia = :estadoVigencia")})
public class AfAfiliadosPortabilidad implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_portabilidad")
    private Integer idPortabilidad;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "cod_ips")
    private String codIps;
    @Size(max = 120)
    @Column(name = "nom_ips")
    private String nomIps;
    @Size(max = 20)
    @Column(name = "desc_portabilidad")
    private String descPortabilidad;
    @Column(name = "periodo")
    private Integer periodo;
    @Column(name = "prorroga")
    private Integer prorroga;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_solicitud")
    @Temporal(TemporalType.DATE)
    private Date fecSolicitud;
    @Column(name = "fec_ingreso")
    @Temporal(TemporalType.DATE)
    private Date fecIngreso;
    @Column(name = "fec_finaliza")
    @Temporal(TemporalType.DATE)
    private Date fecFinaliza;
    @Size(max = 250)
    @Column(name = "obs_portabilidad")
    private String obsPortabilidad;
    @Size(max = 5)
    @Column(name = "cod_municipio_portabilidad")
    private String codMunicipioPortabilidad;
    @Size(max = 20)
    @Column(name = "medio_comunicacion")
    private String medioComunicacion;
    @Size(max = 10)
    @Column(name = "estado_tramite")
    private String estadoTramite;
    @Size(max = 20)
    @Column(name = "tel_contacto")
    private String telContacto;
    @Size(max = 20)
    @Column(name = "tel2_contacto")
    private String tel2Contacto;
    // @Pattern(regexp="[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?", message="Invalid email")//if the field contains email address consider using this annotation to enforce field validation
    @Size(max = 50)
    @Column(name = "email")
    private String email;
    @Size(max = 60)
    @Column(name = "acudiente")
    private String acudiente;
    @Size(max = 10)
    @Column(name = "estado_vigencia")
    private String estadoVigencia;
    @JoinColumn(name = "id_afiliado", referencedColumnName = "id_afiliado")
    @ManyToOne(fetch = FetchType.LAZY)
    private AfAfiliados idAfiliado;
    @JoinColumn(name = "id_ips_sede", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSede;
    @JoinColumn(name = "id_municipio", referencedColumnName = "id_municipio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaMunicipios idMunicipio;

    public AfAfiliadosPortabilidad() {
    }

    public AfAfiliadosPortabilidad(Integer idPortabilidad) {
        this.idPortabilidad = idPortabilidad;
    }

    public AfAfiliadosPortabilidad(Integer idPortabilidad, String contratoAfil, String codIps, Date fecSolicitud) {
        this.idPortabilidad = idPortabilidad;
        this.contratoAfil = contratoAfil;
        this.codIps = codIps;
        this.fecSolicitud = fecSolicitud;
    }

    public Integer getIdPortabilidad() {
        return idPortabilidad;
    }

    public void setIdPortabilidad(Integer idPortabilidad) {
        this.idPortabilidad = idPortabilidad;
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

    public Date getFecFinaliza() {
        return fecFinaliza;
    }

    public void setFecFinaliza(Date fecFinaliza) {
        this.fecFinaliza = fecFinaliza;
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

    public String getEstadoVigencia() {
        return estadoVigencia;
    }

    public void setEstadoVigencia(String estadoVigencia) {
        this.estadoVigencia = estadoVigencia;
    }

    public AfAfiliados getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(AfAfiliados idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public CoIpsSedes getIdIpsSede() {
        return idIpsSede;
    }

    public void setIdIpsSede(CoIpsSedes idIpsSede) {
        this.idIpsSede = idIpsSede;
    }

    public MaMunicipios getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(MaMunicipios idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPortabilidad != null ? idPortabilidad.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfAfiliadosPortabilidad)) {
            return false;
        }
        AfAfiliadosPortabilidad other = (AfAfiliadosPortabilidad) object;
        if ((this.idPortabilidad == null && other.idPortabilidad != null) || (this.idPortabilidad != null && !this.idPortabilidad.equals(other.idPortabilidad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliadosPortabilidad[ idPortabilidad=" + idPortabilidad + " ]";
    }
    
}
