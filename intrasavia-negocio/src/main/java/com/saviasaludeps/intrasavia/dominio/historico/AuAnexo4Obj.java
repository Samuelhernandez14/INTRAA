/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class AuAnexo4Obj extends Auditoria {

    private Integer id;
    private String numeroDeSolicitud;
    private String autorizacion;
    private String contratoAfil;
    private String codHabilitacionSede;
    private Date fechaYHoraSolicitud;
    private Date fechaAutorizacion;
    private String tipoAutorizacion;
    private String codEps;
    private String nombreEps;
    private String primerApe;
    private String segundoApe;
    private String primerNom;
    private String segundoNom;
    private String codTipoDocumento;
    private String docAfiliado;
    private Date fechaNacAfil;
    private String codGenero;
    private String direccionafiliado;
    private String nomDeparAfil;
    private String nomCiudadAfil;
    private String telresAfil;
    private String emailAfil;
    private String ubicacionDePaciente;
    private String guia;
    private Integer cantidadAut;
    private String codServicio;
    private String codGrupo;
    private String observaciones;
    private String descrServicio;
    private String codDiagnostico;
    private String descrDiagnostico;
    private String codEspecialidad;
    private BigDecimal valorCopago;
    private BigDecimal valorCuotaModeradora;
    private String nombreSolicitante;
    private String telefonoSolicitante;
    private String cargoSolicitante;
    private String celularSolicitante;
    private Integer semanasAfiliado;
    private String regimen;
    private String cama;
    private String usuarioAutoriza;
    private String ordenPaga;
    private String notaAuditor;
    private Date fechaProcesoNota;
    private AfAfiliado afiliado;
    private AuAnexo3Obj anexo3;
    private CoIpsSede ipsSede;
    private MaDiagnostico diagnostico;
    private MaEspecialidad especialidad;
    private MaGrupoServicio grupoServicio;
    private MaMunicipio municipio;
    private MaServicio servicio;
    private List<CrContacto> crContactosList;
    private List<AuAnexo4AnexosObj> auAnexo4AnexosList;

    public AuAnexo4Obj() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumeroDeSolicitud() {
        return numeroDeSolicitud;
    }

    public void setNumeroDeSolicitud(String numeroDeSolicitud) {
        this.numeroDeSolicitud = numeroDeSolicitud;
    }

    public String getAutorizacion() {
        return autorizacion;
    }

    public void setAutorizacion(String autorizacion) {
        this.autorizacion = autorizacion;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getCodHabilitacionSede() {
        return codHabilitacionSede;
    }

    public void setCodHabilitacionSede(String codHabilitacionSede) {
        this.codHabilitacionSede = codHabilitacionSede;
    }

    public Date getFechaYHoraSolicitud() {
        return fechaYHoraSolicitud;
    }

    public void setFechaYHoraSolicitud(Date fechaYHoraSolicitud) {
        this.fechaYHoraSolicitud = fechaYHoraSolicitud;
    }

    public Date getFechaAutorizacion() {
        return fechaAutorizacion;
    }

    public void setFechaAutorizacion(Date fechaAutorizacion) {
        this.fechaAutorizacion = fechaAutorizacion;
    }

    public String getTipoAutorizacion() {
        return tipoAutorizacion;
    }

    public void setTipoAutorizacion(String tipoAutorizacion) {
        this.tipoAutorizacion = tipoAutorizacion;
    }

    public String getCodEps() {
        return codEps;
    }

    public void setCodEps(String codEps) {
        this.codEps = codEps;
    }

    public String getNombreEps() {
        return nombreEps;
    }

    public void setNombreEps(String nombreEps) {
        this.nombreEps = nombreEps;
    }

    public String getPrimerApe() {
        return primerApe;
    }

    public void setPrimerApe(String primerApe) {
        this.primerApe = primerApe;
    }

    public String getSegundoApe() {
        return segundoApe;
    }

    public void setSegundoApe(String segundoApe) {
        this.segundoApe = segundoApe;
    }

    public String getPrimerNom() {
        return primerNom;
    }

    public void setPrimerNom(String primerNom) {
        this.primerNom = primerNom;
    }

    public String getSegundoNom() {
        return segundoNom;
    }

    public void setSegundoNom(String segundoNom) {
        this.segundoNom = segundoNom;
    }

    public String getCodTipoDocumento() {
        return codTipoDocumento;
    }

    public void setCodTipoDocumento(String codTipoDocumento) {
        this.codTipoDocumento = codTipoDocumento;
    }

    public String getDocAfiliado() {
        return docAfiliado;
    }

    public void setDocAfiliado(String docAfiliado) {
        this.docAfiliado = docAfiliado;
    }

    public Date getFechaNacAfil() {
        return fechaNacAfil;
    }

    public void setFechaNacAfil(Date fechaNacAfil) {
        this.fechaNacAfil = fechaNacAfil;
    }

    public String getCodGenero() {
        return codGenero;
    }

    public void setCodGenero(String codGenero) {
        this.codGenero = codGenero;
    }

    public String getDireccionafiliado() {
        return direccionafiliado;
    }

    public void setDireccionafiliado(String direccionafiliado) {
        this.direccionafiliado = direccionafiliado;
    }

    public String getNomDeparAfil() {
        return nomDeparAfil;
    }

    public void setNomDeparAfil(String nomDeparAfil) {
        this.nomDeparAfil = nomDeparAfil;
    }

    public String getNomCiudadAfil() {
        return nomCiudadAfil;
    }

    public void setNomCiudadAfil(String nomCiudadAfil) {
        this.nomCiudadAfil = nomCiudadAfil;
    }

    public String getTelresAfil() {
        return telresAfil;
    }

    public void setTelresAfil(String telresAfil) {
        this.telresAfil = telresAfil;
    }

    public String getEmailAfil() {
        return emailAfil;
    }

    public void setEmailAfil(String emailAfil) {
        this.emailAfil = emailAfil;
    }

    public String getUbicacionDePaciente() {
        return ubicacionDePaciente;
    }

    public void setUbicacionDePaciente(String ubicacionDePaciente) {
        this.ubicacionDePaciente = ubicacionDePaciente;
    }

    public String getGuia() {
        return guia;
    }

    public void setGuia(String guia) {
        this.guia = guia;
    }

    public Integer getCantidadAut() {
        return cantidadAut;
    }

    public void setCantidadAut(Integer cantidadAut) {
        this.cantidadAut = cantidadAut;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getCodGrupo() {
        return codGrupo;
    }

    public void setCodGrupo(String codGrupo) {
        this.codGrupo = codGrupo;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getDescrServicio() {
        return descrServicio;
    }

    public void setDescrServicio(String descrServicio) {
        this.descrServicio = descrServicio;
    }

    public String getCodDiagnostico() {
        return codDiagnostico;
    }

    public void setCodDiagnostico(String codDiagnostico) {
        this.codDiagnostico = codDiagnostico;
    }

    public String getDescrDiagnostico() {
        return descrDiagnostico;
    }

    public void setDescrDiagnostico(String descrDiagnostico) {
        this.descrDiagnostico = descrDiagnostico;
    }

    public String getCodEspecialidad() {
        return codEspecialidad;
    }

    public void setCodEspecialidad(String codEspecialidad) {
        this.codEspecialidad = codEspecialidad;
    }

    public BigDecimal getValorCopago() {
        return valorCopago;
    }

    public void setValorCopago(BigDecimal valorCopago) {
        this.valorCopago = valorCopago;
    }

    public BigDecimal getValorCuotaModeradora() {
        return valorCuotaModeradora;
    }

    public void setValorCuotaModeradora(BigDecimal valorCuotaModeradora) {
        this.valorCuotaModeradora = valorCuotaModeradora;
    }

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public String getTelefonoSolicitante() {
        return telefonoSolicitante;
    }

    public void setTelefonoSolicitante(String telefonoSolicitante) {
        this.telefonoSolicitante = telefonoSolicitante;
    }

    public String getCargoSolicitante() {
        return cargoSolicitante;
    }

    public void setCargoSolicitante(String cargoSolicitante) {
        this.cargoSolicitante = cargoSolicitante;
    }

    public String getCelularSolicitante() {
        return celularSolicitante;
    }

    public void setCelularSolicitante(String celularSolicitante) {
        this.celularSolicitante = celularSolicitante;
    }

    public Integer getSemanasAfiliado() {
        return semanasAfiliado;
    }

    public void setSemanasAfiliado(Integer semanasAfiliado) {
        this.semanasAfiliado = semanasAfiliado;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public String getCama() {
        return cama;
    }

    public void setCama(String cama) {
        this.cama = cama;
    }

    public String getUsuarioAutoriza() {
        return usuarioAutoriza;
    }

    public void setUsuarioAutoriza(String usuarioAutoriza) {
        this.usuarioAutoriza = usuarioAutoriza;
    }

    public String getOrdenPaga() {
        return ordenPaga;
    }

    public void setOrdenPaga(String ordenPaga) {
        this.ordenPaga = ordenPaga;
    }

    public String getNotaAuditor() {
        return notaAuditor;
    }

    public void setNotaAuditor(String notaAuditor) {
        this.notaAuditor = notaAuditor;
    }

    public Date getFechaProcesoNota() {
        return fechaProcesoNota;
    }

    public void setFechaProcesoNota(Date fechaProcesoNota) {
        this.fechaProcesoNota = fechaProcesoNota;
    }

    public AfAfiliado getAfiliado() {
        return afiliado;
    }

    public void setAfiliado(AfAfiliado afiliado) {
        this.afiliado = afiliado;
    }

    public AuAnexo3Obj getAnexo3() {
        return anexo3;
    }

    public void setAnexo3(AuAnexo3Obj anexo3) {
        this.anexo3 = anexo3;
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

    public MaEspecialidad getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(MaEspecialidad especialidad) {
        this.especialidad = especialidad;
    }

    public MaGrupoServicio getGrupoServicio() {
        return grupoServicio;
    }

    public void setGrupoServicio(MaGrupoServicio grupoServicio) {
        this.grupoServicio = grupoServicio;
    }

    public MaMunicipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(MaMunicipio municipio) {
        this.municipio = municipio;
    }

    public MaServicio getServicio() {
        return servicio;
    }

    public void setServicio(MaServicio servicio) {
        this.servicio = servicio;
    }

    public List<CrContacto> getCrContactosList() {
        return crContactosList;
    }

    public void setCrContactosList(List<CrContacto> crContactosList) {
        this.crContactosList = crContactosList;
    }

    public List<AuAnexo4AnexosObj> getAuAnexo4AnexosList() {
        return auAnexo4AnexosList;
    }

    public void setAuAnexo4AnexosList(List<AuAnexo4AnexosObj> auAnexo4AnexosList) {
        this.auAnexo4AnexosList = auAnexo4AnexosList;
    }

    @Override
    public String toString() {
        return "AuAnexo4{" + "id=" + id + ", numeroDeSolicitud=" + numeroDeSolicitud + ", autorizacion=" + autorizacion + ", contratoAfil=" + contratoAfil + ", codHabilitacionSede=" + codHabilitacionSede + ", fechaYHoraSolicitud=" + fechaYHoraSolicitud + ", fechaAutorizacion=" + fechaAutorizacion + ", tipoAutorizacion=" + tipoAutorizacion + ", codEps=" + codEps + ", nombreEps=" + nombreEps + ", primerApe=" + primerApe + ", segundoApe=" + segundoApe + ", primerNom=" + primerNom + ", segundoNom=" + segundoNom + ", codTipoDocumento=" + codTipoDocumento + ", docAfiliado=" + docAfiliado + ", fechaNacAfil=" + fechaNacAfil + ", codGenero=" + codGenero + ", direccionafiliado=" + direccionafiliado + ", nomDeparAfil=" + nomDeparAfil + ", nomCiudadAfil=" + nomCiudadAfil + ", telresAfil=" + telresAfil + ", emailAfil=" + emailAfil + ", ubicacionDePaciente=" + ubicacionDePaciente + ", guia=" + guia + ", cantidadAut=" + cantidadAut + ", codServicio=" + codServicio + ", codGrupo=" + codGrupo + ", observaciones=" + observaciones + ", descrServicio=" + descrServicio + ", codDiagnostico=" + codDiagnostico + ", descrDiagnostico=" + descrDiagnostico + ", codEspecialidad=" + codEspecialidad + ", valorCopago=" + valorCopago + ", valorCuotaModeradora=" + valorCuotaModeradora + ", nombreSolicitante=" + nombreSolicitante + ", telefonoSolicitante=" + telefonoSolicitante + ", cargoSolicitante=" + cargoSolicitante + ", celularSolicitante=" + celularSolicitante + ", semanasAfiliado=" + semanasAfiliado + ", regimen=" + regimen + ", cama=" + cama + ", usuarioAutoriza=" + usuarioAutoriza + ", ordenPaga=" + ordenPaga + ", notaAuditor=" + notaAuditor + ", fechaProcesoNota=" + fechaProcesoNota + ", afiliado=" + afiliado + ", anexo3=" + anexo3 + ", ipsSede=" + ipsSede + ", diagnostico=" + diagnostico + ", especialidad=" + especialidad + ", grupoServicio=" + grupoServicio + ", municipio=" + municipio + ", servicio=" + servicio + ", crContactosList=" + crContactosList + ", auAnexo4AnexosList=" + auAnexo4AnexosList + '}';
    }

}
