/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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
 * @author sgiraldov
 */
@Entity
@Table(name = "cnt_prestador_sedes")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CntPrestadorSedes.findAll", query = "SELECT c FROM CntPrestadorSedes c"),
    @NamedQuery(name = "CntPrestadorSedes.findById", query = "SELECT c FROM CntPrestadorSedes c WHERE c.id = :id"),
    @NamedQuery(name = "CntPrestadorSedes.findByMunicipioDivipola", query = "SELECT c FROM CntPrestadorSedes c WHERE c.municipioDivipola = :municipioDivipola"),
    @NamedQuery(name = "CntPrestadorSedes.findByCodigoPrestador", query = "SELECT c FROM CntPrestadorSedes c WHERE c.codigoPrestador = :codigoPrestador"),
    @NamedQuery(name = "CntPrestadorSedes.findByDireccion", query = "SELECT c FROM CntPrestadorSedes c WHERE c.direccion = :direccion"),
    @NamedQuery(name = "CntPrestadorSedes.findByNombreSede", query = "SELECT c FROM CntPrestadorSedes c WHERE c.nombreSede = :nombreSede"),
    @NamedQuery(name = "CntPrestadorSedes.findByCodigoSede", query = "SELECT c FROM CntPrestadorSedes c WHERE c.codigoSede = :codigoSede"),
    @NamedQuery(name = "CntPrestadorSedes.findByCodigoHabilitacionSede", query = "SELECT c FROM CntPrestadorSedes c WHERE c.codigoHabilitacionSede = :codigoHabilitacionSede"),
    @NamedQuery(name = "CntPrestadorSedes.findByZonaPrecedencia", query = "SELECT c FROM CntPrestadorSedes c WHERE c.zonaPrecedencia = :zonaPrecedencia"),
    @NamedQuery(name = "CntPrestadorSedes.findByEstadoSede", query = "SELECT c FROM CntPrestadorSedes c WHERE c.estadoSede = :estadoSede"),
    @NamedQuery(name = "CntPrestadorSedes.findByNivelAtencion", query = "SELECT c FROM CntPrestadorSedes c WHERE c.nivelAtencion = :nivelAtencion"),
    @NamedQuery(name = "CntPrestadorSedes.findByClasePrestador", query = "SELECT c FROM CntPrestadorSedes c WHERE c.clasePrestador = :clasePrestador"),
    @NamedQuery(name = "CntPrestadorSedes.findByDescMunicipio", query = "SELECT c FROM CntPrestadorSedes c WHERE c.descMunicipio = :descMunicipio"),
    @NamedQuery(name = "CntPrestadorSedes.findByDescDepartamento", query = "SELECT c FROM CntPrestadorSedes c WHERE c.descDepartamento = :descDepartamento"),
    @NamedQuery(name = "CntPrestadorSedes.findByDescZonaPrecedencia", query = "SELECT c FROM CntPrestadorSedes c WHERE c.descZonaPrecedencia = :descZonaPrecedencia"),
    @NamedQuery(name = "CntPrestadorSedes.findByDescEstadoSede", query = "SELECT c FROM CntPrestadorSedes c WHERE c.descEstadoSede = :descEstadoSede"),
    @NamedQuery(name = "CntPrestadorSedes.findByDescNivelAtencion", query = "SELECT c FROM CntPrestadorSedes c WHERE c.descNivelAtencion = :descNivelAtencion"),
    @NamedQuery(name = "CntPrestadorSedes.findByDescClasePrestador", query = "SELECT c FROM CntPrestadorSedes c WHERE c.descClasePrestador = :descClasePrestador"),
    @NamedQuery(name = "CntPrestadorSedes.findByFax", query = "SELECT c FROM CntPrestadorSedes c WHERE c.fax = :fax"),
    @NamedQuery(name = "CntPrestadorSedes.findByTelefonoCitas", query = "SELECT c FROM CntPrestadorSedes c WHERE c.telefonoCitas = :telefonoCitas"),
    @NamedQuery(name = "CntPrestadorSedes.findByCorreoElectronico", query = "SELECT c FROM CntPrestadorSedes c WHERE c.correoElectronico = :correoElectronico"),
    @NamedQuery(name = "CntPrestadorSedes.findByTelefonoAdministrativo", query = "SELECT c FROM CntPrestadorSedes c WHERE c.telefonoAdministrativo = :telefonoAdministrativo")})
public class CntPrestadorSedes implements Serializable {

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
    @Size(max = 30)
    @Column(name = "fax")
    private String fax;
    @Size(max = 16)
    @Column(name = "telefono_citas")
    private String telefonoCitas;
    @Size(max = 60)
    @Column(name = "correo_electronico")
    private String correoElectronico;
    @Size(max = 50)
    @Column(name = "telefono_administrativo")
    private String telefonoAdministrativo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cntPrestadorSedesId", fetch = FetchType.LAZY)
    private List<AsegPortabilidades> asegPortabilidadesList;
    @JoinColumn(name = "cnt_prestadores_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private CntPrestadores cntPrestadoresId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cntPrestadorSedesId", fetch = FetchType.LAZY)
    private List<PeIpsProgramas> peIpsProgramasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cntPrestadorSedesId", fetch = FetchType.LAZY)
    private List<PeAfiliadosProgramas> peAfiliadosProgramasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "primariaCntPrestadorSedesId", fetch = FetchType.LAZY)
    private List<AsegAfiliados> asegAfiliadosList;
    @OneToMany(mappedBy = "portabilidadCntPrestadorSedesId", fetch = FetchType.LAZY)
    private List<AsegAfiliados> asegAfiliadosList1;

    public CntPrestadorSedes() {
    }

    public CntPrestadorSedes(Integer id) {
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
    public List<AsegPortabilidades> getAsegPortabilidadesList() {
        return asegPortabilidadesList;
    }

    public void setAsegPortabilidadesList(List<AsegPortabilidades> asegPortabilidadesList) {
        this.asegPortabilidadesList = asegPortabilidadesList;
    }

    public CntPrestadores getCntPrestadoresId() {
        return cntPrestadoresId;
    }

    public void setCntPrestadoresId(CntPrestadores cntPrestadoresId) {
        this.cntPrestadoresId = cntPrestadoresId;
    }

    @XmlTransient
    public List<PeIpsProgramas> getPeIpsProgramasList() {
        return peIpsProgramasList;
    }

    public void setPeIpsProgramasList(List<PeIpsProgramas> peIpsProgramasList) {
        this.peIpsProgramasList = peIpsProgramasList;
    }

    @XmlTransient
    public List<PeAfiliadosProgramas> getPeAfiliadosProgramasList() {
        return peAfiliadosProgramasList;
    }

    public void setPeAfiliadosProgramasList(List<PeAfiliadosProgramas> peAfiliadosProgramasList) {
        this.peAfiliadosProgramasList = peAfiliadosProgramasList;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CntPrestadorSedes)) {
            return false;
        }
        CntPrestadorSedes other = (CntPrestadorSedes) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes[ id=" + id + " ]";
    }
    
}
