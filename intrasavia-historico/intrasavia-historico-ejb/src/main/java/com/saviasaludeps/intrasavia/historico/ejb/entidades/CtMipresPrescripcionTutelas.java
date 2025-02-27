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
@Table(name = "ct_mipres_prescripcion_tutelas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findAll", query = "SELECT c FROM CtMipresPrescripcionTutelas c"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByIdMipresPrescripcionTutela", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.idMipresPrescripcionTutela = :idMipresPrescripcionTutela"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByNumTutela", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.numTutela = :numTutela"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByFechaTutela", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.fechaTutela = :fechaTutela"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByHoraTutela", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.horaTutela = :horaTutela"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByCodEps", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.codEps = :codEps"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByCodTipoDocumentoEps", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.codTipoDocumentoEps = :codTipoDocumentoEps"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByNitEps", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.nitEps = :nitEps"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByCodTipoDocumentoProfesional", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.codTipoDocumentoProfesional = :codTipoDocumentoProfesional"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByDocumentoProfesional", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.documentoProfesional = :documentoProfesional"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByPrimerNombreProfesional", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.primerNombreProfesional = :primerNombreProfesional"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findBySegundoNombreProfesional", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.segundoNombreProfesional = :segundoNombreProfesional"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByPrimerApellidoProfesional", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.primerApellidoProfesional = :primerApellidoProfesional"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findBySegundoApellidoProfesional", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.segundoApellidoProfesional = :segundoApellidoProfesional"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByRegistroProfesional", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.registroProfesional = :registroProfesional"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByCodTipoDocumentoPaciente", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.codTipoDocumentoPaciente = :codTipoDocumentoPaciente"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByDocumentoPaciente", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.documentoPaciente = :documentoPaciente"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByPrimerNombrePaciente", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.primerNombrePaciente = :primerNombrePaciente"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findBySegundoNombrePaciente", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.segundoNombrePaciente = :segundoNombrePaciente"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByPrimerApellidoPaciente", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.primerApellidoPaciente = :primerApellidoPaciente"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findBySegundoApellidoPaciente", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.segundoApellidoPaciente = :segundoApellidoPaciente"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByNumeroFallo", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.numeroFallo = :numeroFallo"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByFecFalloTutela", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.fecFalloTutela = :fecFalloTutela"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByFecPrimeraInstancia", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.fecPrimeraInstancia = :fecPrimeraInstancia"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByFecSegundaInstancia", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.fecSegundaInstancia = :fecSegundaInstancia"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByFecCorte", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.fecCorte = :fecCorte"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByFecDesacato", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.fecDesacato = :fecDesacato"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByTieneEnfermedadHuerfana", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.tieneEnfermedadHuerfana = :tieneEnfermedadHuerfana"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByEnfermedadHuerfana", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.enfermedadHuerfana = :enfermedadHuerfana"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByCodDiagnosticoPrincipal", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.codDiagnosticoPrincipal = :codDiagnosticoPrincipal"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByCodDiagnosticoRelacionado", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.codDiagnosticoRelacionado = :codDiagnosticoRelacionado"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByCodDiagnosticoRelacionado2", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.codDiagnosticoRelacionado2 = :codDiagnosticoRelacionado2"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByAclaracionFalloTutela", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.aclaracionFalloTutela = :aclaracionFalloTutela"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByCodDiagnostico", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.codDiagnostico = :codDiagnostico"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByCoddiagnosticoMotS2", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.coddiagnosticoMotS2 = :coddiagnosticoMotS2"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByCoddiagnosticoMotS3", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.coddiagnosticoMotS3 = :coddiagnosticoMotS3"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByJustificacionMedica", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.justificacionMedica = :justificacionMedica"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByCriterioDef1CC", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.criterioDef1CC = :criterioDef1CC"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByCriterioDef2CC", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.criterioDef2CC = :criterioDef2CC"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByCriterioDef3CC", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.criterioDef3CC = :criterioDef3CC"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByCriterioDef4CC", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.criterioDef4CC = :criterioDef4CC"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByCodTipoDocumentoMadre", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.codTipoDocumentoMadre = :codTipoDocumentoMadre"),
    @NamedQuery(name = "CtMipresPrescripcionTutelas.findByDocumentoMadre", query = "SELECT c FROM CtMipresPrescripcionTutelas c WHERE c.documentoMadre = :documentoMadre")})
public class CtMipresPrescripcionTutelas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_mipres_prescripcion_tutela")
    private Integer idMipresPrescripcionTutela;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "num_tutela")
    private String numTutela;
    @Column(name = "fecha_tutela")
    @Temporal(TemporalType.DATE)
    private Date fechaTutela;
    @Column(name = "hora_tutela")
    @Temporal(TemporalType.TIME)
    private Date horaTutela;
    @Size(max = 20)
    @Column(name = "cod_eps")
    private String codEps;
    @Size(max = 2)
    @Column(name = "cod_tipo_documento_eps")
    private String codTipoDocumentoEps;
    @Size(max = 20)
    @Column(name = "nit_eps")
    private String nitEps;
    @Size(max = 2)
    @Column(name = "cod_tipo_documento_profesional")
    private String codTipoDocumentoProfesional;
    @Size(max = 20)
    @Column(name = "documento_profesional")
    private String documentoProfesional;
    @Size(max = 60)
    @Column(name = "primer_nombre_profesional")
    private String primerNombreProfesional;
    @Size(max = 60)
    @Column(name = "segundo_nombre_profesional")
    private String segundoNombreProfesional;
    @Size(max = 60)
    @Column(name = "primer_apellido_profesional")
    private String primerApellidoProfesional;
    @Size(max = 60)
    @Column(name = "segundo_apellido_profesional")
    private String segundoApellidoProfesional;
    @Size(max = 20)
    @Column(name = "registro_profesional")
    private String registroProfesional;
    @Size(max = 2)
    @Column(name = "cod_tipo_documento_paciente")
    private String codTipoDocumentoPaciente;
    @Size(max = 20)
    @Column(name = "documento_paciente")
    private String documentoPaciente;
    @Size(max = 60)
    @Column(name = "primer_nombre_paciente")
    private String primerNombrePaciente;
    @Size(max = 60)
    @Column(name = "segundo_nombre_paciente")
    private String segundoNombrePaciente;
    @Size(max = 60)
    @Column(name = "primer_apellido_paciente")
    private String primerApellidoPaciente;
    @Size(max = 60)
    @Column(name = "segundo_apellido_paciente")
    private String segundoApellidoPaciente;
    @Size(max = 50)
    @Column(name = "numero_fallo")
    private String numeroFallo;
    @Column(name = "fec_fallo_tutela")
    @Temporal(TemporalType.DATE)
    private Date fecFalloTutela;
    @Column(name = "fec_primera_instancia")
    @Temporal(TemporalType.DATE)
    private Date fecPrimeraInstancia;
    @Column(name = "fec_segunda_instancia")
    @Temporal(TemporalType.DATE)
    private Date fecSegundaInstancia;
    @Column(name = "fec_corte")
    @Temporal(TemporalType.DATE)
    private Date fecCorte;
    @Column(name = "fec_desacato")
    @Temporal(TemporalType.DATE)
    private Date fecDesacato;
    @Size(max = 2)
    @Column(name = "tiene_enfermedad_huerfana")
    private String tieneEnfermedadHuerfana;
    @Size(max = 100)
    @Column(name = "enfermedad_huerfana")
    private String enfermedadHuerfana;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_principal")
    private String codDiagnosticoPrincipal;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_relacionado")
    private String codDiagnosticoRelacionado;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_relacionado2")
    private String codDiagnosticoRelacionado2;
    @Size(max = 200)
    @Column(name = "aclaracion_fallo_tutela")
    private String aclaracionFalloTutela;
    @Size(max = 10)
    @Column(name = "cod_diagnostico")
    private String codDiagnostico;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_MotS2")
    private String coddiagnosticoMotS2;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_MotS3")
    private String coddiagnosticoMotS3;
    @Size(max = 2000)
    @Column(name = "justificacion_medica")
    private String justificacionMedica;
    @Size(max = 1)
    @Column(name = "Criterio_Def1CC")
    private String criterioDef1CC;
    @Size(max = 1)
    @Column(name = "Criterio_Def2CC")
    private String criterioDef2CC;
    @Size(max = 1)
    @Column(name = "Criterio_Def3CC")
    private String criterioDef3CC;
    @Size(max = 1)
    @Column(name = "Criterio_Def4CC")
    private String criterioDef4CC;
    @Size(max = 2)
    @Column(name = "cod_tipo_documento_madre")
    private String codTipoDocumentoMadre;
    @Size(max = 20)
    @Column(name = "documento_madre")
    private String documentoMadre;
    @JoinColumn(name = "id_diagnostico_MotS3", referencedColumnName = "id_diagnostico")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaDiagnosticos iddiagnosticoMotS3;
    @JoinColumn(name = "id_diagnostico", referencedColumnName = "id_diagnostico")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaDiagnosticos idDiagnostico;
    @JoinColumn(name = "id_diagnostico2", referencedColumnName = "id_diagnostico")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaDiagnosticos idDiagnostico2;
    @JoinColumn(name = "id_diagnostico_MotS2", referencedColumnName = "id_diagnostico")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaDiagnosticos iddiagnosticoMotS2;
    @JoinColumn(name = "id_diagnostico1", referencedColumnName = "id_diagnostico")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaDiagnosticos idDiagnostico1;
    @JoinColumn(name = "id_diagnostico_Mot", referencedColumnName = "id_diagnostico")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaDiagnosticos iddiagnosticoMot;

    public CtMipresPrescripcionTutelas() {
    }

    public CtMipresPrescripcionTutelas(Integer idMipresPrescripcionTutela) {
        this.idMipresPrescripcionTutela = idMipresPrescripcionTutela;
    }

    public CtMipresPrescripcionTutelas(Integer idMipresPrescripcionTutela, String numTutela) {
        this.idMipresPrescripcionTutela = idMipresPrescripcionTutela;
        this.numTutela = numTutela;
    }

    public Integer getIdMipresPrescripcionTutela() {
        return idMipresPrescripcionTutela;
    }

    public void setIdMipresPrescripcionTutela(Integer idMipresPrescripcionTutela) {
        this.idMipresPrescripcionTutela = idMipresPrescripcionTutela;
    }

    public String getNumTutela() {
        return numTutela;
    }

    public void setNumTutela(String numTutela) {
        this.numTutela = numTutela;
    }

    public Date getFechaTutela() {
        return fechaTutela;
    }

    public void setFechaTutela(Date fechaTutela) {
        this.fechaTutela = fechaTutela;
    }

    public Date getHoraTutela() {
        return horaTutela;
    }

    public void setHoraTutela(Date horaTutela) {
        this.horaTutela = horaTutela;
    }

    public String getCodEps() {
        return codEps;
    }

    public void setCodEps(String codEps) {
        this.codEps = codEps;
    }

    public String getCodTipoDocumentoEps() {
        return codTipoDocumentoEps;
    }

    public void setCodTipoDocumentoEps(String codTipoDocumentoEps) {
        this.codTipoDocumentoEps = codTipoDocumentoEps;
    }

    public String getNitEps() {
        return nitEps;
    }

    public void setNitEps(String nitEps) {
        this.nitEps = nitEps;
    }

    public String getCodTipoDocumentoProfesional() {
        return codTipoDocumentoProfesional;
    }

    public void setCodTipoDocumentoProfesional(String codTipoDocumentoProfesional) {
        this.codTipoDocumentoProfesional = codTipoDocumentoProfesional;
    }

    public String getDocumentoProfesional() {
        return documentoProfesional;
    }

    public void setDocumentoProfesional(String documentoProfesional) {
        this.documentoProfesional = documentoProfesional;
    }

    public String getPrimerNombreProfesional() {
        return primerNombreProfesional;
    }

    public void setPrimerNombreProfesional(String primerNombreProfesional) {
        this.primerNombreProfesional = primerNombreProfesional;
    }

    public String getSegundoNombreProfesional() {
        return segundoNombreProfesional;
    }

    public void setSegundoNombreProfesional(String segundoNombreProfesional) {
        this.segundoNombreProfesional = segundoNombreProfesional;
    }

    public String getPrimerApellidoProfesional() {
        return primerApellidoProfesional;
    }

    public void setPrimerApellidoProfesional(String primerApellidoProfesional) {
        this.primerApellidoProfesional = primerApellidoProfesional;
    }

    public String getSegundoApellidoProfesional() {
        return segundoApellidoProfesional;
    }

    public void setSegundoApellidoProfesional(String segundoApellidoProfesional) {
        this.segundoApellidoProfesional = segundoApellidoProfesional;
    }

    public String getRegistroProfesional() {
        return registroProfesional;
    }

    public void setRegistroProfesional(String registroProfesional) {
        this.registroProfesional = registroProfesional;
    }

    public String getCodTipoDocumentoPaciente() {
        return codTipoDocumentoPaciente;
    }

    public void setCodTipoDocumentoPaciente(String codTipoDocumentoPaciente) {
        this.codTipoDocumentoPaciente = codTipoDocumentoPaciente;
    }

    public String getDocumentoPaciente() {
        return documentoPaciente;
    }

    public void setDocumentoPaciente(String documentoPaciente) {
        this.documentoPaciente = documentoPaciente;
    }

    public String getPrimerNombrePaciente() {
        return primerNombrePaciente;
    }

    public void setPrimerNombrePaciente(String primerNombrePaciente) {
        this.primerNombrePaciente = primerNombrePaciente;
    }

    public String getSegundoNombrePaciente() {
        return segundoNombrePaciente;
    }

    public void setSegundoNombrePaciente(String segundoNombrePaciente) {
        this.segundoNombrePaciente = segundoNombrePaciente;
    }

    public String getPrimerApellidoPaciente() {
        return primerApellidoPaciente;
    }

    public void setPrimerApellidoPaciente(String primerApellidoPaciente) {
        this.primerApellidoPaciente = primerApellidoPaciente;
    }

    public String getSegundoApellidoPaciente() {
        return segundoApellidoPaciente;
    }

    public void setSegundoApellidoPaciente(String segundoApellidoPaciente) {
        this.segundoApellidoPaciente = segundoApellidoPaciente;
    }

    public String getNumeroFallo() {
        return numeroFallo;
    }

    public void setNumeroFallo(String numeroFallo) {
        this.numeroFallo = numeroFallo;
    }

    public Date getFecFalloTutela() {
        return fecFalloTutela;
    }

    public void setFecFalloTutela(Date fecFalloTutela) {
        this.fecFalloTutela = fecFalloTutela;
    }

    public Date getFecPrimeraInstancia() {
        return fecPrimeraInstancia;
    }

    public void setFecPrimeraInstancia(Date fecPrimeraInstancia) {
        this.fecPrimeraInstancia = fecPrimeraInstancia;
    }

    public Date getFecSegundaInstancia() {
        return fecSegundaInstancia;
    }

    public void setFecSegundaInstancia(Date fecSegundaInstancia) {
        this.fecSegundaInstancia = fecSegundaInstancia;
    }

    public Date getFecCorte() {
        return fecCorte;
    }

    public void setFecCorte(Date fecCorte) {
        this.fecCorte = fecCorte;
    }

    public Date getFecDesacato() {
        return fecDesacato;
    }

    public void setFecDesacato(Date fecDesacato) {
        this.fecDesacato = fecDesacato;
    }

    public String getTieneEnfermedadHuerfana() {
        return tieneEnfermedadHuerfana;
    }

    public void setTieneEnfermedadHuerfana(String tieneEnfermedadHuerfana) {
        this.tieneEnfermedadHuerfana = tieneEnfermedadHuerfana;
    }

    public String getEnfermedadHuerfana() {
        return enfermedadHuerfana;
    }

    public void setEnfermedadHuerfana(String enfermedadHuerfana) {
        this.enfermedadHuerfana = enfermedadHuerfana;
    }

    public String getCodDiagnosticoPrincipal() {
        return codDiagnosticoPrincipal;
    }

    public void setCodDiagnosticoPrincipal(String codDiagnosticoPrincipal) {
        this.codDiagnosticoPrincipal = codDiagnosticoPrincipal;
    }

    public String getCodDiagnosticoRelacionado() {
        return codDiagnosticoRelacionado;
    }

    public void setCodDiagnosticoRelacionado(String codDiagnosticoRelacionado) {
        this.codDiagnosticoRelacionado = codDiagnosticoRelacionado;
    }

    public String getCodDiagnosticoRelacionado2() {
        return codDiagnosticoRelacionado2;
    }

    public void setCodDiagnosticoRelacionado2(String codDiagnosticoRelacionado2) {
        this.codDiagnosticoRelacionado2 = codDiagnosticoRelacionado2;
    }

    public String getAclaracionFalloTutela() {
        return aclaracionFalloTutela;
    }

    public void setAclaracionFalloTutela(String aclaracionFalloTutela) {
        this.aclaracionFalloTutela = aclaracionFalloTutela;
    }

    public String getCodDiagnostico() {
        return codDiagnostico;
    }

    public void setCodDiagnostico(String codDiagnostico) {
        this.codDiagnostico = codDiagnostico;
    }

    public String getCoddiagnosticoMotS2() {
        return coddiagnosticoMotS2;
    }

    public void setCoddiagnosticoMotS2(String coddiagnosticoMotS2) {
        this.coddiagnosticoMotS2 = coddiagnosticoMotS2;
    }

    public String getCoddiagnosticoMotS3() {
        return coddiagnosticoMotS3;
    }

    public void setCoddiagnosticoMotS3(String coddiagnosticoMotS3) {
        this.coddiagnosticoMotS3 = coddiagnosticoMotS3;
    }

    public String getJustificacionMedica() {
        return justificacionMedica;
    }

    public void setJustificacionMedica(String justificacionMedica) {
        this.justificacionMedica = justificacionMedica;
    }

    public String getCriterioDef1CC() {
        return criterioDef1CC;
    }

    public void setCriterioDef1CC(String criterioDef1CC) {
        this.criterioDef1CC = criterioDef1CC;
    }

    public String getCriterioDef2CC() {
        return criterioDef2CC;
    }

    public void setCriterioDef2CC(String criterioDef2CC) {
        this.criterioDef2CC = criterioDef2CC;
    }

    public String getCriterioDef3CC() {
        return criterioDef3CC;
    }

    public void setCriterioDef3CC(String criterioDef3CC) {
        this.criterioDef3CC = criterioDef3CC;
    }

    public String getCriterioDef4CC() {
        return criterioDef4CC;
    }

    public void setCriterioDef4CC(String criterioDef4CC) {
        this.criterioDef4CC = criterioDef4CC;
    }

    public String getCodTipoDocumentoMadre() {
        return codTipoDocumentoMadre;
    }

    public void setCodTipoDocumentoMadre(String codTipoDocumentoMadre) {
        this.codTipoDocumentoMadre = codTipoDocumentoMadre;
    }

    public String getDocumentoMadre() {
        return documentoMadre;
    }

    public void setDocumentoMadre(String documentoMadre) {
        this.documentoMadre = documentoMadre;
    }

    public MaDiagnosticos getIddiagnosticoMotS3() {
        return iddiagnosticoMotS3;
    }

    public void setIddiagnosticoMotS3(MaDiagnosticos iddiagnosticoMotS3) {
        this.iddiagnosticoMotS3 = iddiagnosticoMotS3;
    }

    public MaDiagnosticos getIdDiagnostico() {
        return idDiagnostico;
    }

    public void setIdDiagnostico(MaDiagnosticos idDiagnostico) {
        this.idDiagnostico = idDiagnostico;
    }

    public MaDiagnosticos getIdDiagnostico2() {
        return idDiagnostico2;
    }

    public void setIdDiagnostico2(MaDiagnosticos idDiagnostico2) {
        this.idDiagnostico2 = idDiagnostico2;
    }

    public MaDiagnosticos getIddiagnosticoMotS2() {
        return iddiagnosticoMotS2;
    }

    public void setIddiagnosticoMotS2(MaDiagnosticos iddiagnosticoMotS2) {
        this.iddiagnosticoMotS2 = iddiagnosticoMotS2;
    }

    public MaDiagnosticos getIdDiagnostico1() {
        return idDiagnostico1;
    }

    public void setIdDiagnostico1(MaDiagnosticos idDiagnostico1) {
        this.idDiagnostico1 = idDiagnostico1;
    }

    public MaDiagnosticos getIddiagnosticoMot() {
        return iddiagnosticoMot;
    }

    public void setIddiagnosticoMot(MaDiagnosticos iddiagnosticoMot) {
        this.iddiagnosticoMot = iddiagnosticoMot;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMipresPrescripcionTutela != null ? idMipresPrescripcionTutela.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CtMipresPrescripcionTutelas)) {
            return false;
        }
        CtMipresPrescripcionTutelas other = (CtMipresPrescripcionTutelas) object;
        if ((this.idMipresPrescripcionTutela == null && other.idMipresPrescripcionTutela != null) || (this.idMipresPrescripcionTutela != null && !this.idMipresPrescripcionTutela.equals(other.idMipresPrescripcionTutela))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CtMipresPrescripcionTutelas[ idMipresPrescripcionTutela=" + idMipresPrescripcionTutela + " ]";
    }
    
}
