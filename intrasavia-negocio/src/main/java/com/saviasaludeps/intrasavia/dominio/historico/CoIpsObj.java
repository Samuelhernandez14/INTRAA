/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class CoIpsObj extends Auditoria{

    private Integer id;
    private String codHabilitacionIps;
    private String razonSocial;
    private String direccion;
    private String telefono;
    private String fax;
    private String contacto;
    private String email;
    private String nit;
    private String tipoIdentificacion;
    private Character digitoChequeo;
    private String estadoIps;
    private String sectorEmpresa;
    private String relacionIps;
    private String representanteLegal;
    private String documentoRepresentanteLegal;
    private String tipoDocumentoRepresentanteLegal;
    private String clasePrestador;
    private String auditoriaConcurrente;
    private Character nivelComplejidad;
    private String caracterTerritorial;
    private String codMunicipioIps;
    private String prefijoIps;
    private String tipoPersona;
    private String formaVinculacion;
    private String primerNombreRepresentanteLegal;
    private String segundoNombreRepresentanteLegal;
    private String primerApellidoRepresentanteLegal;
    private String segundoApellidoRepresentanteLegal;
    private String sitioWeb;
    private String cargoRepresentanteLegal;
    private String ipsCertificadaMinistroGiroDirecto;
    private MaMunicipio municipio;
    private MaActividadeEconomica actividadEconomica;
    private List<CoIpsSede> coIpsSedesList;
    private String nombreCompletoRepresentanteLegal;

    public CoIpsObj() {
    }

    public CoIpsObj(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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


    public MaMunicipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(MaMunicipio municipio) {
        this.municipio = municipio;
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

    public List<CoIpsSede> getCoIpsSedesList() {
        return coIpsSedesList;
    }

    public void setCoIpsSedesList(List<CoIpsSede> coIpsSedesList) {
        this.coIpsSedesList = coIpsSedesList;
    }

    public String getNombreCompletoRepresentanteLegal() {
        return nombreCompletoRepresentanteLegal;
    }

    public void setNombreCompletoRepresentanteLegal(String nombreCompletoRepresentanteLegal) {
        this.nombreCompletoRepresentanteLegal = nombreCompletoRepresentanteLegal;
    }

    public MaActividadeEconomica getActividadEconomica() {
        return actividadEconomica;
    }

    public void setActividadEconomica(MaActividadeEconomica actividadEconomica) {
        this.actividadEconomica = actividadEconomica;
    }
    
    @Override
    public String toString() {
        return "CoIps{" + "id=" + id + ", codHabilitacionIps=" + codHabilitacionIps + ", razonSocial=" + razonSocial + ", actividadEconomica=" + actividadEconomica + ", direccion=" + direccion + ", telefono=" + telefono + ", fax=" + fax + ", contacto=" + contacto + ", email=" + email + ", nit=" + nit + ", tipoIdentificacion=" + tipoIdentificacion + ", digitoChequeo=" + digitoChequeo + ", estadoIps=" + estadoIps + ", sectorEmpresa=" + sectorEmpresa + ", relacionIps=" + relacionIps + ", representanteLegal=" + representanteLegal + ", documentoRepresentanteLegal=" + documentoRepresentanteLegal + ", tipoDocumentoRepresentanteLegal=" + tipoDocumentoRepresentanteLegal + ", clasePrestador=" + clasePrestador + ", auditoriaConcurrente=" + auditoriaConcurrente + ", nivelComplejidad=" + nivelComplejidad + ", caracterTerritorial=" + caracterTerritorial + ", codMunicipioIps=" + codMunicipioIps + ", prefijoIps=" + prefijoIps + ", tipoPersona=" + tipoPersona + ", formaVinculacion=" + formaVinculacion + ", primerNombreRepresentanteLegal=" + primerNombreRepresentanteLegal + ", segundoNombreRepresentanteLegal=" + segundoNombreRepresentanteLegal + ", primerApellidoRepresentanteLegal=" + primerApellidoRepresentanteLegal + ", segundoApellidoRepresentanteLegal=" + segundoApellidoRepresentanteLegal + ", sitioWeb=" + sitioWeb + ", cargoRepresentanteLegal=" + cargoRepresentanteLegal + ", ipsCertificadaMinistroGiroDirecto=" + ipsCertificadaMinistroGiroDirecto + ", municipio=" + municipio + ", coIpsSedesList=" + coIpsSedesList + '}';
    }

    
}
