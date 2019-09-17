/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class AcAuditoriaAtencione extends Auditoria {

    private Integer id;
    private Long numAuditoria;
    private String codHabilitacionIps;
    private String ubicacionAtencion;
    private String camaAtencion;
    private String conductaAtencion;
    private String motivoConsulta;
    private String diagnosticoMedico;
    private String condicion;
    private String destino;
    private Date fecIngresoPaciente;
    private Date fecEgresoPaciente;
    private String obsAtencion;
    private String descDiagnosticoEgreso;
    private Date fecProcesoAtencion;
    private String estanciaProlonga;
    private String codEspecialidad;
    private String altoCosto;
    private String patologiaAltoCosto;
    private BigDecimal costoCenso;
    private String usuarioRegistraAtencion;
    private String altaTemprana;
    private String justificacionAltaTemprana;
    private String indiceCharlson;
    private Integer peso;
    private AcAuditoria idAuditoria;
    private CoIpsObj ips;
    private MaEspecialidad especialidad;
    private MaUsuarioSistema usuarioSistema;

    public AcAuditoriaAtencione() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Long getNumAuditoria() {
        return numAuditoria;
    }

    public void setNumAuditoria(Long numAuditoria) {
        this.numAuditoria = numAuditoria;
    }

    public String getCodHabilitacionIps() {
        return codHabilitacionIps;
    }

    public void setCodHabilitacionIps(String codHabilitacionIps) {
        this.codHabilitacionIps = codHabilitacionIps;
    }

    public String getUbicacionAtencion() {
        return ubicacionAtencion;
    }

    public void setUbicacionAtencion(String ubicacionAtencion) {
        this.ubicacionAtencion = ubicacionAtencion;
    }

    public String getCamaAtencion() {
        return camaAtencion;
    }

    public void setCamaAtencion(String camaAtencion) {
        this.camaAtencion = camaAtencion;
    }

    public String getConductaAtencion() {
        return conductaAtencion;
    }

    public void setConductaAtencion(String conductaAtencion) {
        this.conductaAtencion = conductaAtencion;
    }

    public String getMotivoConsulta() {
        return motivoConsulta;
    }

    public void setMotivoConsulta(String motivoConsulta) {
        this.motivoConsulta = motivoConsulta;
    }

    public String getDiagnosticoMedico() {
        return diagnosticoMedico;
    }

    public void setDiagnosticoMedico(String diagnosticoMedico) {
        this.diagnosticoMedico = diagnosticoMedico;
    }

    public String getCondicion() {
        return condicion;
    }

    public void setCondicion(String condicion) {
        this.condicion = condicion;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public Date getFecIngresoPaciente() {
        return fecIngresoPaciente;
    }

    public void setFecIngresoPaciente(Date fecIngresoPaciente) {
        this.fecIngresoPaciente = fecIngresoPaciente;
    }

    public Date getFecEgresoPaciente() {
        return fecEgresoPaciente;
    }

    public void setFecEgresoPaciente(Date fecEgresoPaciente) {
        this.fecEgresoPaciente = fecEgresoPaciente;
    }

    public String getObsAtencion() {
        return obsAtencion;
    }

    public void setObsAtencion(String obsAtencion) {
        this.obsAtencion = obsAtencion;
    }

    public String getDescDiagnosticoEgreso() {
        return descDiagnosticoEgreso;
    }

    public void setDescDiagnosticoEgreso(String descDiagnosticoEgreso) {
        this.descDiagnosticoEgreso = descDiagnosticoEgreso;
    }

    public Date getFecProcesoAtencion() {
        return fecProcesoAtencion;
    }

    public void setFecProcesoAtencion(Date fecProcesoAtencion) {
        this.fecProcesoAtencion = fecProcesoAtencion;
    }

    public String getEstanciaProlonga() {
        return estanciaProlonga;
    }

    public void setEstanciaProlonga(String estanciaProlonga) {
        this.estanciaProlonga = estanciaProlonga;
    }

    public String getCodEspecialidad() {
        return codEspecialidad;
    }

    public void setCodEspecialidad(String codEspecialidad) {
        this.codEspecialidad = codEspecialidad;
    }

    public String getAltoCosto() {
        return altoCosto;
    }

    public void setAltoCosto(String altoCosto) {
        this.altoCosto = altoCosto;
    }

    public String getPatologiaAltoCosto() {
        return patologiaAltoCosto;
    }

    public void setPatologiaAltoCosto(String patologiaAltoCosto) {
        this.patologiaAltoCosto = patologiaAltoCosto;
    }

    public BigDecimal getCostoCenso() {
        return costoCenso;
    }

    public void setCostoCenso(BigDecimal costoCenso) {
        this.costoCenso = costoCenso;
    }

    public String getUsuarioRegistraAtencion() {
        return usuarioRegistraAtencion;
    }

    public void setUsuarioRegistraAtencion(String usuarioRegistraAtencion) {
        this.usuarioRegistraAtencion = usuarioRegistraAtencion;
    }

    public String getAltaTemprana() {
        return altaTemprana;
    }

    public void setAltaTemprana(String altaTemprana) {
        this.altaTemprana = altaTemprana;
    }

    public String getJustificacionAltaTemprana() {
        return justificacionAltaTemprana;
    }

    public void setJustificacionAltaTemprana(String justificacionAltaTemprana) {
        this.justificacionAltaTemprana = justificacionAltaTemprana;
    }

    public String getIndiceCharlson() {
        return indiceCharlson;
    }

    public void setIndiceCharlson(String indiceCharlson) {
        this.indiceCharlson = indiceCharlson;
    }

    public Integer getPeso() {
        return peso;
    }

    public void setPeso(Integer peso) {
        this.peso = peso;
    }

    public AcAuditoria getIdAuditoria() {
        return idAuditoria;
    }

    public void setIdAuditoria(AcAuditoria idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    public CoIpsObj getIps() {
        return ips;
    }

    public void setIps(CoIpsObj ips) {
        this.ips = ips;
    }

    public MaEspecialidad getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(MaEspecialidad especialidad) {
        this.especialidad = especialidad;
    }

    public MaUsuarioSistema getUsuarioSistema() {
        return usuarioSistema;
    }

    public void setUsuarioSistema(MaUsuarioSistema usuarioSistema) {
        this.usuarioSistema = usuarioSistema;
    }

    @Override
    public String toString() {
        return "AcAuditoriasAtenciones{" + "id=" + id + ", numAuditoria=" + numAuditoria + ", codHabilitacionIps=" + codHabilitacionIps + ", ubicacionAtencion=" + ubicacionAtencion + ", camaAtencion=" + camaAtencion + ", conductaAtencion=" + conductaAtencion + ", motivoConsulta=" + motivoConsulta + ", diagnosticoMedico=" + diagnosticoMedico + ", condicion=" + condicion + ", destino=" + destino + ", fecIngresoPaciente=" + fecIngresoPaciente + ", fecEgresoPaciente=" + fecEgresoPaciente + ", obsAtencion=" + obsAtencion + ", descDiagnosticoEgreso=" + descDiagnosticoEgreso + ", fecProcesoAtencion=" + fecProcesoAtencion + ", estanciaProlonga=" + estanciaProlonga + ", codEspecialidad=" + codEspecialidad + ", altoCosto=" + altoCosto + ", patologiaAltoCosto=" + patologiaAltoCosto + ", costoCenso=" + costoCenso + ", usuarioRegistraAtencion=" + usuarioRegistraAtencion + ", altaTemprana=" + altaTemprana + ", justificacionAltaTemprana=" + justificacionAltaTemprana + ", indiceCharlson=" + indiceCharlson + ", peso=" + peso + ", idAuditoria=" + idAuditoria + ", ips=" + ips + ", especialidad=" + especialidad + ", usuarioSistema=" + usuarioSistema + '}';
    }

    
    
}
