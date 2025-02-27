/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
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
@Table(name = "ct_mipres_prescripcion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CtMipresPrescripcion.findAll", query = "SELECT c FROM CtMipresPrescripcion c"),
    @NamedQuery(name = "CtMipresPrescripcion.findByIdMipresPrescripcion", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.idMipresPrescripcion = :idMipresPrescripcion"),
    @NamedQuery(name = "CtMipresPrescripcion.findByNumPrescripcion", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.numPrescripcion = :numPrescripcion"),
    @NamedQuery(name = "CtMipresPrescripcion.findByFecPrescripcion", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.fecPrescripcion = :fecPrescripcion"),
    @NamedQuery(name = "CtMipresPrescripcion.findByHorPrescripcion", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.horPrescripcion = :horPrescripcion"),
    @NamedQuery(name = "CtMipresPrescripcion.findByCodigoHabilitacion", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.codigoHabilitacion = :codigoHabilitacion"),
    @NamedQuery(name = "CtMipresPrescripcion.findByCodTipoDocumentoIps", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.codTipoDocumentoIps = :codTipoDocumentoIps"),
    @NamedQuery(name = "CtMipresPrescripcion.findByNitIps", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.nitIps = :nitIps"),
    @NamedQuery(name = "CtMipresPrescripcion.findByCodMunicipioIps", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.codMunicipioIps = :codMunicipioIps"),
    @NamedQuery(name = "CtMipresPrescripcion.findByDireccionSedeIps", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.direccionSedeIps = :direccionSedeIps"),
    @NamedQuery(name = "CtMipresPrescripcion.findByTelefonoSedeIps", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.telefonoSedeIps = :telefonoSedeIps"),
    @NamedQuery(name = "CtMipresPrescripcion.findByCodTipoDocumentoProfesional", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.codTipoDocumentoProfesional = :codTipoDocumentoProfesional"),
    @NamedQuery(name = "CtMipresPrescripcion.findByDocumentoProfesional", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.documentoProfesional = :documentoProfesional"),
    @NamedQuery(name = "CtMipresPrescripcion.findByPrimerNombreProfesional", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.primerNombreProfesional = :primerNombreProfesional"),
    @NamedQuery(name = "CtMipresPrescripcion.findBySegundoNombreProfesional", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.segundoNombreProfesional = :segundoNombreProfesional"),
    @NamedQuery(name = "CtMipresPrescripcion.findByPrimerApellidoProfesional", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.primerApellidoProfesional = :primerApellidoProfesional"),
    @NamedQuery(name = "CtMipresPrescripcion.findBySegundoApellidoProfesional", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.segundoApellidoProfesional = :segundoApellidoProfesional"),
    @NamedQuery(name = "CtMipresPrescripcion.findByRegistroProfesional", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.registroProfesional = :registroProfesional"),
    @NamedQuery(name = "CtMipresPrescripcion.findByCodTipoDocumentoPaciente", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.codTipoDocumentoPaciente = :codTipoDocumentoPaciente"),
    @NamedQuery(name = "CtMipresPrescripcion.findByDocumentoPaciente", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.documentoPaciente = :documentoPaciente"),
    @NamedQuery(name = "CtMipresPrescripcion.findByPrimerNombrePaciente", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.primerNombrePaciente = :primerNombrePaciente"),
    @NamedQuery(name = "CtMipresPrescripcion.findBySegundoNombrePaciente", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.segundoNombrePaciente = :segundoNombrePaciente"),
    @NamedQuery(name = "CtMipresPrescripcion.findByPrimerApellidoPaciente", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.primerApellidoPaciente = :primerApellidoPaciente"),
    @NamedQuery(name = "CtMipresPrescripcion.findBySegundoApellidoPaciente", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.segundoApellidoPaciente = :segundoApellidoPaciente"),
    @NamedQuery(name = "CtMipresPrescripcion.findByAmbitoAtencion", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.ambitoAtencion = :ambitoAtencion"),
    @NamedQuery(name = "CtMipresPrescripcion.findByTieneEnfermedadHuerfana", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.tieneEnfermedadHuerfana = :tieneEnfermedadHuerfana"),
    @NamedQuery(name = "CtMipresPrescripcion.findByEnfermedadHuerfana", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.enfermedadHuerfana = :enfermedadHuerfana"),
    @NamedQuery(name = "CtMipresPrescripcion.findByCodDiagnosticoPrincipal", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.codDiagnosticoPrincipal = :codDiagnosticoPrincipal"),
    @NamedQuery(name = "CtMipresPrescripcion.findByCodDiagnosticoRelacionado1", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.codDiagnosticoRelacionado1 = :codDiagnosticoRelacionado1"),
    @NamedQuery(name = "CtMipresPrescripcion.findByCodDiagnosticoRelacionado2", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.codDiagnosticoRelacionado2 = :codDiagnosticoRelacionado2"),
    @NamedQuery(name = "CtMipresPrescripcion.findBySopNutricional", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.sopNutricional = :sopNutricional"),
    @NamedQuery(name = "CtMipresPrescripcion.findByCodEps", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.codEps = :codEps"),
    @NamedQuery(name = "CtMipresPrescripcion.findByCodTipoDocumentoMadre", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.codTipoDocumentoMadre = :codTipoDocumentoMadre"),
    @NamedQuery(name = "CtMipresPrescripcion.findByDocumentoMadre", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.documentoMadre = :documentoMadre"),
    @NamedQuery(name = "CtMipresPrescripcion.findByEstGestion", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.estGestion = :estGestion"),
    @NamedQuery(name = "CtMipresPrescripcion.findByTipoTransaccion", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.tipoTransaccion = :tipoTransaccion"),
    @NamedQuery(name = "CtMipresPrescripcion.findByCodTipoDocumentoDonante", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.codTipoDocumentoDonante = :codTipoDocumentoDonante"),
    @NamedQuery(name = "CtMipresPrescripcion.findByDocumentoDonante", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.documentoDonante = :documentoDonante"),
    @NamedQuery(name = "CtMipresPrescripcion.findByEstPrescripcion", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.estPrescripcion = :estPrescripcion"),
    @NamedQuery(name = "CtMipresPrescripcion.findByRegimen", query = "SELECT c FROM CtMipresPrescripcion c WHERE c.regimen = :regimen")})
public class CtMipresPrescripcion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_mipres_prescripcion")
    private Integer idMipresPrescripcion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "num_prescripcion")
    private String numPrescripcion;
    @Column(name = "fec_prescripcion")
    @Temporal(TemporalType.DATE)
    private Date fecPrescripcion;
    @Column(name = "hor_prescripcion")
    @Temporal(TemporalType.TIME)
    private Date horPrescripcion;
    @Size(max = 13)
    @Column(name = "codigo_habilitacion")
    private String codigoHabilitacion;
    @Size(max = 2)
    @Column(name = "cod_tipo_documento_ips")
    private String codTipoDocumentoIps;
    @Size(max = 20)
    @Column(name = "nit_ips")
    private String nitIps;
    @Size(max = 5)
    @Column(name = "cod_municipio_ips")
    private String codMunicipioIps;
    @Size(max = 1000)
    @Column(name = "direccion_sede_ips")
    private String direccionSedeIps;
    @Size(max = 50)
    @Column(name = "telefono_sede_ips")
    private String telefonoSedeIps;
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
    @Column(name = "ambito_atencion")
    private String ambitoAtencion;
    @Size(max = 2)
    @Column(name = "tiene_enfermedad_huerfana")
    private String tieneEnfermedadHuerfana;
    @Size(max = 2500)
    @Column(name = "enfermedad_huerfana")
    private String enfermedadHuerfana;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_principal")
    private String codDiagnosticoPrincipal;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_relacionado_1")
    private String codDiagnosticoRelacionado1;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_relacionado_2")
    private String codDiagnosticoRelacionado2;
    @Size(max = 1)
    @Column(name = "sop_nutricional")
    private String sopNutricional;
    @Size(max = 20)
    @Column(name = "cod_eps")
    private String codEps;
    @Size(max = 2)
    @Column(name = "cod_tipo_documento_madre")
    private String codTipoDocumentoMadre;
    @Size(max = 20)
    @Column(name = "documento_madre")
    private String documentoMadre;
    @Size(max = 50)
    @Column(name = "est_gestion")
    private String estGestion;
    @Size(max = 2)
    @Column(name = "tipo_transaccion")
    private String tipoTransaccion;
    @Size(max = 2)
    @Column(name = "cod_tipo_documento_donante")
    private String codTipoDocumentoDonante;
    @Size(max = 20)
    @Column(name = "documento_donante")
    private String documentoDonante;
    @Size(max = 10)
    @Column(name = "est_prescripcion")
    private String estPrescripcion;
    @Size(max = 12)
    @Column(name = "regimen")
    private String regimen;
    @OneToMany(mappedBy = "idMipresPrescripcion", fetch = FetchType.LAZY)
    private List<CtMipresEvaluacionProcedimientos> ctMipresEvaluacionProcedimientosList;
    @JoinColumn(name = "id_ips_sede", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSede;
    @JoinColumn(name = "id_diagnostico1", referencedColumnName = "id_diagnostico")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaDiagnosticos idDiagnostico1;
    @JoinColumn(name = "id_municipio", referencedColumnName = "id_municipio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaMunicipios idMunicipio;
    @JoinColumn(name = "id_ips", referencedColumnName = "id_ips")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIps idIps;
    @JoinColumn(name = "id_diagnostico", referencedColumnName = "id_diagnostico")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaDiagnosticos idDiagnostico;
    @JoinColumn(name = "id_diagnostico2", referencedColumnName = "id_diagnostico")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaDiagnosticos idDiagnostico2;
    @OneToMany(mappedBy = "idMipresPrescripcion", fetch = FetchType.LAZY)
    private List<CtMipresEvaluacionDispositivos> ctMipresEvaluacionDispositivosList;
    @OneToMany(mappedBy = "idMipresPrescripcion", fetch = FetchType.LAZY)
    private List<CtMipresEvaluacionMedicamentos> ctMipresEvaluacionMedicamentosList;
    @OneToMany(mappedBy = "idMipresPrescripcion", fetch = FetchType.LAZY)
    private List<CtMipresEvaluacionComplementarios> ctMipresEvaluacionComplementariosList;
    @OneToMany(mappedBy = "idMipresPrescripcion", fetch = FetchType.LAZY)
    private List<CtMipresEvaluacionNutricionales> ctMipresEvaluacionNutricionalesList;

    public CtMipresPrescripcion() {
    }

    public CtMipresPrescripcion(Integer idMipresPrescripcion) {
        this.idMipresPrescripcion = idMipresPrescripcion;
    }

    public CtMipresPrescripcion(Integer idMipresPrescripcion, String numPrescripcion) {
        this.idMipresPrescripcion = idMipresPrescripcion;
        this.numPrescripcion = numPrescripcion;
    }

    public Integer getIdMipresPrescripcion() {
        return idMipresPrescripcion;
    }

    public void setIdMipresPrescripcion(Integer idMipresPrescripcion) {
        this.idMipresPrescripcion = idMipresPrescripcion;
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

    @XmlTransient
    public List<CtMipresEvaluacionProcedimientos> getCtMipresEvaluacionProcedimientosList() {
        return ctMipresEvaluacionProcedimientosList;
    }

    public void setCtMipresEvaluacionProcedimientosList(List<CtMipresEvaluacionProcedimientos> ctMipresEvaluacionProcedimientosList) {
        this.ctMipresEvaluacionProcedimientosList = ctMipresEvaluacionProcedimientosList;
    }

    public CoIpsSedes getIdIpsSede() {
        return idIpsSede;
    }

    public void setIdIpsSede(CoIpsSedes idIpsSede) {
        this.idIpsSede = idIpsSede;
    }

    public MaDiagnosticos getIdDiagnostico1() {
        return idDiagnostico1;
    }

    public void setIdDiagnostico1(MaDiagnosticos idDiagnostico1) {
        this.idDiagnostico1 = idDiagnostico1;
    }

    public MaMunicipios getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(MaMunicipios idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public CoIps getIdIps() {
        return idIps;
    }

    public void setIdIps(CoIps idIps) {
        this.idIps = idIps;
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

    @XmlTransient
    public List<CtMipresEvaluacionDispositivos> getCtMipresEvaluacionDispositivosList() {
        return ctMipresEvaluacionDispositivosList;
    }

    public void setCtMipresEvaluacionDispositivosList(List<CtMipresEvaluacionDispositivos> ctMipresEvaluacionDispositivosList) {
        this.ctMipresEvaluacionDispositivosList = ctMipresEvaluacionDispositivosList;
    }

    @XmlTransient
    public List<CtMipresEvaluacionMedicamentos> getCtMipresEvaluacionMedicamentosList() {
        return ctMipresEvaluacionMedicamentosList;
    }

    public void setCtMipresEvaluacionMedicamentosList(List<CtMipresEvaluacionMedicamentos> ctMipresEvaluacionMedicamentosList) {
        this.ctMipresEvaluacionMedicamentosList = ctMipresEvaluacionMedicamentosList;
    }

    @XmlTransient
    public List<CtMipresEvaluacionComplementarios> getCtMipresEvaluacionComplementariosList() {
        return ctMipresEvaluacionComplementariosList;
    }

    public void setCtMipresEvaluacionComplementariosList(List<CtMipresEvaluacionComplementarios> ctMipresEvaluacionComplementariosList) {
        this.ctMipresEvaluacionComplementariosList = ctMipresEvaluacionComplementariosList;
    }

    @XmlTransient
    public List<CtMipresEvaluacionNutricionales> getCtMipresEvaluacionNutricionalesList() {
        return ctMipresEvaluacionNutricionalesList;
    }

    public void setCtMipresEvaluacionNutricionalesList(List<CtMipresEvaluacionNutricionales> ctMipresEvaluacionNutricionalesList) {
        this.ctMipresEvaluacionNutricionalesList = ctMipresEvaluacionNutricionalesList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMipresPrescripcion != null ? idMipresPrescripcion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CtMipresPrescripcion)) {
            return false;
        }
        CtMipresPrescripcion other = (CtMipresPrescripcion) object;
        if ((this.idMipresPrescripcion == null && other.idMipresPrescripcion != null) || (this.idMipresPrescripcion != null && !this.idMipresPrescripcion.equals(other.idMipresPrescripcion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CtMipresPrescripcion[ idMipresPrescripcion=" + idMipresPrescripcion + " ]";
    }
    
}
