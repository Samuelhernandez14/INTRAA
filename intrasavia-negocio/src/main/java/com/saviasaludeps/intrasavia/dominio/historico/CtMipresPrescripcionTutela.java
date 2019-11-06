/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class CtMipresPrescripcionTutela implements Serializable {

    private Integer id;
    private String numTutela;
    private Date fechaTutela;
    private Date horaTutela;
    private String codEps;
    private String codTipoDocumentoEps;
    private String nitEps;
    private String codTipoDocumentoProfesional;
    private String documentoProfesional;
    private String primerNombreProfesional;
    private String segundoNombreProfesional;
    private String primerApellidoProfesional;
    private String segundoApellidoProfesional;
    private String registroProfesional;
    private String codTipoDocumentoPaciente;
    private String documentoPaciente;
    private String primerNombrePaciente;
    private String segundoNombrePaciente;
    private String primerApellidoPaciente;
    private String segundoApellidoPaciente;
    private String numeroFallo;
    private Date fecFalloTutela;
    private Date fecPrimeraInstancia;
    private Date fecSegundaInstancia;
    private Date fecCorte;
    private Date fecDesacato;
    private String tieneEnfermedadHuerfana;
    private String enfermedadHuerfana;
    private String codDiagnosticoPrincipal;
    private String codDiagnosticoRelacionado;
    private String codDiagnosticoRelacionado2;
    private String aclaracionFalloTutela;
    private String codDiagnostico;
    private String coddiagnosticoMotS2;
    private String coddiagnosticoMotS3;
    private String justificacionMedica;
    private String criterioDef1CC;
    private String criterioDef2CC;
    private String criterioDef3CC;
    private String criterioDef4CC;
    private String codTipoDocumentoMadre;
    private String documentoMadre;
    private MaDiagnostico diagnostico;
    private MaDiagnostico diagnostico1;
    private MaDiagnostico diagnostico2;
    private MaDiagnostico diagnosticoMot;
    private MaDiagnostico diagnosticoMotS2;
    private MaDiagnostico diagnosticoMotS3;

    public CtMipresPrescripcionTutela() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public MaDiagnostico getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(MaDiagnostico diagnostico) {
        this.diagnostico = diagnostico;
    }

    public MaDiagnostico getDiagnostico1() {
        return diagnostico1;
    }

    public void setDiagnostico1(MaDiagnostico diagnostico1) {
        this.diagnostico1 = diagnostico1;
    }

    public MaDiagnostico getDiagnostico2() {
        return diagnostico2;
    }

    public void setDiagnostico2(MaDiagnostico diagnostico2) {
        this.diagnostico2 = diagnostico2;
    }

    public MaDiagnostico getDiagnosticoMot() {
        return diagnosticoMot;
    }

    public void setDiagnosticoMot(MaDiagnostico diagnosticoMot) {
        this.diagnosticoMot = diagnosticoMot;
    }

    public MaDiagnostico getDiagnosticoMotS2() {
        return diagnosticoMotS2;
    }

    public void setDiagnosticoMotS2(MaDiagnostico diagnosticoMotS2) {
        this.diagnosticoMotS2 = diagnosticoMotS2;
    }

    public MaDiagnostico getDiagnosticoMotS3() {
        return diagnosticoMotS3;
    }

    public void setDiagnosticoMotS3(MaDiagnostico diagnosticoMotS3) {
        this.diagnosticoMotS3 = diagnosticoMotS3;
    }

    @Override
    public String toString() {
        return "CtMipresPrescripcionTutela{" + "id=" + id + ", numTutela=" + numTutela + ", fechaTutela=" + fechaTutela + ", horaTutela=" + horaTutela + ", codEps=" + codEps + ", codTipoDocumentoEps=" + codTipoDocumentoEps + ", nitEps=" + nitEps + ", codTipoDocumentoProfesional=" + codTipoDocumentoProfesional + ", documentoProfesional=" + documentoProfesional + ", primerNombreProfesional=" + primerNombreProfesional + ", segundoNombreProfesional=" + segundoNombreProfesional + ", primerApellidoProfesional=" + primerApellidoProfesional + ", segundoApellidoProfesional=" + segundoApellidoProfesional + ", registroProfesional=" + registroProfesional + ", codTipoDocumentoPaciente=" + codTipoDocumentoPaciente + ", documentoPaciente=" + documentoPaciente + ", primerNombrePaciente=" + primerNombrePaciente + ", segundoNombrePaciente=" + segundoNombrePaciente + ", primerApellidoPaciente=" + primerApellidoPaciente + ", segundoApellidoPaciente=" + segundoApellidoPaciente + ", numeroFallo=" + numeroFallo + ", fecFalloTutela=" + fecFalloTutela + ", fecPrimeraInstancia=" + fecPrimeraInstancia + ", fecSegundaInstancia=" + fecSegundaInstancia + ", fecCorte=" + fecCorte + ", fecDesacato=" + fecDesacato + ", tieneEnfermedadHuerfana=" + tieneEnfermedadHuerfana + ", enfermedadHuerfana=" + enfermedadHuerfana + ", codDiagnosticoPrincipal=" + codDiagnosticoPrincipal + ", codDiagnosticoRelacionado=" + codDiagnosticoRelacionado + ", codDiagnosticoRelacionado2=" + codDiagnosticoRelacionado2 + ", aclaracionFalloTutela=" + aclaracionFalloTutela + ", codDiagnostico=" + codDiagnostico + ", coddiagnosticoMotS2=" + coddiagnosticoMotS2 + ", coddiagnosticoMotS3=" + coddiagnosticoMotS3 + ", justificacionMedica=" + justificacionMedica + ", criterioDef1CC=" + criterioDef1CC + ", criterioDef2CC=" + criterioDef2CC + ", criterioDef3CC=" + criterioDef3CC + ", criterioDef4CC=" + criterioDef4CC + ", codTipoDocumentoMadre=" + codTipoDocumentoMadre + ", documentoMadre=" + documentoMadre + ", diagnostico=" + diagnostico + ", diagnostico1=" + diagnostico1 + ", diagnostico2=" + diagnostico2 + ", diagnosticoMot=" + diagnosticoMot + ", diagnosticoMotS2=" + diagnosticoMotS2 + ", diagnosticoMotS3=" + diagnosticoMotS3 + '}';
    }

}
