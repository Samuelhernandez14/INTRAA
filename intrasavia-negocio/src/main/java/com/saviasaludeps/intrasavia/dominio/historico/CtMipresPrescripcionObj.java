/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;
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
public class CtMipresPrescripcionObj extends Auditoria {

    private Integer id;
    private String numPrescripcion;
    private Date fecPrescripcion;
    private Date horPrescripcion;
    private String codigoHabilitacion;
    private String codTipoDocumentoIps;
    private String nitIps;
    private String codMunicipioIps;
    private String direccionSedeIps;
    private String telefonoSedeIps;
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
    private String ambitoAtencion;
    private String tieneEnfermedadHuerfana;
    private String enfermedadHuerfana;
    private String codDiagnosticoPrincipal;
    private String codDiagnosticoRelacionado1;
    private String codDiagnosticoRelacionado2;
    private String sopNutricional;
    private String codEps;
    private String codTipoDocumentoMadre;
    private String documentoMadre;
    private String estGestion;
    private String tipoTransaccion;
    private String codTipoDocumentoDonante;
    private String documentoDonante;
    private String estPrescripcion;
    private String regimen;
    private List<CtMipresEvaluacionNutricional> ctMipresEvaluacionNutricionalesList;
    private List<CtMipresEvaluacionDispositivo> ctMipresEvaluacionDispositivosList;
    private List<CtMipresEvaluacionMedicamento> ctMipresEvaluacionMedicamentosList;
    private List<CtMipresEvaluacionProcedimiento> ctMipresEvaluacionProcedimientosList;
    private CoIpsObj ips;
    private CoIpsSede ipsSede;
    private MaDiagnostico diagnostico;
    private MaDiagnostico diagnostico1;
    private MaDiagnostico diagnostico2;
    private MaMunicipio idMunicipio;
    private List<CtMipresEvaluacionComplementario> ctMipresEvaluacionComplementariosList;
    private String tecnologica;
    private String nombreCompleto;
            

    public CtMipresPrescripcionObj() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumPrescripcion() {
        return numPrescripcion;
    }

    public void setNumPrescripcion(String numPrescripcion) {
        this.numPrescripcion = numPrescripcion;
    }

    public Date getFecPrescripcion() {
        return fecPrescripcion;
    }

    public void setFecPrescripcion(Date fecPrescripcion) {
        this.fecPrescripcion = fecPrescripcion;
    }

    public Date getHorPrescripcion() {
        return horPrescripcion;
    }

    public void setHorPrescripcion(Date horPrescripcion) {
        this.horPrescripcion = horPrescripcion;
    }

    public String getCodigoHabilitacion() {
        return codigoHabilitacion;
    }

    public void setCodigoHabilitacion(String codigoHabilitacion) {
        this.codigoHabilitacion = codigoHabilitacion;
    }

    public String getCodTipoDocumentoIps() {
        return codTipoDocumentoIps;
    }

    public void setCodTipoDocumentoIps(String codTipoDocumentoIps) {
        this.codTipoDocumentoIps = codTipoDocumentoIps;
    }

    public String getNitIps() {
        return nitIps;
    }

    public void setNitIps(String nitIps) {
        this.nitIps = nitIps;
    }

    public String getCodMunicipioIps() {
        return codMunicipioIps;
    }

    public void setCodMunicipioIps(String codMunicipioIps) {
        this.codMunicipioIps = codMunicipioIps;
    }

    public String getDireccionSedeIps() {
        return direccionSedeIps;
    }

    public void setDireccionSedeIps(String direccionSedeIps) {
        this.direccionSedeIps = direccionSedeIps;
    }

    public String getTelefonoSedeIps() {
        return telefonoSedeIps;
    }

    public void setTelefonoSedeIps(String telefonoSedeIps) {
        this.telefonoSedeIps = telefonoSedeIps;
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

    public String getAmbitoAtencion() {
        return ambitoAtencion;
    }

    public void setAmbitoAtencion(String ambitoAtencion) {
        this.ambitoAtencion = ambitoAtencion;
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

    public String getSopNutricional() {
        return sopNutricional;
    }

    public void setSopNutricional(String sopNutricional) {
        this.sopNutricional = sopNutricional;
    }

    public String getCodEps() {
        return codEps;
    }

    public void setCodEps(String codEps) {
        this.codEps = codEps;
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

    public String getEstGestion() {
        return estGestion;
    }

    public void setEstGestion(String estGestion) {
        this.estGestion = estGestion;
    }

    public String getTipoTransaccion() {
        return tipoTransaccion;
    }

    public void setTipoTransaccion(String tipoTransaccion) {
        this.tipoTransaccion = tipoTransaccion;
    }

    public String getCodTipoDocumentoDonante() {
        return codTipoDocumentoDonante;
    }

    public void setCodTipoDocumentoDonante(String codTipoDocumentoDonante) {
        this.codTipoDocumentoDonante = codTipoDocumentoDonante;
    }

    public String getDocumentoDonante() {
        return documentoDonante;
    }

    public void setDocumentoDonante(String documentoDonante) {
        this.documentoDonante = documentoDonante;
    }

    public String getEstPrescripcion() {
        return estPrescripcion;
    }

    public void setEstPrescripcion(String estPrescripcion) {
        this.estPrescripcion = estPrescripcion;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public List<CtMipresEvaluacionNutricional> getCtMipresEvaluacionNutricionalesList() {
        return ctMipresEvaluacionNutricionalesList;
    }

    public void setCtMipresEvaluacionNutricionalesList(List<CtMipresEvaluacionNutricional> ctMipresEvaluacionNutricionalesList) {
        this.ctMipresEvaluacionNutricionalesList = ctMipresEvaluacionNutricionalesList;
    }

    public List<CtMipresEvaluacionDispositivo> getCtMipresEvaluacionDispositivosList() {
        return ctMipresEvaluacionDispositivosList;
    }

    public void setCtMipresEvaluacionDispositivosList(List<CtMipresEvaluacionDispositivo> ctMipresEvaluacionDispositivosList) {
        this.ctMipresEvaluacionDispositivosList = ctMipresEvaluacionDispositivosList;
    }

    public List<CtMipresEvaluacionMedicamento> getCtMipresEvaluacionMedicamentosList() {
        return ctMipresEvaluacionMedicamentosList;
    }

    public void setCtMipresEvaluacionMedicamentosList(List<CtMipresEvaluacionMedicamento> ctMipresEvaluacionMedicamentosList) {
        this.ctMipresEvaluacionMedicamentosList = ctMipresEvaluacionMedicamentosList;
    }

    public List<CtMipresEvaluacionProcedimiento> getCtMipresEvaluacionProcedimientosList() {
        return ctMipresEvaluacionProcedimientosList;
    }

    public void setCtMipresEvaluacionProcedimientosList(List<CtMipresEvaluacionProcedimiento> ctMipresEvaluacionProcedimientosList) {
        this.ctMipresEvaluacionProcedimientosList = ctMipresEvaluacionProcedimientosList;
    }

    public CoIpsObj getIps() {
        return ips;
    }

    public void setIps(CoIpsObj ips) {
        this.ips = ips;
    }

    public CoIpsSede getIpsSede() {
        return ipsSede;
    }

    public void setIpsSede(CoIpsSede ipsSede) {
        this.ipsSede = ipsSede;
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

    public MaMunicipio getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(MaMunicipio idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public List<CtMipresEvaluacionComplementario> getCtMipresEvaluacionComplementariosList() {
        return ctMipresEvaluacionComplementariosList;
    }

    public void setCtMipresEvaluacionComplementariosList(List<CtMipresEvaluacionComplementario> ctMipresEvaluacionComplementariosList) {
        this.ctMipresEvaluacionComplementariosList = ctMipresEvaluacionComplementariosList;
    }

    public String getTecnologica() {
        return tecnologica;
    }

    public void setTecnologica(String tecnologica) {
        this.tecnologica = tecnologica;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
    
    @Override
    public String toString() {
        return "CtMipresPrescripcion{" + "id=" + id + ", numPrescripcion=" + numPrescripcion + ", fecPrescripcion=" + fecPrescripcion + ", horPrescripcion=" + horPrescripcion + ", codigoHabilitacion=" + codigoHabilitacion + ", codTipoDocumentoIps=" + codTipoDocumentoIps + ", nitIps=" + nitIps + ", codMunicipioIps=" + codMunicipioIps + ", direccionSedeIps=" + direccionSedeIps + ", telefonoSedeIps=" + telefonoSedeIps + ", codTipoDocumentoProfesional=" + codTipoDocumentoProfesional + ", documentoProfesional=" + documentoProfesional + ", primerNombreProfesional=" + primerNombreProfesional + ", segundoNombreProfesional=" + segundoNombreProfesional + ", primerApellidoProfesional=" + primerApellidoProfesional + ", segundoApellidoProfesional=" + segundoApellidoProfesional + ", registroProfesional=" + registroProfesional + ", codTipoDocumentoPaciente=" + codTipoDocumentoPaciente + ", documentoPaciente=" + documentoPaciente + ", primerNombrePaciente=" + primerNombrePaciente + ", segundoNombrePaciente=" + segundoNombrePaciente + ", primerApellidoPaciente=" + primerApellidoPaciente + ", segundoApellidoPaciente=" + segundoApellidoPaciente + ", ambitoAtencion=" + ambitoAtencion + ", tieneEnfermedadHuerfana=" + tieneEnfermedadHuerfana + ", enfermedadHuerfana=" + enfermedadHuerfana + ", codDiagnosticoPrincipal=" + codDiagnosticoPrincipal + ", codDiagnosticoRelacionado1=" + codDiagnosticoRelacionado1 + ", codDiagnosticoRelacionado2=" + codDiagnosticoRelacionado2 + ", sopNutricional=" + sopNutricional + ", codEps=" + codEps + ", codTipoDocumentoMadre=" + codTipoDocumentoMadre + ", documentoMadre=" + documentoMadre + ", estGestion=" + estGestion + ", tipoTransaccion=" + tipoTransaccion + ", codTipoDocumentoDonante=" + codTipoDocumentoDonante + ", documentoDonante=" + documentoDonante + ", estPrescripcion=" + estPrescripcion + ", regimen=" + regimen + ", ctMipresEvaluacionNutricionalesList=" + ctMipresEvaluacionNutricionalesList + ", ctMipresEvaluacionDispositivosList=" + ctMipresEvaluacionDispositivosList + ", ctMipresEvaluacionMedicamentosList=" + ctMipresEvaluacionMedicamentosList + ", ctMipresEvaluacionProcedimientosList=" + ctMipresEvaluacionProcedimientosList + ", ips=" + ips + ", ipsSede=" + ipsSede + ", diagnostico=" + diagnostico + ", diagnostico1=" + diagnostico1 + ", diagnostico2=" + diagnostico2 + ", idMunicipio=" + idMunicipio + ", ctMipresEvaluacionComplementariosList=" + ctMipresEvaluacionComplementariosList + '}';
    }
}
