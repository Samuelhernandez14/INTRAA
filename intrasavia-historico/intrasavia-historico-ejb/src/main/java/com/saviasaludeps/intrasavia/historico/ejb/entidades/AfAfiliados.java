/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "af_afiliados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfAfiliados.findAll", query = "SELECT a FROM AfAfiliados a"),
    @NamedQuery(name = "AfAfiliados.findByIdAfiliado", query = "SELECT a FROM AfAfiliados a WHERE a.idAfiliado = :idAfiliado"),
    @NamedQuery(name = "AfAfiliados.findByContratoAfil", query = "SELECT a FROM AfAfiliados a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfAfiliados.findByCodTipoDocumento", query = "SELECT a FROM AfAfiliados a WHERE a.codTipoDocumento = :codTipoDocumento"),
    @NamedQuery(name = "AfAfiliados.findByDocumento", query = "SELECT a FROM AfAfiliados a WHERE a.documento = :documento"),
    @NamedQuery(name = "AfAfiliados.findByPrimerNombre", query = "SELECT a FROM AfAfiliados a WHERE a.primerNombre = :primerNombre"),
    @NamedQuery(name = "AfAfiliados.findBySegundoNombre", query = "SELECT a FROM AfAfiliados a WHERE a.segundoNombre = :segundoNombre"),
    @NamedQuery(name = "AfAfiliados.findByPrimerApellido", query = "SELECT a FROM AfAfiliados a WHERE a.primerApellido = :primerApellido"),
    @NamedQuery(name = "AfAfiliados.findBySegundoApellido", query = "SELECT a FROM AfAfiliados a WHERE a.segundoApellido = :segundoApellido"),
    @NamedQuery(name = "AfAfiliados.findByCodGenero", query = "SELECT a FROM AfAfiliados a WHERE a.codGenero = :codGenero"),
    @NamedQuery(name = "AfAfiliados.findByFecNacimiento", query = "SELECT a FROM AfAfiliados a WHERE a.fecNacimiento = :fecNacimiento"),
    @NamedQuery(name = "AfAfiliados.findByNomBarrio", query = "SELECT a FROM AfAfiliados a WHERE a.nomBarrio = :nomBarrio"),
    @NamedQuery(name = "AfAfiliados.findByDiscapacitado", query = "SELECT a FROM AfAfiliados a WHERE a.discapacitado = :discapacitado"),
    @NamedQuery(name = "AfAfiliados.findByEstadoCivil", query = "SELECT a FROM AfAfiliados a WHERE a.estadoCivil = :estadoCivil"),
    @NamedQuery(name = "AfAfiliados.findByProfesion", query = "SELECT a FROM AfAfiliados a WHERE a.profesion = :profesion"),
    @NamedQuery(name = "AfAfiliados.findByCodZonaGeografica", query = "SELECT a FROM AfAfiliados a WHERE a.codZonaGeografica = :codZonaGeografica"),
    @NamedQuery(name = "AfAfiliados.findByNomZonaGeografica", query = "SELECT a FROM AfAfiliados a WHERE a.nomZonaGeografica = :nomZonaGeografica"),
    @NamedQuery(name = "AfAfiliados.findByCodMunicipio", query = "SELECT a FROM AfAfiliados a WHERE a.codMunicipio = :codMunicipio"),
    @NamedQuery(name = "AfAfiliados.findByCodGrupoPoblacional", query = "SELECT a FROM AfAfiliados a WHERE a.codGrupoPoblacional = :codGrupoPoblacional"),
    @NamedQuery(name = "AfAfiliados.findByCodGrupoEtnico", query = "SELECT a FROM AfAfiliados a WHERE a.codGrupoEtnico = :codGrupoEtnico"),
    @NamedQuery(name = "AfAfiliados.findByFichaSisben", query = "SELECT a FROM AfAfiliados a WHERE a.fichaSisben = :fichaSisben"),
    @NamedQuery(name = "AfAfiliados.findByNucleo", query = "SELECT a FROM AfAfiliados a WHERE a.nucleo = :nucleo"),
    @NamedQuery(name = "AfAfiliados.findByPersona", query = "SELECT a FROM AfAfiliados a WHERE a.persona = :persona"),
    @NamedQuery(name = "AfAfiliados.findByConsecutivoBdua", query = "SELECT a FROM AfAfiliados a WHERE a.consecutivoBdua = :consecutivoBdua"),
    @NamedQuery(name = "AfAfiliados.findByFecSisben", query = "SELECT a FROM AfAfiliados a WHERE a.fecSisben = :fecSisben"),
    @NamedQuery(name = "AfAfiliados.findByPuntajeSisben", query = "SELECT a FROM AfAfiliados a WHERE a.puntajeSisben = :puntajeSisben"),
    @NamedQuery(name = "AfAfiliados.findByNivelSisben", query = "SELECT a FROM AfAfiliados a WHERE a.nivelSisben = :nivelSisben"),
    @NamedQuery(name = "AfAfiliados.findByFecAfiliacionSgss", query = "SELECT a FROM AfAfiliados a WHERE a.fecAfiliacionSgss = :fecAfiliacionSgss"),
    @NamedQuery(name = "AfAfiliados.findBySector", query = "SELECT a FROM AfAfiliados a WHERE a.sector = :sector"),
    @NamedQuery(name = "AfAfiliados.findBySeccion", query = "SELECT a FROM AfAfiliados a WHERE a.seccion = :seccion"),
    @NamedQuery(name = "AfAfiliados.findByManzana", query = "SELECT a FROM AfAfiliados a WHERE a.manzana = :manzana"),
    @NamedQuery(name = "AfAfiliados.findByCarnetizado", query = "SELECT a FROM AfAfiliados a WHERE a.carnetizado = :carnetizado"),
    @NamedQuery(name = "AfAfiliados.findByFecCarnetizado", query = "SELECT a FROM AfAfiliados a WHERE a.fecCarnetizado = :fecCarnetizado"),
    @NamedQuery(name = "AfAfiliados.findByContratoMunicipio", query = "SELECT a FROM AfAfiliados a WHERE a.contratoMunicipio = :contratoMunicipio"),
    @NamedQuery(name = "AfAfiliados.findByNumAdicionContratoMunicipio", query = "SELECT a FROM AfAfiliados a WHERE a.numAdicionContratoMunicipio = :numAdicionContratoMunicipio"),
    @NamedQuery(name = "AfAfiliados.findByDireccionAfiliado", query = "SELECT a FROM AfAfiliados a WHERE a.direccionAfiliado = :direccionAfiliado"),
    @NamedQuery(name = "AfAfiliados.findByTelefonoAfiliado", query = "SELECT a FROM AfAfiliados a WHERE a.telefonoAfiliado = :telefonoAfiliado"),
    @NamedQuery(name = "AfAfiliados.findByDocumentoContacto", query = "SELECT a FROM AfAfiliados a WHERE a.documentoContacto = :documentoContacto"),
    @NamedQuery(name = "AfAfiliados.findByNombreContacto", query = "SELECT a FROM AfAfiliados a WHERE a.nombreContacto = :nombreContacto"),
    @NamedQuery(name = "AfAfiliados.findByTelefonoContacto", query = "SELECT a FROM AfAfiliados a WHERE a.telefonoContacto = :telefonoContacto"),
    @NamedQuery(name = "AfAfiliados.findByRhAfiliado", query = "SELECT a FROM AfAfiliados a WHERE a.rhAfiliado = :rhAfiliado"),
    @NamedQuery(name = "AfAfiliados.findByGrupoSanguineoAfiliado", query = "SELECT a FROM AfAfiliados a WHERE a.grupoSanguineoAfiliado = :grupoSanguineoAfiliado"),
    @NamedQuery(name = "AfAfiliados.findByCorreoElectronico", query = "SELECT a FROM AfAfiliados a WHERE a.correoElectronico = :correoElectronico"),
    @NamedQuery(name = "AfAfiliados.findByNivelEducativo", query = "SELECT a FROM AfAfiliados a WHERE a.nivelEducativo = :nivelEducativo"),
    @NamedQuery(name = "AfAfiliados.findByUltimoAnoAprobado", query = "SELECT a FROM AfAfiliados a WHERE a.ultimoAnoAprobado = :ultimoAnoAprobado"),
    @NamedQuery(name = "AfAfiliados.findByCodTipoDocumentoCabezaFamilia", query = "SELECT a FROM AfAfiliados a WHERE a.codTipoDocumentoCabezaFamilia = :codTipoDocumentoCabezaFamilia"),
    @NamedQuery(name = "AfAfiliados.findByDocumentoCabezaFamilia", query = "SELECT a FROM AfAfiliados a WHERE a.documentoCabezaFamilia = :documentoCabezaFamilia"),
    @NamedQuery(name = "AfAfiliados.findByIdMunicipioNacimiento", query = "SELECT a FROM AfAfiliados a WHERE a.idMunicipioNacimiento = :idMunicipioNacimiento"),
    @NamedQuery(name = "AfAfiliados.findByVictimaLey1448", query = "SELECT a FROM AfAfiliados a WHERE a.victimaLey1448 = :victimaLey1448")})
public class AfAfiliados implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_afiliado")
    private Integer idAfiliado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "cod_tipo_documento")
    private String codTipoDocumento;
    @Size(max = 20)
    @Column(name = "documento")
    private String documento;
    @Size(max = 50)
    @Column(name = "primer_nombre")
    private String primerNombre;
    @Size(max = 50)
    @Column(name = "segundo_nombre")
    private String segundoNombre;
    @Size(max = 50)
    @Column(name = "primer_apellido")
    private String primerApellido;
    @Size(max = 50)
    @Column(name = "segundo_apellido")
    private String segundoApellido;
    @Size(max = 1)
    @Column(name = "cod_genero")
    private String codGenero;
    @Column(name = "fec_nacimiento")
    @Temporal(TemporalType.DATE)
    private Date fecNacimiento;
    @Size(max = 50)
    @Column(name = "nom_barrio")
    private String nomBarrio;
    @Size(max = 2)
    @Column(name = "discapacitado")
    private String discapacitado;
    @Size(max = 50)
    @Column(name = "estado_civil")
    private String estadoCivil;
    @Size(max = 50)
    @Column(name = "profesion")
    private String profesion;
    @Column(name = "cod_zona_geografica")
    private Character codZonaGeografica;
    @Size(max = 20)
    @Column(name = "nom_zona_geografica")
    private String nomZonaGeografica;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "cod_municipio")
    private String codMunicipio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "cod_grupo_poblacional")
    private String codGrupoPoblacional;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "cod_grupo_etnico")
    private String codGrupoEtnico;
    @Column(name = "ficha_sisben")
    private BigInteger fichaSisben;
    @Column(name = "nucleo")
    private BigInteger nucleo;
    @Column(name = "persona")
    private BigInteger persona;
    @Column(name = "consecutivo_bdua")
    private BigInteger consecutivoBdua;
    @Column(name = "fec_sisben")
    @Temporal(TemporalType.DATE)
    private Date fecSisben;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "puntaje_sisben")
    private BigDecimal puntajeSisben;
    @Size(max = 1)
    @Column(name = "nivel_sisben")
    private String nivelSisben;
    @Column(name = "fec_afiliacion_sgss")
    @Temporal(TemporalType.DATE)
    private Date fecAfiliacionSgss;
    @Size(max = 5)
    @Column(name = "sector")
    private String sector;
    @Size(max = 5)
    @Column(name = "seccion")
    private String seccion;
    @Size(max = 5)
    @Column(name = "manzana")
    private String manzana;
    @Size(max = 2)
    @Column(name = "carnetizado")
    private String carnetizado;
    @Column(name = "fec_carnetizado")
    @Temporal(TemporalType.DATE)
    private Date fecCarnetizado;
    @Size(max = 20)
    @Column(name = "contrato_municipio")
    private String contratoMunicipio;
    @Column(name = "num_adicion_contrato_municipio")
    private Short numAdicionContratoMunicipio;
    @Size(max = 200)
    @Column(name = "direccion_afiliado")
    private String direccionAfiliado;
    @Size(max = 50)
    @Column(name = "telefono_afiliado")
    private String telefonoAfiliado;
    @Size(max = 20)
    @Column(name = "documento_contacto")
    private String documentoContacto;
    @Size(max = 50)
    @Column(name = "nombre_contacto")
    private String nombreContacto;
    @Size(max = 20)
    @Column(name = "telefono_contacto")
    private String telefonoContacto;
    @Column(name = "rh_afiliado")
    private Character rhAfiliado;
    @Size(max = 2)
    @Column(name = "grupo_sanguineo_afiliado")
    private String grupoSanguineoAfiliado;
    @Size(max = 50)
    @Column(name = "correo_electronico")
    private String correoElectronico;
    @Column(name = "nivel_educativo")
    private Character nivelEducativo;
    @Column(name = "ultimo_ano_aprobado")
    private Character ultimoAnoAprobado;
    @Size(max = 3)
    @Column(name = "cod_tipo_documento_cabeza_familia")
    private String codTipoDocumentoCabezaFamilia;
    @Size(max = 20)
    @Column(name = "documento_cabeza_familia")
    private String documentoCabezaFamilia;
    @Size(max = 5)
    @Column(name = "id_municipio_nacimiento")
    private String idMunicipioNacimiento;
    @Size(max = 2)
    @Column(name = "victima_ley1448")
    private String victimaLey1448;
    @OneToMany(mappedBy = "idAfiliado", fetch = FetchType.LAZY)
    private List<AfAfiliadosAltoCosto> afAfiliadosAltoCostoList;
    @OneToMany(mappedBy = "idAfiliado", fetch = FetchType.LAZY)
    private List<PqeCasos> pqeCasosList;
    @OneToMany(mappedBy = "idAfiliado", fetch = FetchType.LAZY)
    private List<AcAuditorias> acAuditoriasList;
    @OneToMany(mappedBy = "idAfiliado", fetch = FetchType.LAZY)
    private List<CrContactosFallidos> crContactosFallidosList;
    @OneToMany(mappedBy = "idAfiliado", fetch = FetchType.LAZY)
    private List<AfAfiliadosNovedades> afAfiliadosNovedadesList;
    @OneToMany(mappedBy = "idAfiliado", fetch = FetchType.LAZY)
    private List<CtCtcMedicamentos> ctCtcMedicamentosList;
    @OneToMany(mappedBy = "idAfiliado", fetch = FetchType.LAZY)
    private List<AfAfiliadosContributivo> afAfiliadosContributivoList;
    @OneToMany(mappedBy = "idAfiliado", fetch = FetchType.LAZY)
    private List<AfAfiliadosPortabilidad> afAfiliadosPortabilidadList;
    @OneToMany(mappedBy = "idAfiliado", fetch = FetchType.LAZY)
    private List<AfAfiliadosPlan> afAfiliadosPlanList;
    @OneToMany(mappedBy = "idAfiliado", fetch = FetchType.LAZY)
    private List<GrCargasArchivos4505Detalles> grCargasArchivos4505DetallesList;
    @OneToMany(mappedBy = "idAfiliado", fetch = FetchType.LAZY)
    private List<CrContactos> crContactosList;
    @JoinColumn(name = "id_cod_municipio", referencedColumnName = "id_municipio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaMunicipios idCodMunicipio;
    @JoinColumn(name = "id_grupo_etnico", referencedColumnName = "id_grupo_etnico")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaGruposEtnicos idGrupoEtnico;
    @JoinColumn(name = "id_tipo_documento", referencedColumnName = "id_tipo_documento")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaTiposDocumentos idTipoDocumento;
    @JoinColumn(name = "id_grupo_poblacional", referencedColumnName = "id_grupo_poblacional")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaGruposPoblacionales idGrupoPoblacional;
    @JoinColumn(name = "id_tipo_discapacidad", referencedColumnName = "id_tipo_discapacidad")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaTiposDiscapacidades idTipoDiscapacidad;
    @OneToMany(mappedBy = "idAfiliado", fetch = FetchType.LAZY)
    private List<CmRespuestasGlosasDetalles> cmRespuestasGlosasDetallesList;
    @OneToMany(mappedBy = "idAfiliado", fetch = FetchType.LAZY)
    private List<AuAnexo3> auAnexo3List;
    @OneToMany(mappedBy = "idAfiliado", fetch = FetchType.LAZY)
    private List<AfAfiliadosAnexos> afAfiliadosAnexosList;
    @OneToMany(mappedBy = "idAfiliado", fetch = FetchType.LAZY)
    private List<AuAnexo4> auAnexo4List;
    @OneToMany(mappedBy = "idAfiliado", fetch = FetchType.LAZY)
    private List<AfAfiliadosDatosAdicionales> afAfiliadosDatosAdicionalesList;
    @OneToMany(mappedBy = "idAfiliado", fetch = FetchType.LAZY)
    private List<CtCtcProcedimientos> ctCtcProcedimientosList;

    public AfAfiliados() {
    }

    public AfAfiliados(Integer idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public AfAfiliados(Integer idAfiliado, String contratoAfil, String codTipoDocumento, String codMunicipio, String codGrupoPoblacional, String codGrupoEtnico) {
        this.idAfiliado = idAfiliado;
        this.contratoAfil = contratoAfil;
        this.codTipoDocumento = codTipoDocumento;
        this.codMunicipio = codMunicipio;
        this.codGrupoPoblacional = codGrupoPoblacional;
        this.codGrupoEtnico = codGrupoEtnico;
    }

    public Integer getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(Integer idAfiliado) {
        this.idAfiliado = idAfiliado;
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

    public String getIdMunicipioNacimiento() {
        return idMunicipioNacimiento;
    }

    public void setIdMunicipioNacimiento(String idMunicipioNacimiento) {
        this.idMunicipioNacimiento = idMunicipioNacimiento;
    }

    public String getVictimaLey1448() {
        return victimaLey1448;
    }

    public void setVictimaLey1448(String victimaLey1448) {
        this.victimaLey1448 = victimaLey1448;
    }

    @XmlTransient
    public List<AfAfiliadosAltoCosto> getAfAfiliadosAltoCostoList() {
        return afAfiliadosAltoCostoList;
    }

    public void setAfAfiliadosAltoCostoList(List<AfAfiliadosAltoCosto> afAfiliadosAltoCostoList) {
        this.afAfiliadosAltoCostoList = afAfiliadosAltoCostoList;
    }

    @XmlTransient
    public List<PqeCasos> getPqeCasosList() {
        return pqeCasosList;
    }

    public void setPqeCasosList(List<PqeCasos> pqeCasosList) {
        this.pqeCasosList = pqeCasosList;
    }

    @XmlTransient
    public List<AcAuditorias> getAcAuditoriasList() {
        return acAuditoriasList;
    }

    public void setAcAuditoriasList(List<AcAuditorias> acAuditoriasList) {
        this.acAuditoriasList = acAuditoriasList;
    }

    @XmlTransient
    public List<CrContactosFallidos> getCrContactosFallidosList() {
        return crContactosFallidosList;
    }

    public void setCrContactosFallidosList(List<CrContactosFallidos> crContactosFallidosList) {
        this.crContactosFallidosList = crContactosFallidosList;
    }

    @XmlTransient
    public List<AfAfiliadosNovedades> getAfAfiliadosNovedadesList() {
        return afAfiliadosNovedadesList;
    }

    public void setAfAfiliadosNovedadesList(List<AfAfiliadosNovedades> afAfiliadosNovedadesList) {
        this.afAfiliadosNovedadesList = afAfiliadosNovedadesList;
    }

    @XmlTransient
    public List<CtCtcMedicamentos> getCtCtcMedicamentosList() {
        return ctCtcMedicamentosList;
    }

    public void setCtCtcMedicamentosList(List<CtCtcMedicamentos> ctCtcMedicamentosList) {
        this.ctCtcMedicamentosList = ctCtcMedicamentosList;
    }

    @XmlTransient
    public List<AfAfiliadosContributivo> getAfAfiliadosContributivoList() {
        return afAfiliadosContributivoList;
    }

    public void setAfAfiliadosContributivoList(List<AfAfiliadosContributivo> afAfiliadosContributivoList) {
        this.afAfiliadosContributivoList = afAfiliadosContributivoList;
    }

    @XmlTransient
    public List<AfAfiliadosPortabilidad> getAfAfiliadosPortabilidadList() {
        return afAfiliadosPortabilidadList;
    }

    public void setAfAfiliadosPortabilidadList(List<AfAfiliadosPortabilidad> afAfiliadosPortabilidadList) {
        this.afAfiliadosPortabilidadList = afAfiliadosPortabilidadList;
    }

    @XmlTransient
    public List<AfAfiliadosPlan> getAfAfiliadosPlanList() {
        return afAfiliadosPlanList;
    }

    public void setAfAfiliadosPlanList(List<AfAfiliadosPlan> afAfiliadosPlanList) {
        this.afAfiliadosPlanList = afAfiliadosPlanList;
    }

    @XmlTransient
    public List<GrCargasArchivos4505Detalles> getGrCargasArchivos4505DetallesList() {
        return grCargasArchivos4505DetallesList;
    }

    public void setGrCargasArchivos4505DetallesList(List<GrCargasArchivos4505Detalles> grCargasArchivos4505DetallesList) {
        this.grCargasArchivos4505DetallesList = grCargasArchivos4505DetallesList;
    }

    @XmlTransient
    public List<CrContactos> getCrContactosList() {
        return crContactosList;
    }

    public void setCrContactosList(List<CrContactos> crContactosList) {
        this.crContactosList = crContactosList;
    }

    public MaMunicipios getIdCodMunicipio() {
        return idCodMunicipio;
    }

    public void setIdCodMunicipio(MaMunicipios idCodMunicipio) {
        this.idCodMunicipio = idCodMunicipio;
    }

    public MaGruposEtnicos getIdGrupoEtnico() {
        return idGrupoEtnico;
    }

    public void setIdGrupoEtnico(MaGruposEtnicos idGrupoEtnico) {
        this.idGrupoEtnico = idGrupoEtnico;
    }

    public MaTiposDocumentos getIdTipoDocumento() {
        return idTipoDocumento;
    }

    public void setIdTipoDocumento(MaTiposDocumentos idTipoDocumento) {
        this.idTipoDocumento = idTipoDocumento;
    }

    public MaGruposPoblacionales getIdGrupoPoblacional() {
        return idGrupoPoblacional;
    }

    public void setIdGrupoPoblacional(MaGruposPoblacionales idGrupoPoblacional) {
        this.idGrupoPoblacional = idGrupoPoblacional;
    }

    public MaTiposDiscapacidades getIdTipoDiscapacidad() {
        return idTipoDiscapacidad;
    }

    public void setIdTipoDiscapacidad(MaTiposDiscapacidades idTipoDiscapacidad) {
        this.idTipoDiscapacidad = idTipoDiscapacidad;
    }

    @XmlTransient
    public List<CmRespuestasGlosasDetalles> getCmRespuestasGlosasDetallesList() {
        return cmRespuestasGlosasDetallesList;
    }

    public void setCmRespuestasGlosasDetallesList(List<CmRespuestasGlosasDetalles> cmRespuestasGlosasDetallesList) {
        this.cmRespuestasGlosasDetallesList = cmRespuestasGlosasDetallesList;
    }

    @XmlTransient
    public List<AuAnexo3> getAuAnexo3List() {
        return auAnexo3List;
    }

    public void setAuAnexo3List(List<AuAnexo3> auAnexo3List) {
        this.auAnexo3List = auAnexo3List;
    }

    @XmlTransient
    public List<AfAfiliadosAnexos> getAfAfiliadosAnexosList() {
        return afAfiliadosAnexosList;
    }

    public void setAfAfiliadosAnexosList(List<AfAfiliadosAnexos> afAfiliadosAnexosList) {
        this.afAfiliadosAnexosList = afAfiliadosAnexosList;
    }

    @XmlTransient
    public List<AuAnexo4> getAuAnexo4List() {
        return auAnexo4List;
    }

    public void setAuAnexo4List(List<AuAnexo4> auAnexo4List) {
        this.auAnexo4List = auAnexo4List;
    }

    @XmlTransient
    public List<AfAfiliadosDatosAdicionales> getAfAfiliadosDatosAdicionalesList() {
        return afAfiliadosDatosAdicionalesList;
    }

    public void setAfAfiliadosDatosAdicionalesList(List<AfAfiliadosDatosAdicionales> afAfiliadosDatosAdicionalesList) {
        this.afAfiliadosDatosAdicionalesList = afAfiliadosDatosAdicionalesList;
    }

    @XmlTransient
    public List<CtCtcProcedimientos> getCtCtcProcedimientosList() {
        return ctCtcProcedimientosList;
    }

    public void setCtCtcProcedimientosList(List<CtCtcProcedimientos> ctCtcProcedimientosList) {
        this.ctCtcProcedimientosList = ctCtcProcedimientosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAfiliado != null ? idAfiliado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfAfiliados)) {
            return false;
        }
        AfAfiliados other = (AfAfiliados) object;
        if ((this.idAfiliado == null && other.idAfiliado != null) || (this.idAfiliado != null && !this.idAfiliado.equals(other.idAfiliado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliados[ idAfiliado=" + idAfiliado + " ]";
    }
    
}
