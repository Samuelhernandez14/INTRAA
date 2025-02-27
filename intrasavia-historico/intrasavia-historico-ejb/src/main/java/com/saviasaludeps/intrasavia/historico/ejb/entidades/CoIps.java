/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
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
@Table(name = "co_ips")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CoIps.findAll", query = "SELECT c FROM CoIps c"),
    @NamedQuery(name = "CoIps.findByIdIps", query = "SELECT c FROM CoIps c WHERE c.idIps = :idIps"),
    @NamedQuery(name = "CoIps.findByCodHabilitacionIps", query = "SELECT c FROM CoIps c WHERE c.codHabilitacionIps = :codHabilitacionIps"),
    @NamedQuery(name = "CoIps.findByRazonSocial", query = "SELECT c FROM CoIps c WHERE c.razonSocial = :razonSocial"),
    @NamedQuery(name = "CoIps.findByDireccion", query = "SELECT c FROM CoIps c WHERE c.direccion = :direccion"),
    @NamedQuery(name = "CoIps.findByTelefono", query = "SELECT c FROM CoIps c WHERE c.telefono = :telefono"),
    @NamedQuery(name = "CoIps.findByFax", query = "SELECT c FROM CoIps c WHERE c.fax = :fax"),
    @NamedQuery(name = "CoIps.findByContacto", query = "SELECT c FROM CoIps c WHERE c.contacto = :contacto"),
    @NamedQuery(name = "CoIps.findByEmail", query = "SELECT c FROM CoIps c WHERE c.email = :email"),
    @NamedQuery(name = "CoIps.findByNit", query = "SELECT c FROM CoIps c WHERE c.nit = :nit"),
    @NamedQuery(name = "CoIps.findByTipoIdentificacion", query = "SELECT c FROM CoIps c WHERE c.tipoIdentificacion = :tipoIdentificacion"),
    @NamedQuery(name = "CoIps.findByDigitoChequeo", query = "SELECT c FROM CoIps c WHERE c.digitoChequeo = :digitoChequeo"),
    @NamedQuery(name = "CoIps.findByEstadoIps", query = "SELECT c FROM CoIps c WHERE c.estadoIps = :estadoIps"),
    @NamedQuery(name = "CoIps.findBySectorEmpresa", query = "SELECT c FROM CoIps c WHERE c.sectorEmpresa = :sectorEmpresa"),
    @NamedQuery(name = "CoIps.findByRelacionIps", query = "SELECT c FROM CoIps c WHERE c.relacionIps = :relacionIps"),
    @NamedQuery(name = "CoIps.findByRepresentanteLegal", query = "SELECT c FROM CoIps c WHERE c.representanteLegal = :representanteLegal"),
    @NamedQuery(name = "CoIps.findByDocumentoRepresentanteLegal", query = "SELECT c FROM CoIps c WHERE c.documentoRepresentanteLegal = :documentoRepresentanteLegal"),
    @NamedQuery(name = "CoIps.findByTipoDocumentoRepresentanteLegal", query = "SELECT c FROM CoIps c WHERE c.tipoDocumentoRepresentanteLegal = :tipoDocumentoRepresentanteLegal"),
    @NamedQuery(name = "CoIps.findByClasePrestador", query = "SELECT c FROM CoIps c WHERE c.clasePrestador = :clasePrestador"),
    @NamedQuery(name = "CoIps.findByAuditoriaConcurrente", query = "SELECT c FROM CoIps c WHERE c.auditoriaConcurrente = :auditoriaConcurrente"),
    @NamedQuery(name = "CoIps.findByNivelComplejidad", query = "SELECT c FROM CoIps c WHERE c.nivelComplejidad = :nivelComplejidad"),
    @NamedQuery(name = "CoIps.findByCaracterTerritorial", query = "SELECT c FROM CoIps c WHERE c.caracterTerritorial = :caracterTerritorial"),
    @NamedQuery(name = "CoIps.findByCodMunicipioIps", query = "SELECT c FROM CoIps c WHERE c.codMunicipioIps = :codMunicipioIps"),
    @NamedQuery(name = "CoIps.findByPrefijoIps", query = "SELECT c FROM CoIps c WHERE c.prefijoIps = :prefijoIps"),
    @NamedQuery(name = "CoIps.findByTipoPersona", query = "SELECT c FROM CoIps c WHERE c.tipoPersona = :tipoPersona"),
    @NamedQuery(name = "CoIps.findByFormaVinculacion", query = "SELECT c FROM CoIps c WHERE c.formaVinculacion = :formaVinculacion"),
    @NamedQuery(name = "CoIps.findByPrimerNombreRepresentanteLegal", query = "SELECT c FROM CoIps c WHERE c.primerNombreRepresentanteLegal = :primerNombreRepresentanteLegal"),
    @NamedQuery(name = "CoIps.findBySegundoNombreRepresentanteLegal", query = "SELECT c FROM CoIps c WHERE c.segundoNombreRepresentanteLegal = :segundoNombreRepresentanteLegal"),
    @NamedQuery(name = "CoIps.findByPrimerApellidoRepresentanteLegal", query = "SELECT c FROM CoIps c WHERE c.primerApellidoRepresentanteLegal = :primerApellidoRepresentanteLegal"),
    @NamedQuery(name = "CoIps.findBySegundoApellidoRepresentanteLegal", query = "SELECT c FROM CoIps c WHERE c.segundoApellidoRepresentanteLegal = :segundoApellidoRepresentanteLegal"),
    @NamedQuery(name = "CoIps.findBySitioWeb", query = "SELECT c FROM CoIps c WHERE c.sitioWeb = :sitioWeb"),
    @NamedQuery(name = "CoIps.findByCargoRepresentanteLegal", query = "SELECT c FROM CoIps c WHERE c.cargoRepresentanteLegal = :cargoRepresentanteLegal"),
    @NamedQuery(name = "CoIps.findByIpsCertificadaMinistroGiroDirecto", query = "SELECT c FROM CoIps c WHERE c.ipsCertificadaMinistroGiroDirecto = :ipsCertificadaMinistroGiroDirecto")})
public class CoIps implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_ips")
    private Integer idIps;
    @Size(max = 13)
    @Column(name = "cod_habilitacion_ips")
    private String codHabilitacionIps;
    @Size(max = 200)
    @Column(name = "razon_social")
    private String razonSocial;
    @Size(max = 100)
    @Column(name = "direccion")
    private String direccion;
    @Size(max = 100)
    @Column(name = "telefono")
    private String telefono;
    // @Pattern(regexp="^\\(?(\\d{3})\\)?[- ]?(\\d{3})[- ]?(\\d{4})$", message="Invalid phone/fax format, should be as xxx-xxx-xxxx")//if the field contains phone or fax number consider using this annotation to enforce field validation
    @Size(max = 100)
    @Column(name = "fax")
    private String fax;
    @Size(max = 50)
    @Column(name = "contacto")
    private String contacto;
    // @Pattern(regexp="[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?", message="Invalid email")//if the field contains email address consider using this annotation to enforce field validation
    @Size(max = 100)
    @Column(name = "email")
    private String email;
    @Size(max = 20)
    @Column(name = "nit")
    private String nit;
    @Size(max = 3)
    @Column(name = "tipo_identificacion")
    private String tipoIdentificacion;
    @Column(name = "digito_chequeo")
    private Character digitoChequeo;
    @Size(max = 10)
    @Column(name = "estado_ips")
    private String estadoIps;
    @Size(max = 50)
    @Column(name = "sector_empresa")
    private String sectorEmpresa;
    @Size(max = 50)
    @Column(name = "relacion_ips")
    private String relacionIps;
    @Size(max = 100)
    @Column(name = "representante_legal")
    private String representanteLegal;
    @Size(max = 20)
    @Column(name = "documento_representante_legal")
    private String documentoRepresentanteLegal;
    @Size(max = 3)
    @Column(name = "tipo_documento_representante_legal")
    private String tipoDocumentoRepresentanteLegal;
    @Size(max = 50)
    @Column(name = "clase_prestador")
    private String clasePrestador;
    @Size(max = 2)
    @Column(name = "auditoria_concurrente")
    private String auditoriaConcurrente;
    @Column(name = "nivel_complejidad")
    private Character nivelComplejidad;
    @Size(max = 50)
    @Column(name = "caracter_territorial")
    private String caracterTerritorial;
    @Size(max = 5)
    @Column(name = "cod_municipio_ips")
    private String codMunicipioIps;
    @Size(max = 10)
    @Column(name = "prefijo_ips")
    private String prefijoIps;
    @Size(max = 50)
    @Column(name = "tipo_persona")
    private String tipoPersona;
    @Size(max = 50)
    @Column(name = "forma_vinculacion")
    private String formaVinculacion;
    @Size(max = 50)
    @Column(name = "primer_nombre_representante_legal")
    private String primerNombreRepresentanteLegal;
    @Size(max = 50)
    @Column(name = "segundo_nombre_representante_legal")
    private String segundoNombreRepresentanteLegal;
    @Size(max = 50)
    @Column(name = "primer_apellido_representante_legal")
    private String primerApellidoRepresentanteLegal;
    @Size(max = 50)
    @Column(name = "segundo_apellido_representante_legal")
    private String segundoApellidoRepresentanteLegal;
    @Size(max = 100)
    @Column(name = "sitio_web")
    private String sitioWeb;
    @Size(max = 50)
    @Column(name = "cargo_representante_legal")
    private String cargoRepresentanteLegal;
    @Size(max = 2)
    @Column(name = "ips_certificada_ministro_giro_directo")
    private String ipsCertificadaMinistroGiroDirecto;
    @OneToMany(mappedBy = "idIps", fetch = FetchType.LAZY)
    private List<CoIpsSedes> coIpsSedesList;
    @OneToMany(mappedBy = "idIps", fetch = FetchType.LAZY)
    private List<CmCuentasMedicas> cmCuentasMedicasList;
    @OneToMany(mappedBy = "idIps", fetch = FetchType.LAZY)
    private List<CtMipresPrescripcion> ctMipresPrescripcionList;
    @OneToMany(mappedBy = "idIps", fetch = FetchType.LAZY)
    private List<AcAuditoriasAtenciones> acAuditoriasAtencionesList;
    @OneToMany(mappedBy = "idIps", fetch = FetchType.LAZY)
    private List<CmConciliaciones> cmConciliacionesList;
    @JoinColumn(name = "id_actividad_economica", referencedColumnName = "id_actividad_economica")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaActividadesEconomicas idActividadEconomica;
    @JoinColumn(name = "id_municipio", referencedColumnName = "id_municipio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaMunicipios idMunicipio;

    public CoIps() {
    }

    public CoIps(Integer idIps) {
        this.idIps = idIps;
    }

    public Integer getIdIps() {
        return idIps;
    }

    public void setIdIps(Integer idIps) {
        this.idIps = idIps;
    }

    public String getCodHabilitacionIps() {
        return codHabilitacionIps;
    }

    public void setCodHabilitacionIps(String codHabilitacionIps) {
        this.codHabilitacionIps = codHabilitacionIps;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    public void setTipoIdentificacion(String tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    public Character getDigitoChequeo() {
        return digitoChequeo;
    }

    public void setDigitoChequeo(Character digitoChequeo) {
        this.digitoChequeo = digitoChequeo;
    }

    public String getEstadoIps() {
        return estadoIps;
    }

    public void setEstadoIps(String estadoIps) {
        this.estadoIps = estadoIps;
    }

    public String getSectorEmpresa() {
        return sectorEmpresa;
    }

    public void setSectorEmpresa(String sectorEmpresa) {
        this.sectorEmpresa = sectorEmpresa;
    }

    public String getRelacionIps() {
        return relacionIps;
    }

    public void setRelacionIps(String relacionIps) {
        this.relacionIps = relacionIps;
    }

    public String getRepresentanteLegal() {
        return representanteLegal;
    }

    public void setRepresentanteLegal(String representanteLegal) {
        this.representanteLegal = representanteLegal;
    }

    public String getDocumentoRepresentanteLegal() {
        return documentoRepresentanteLegal;
    }

    public void setDocumentoRepresentanteLegal(String documentoRepresentanteLegal) {
        this.documentoRepresentanteLegal = documentoRepresentanteLegal;
    }

    public String getTipoDocumentoRepresentanteLegal() {
        return tipoDocumentoRepresentanteLegal;
    }

    public void setTipoDocumentoRepresentanteLegal(String tipoDocumentoRepresentanteLegal) {
        this.tipoDocumentoRepresentanteLegal = tipoDocumentoRepresentanteLegal;
    }

    public String getClasePrestador() {
        return clasePrestador;
    }

    public void setClasePrestador(String clasePrestador) {
        this.clasePrestador = clasePrestador;
    }

    public String getAuditoriaConcurrente() {
        return auditoriaConcurrente;
    }

    public void setAuditoriaConcurrente(String auditoriaConcurrente) {
        this.auditoriaConcurrente = auditoriaConcurrente;
    }

    public Character getNivelComplejidad() {
        return nivelComplejidad;
    }

    public void setNivelComplejidad(Character nivelComplejidad) {
        this.nivelComplejidad = nivelComplejidad;
    }

    public String getCaracterTerritorial() {
        return caracterTerritorial;
    }

    public void setCaracterTerritorial(String caracterTerritorial) {
        this.caracterTerritorial = caracterTerritorial;
    }

    public String getCodMunicipioIps() {
        return codMunicipioIps;
    }

    public void setCodMunicipioIps(String codMunicipioIps) {
        this.codMunicipioIps = codMunicipioIps;
    }

    public String getPrefijoIps() {
        return prefijoIps;
    }

    public void setPrefijoIps(String prefijoIps) {
        this.prefijoIps = prefijoIps;
    }

    public String getTipoPersona() {
        return tipoPersona;
    }

    public void setTipoPersona(String tipoPersona) {
        this.tipoPersona = tipoPersona;
    }

    public String getFormaVinculacion() {
        return formaVinculacion;
    }

    public void setFormaVinculacion(String formaVinculacion) {
        this.formaVinculacion = formaVinculacion;
    }

    public String getPrimerNombreRepresentanteLegal() {
        return primerNombreRepresentanteLegal;
    }

    public void setPrimerNombreRepresentanteLegal(String primerNombreRepresentanteLegal) {
        this.primerNombreRepresentanteLegal = primerNombreRepresentanteLegal;
    }

    public String getSegundoNombreRepresentanteLegal() {
        return segundoNombreRepresentanteLegal;
    }

    public void setSegundoNombreRepresentanteLegal(String segundoNombreRepresentanteLegal) {
        this.segundoNombreRepresentanteLegal = segundoNombreRepresentanteLegal;
    }

    public String getPrimerApellidoRepresentanteLegal() {
        return primerApellidoRepresentanteLegal;
    }

    public void setPrimerApellidoRepresentanteLegal(String primerApellidoRepresentanteLegal) {
        this.primerApellidoRepresentanteLegal = primerApellidoRepresentanteLegal;
    }

    public String getSegundoApellidoRepresentanteLegal() {
        return segundoApellidoRepresentanteLegal;
    }

    public void setSegundoApellidoRepresentanteLegal(String segundoApellidoRepresentanteLegal) {
        this.segundoApellidoRepresentanteLegal = segundoApellidoRepresentanteLegal;
    }

    public String getSitioWeb() {
        return sitioWeb;
    }

    public void setSitioWeb(String sitioWeb) {
        this.sitioWeb = sitioWeb;
    }

    public String getCargoRepresentanteLegal() {
        return cargoRepresentanteLegal;
    }

    public void setCargoRepresentanteLegal(String cargoRepresentanteLegal) {
        this.cargoRepresentanteLegal = cargoRepresentanteLegal;
    }

    public String getIpsCertificadaMinistroGiroDirecto() {
        return ipsCertificadaMinistroGiroDirecto;
    }

    public void setIpsCertificadaMinistroGiroDirecto(String ipsCertificadaMinistroGiroDirecto) {
        this.ipsCertificadaMinistroGiroDirecto = ipsCertificadaMinistroGiroDirecto;
    }

    @XmlTransient
    public List<CoIpsSedes> getCoIpsSedesList() {
        return coIpsSedesList;
    }

    public void setCoIpsSedesList(List<CoIpsSedes> coIpsSedesList) {
        this.coIpsSedesList = coIpsSedesList;
    }

    @XmlTransient
    public List<CmCuentasMedicas> getCmCuentasMedicasList() {
        return cmCuentasMedicasList;
    }

    public void setCmCuentasMedicasList(List<CmCuentasMedicas> cmCuentasMedicasList) {
        this.cmCuentasMedicasList = cmCuentasMedicasList;
    }

    @XmlTransient
    public List<CtMipresPrescripcion> getCtMipresPrescripcionList() {
        return ctMipresPrescripcionList;
    }

    public void setCtMipresPrescripcionList(List<CtMipresPrescripcion> ctMipresPrescripcionList) {
        this.ctMipresPrescripcionList = ctMipresPrescripcionList;
    }

    @XmlTransient
    public List<AcAuditoriasAtenciones> getAcAuditoriasAtencionesList() {
        return acAuditoriasAtencionesList;
    }

    public void setAcAuditoriasAtencionesList(List<AcAuditoriasAtenciones> acAuditoriasAtencionesList) {
        this.acAuditoriasAtencionesList = acAuditoriasAtencionesList;
    }

    @XmlTransient
    public List<CmConciliaciones> getCmConciliacionesList() {
        return cmConciliacionesList;
    }

    public void setCmConciliacionesList(List<CmConciliaciones> cmConciliacionesList) {
        this.cmConciliacionesList = cmConciliacionesList;
    }

    public MaActividadesEconomicas getIdActividadEconomica() {
        return idActividadEconomica;
    }

    public void setIdActividadEconomica(MaActividadesEconomicas idActividadEconomica) {
        this.idActividadEconomica = idActividadEconomica;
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
        hash += (idIps != null ? idIps.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CoIps)) {
            return false;
        }
        CoIps other = (CoIps) object;
        if ((this.idIps == null && other.idIps != null) || (this.idIps != null && !this.idIps.equals(other.idIps))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CoIps[ idIps=" + idIps + " ]";
    }
    
}
