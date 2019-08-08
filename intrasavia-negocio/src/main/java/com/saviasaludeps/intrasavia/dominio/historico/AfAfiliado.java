/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
 * @author Fabian Coronel
 */
public class AfAfiliado extends Auditoria{

    private Integer id;
    private String contratoAfil;
    private String codTipoDocumento;
    private String documento;
    private String primerNombre;
    private String segundoNombre;
    private String primerApellido;
    private String segundoApellido;
    private String codGenero;
    private Date fecNacimiento;
    private String nomBarrio;
    private String discapacitado;
    private String estadoCivil;
    private String profesion;
    private Character codZonaGeografica;
    private String nomZonaGeografica;
    private String codMunicipio;
    private String codGrupoPoblacional;
    private String codGrupoEtnico;
    private BigInteger fichaSisben;
    private BigInteger nucleo;
    private BigInteger persona;
    private BigInteger consecutivoBdua;
    private Date fecSisben;
    private BigDecimal puntajeSisben;
    private String nivelSisben;
    private Date fecAfiliacionSgss;
    private String sector;
    private String seccion;
    private String manzana;
    private String carnetizado;
    private Date fecCarnetizado;
    private String contratoMunicipio;
    private Short numAdicionContratoMunicipio;
    private String direccionAfiliado;
    private String telefonoAfiliado;
    private String documentoContacto;
    private String nombreContacto;
    private String telefonoContacto;
    private Character rhAfiliado;
    private String grupoSanguineoAfiliado;
    private String correoElectronico;
    private Character nivelEducativo;
    private Character ultimoAnoAprobado;
    private String codTipoDocumentoCabezaFamilia;
    private String documentoCabezaFamilia;
    private String idMunicipioNacimiento;
    private String victimaLey1448;
    private AfAfiliadoAltoCosto afAfiliadoAltoCosto;
    private AfAfiliadoDatoAdicional afAfiliadoDatoAdicional;
    private MaGrupoEtnico grupoEtnico;
    private MaGrupoPoblacional grupoPoblacional;
    private MaMunicipio municipio;
    private MaTipoDiscapacidad tipoDiscapacidad;
    private MaTipoDocumento tipoDocumento;
    private AfAfiliadoContributivo afAfiliadoContributivo;
    private AfAfiliadoPortabilidad afAfiliadoPortabilidad;
    private AfAfiliadoPlan afAfiliadoPlan;

    public AfAfiliado() {
    }

    public AfAfiliado(Integer id) {
        this.id = id;
    }

    public AfAfiliado(Integer id, String contratoAfil, String codTipoDocumento, String documento, String primerNombre, String segundoNombre, String primerApellido, String segundoApellido, String codGenero, Date fecNacimiento, String nomBarrio, String discapacitado, String estadoCivil, String profesion, Character codZonaGeografica, String nomZonaGeografica, String codMunicipio, String codGrupoPoblacional, String codGrupoEtnico, BigInteger fichaSisben, BigInteger nucleo, BigInteger persona, BigInteger consecutivoBdua, Date fecSisben, BigDecimal puntajeSisben, String nivelSisben, Date fecAfiliacionSgss, String sector, String seccion, String manzana, String carnetizado, Date fecCarnetizado, String contratoMunicipio, Short numAdicionContratoMunicipio, String direccionAfiliado, String telefonoAfiliado, String documentoContacto, String nombreContacto, String telefonoContacto, Character rhAfiliado, String grupoSanguineoAfiliado, String correoElectronico, Character nivelEducativo, Character ultimoAnoAprobado, String codTipoDocumentoCabezaFamilia, String documentoCabezaFamilia, String idMunicipioNacimiento, String victimaLey1448) {
        this.id = id;
        this.contratoAfil = contratoAfil;
        this.codTipoDocumento = codTipoDocumento;
        this.documento = documento;
        this.primerNombre = primerNombre;
        this.segundoNombre = segundoNombre;
        this.primerApellido = primerApellido;
        this.segundoApellido = segundoApellido;
        this.codGenero = codGenero;
        this.fecNacimiento = fecNacimiento;
        this.nomBarrio = nomBarrio;
        this.discapacitado = discapacitado;
        this.estadoCivil = estadoCivil;
        this.profesion = profesion;
        this.codZonaGeografica = codZonaGeografica;
        this.nomZonaGeografica = nomZonaGeografica;
        this.codMunicipio = codMunicipio;
        this.codGrupoPoblacional = codGrupoPoblacional;
        this.codGrupoEtnico = codGrupoEtnico;
        this.fichaSisben = fichaSisben;
        this.nucleo = nucleo;
        this.persona = persona;
        this.consecutivoBdua = consecutivoBdua;
        this.fecSisben = fecSisben;
        this.puntajeSisben = puntajeSisben;
        this.nivelSisben = nivelSisben;
        this.fecAfiliacionSgss = fecAfiliacionSgss;
        this.sector = sector;
        this.seccion = seccion;
        this.manzana = manzana;
        this.carnetizado = carnetizado;
        this.fecCarnetizado = fecCarnetizado;
        this.contratoMunicipio = contratoMunicipio;
        this.numAdicionContratoMunicipio = numAdicionContratoMunicipio;
        this.direccionAfiliado = direccionAfiliado;
        this.telefonoAfiliado = telefonoAfiliado;
        this.documentoContacto = documentoContacto;
        this.nombreContacto = nombreContacto;
        this.telefonoContacto = telefonoContacto;
        this.rhAfiliado = rhAfiliado;
        this.grupoSanguineoAfiliado = grupoSanguineoAfiliado;
        this.correoElectronico = correoElectronico;
        this.nivelEducativo = nivelEducativo;
        this.ultimoAnoAprobado = ultimoAnoAprobado;
        this.codTipoDocumentoCabezaFamilia = codTipoDocumentoCabezaFamilia;
        this.documentoCabezaFamilia = documentoCabezaFamilia;
        this.idMunicipioNacimiento = idMunicipioNacimiento;
        this.victimaLey1448 = victimaLey1448;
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

    public String getCodTipoDocumento() {
        return codTipoDocumento;
    }

    public void setCodTipoDocumento(String codTipoDocumento) {
        this.codTipoDocumento = codTipoDocumento;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return segundoNombre;
    }

    public void setSegundoNombre(String segundoNombre) {
        this.segundoNombre = segundoNombre;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public String getCodGenero() {
        return codGenero;
    }

    public void setCodGenero(String codGenero) {
        this.codGenero = codGenero;
    }

    public Date getFecNacimiento() {
        return fecNacimiento;
    }

    public void setFecNacimiento(Date fecNacimiento) {
        this.fecNacimiento = fecNacimiento;
    }

    public String getNomBarrio() {
        return nomBarrio;
    }

    public void setNomBarrio(String nomBarrio) {
        this.nomBarrio = nomBarrio;
    }

    public String getDiscapacitado() {
        return discapacitado;
    }

    public void setDiscapacitado(String discapacitado) {
        this.discapacitado = discapacitado;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }

    public Character getCodZonaGeografica() {
        return codZonaGeografica;
    }

    public void setCodZonaGeografica(Character codZonaGeografica) {
        this.codZonaGeografica = codZonaGeografica;
    }

    public String getNomZonaGeografica() {
        return nomZonaGeografica;
    }

    public void setNomZonaGeografica(String nomZonaGeografica) {
        this.nomZonaGeografica = nomZonaGeografica;
    }

    public String getCodMunicipio() {
        return codMunicipio;
    }

    public void setCodMunicipio(String codMunicipio) {
        this.codMunicipio = codMunicipio;
    }

    public String getCodGrupoPoblacional() {
        return codGrupoPoblacional;
    }

    public void setCodGrupoPoblacional(String codGrupoPoblacional) {
        this.codGrupoPoblacional = codGrupoPoblacional;
    }

    public String getCodGrupoEtnico() {
        return codGrupoEtnico;
    }

    public void setCodGrupoEtnico(String codGrupoEtnico) {
        this.codGrupoEtnico = codGrupoEtnico;
    }

    public BigInteger getFichaSisben() {
        return fichaSisben;
    }

    public void setFichaSisben(BigInteger fichaSisben) {
        this.fichaSisben = fichaSisben;
    }

    public BigInteger getNucleo() {
        return nucleo;
    }

    public void setNucleo(BigInteger nucleo) {
        this.nucleo = nucleo;
    }

    public BigInteger getPersona() {
        return persona;
    }

    public void setPersona(BigInteger persona) {
        this.persona = persona;
    }

    public BigInteger getConsecutivoBdua() {
        return consecutivoBdua;
    }

    public void setConsecutivoBdua(BigInteger consecutivoBdua) {
        this.consecutivoBdua = consecutivoBdua;
    }

    public Date getFecSisben() {
        return fecSisben;
    }

    public void setFecSisben(Date fecSisben) {
        this.fecSisben = fecSisben;
    }

    public BigDecimal getPuntajeSisben() {
        return puntajeSisben;
    }

    public void setPuntajeSisben(BigDecimal puntajeSisben) {
        this.puntajeSisben = puntajeSisben;
    }

    public String getNivelSisben() {
        return nivelSisben;
    }

    public void setNivelSisben(String nivelSisben) {
        this.nivelSisben = nivelSisben;
    }

    public Date getFecAfiliacionSgss() {
        return fecAfiliacionSgss;
    }

    public void setFecAfiliacionSgss(Date fecAfiliacionSgss) {
        this.fecAfiliacionSgss = fecAfiliacionSgss;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getSeccion() {
        return seccion;
    }

    public void setSeccion(String seccion) {
        this.seccion = seccion;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public String getCarnetizado() {
        return carnetizado;
    }

    public void setCarnetizado(String carnetizado) {
        this.carnetizado = carnetizado;
    }

    public Date getFecCarnetizado() {
        return fecCarnetizado;
    }

    public void setFecCarnetizado(Date fecCarnetizado) {
        this.fecCarnetizado = fecCarnetizado;
    }

    public String getContratoMunicipio() {
        return contratoMunicipio;
    }

    public void setContratoMunicipio(String contratoMunicipio) {
        this.contratoMunicipio = contratoMunicipio;
    }

    public Short getNumAdicionContratoMunicipio() {
        return numAdicionContratoMunicipio;
    }

    public void setNumAdicionContratoMunicipio(Short numAdicionContratoMunicipio) {
        this.numAdicionContratoMunicipio = numAdicionContratoMunicipio;
    }

    public String getDireccionAfiliado() {
        return direccionAfiliado;
    }

    public void setDireccionAfiliado(String direccionAfiliado) {
        this.direccionAfiliado = direccionAfiliado;
    }

    public String getTelefonoAfiliado() {
        return telefonoAfiliado;
    }

    public void setTelefonoAfiliado(String telefonoAfiliado) {
        this.telefonoAfiliado = telefonoAfiliado;
    }

    public String getDocumentoContacto() {
        return documentoContacto;
    }

    public void setDocumentoContacto(String documentoContacto) {
        this.documentoContacto = documentoContacto;
    }

    public String getNombreContacto() {
        return nombreContacto;
    }

    public void setNombreContacto(String nombreContacto) {
        this.nombreContacto = nombreContacto;
    }

    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    public Character getRhAfiliado() {
        return rhAfiliado;
    }

    public void setRhAfiliado(Character rhAfiliado) {
        this.rhAfiliado = rhAfiliado;
    }

    public String getGrupoSanguineoAfiliado() {
        return grupoSanguineoAfiliado;
    }

    public void setGrupoSanguineoAfiliado(String grupoSanguineoAfiliado) {
        this.grupoSanguineoAfiliado = grupoSanguineoAfiliado;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public Character getNivelEducativo() {
        return nivelEducativo;
    }

    public void setNivelEducativo(Character nivelEducativo) {
        this.nivelEducativo = nivelEducativo;
    }

    public Character getUltimoAnoAprobado() {
        return ultimoAnoAprobado;
    }

    public void setUltimoAnoAprobado(Character ultimoAnoAprobado) {
        this.ultimoAnoAprobado = ultimoAnoAprobado;
    }

    public String getCodTipoDocumentoCabezaFamilia() {
        return codTipoDocumentoCabezaFamilia;
    }

    public void setCodTipoDocumentoCabezaFamilia(String codTipoDocumentoCabezaFamilia) {
        this.codTipoDocumentoCabezaFamilia = codTipoDocumentoCabezaFamilia;
    }

    public String getDocumentoCabezaFamilia() {
        return documentoCabezaFamilia;
    }

    public void setDocumentoCabezaFamilia(String documentoCabezaFamilia) {
        this.documentoCabezaFamilia = documentoCabezaFamilia;
    }

    public MaMunicipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(MaMunicipio municipio) {
        this.municipio = municipio;
    }

    public String getVictimaLey1448() {
        return victimaLey1448;
    }

    public void setVictimaLey1448(String victimaLey1448) {
        this.victimaLey1448 = victimaLey1448;
    }

    

    
    public MaTipoDiscapacidad getTipoDiscapacidad() {
        return tipoDiscapacidad;
    }

    public void setTipoDiscapacidad(MaTipoDiscapacidad tipoDiscapacidad) {
        this.tipoDiscapacidad = tipoDiscapacidad;
    }

    public AfAfiliadoAltoCosto getAfAfiliadoAltoCosto() {
        return afAfiliadoAltoCosto;
    }

    public void setAfAfiliadoAltoCosto(AfAfiliadoAltoCosto afAfiliadoAltoCosto) {
        this.afAfiliadoAltoCosto = afAfiliadoAltoCosto;
    }

    public AfAfiliadoDatoAdicional getAfAfiliadoDatoAdicional() {
        return afAfiliadoDatoAdicional;
    }

    public void setAfAfiliadoDatoAdicional(AfAfiliadoDatoAdicional afAfiliadoDatoAdicional) {
        this.afAfiliadoDatoAdicional = afAfiliadoDatoAdicional;
    }

    public AfAfiliadoContributivo getAfAfiliadoContributivo() {
        return afAfiliadoContributivo;
    }

    public void setAfAfiliadoContributivo(AfAfiliadoContributivo afAfiliadoContributivo) {
        this.afAfiliadoContributivo = afAfiliadoContributivo;
    }

    public AfAfiliadoPortabilidad getAfAfiliadoPortabilidad() {
        return afAfiliadoPortabilidad;
    }

    public void setAfAfiliadoPortabilidad(AfAfiliadoPortabilidad afAfiliadoPortabilidad) {
        this.afAfiliadoPortabilidad = afAfiliadoPortabilidad;
    }

    public AfAfiliadoPlan getAfAfiliadoPlan() {
        return afAfiliadoPlan;
    }

    public void setAfAfiliadoPlan(AfAfiliadoPlan afAfiliadoPlan) {
        this.afAfiliadoPlan = afAfiliadoPlan;
    }


    public String getIdMunicipioNacimiento() {
        return idMunicipioNacimiento;
    }

    public void setIdMunicipioNacimiento(String idMunicipioNacimiento) {
        this.idMunicipioNacimiento = idMunicipioNacimiento;
    }

    public MaGrupoEtnico getGrupoEtnico() {
        return grupoEtnico;
    }

    public void setGrupoEtnico(MaGrupoEtnico grupoEtnico) {
        this.grupoEtnico = grupoEtnico;
    }

    public MaGrupoPoblacional getGrupoPoblacional() {
        return grupoPoblacional;
    }

    public void setGrupoPoblacional(MaGrupoPoblacional grupoPoblacional) {
        this.grupoPoblacional = grupoPoblacional;
    }

    public MaTipoDocumento getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(MaTipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    @Override
    public String toString() {
        return "AfAfiliado{" + "id=" + id + ", contratoAfil=" + contratoAfil + ", codTipoDocumento=" + codTipoDocumento + ", documento=" + documento + ", primerNombre=" + primerNombre + ", segundoNombre=" + segundoNombre + ", primerApellido=" + primerApellido + ", segundoApellido=" + segundoApellido + ", codGenero=" + codGenero + ", fecNacimiento=" + fecNacimiento + ", nomBarrio=" + nomBarrio + ", discapacitado=" + discapacitado + ", estadoCivil=" + estadoCivil + ", profesion=" + profesion + ", codZonaGeografica=" + codZonaGeografica + ", nomZonaGeografica=" + nomZonaGeografica + ", codMunicipio=" + codMunicipio + ", codGrupoPoblacional=" + codGrupoPoblacional + ", codGrupoEtnico=" + codGrupoEtnico + ", fichaSisben=" + fichaSisben + ", nucleo=" + nucleo + ", persona=" + persona + ", consecutivoBdua=" + consecutivoBdua + ", fecSisben=" + fecSisben + ", puntajeSisben=" + puntajeSisben + ", nivelSisben=" + nivelSisben + ", fecAfiliacionSgss=" + fecAfiliacionSgss + ", sector=" + sector + ", seccion=" + seccion + ", manzana=" + manzana + ", carnetizado=" + carnetizado + ", fecCarnetizado=" + fecCarnetizado + ", contratoMunicipio=" + contratoMunicipio + ", numAdicionContratoMunicipio=" + numAdicionContratoMunicipio + ", direccionAfiliado=" + direccionAfiliado + ", telefonoAfiliado=" + telefonoAfiliado + ", documentoContacto=" + documentoContacto + ", nombreContacto=" + nombreContacto + ", telefonoContacto=" + telefonoContacto + ", rhAfiliado=" + rhAfiliado + ", grupoSanguineoAfiliado=" + grupoSanguineoAfiliado + ", correoElectronico=" + correoElectronico + ", nivelEducativo=" + nivelEducativo + ", ultimoAnoAprobado=" + ultimoAnoAprobado + ", codTipoDocumentoCabezaFamilia=" + codTipoDocumentoCabezaFamilia + ", documentoCabezaFamilia=" + documentoCabezaFamilia + ", idMunicipioNacimiento=" + idMunicipioNacimiento + ", victimaLey1448=" + victimaLey1448 + '}';
    }
    
}
