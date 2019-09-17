/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigInteger;

/**
 *
 * @author Fabian Coronel
 */
public class CrContactoDatoClinico extends Auditoria{

    private Integer id;
    private BigInteger numContacto;
    private String documentoMedico;
    private String registroMedico;
    private String nombreMedico;
    private String apellidoMedico;
    private String codDiagnostico;
    private String codDiagnosticoRelacionado1;
    private String codDiagnosticoRelacionado2;
    private String codEspecialidad;
    private String tipoRemision;
    private String obsDatosClinicos;
    private String frecuenciaCardiaca;
    private String frecuenciaRespiratoria;
    private Float temperatura;
    private String presionArterial;
    private String sistemaNeurologico;
    private String sistemaOrgSentidos;
    private String sistemaCardiovascular;
    private String sistemaRespiratorio;
    private String sistemaDigestivo;
    private String sistemaGenitoUrinario;
    private String sistemaOsteomuscular;
    private String ayudaDiagnostica;
    private String tratamiento;
    private String conductaRemision;
    private String presionArterialDiastolica;
    private String talla;
    private String peso;
    private String materna;
    private String neonato;
    private CrContacto contacto;
    private MaDiagnostico diagnostico;
    private MaDiagnostico diagnostico1;
    private MaDiagnostico diagnostico2;
    private MaEspecialidad especialidad;

    public CrContactoDatoClinico() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigInteger getNumContacto() {
        return numContacto;
    }

    public void setNumContacto(BigInteger numContacto) {
        this.numContacto = numContacto;
    }

    public String getDocumentoMedico() {
        return documentoMedico;
    }

    public void setDocumentoMedico(String documentoMedico) {
        this.documentoMedico = documentoMedico;
    }

    public String getRegistroMedico() {
        return registroMedico;
    }

    public void setRegistroMedico(String registroMedico) {
        this.registroMedico = registroMedico;
    }

    public String getNombreMedico() {
        return nombreMedico;
    }

    public void setNombreMedico(String nombreMedico) {
        this.nombreMedico = nombreMedico;
    }

    public String getApellidoMedico() {
        return apellidoMedico;
    }

    public void setApellidoMedico(String apellidoMedico) {
        this.apellidoMedico = apellidoMedico;
    }

    public String getCodDiagnostico() {
        return codDiagnostico;
    }

    public void setCodDiagnostico(String codDiagnostico) {
        this.codDiagnostico = codDiagnostico;
    }

    public String getCodDiagnosticoRelacionado1() {
        return codDiagnosticoRelacionado1;
    }

    public void setCodDiagnosticoRelacionado1(String codDiagnosticoRelacionado1) {
        this.codDiagnosticoRelacionado1 = codDiagnosticoRelacionado1;
    }

    public String getCodDiagnosticoRelacionado2() {
        return codDiagnosticoRelacionado2;
    }

    public void setCodDiagnosticoRelacionado2(String codDiagnosticoRelacionado2) {
        this.codDiagnosticoRelacionado2 = codDiagnosticoRelacionado2;
    }

    public String getCodEspecialidad() {
        return codEspecialidad;
    }

    public void setCodEspecialidad(String codEspecialidad) {
        this.codEspecialidad = codEspecialidad;
    }

    public String getTipoRemision() {
        return tipoRemision;
    }

    public void setTipoRemision(String tipoRemision) {
        this.tipoRemision = tipoRemision;
    }

    public String getObsDatosClinicos() {
        return obsDatosClinicos;
    }

    public void setObsDatosClinicos(String obsDatosClinicos) {
        this.obsDatosClinicos = obsDatosClinicos;
    }

    public String getFrecuenciaCardiaca() {
        return frecuenciaCardiaca;
    }

    public void setFrecuenciaCardiaca(String frecuenciaCardiaca) {
        this.frecuenciaCardiaca = frecuenciaCardiaca;
    }

    public String getFrecuenciaRespiratoria() {
        return frecuenciaRespiratoria;
    }

    public void setFrecuenciaRespiratoria(String frecuenciaRespiratoria) {
        this.frecuenciaRespiratoria = frecuenciaRespiratoria;
    }

    public Float getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(Float temperatura) {
        this.temperatura = temperatura;
    }

    public String getPresionArterial() {
        return presionArterial;
    }

    public void setPresionArterial(String presionArterial) {
        this.presionArterial = presionArterial;
    }

    public String getSistemaNeurologico() {
        return sistemaNeurologico;
    }

    public void setSistemaNeurologico(String sistemaNeurologico) {
        this.sistemaNeurologico = sistemaNeurologico;
    }

    public String getSistemaOrgSentidos() {
        return sistemaOrgSentidos;
    }

    public void setSistemaOrgSentidos(String sistemaOrgSentidos) {
        this.sistemaOrgSentidos = sistemaOrgSentidos;
    }

    public String getSistemaCardiovascular() {
        return sistemaCardiovascular;
    }

    public void setSistemaCardiovascular(String sistemaCardiovascular) {
        this.sistemaCardiovascular = sistemaCardiovascular;
    }

    public String getSistemaRespiratorio() {
        return sistemaRespiratorio;
    }

    public void setSistemaRespiratorio(String sistemaRespiratorio) {
        this.sistemaRespiratorio = sistemaRespiratorio;
    }

    public String getSistemaDigestivo() {
        return sistemaDigestivo;
    }

    public void setSistemaDigestivo(String sistemaDigestivo) {
        this.sistemaDigestivo = sistemaDigestivo;
    }

    public String getSistemaGenitoUrinario() {
        return sistemaGenitoUrinario;
    }

    public void setSistemaGenitoUrinario(String sistemaGenitoUrinario) {
        this.sistemaGenitoUrinario = sistemaGenitoUrinario;
    }

    public String getSistemaOsteomuscular() {
        return sistemaOsteomuscular;
    }

    public void setSistemaOsteomuscular(String sistemaOsteomuscular) {
        this.sistemaOsteomuscular = sistemaOsteomuscular;
    }

    public String getAyudaDiagnostica() {
        return ayudaDiagnostica;
    }

    public void setAyudaDiagnostica(String ayudaDiagnostica) {
        this.ayudaDiagnostica = ayudaDiagnostica;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public String getConductaRemision() {
        return conductaRemision;
    }

    public void setConductaRemision(String conductaRemision) {
        this.conductaRemision = conductaRemision;
    }

    public String getPresionArterialDiastolica() {
        return presionArterialDiastolica;
    }

    public void setPresionArterialDiastolica(String presionArterialDiastolica) {
        this.presionArterialDiastolica = presionArterialDiastolica;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public String getPeso() {
        return peso;
    }

    public void setPeso(String peso) {
        this.peso = peso;
    }

    public String getMaterna() {
        return materna;
    }

    public void setMaterna(String materna) {
        this.materna = materna;
    }

    public String getNeonato() {
        return neonato;
    }

    public void setNeonato(String neonato) {
        this.neonato = neonato;
    }


    public CrContacto getContacto() {
        return contacto;
    }

    public void setContacto(CrContacto contacto) {
        this.contacto = contacto;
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

    public MaEspecialidad getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(MaEspecialidad especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return "CrDatoClinico{" + "id=" + id + ", numContacto=" + numContacto + ", documentoMedico=" + documentoMedico + ", registroMedico=" + registroMedico + ", nombreMedico=" + nombreMedico + ", apellidoMedico=" + apellidoMedico + ", codDiagnostico=" + codDiagnostico + ", codDiagnosticoRelacionado1=" + codDiagnosticoRelacionado1 + ", codDiagnosticoRelacionado2=" + codDiagnosticoRelacionado2 + ", codEspecialidad=" + codEspecialidad + ", tipoRemision=" + tipoRemision + ", obsDatosClinicos=" + obsDatosClinicos + ", frecuenciaCardiaca=" + frecuenciaCardiaca + ", frecuenciaRespiratoria=" + frecuenciaRespiratoria + ", temperatura=" + temperatura + ", presionArterial=" + presionArterial + ", sistemaNeurologico=" + sistemaNeurologico + ", sistemaOrgSentidos=" + sistemaOrgSentidos + ", sistemaCardiovascular=" + sistemaCardiovascular + ", sistemaRespiratorio=" + sistemaRespiratorio + ", sistemaDigestivo=" + sistemaDigestivo + ", sistemaGenitoUrinario=" + sistemaGenitoUrinario + ", sistemaOsteomuscular=" + sistemaOsteomuscular + ", ayudaDiagnostica=" + ayudaDiagnostica + ", tratamiento=" + tratamiento + ", conductaRemision=" + conductaRemision + ", presionArterialDiastolica=" + presionArterialDiastolica + ", talla=" + talla + ", peso=" + peso + ", materna=" + materna + ", neonato=" + neonato + ", contacto=" + contacto + ", diagnostico=" + diagnostico + ", diagnostico1=" + diagnostico1 + ", diagnostico2=" + diagnostico2 + ", especialidad=" + especialidad + '}';
    }
  
}
