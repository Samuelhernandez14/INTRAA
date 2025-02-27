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
@Table(name = "cr_contactos_fallidos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CrContactosFallidos.findAll", query = "SELECT c FROM CrContactosFallidos c"),
    @NamedQuery(name = "CrContactosFallidos.findByIdCrContactoFallido", query = "SELECT c FROM CrContactosFallidos c WHERE c.idCrContactoFallido = :idCrContactoFallido"),
    @NamedQuery(name = "CrContactosFallidos.findByNumContactoFallido", query = "SELECT c FROM CrContactosFallidos c WHERE c.numContactoFallido = :numContactoFallido"),
    @NamedQuery(name = "CrContactosFallidos.findByContratoAfil", query = "SELECT c FROM CrContactosFallidos c WHERE c.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "CrContactosFallidos.findByCodTipoDocumento", query = "SELECT c FROM CrContactosFallidos c WHERE c.codTipoDocumento = :codTipoDocumento"),
    @NamedQuery(name = "CrContactosFallidos.findByDocumentoAfiliado", query = "SELECT c FROM CrContactosFallidos c WHERE c.documentoAfiliado = :documentoAfiliado"),
    @NamedQuery(name = "CrContactosFallidos.findByNombreAfiliado", query = "SELECT c FROM CrContactosFallidos c WHERE c.nombreAfiliado = :nombreAfiliado"),
    @NamedQuery(name = "CrContactosFallidos.findByCodHabilitacionSede", query = "SELECT c FROM CrContactosFallidos c WHERE c.codHabilitacionSede = :codHabilitacionSede"),
    @NamedQuery(name = "CrContactosFallidos.findByOtraIps", query = "SELECT c FROM CrContactosFallidos c WHERE c.otraIps = :otraIps"),
    @NamedQuery(name = "CrContactosFallidos.findByNombreReporta", query = "SELECT c FROM CrContactosFallidos c WHERE c.nombreReporta = :nombreReporta"),
    @NamedQuery(name = "CrContactosFallidos.findByCodDaneCiudadReprota", query = "SELECT c FROM CrContactosFallidos c WHERE c.codDaneCiudadReprota = :codDaneCiudadReprota"),
    @NamedQuery(name = "CrContactosFallidos.findByCodDaneDepartamentoReporta", query = "SELECT c FROM CrContactosFallidos c WHERE c.codDaneDepartamentoReporta = :codDaneDepartamentoReporta"),
    @NamedQuery(name = "CrContactosFallidos.findByCodMunicipioReporta", query = "SELECT c FROM CrContactosFallidos c WHERE c.codMunicipioReporta = :codMunicipioReporta"),
    @NamedQuery(name = "CrContactosFallidos.findByTelefono", query = "SELECT c FROM CrContactosFallidos c WHERE c.telefono = :telefono"),
    @NamedQuery(name = "CrContactosFallidos.findByVinculo", query = "SELECT c FROM CrContactosFallidos c WHERE c.vinculo = :vinculo"),
    @NamedQuery(name = "CrContactosFallidos.findByFechaLlamada", query = "SELECT c FROM CrContactosFallidos c WHERE c.fechaLlamada = :fechaLlamada"),
    @NamedQuery(name = "CrContactosFallidos.findByFechaEvento", query = "SELECT c FROM CrContactosFallidos c WHERE c.fechaEvento = :fechaEvento"),
    @NamedQuery(name = "CrContactosFallidos.findByNombreUsuario", query = "SELECT c FROM CrContactosFallidos c WHERE c.nombreUsuario = :nombreUsuario"),
    @NamedQuery(name = "CrContactosFallidos.findByObsContactoFallido", query = "SELECT c FROM CrContactosFallidos c WHERE c.obsContactoFallido = :obsContactoFallido")})
public class CrContactosFallidos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_cr_contacto_fallido")
    private Integer idCrContactoFallido;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_contacto_fallido")
    private long numContactoFallido;
    @Size(max = 20)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Size(max = 3)
    @Column(name = "cod_tipo_documento")
    private String codTipoDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "documento_afiliado")
    private String documentoAfiliado;
    @Size(max = 50)
    @Column(name = "nombre_afiliado")
    private String nombreAfiliado;
    @Size(max = 13)
    @Column(name = "cod_habilitacion_sede")
    private String codHabilitacionSede;
    @Size(max = 50)
    @Column(name = "otra_ips")
    private String otraIps;
    @Size(max = 50)
    @Column(name = "nombre_reporta")
    private String nombreReporta;
    @Size(max = 3)
    @Column(name = "cod_dane_ciudad_reprota")
    private String codDaneCiudadReprota;
    @Size(max = 2)
    @Column(name = "cod_dane_departamento_reporta")
    private String codDaneDepartamentoReporta;
    @Size(max = 5)
    @Column(name = "cod_municipio_reporta")
    private String codMunicipioReporta;
    @Size(max = 30)
    @Column(name = "telefono")
    private String telefono;
    @Size(max = 50)
    @Column(name = "vinculo")
    private String vinculo;
    @Column(name = "fecha_llamada")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaLlamada;
    @Column(name = "fecha_evento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEvento;
    @Size(max = 40)
    @Column(name = "nombre_usuario")
    private String nombreUsuario;
    @Size(max = 2000)
    @Column(name = "obs_contacto_fallido")
    private String obsContactoFallido;
    @JoinColumn(name = "id_municipio", referencedColumnName = "id_municipio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaMunicipios idMunicipio;
    @JoinColumn(name = "id_contacto", referencedColumnName = "id_contacto")
    @ManyToOne(fetch = FetchType.LAZY)
    private CrContactos idContacto;
    @JoinColumn(name = "id_afiliado", referencedColumnName = "id_afiliado")
    @ManyToOne(fetch = FetchType.LAZY)
    private AfAfiliados idAfiliado;
    @JoinColumn(name = "id_ips_sede", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSede;

    public CrContactosFallidos() {
    }

    public CrContactosFallidos(Integer idCrContactoFallido) {
        this.idCrContactoFallido = idCrContactoFallido;
    }

    public CrContactosFallidos(Integer idCrContactoFallido, long numContactoFallido, String documentoAfiliado) {
        this.idCrContactoFallido = idCrContactoFallido;
        this.numContactoFallido = numContactoFallido;
        this.documentoAfiliado = documentoAfiliado;
    }

    public Integer getIdCrContactoFallido() {
        return idCrContactoFallido;
    }

    public void setIdCrContactoFallido(Integer idCrContactoFallido) {
        this.idCrContactoFallido = idCrContactoFallido;
    }

    public long getNumContactoFallido() {
        return numContactoFallido;
    }

    public void setNumContactoFallido(long numContactoFallido) {
        this.numContactoFallido = numContactoFallido;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getCodTipoDocumento() {
        return codTipoDocumento;
    }

    public void setCodTipoDocumento(String codTipoDocumento) {
        this.codTipoDocumento = codTipoDocumento;
    }

    public String getDocumentoAfiliado() {
        return documentoAfiliado;
    }

    public void setDocumentoAfiliado(String documentoAfiliado) {
        this.documentoAfiliado = documentoAfiliado;
    }

    public String getNombreAfiliado() {
        return nombreAfiliado;
    }

    public void setNombreAfiliado(String nombreAfiliado) {
        this.nombreAfiliado = nombreAfiliado;
    }

    public String getCodHabilitacionSede() {
        return codHabilitacionSede;
    }

    public void setCodHabilitacionSede(String codHabilitacionSede) {
        this.codHabilitacionSede = codHabilitacionSede;
    }

    public String getOtraIps() {
        return otraIps;
    }

    public void setOtraIps(String otraIps) {
        this.otraIps = otraIps;
    }

    public String getNombreReporta() {
        return nombreReporta;
    }

    public void setNombreReporta(String nombreReporta) {
        this.nombreReporta = nombreReporta;
    }

    public String getCodDaneCiudadReprota() {
        return codDaneCiudadReprota;
    }

    public void setCodDaneCiudadReprota(String codDaneCiudadReprota) {
        this.codDaneCiudadReprota = codDaneCiudadReprota;
    }

    public String getCodDaneDepartamentoReporta() {
        return codDaneDepartamentoReporta;
    }

    public void setCodDaneDepartamentoReporta(String codDaneDepartamentoReporta) {
        this.codDaneDepartamentoReporta = codDaneDepartamentoReporta;
    }

    public String getCodMunicipioReporta() {
        return codMunicipioReporta;
    }

    public void setCodMunicipioReporta(String codMunicipioReporta) {
        this.codMunicipioReporta = codMunicipioReporta;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getVinculo() {
        return vinculo;
    }

    public void setVinculo(String vinculo) {
        this.vinculo = vinculo;
    }

    public Date getFechaLlamada() {
        return fechaLlamada;
    }

    public void setFechaLlamada(Date fechaLlamada) {
        this.fechaLlamada = fechaLlamada;
    }

    public Date getFechaEvento() {
        return fechaEvento;
    }

    public void setFechaEvento(Date fechaEvento) {
        this.fechaEvento = fechaEvento;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getObsContactoFallido() {
        return obsContactoFallido;
    }

    public void setObsContactoFallido(String obsContactoFallido) {
        this.obsContactoFallido = obsContactoFallido;
    }

    public MaMunicipios getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(MaMunicipios idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public CrContactos getIdContacto() {
        return idContacto;
    }

    public void setIdContacto(CrContactos idContacto) {
        this.idContacto = idContacto;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCrContactoFallido != null ? idCrContactoFallido.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CrContactosFallidos)) {
            return false;
        }
        CrContactosFallidos other = (CrContactosFallidos) object;
        if ((this.idCrContactoFallido == null && other.idCrContactoFallido != null) || (this.idCrContactoFallido != null && !this.idCrContactoFallido.equals(other.idCrContactoFallido))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CrContactosFallidos[ idCrContactoFallido=" + idCrContactoFallido + " ]";
    }
    
}
