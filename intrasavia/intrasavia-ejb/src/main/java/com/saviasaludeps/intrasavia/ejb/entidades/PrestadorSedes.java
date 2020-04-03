/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jyperez
 */
@Entity
@Table(name = "prestador_sedes")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PrestadorSedes.findAll", query = "SELECT p FROM PrestadorSedes p"),
    @NamedQuery(name = "PrestadorSedes.findById", query = "SELECT p FROM PrestadorSedes p WHERE p.id = :id"),
    @NamedQuery(name = "PrestadorSedes.findByMunicipioDivipola", query = "SELECT p FROM PrestadorSedes p WHERE p.municipioDivipola = :municipioDivipola"),
    @NamedQuery(name = "PrestadorSedes.findByCodigoPrestador", query = "SELECT p FROM PrestadorSedes p WHERE p.codigoPrestador = :codigoPrestador"),
    @NamedQuery(name = "PrestadorSedes.findByDireccion", query = "SELECT p FROM PrestadorSedes p WHERE p.direccion = :direccion"),
    @NamedQuery(name = "PrestadorSedes.findByNombreSede", query = "SELECT p FROM PrestadorSedes p WHERE p.nombreSede = :nombreSede"),
    @NamedQuery(name = "PrestadorSedes.findByCodigoSede", query = "SELECT p FROM PrestadorSedes p WHERE p.codigoSede = :codigoSede"),
    @NamedQuery(name = "PrestadorSedes.findByCodigoHabilitacionSede", query = "SELECT p FROM PrestadorSedes p WHERE p.codigoHabilitacionSede = :codigoHabilitacionSede"),
    @NamedQuery(name = "PrestadorSedes.findByZonaPrecedencia", query = "SELECT p FROM PrestadorSedes p WHERE p.zonaPrecedencia = :zonaPrecedencia"),
    @NamedQuery(name = "PrestadorSedes.findByEstadoSede", query = "SELECT p FROM PrestadorSedes p WHERE p.estadoSede = :estadoSede"),
    @NamedQuery(name = "PrestadorSedes.findByNivelAtencion", query = "SELECT p FROM PrestadorSedes p WHERE p.nivelAtencion = :nivelAtencion"),
    @NamedQuery(name = "PrestadorSedes.findByClasePrestador", query = "SELECT p FROM PrestadorSedes p WHERE p.clasePrestador = :clasePrestador"),
    @NamedQuery(name = "PrestadorSedes.findByDescMunicipio", query = "SELECT p FROM PrestadorSedes p WHERE p.descMunicipio = :descMunicipio"),
    @NamedQuery(name = "PrestadorSedes.findByDescDepartamento", query = "SELECT p FROM PrestadorSedes p WHERE p.descDepartamento = :descDepartamento"),
    @NamedQuery(name = "PrestadorSedes.findByDescZonaPrecedencia", query = "SELECT p FROM PrestadorSedes p WHERE p.descZonaPrecedencia = :descZonaPrecedencia"),
    @NamedQuery(name = "PrestadorSedes.findByDescEstadoSede", query = "SELECT p FROM PrestadorSedes p WHERE p.descEstadoSede = :descEstadoSede"),
    @NamedQuery(name = "PrestadorSedes.findByDescNivelAtencion", query = "SELECT p FROM PrestadorSedes p WHERE p.descNivelAtencion = :descNivelAtencion"),
    @NamedQuery(name = "PrestadorSedes.findByDescClasePrestador", query = "SELECT p FROM PrestadorSedes p WHERE p.descClasePrestador = :descClasePrestador"),
    @NamedQuery(name = "PrestadorSedes.findByFax", query = "SELECT p FROM PrestadorSedes p WHERE p.fax = :fax"),
    @NamedQuery(name = "PrestadorSedes.findByTelefonoCitas", query = "SELECT p FROM PrestadorSedes p WHERE p.telefonoCitas = :telefonoCitas"),
    @NamedQuery(name = "PrestadorSedes.findByCorreoElectronico", query = "SELECT p FROM PrestadorSedes p WHERE p.correoElectronico = :correoElectronico"),
    @NamedQuery(name = "PrestadorSedes.findByTelefonoAdministrativo", query = "SELECT p FROM PrestadorSedes p WHERE p.telefonoAdministrativo = :telefonoAdministrativo")})
public class PrestadorSedes implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id")
    private Integer id;
    @Size(max = 8)
    @Column(name = "municipio_divipola")
    private String municipioDivipola;
    @Size(max = 16)
    @Column(name = "codigo_prestador")
    private String codigoPrestador;
    @Size(max = 256)
    @Column(name = "direccion")
    private String direccion;
    @Size(max = 256)
    @Column(name = "nombre_sede")
    private String nombreSede;
    @Size(max = 16)
    @Column(name = "codigo_sede")
    private String codigoSede;
    @Size(max = 16)
    @Column(name = "codigo_habilitacion_sede")
    private String codigoHabilitacionSede;
    @Size(max = 16)
    @Column(name = "zona_precedencia")
    private String zonaPrecedencia;
    @Size(max = 8)
    @Column(name = "estado_sede")
    private String estadoSede;
    @Size(max = 8)
    @Column(name = "nivel_atencion")
    private String nivelAtencion;
    @Size(max = 16)
    @Column(name = "clase_prestador")
    private String clasePrestador;
    @Size(max = 32)
    @Column(name = "desc_municipio")
    private String descMunicipio;
    @Size(max = 32)
    @Column(name = "desc_departamento")
    private String descDepartamento;
    @Size(max = 16)
    @Column(name = "desc_zona_precedencia")
    private String descZonaPrecedencia;
    @Size(max = 16)
    @Column(name = "desc_estado_sede")
    private String descEstadoSede;
    @Size(max = 16)
    @Column(name = "desc_nivel_atencion")
    private String descNivelAtencion;
    @Size(max = 16)
    @Column(name = "desc_clase_prestador")
    private String descClasePrestador;
    // @Pattern(regexp="^\\(?(\\d{3})\\)?[- ]?(\\d{3})[- ]?(\\d{4})$", message="Invalid phone/fax format, should be as xxx-xxx-xxxx")//if the field contains phone or fax number consider using this annotation to enforce field validation
    @Size(max = 16)
    @Column(name = "fax")
    private String fax;
    @Size(max = 16)
    @Column(name = "telefono_citas")
    private String telefonoCitas;
    @Size(max = 45)
    @Column(name = "correo_electronico")
    private String correoElectronico;
    @Size(max = 45)
    @Column(name = "telefono_administrativo")
    private String telefonoAdministrativo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "prestadorSedesId")
    private List<AsegPortabilidad> asegPortabilidadList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "primariaPrestadorSedesId")
    private List<AsegAfiliados> asegAfiliadosList;
    @OneToMany(mappedBy = "portabilidadPrestadorSedesId")
    private List<AsegAfiliados> asegAfiliadosList1;
    @JoinColumn(name = "prestadores_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Prestadores prestadoresId;

    public PrestadorSedes() {
    }

    public PrestadorSedes(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMunicipioDivipola() {
        return municipioDivipola;
    }

    public void setMunicipioDivipola(String municipioDivipola) {
        this.municipioDivipola = municipioDivipola;
    }

    public String getCodigoPrestador() {
        return codigoPrestador;
    }

    public void setCodigoPrestador(String codigoPrestador) {
        this.codigoPrestador = codigoPrestador;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombreSede() {
        return nombreSede;
    }

    public void setNombreSede(String nombreSede) {
        this.nombreSede = nombreSede;
    }

    public String getCodigoSede() {
        return codigoSede;
    }

    public void setCodigoSede(String codigoSede) {
        this.codigoSede = codigoSede;
    }

    public String getCodigoHabilitacionSede() {
        return codigoHabilitacionSede;
    }

    public void setCodigoHabilitacionSede(String codigoHabilitacionSede) {
        this.codigoHabilitacionSede = codigoHabilitacionSede;
    }

    public String getZonaPrecedencia() {
        return zonaPrecedencia;
    }

    public void setZonaPrecedencia(String zonaPrecedencia) {
        this.zonaPrecedencia = zonaPrecedencia;
    }

    public String getEstadoSede() {
        return estadoSede;
    }

    public void setEstadoSede(String estadoSede) {
        this.estadoSede = estadoSede;
    }

    public String getNivelAtencion() {
        return nivelAtencion;
    }

    public void setNivelAtencion(String nivelAtencion) {
        this.nivelAtencion = nivelAtencion;
    }

    public String getClasePrestador() {
        return clasePrestador;
    }

    public void setClasePrestador(String clasePrestador) {
        this.clasePrestador = clasePrestador;
    }

    public String getDescMunicipio() {
        return descMunicipio;
    }

    public void setDescMunicipio(String descMunicipio) {
        this.descMunicipio = descMunicipio;
    }

    public String getDescDepartamento() {
        return descDepartamento;
    }

    public void setDescDepartamento(String descDepartamento) {
        this.descDepartamento = descDepartamento;
    }

    public String getDescZonaPrecedencia() {
        return descZonaPrecedencia;
    }

    public void setDescZonaPrecedencia(String descZonaPrecedencia) {
        this.descZonaPrecedencia = descZonaPrecedencia;
    }

    public String getDescEstadoSede() {
        return descEstadoSede;
    }

    public void setDescEstadoSede(String descEstadoSede) {
        this.descEstadoSede = descEstadoSede;
    }

    public String getDescNivelAtencion() {
        return descNivelAtencion;
    }

    public void setDescNivelAtencion(String descNivelAtencion) {
        this.descNivelAtencion = descNivelAtencion;
    }

    public String getDescClasePrestador() {
        return descClasePrestador;
    }

    public void setDescClasePrestador(String descClasePrestador) {
        this.descClasePrestador = descClasePrestador;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getTelefonoCitas() {
        return telefonoCitas;
    }

    public void setTelefonoCitas(String telefonoCitas) {
        this.telefonoCitas = telefonoCitas;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getTelefonoAdministrativo() {
        return telefonoAdministrativo;
    }

    public void setTelefonoAdministrativo(String telefonoAdministrativo) {
        this.telefonoAdministrativo = telefonoAdministrativo;
    }

    @XmlTransient
    public List<AsegPortabilidad> getAsegPortabilidadList() {
        return asegPortabilidadList;
    }

    public void setAsegPortabilidadList(List<AsegPortabilidad> asegPortabilidadList) {
        this.asegPortabilidadList = asegPortabilidadList;
    }

    @XmlTransient
    public List<AsegAfiliados> getAsegAfiliadosList() {
        return asegAfiliadosList;
    }

    public void setAsegAfiliadosList(List<AsegAfiliados> asegAfiliadosList) {
        this.asegAfiliadosList = asegAfiliadosList;
    }

    @XmlTransient
    public List<AsegAfiliados> getAsegAfiliadosList1() {
        return asegAfiliadosList1;
    }

    public void setAsegAfiliadosList1(List<AsegAfiliados> asegAfiliadosList1) {
        this.asegAfiliadosList1 = asegAfiliadosList1;
    }

    public Prestadores getPrestadoresId() {
        return prestadoresId;
    }

    public void setPrestadoresId(Prestadores prestadoresId) {
        this.prestadoresId = prestadoresId;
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
        if (!(object instanceof PrestadorSedes)) {
            return false;
        }
        PrestadorSedes other = (PrestadorSedes) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.PrestadorSedes[ id=" + id + " ]";
    }
    
}
