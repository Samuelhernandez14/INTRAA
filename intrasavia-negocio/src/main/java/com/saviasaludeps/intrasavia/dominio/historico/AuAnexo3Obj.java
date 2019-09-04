/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class AuAnexo3Obj extends Auditoria{

    private Integer id;
    private String contratoAfil;
    private String codHabilitacionSede;
    private String autorizacion;
    private String numeroDeSolicitud;
    private Date fechaYHora;
    private String nomDepartamento;
    private String nomMunicipio;
    private String codEps;
    private String primerApellido;
    private String segundoApellido;
    private String primerNombre;
    private String segundoNombre;
    private String codTipoDocumento;
    private String documentoAfiliado;
    private Date fechaNacimientoAfiliado;
    private String codGenero;
    private String codMunicipioAfiliado;
    private String direccionAfiliado;
    private String telefonoResidenciaAfiliado;
    private String telefonoContacto;
    private String correoAfiliado;
    private String planAnexo3;
    private String motivoConsulta;
    private String tipoDeServiciosSolicitados;
    private String prioridadDeLaAutorizacion;
    private String ubicacionDePaciente;
    private String guia;
    private String codServicio;
    private String justificacionClinica;
    private Integer cantidad;
    private String descServicio;
    private String codDiagnostico;
    private String descDiagnostico;
    private String codDiagnosticoRelacionado1;
    private String descDiagnosticoRelacionado1;
    private String codDiagnosticoRelacionado2;
    private String descDiagnosticoRelacionado2;
    private String nombreSolicitante;
    private String cargoSolicitante;
    private String telefonoSolicitante;
    private String celularSolicitante;
    private String estadoSolicitud;
    private String cama;
    private String nombreUsuarioIngresaAlSistema;
    private AfAfiliado afiliado;
    private CoIpsSede ipsSede;
    private MaDiagnostico diagnostico;
    private MaDiagnostico diagnostico1;
    private MaDiagnostico diagnostico2;
    private MaMunicipio municipio;
    private MaServicio servicio;
    private List<AuAnexo4Obj> auAnexo4List;

    public AuAnexo3Obj() {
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

    public String getCodHabilitacionSede() {
        return codHabilitacionSede;
    }

    public void setCodHabilitacionSede(String codHabilitacionSede) {
        this.codHabilitacionSede = codHabilitacionSede;
    }

    public String getAutorizacion() {
        return autorizacion;
    }

    public void setAutorizacion(String autorizacion) {
        this.autorizacion = autorizacion;
    }

    public String getNumeroDeSolicitud() {
        return numeroDeSolicitud;
    }

    public void setNumeroDeSolicitud(String numeroDeSolicitud) {
        this.numeroDeSolicitud = numeroDeSolicitud;
    }

    public Date getFechaYHora() {
        return fechaYHora;
    }

    public void setFechaYHora(Date fechaYHora) {
        this.fechaYHora = fechaYHora;
    }

    public String getNomDepartamento() {
        return nomDepartamento;
    }

    public void setNomDepartamento(String nomDepartamento) {
        this.nomDepartamento = nomDepartamento;
    }

    public String getNomMunicipio() {
        return nomMunicipio;
    }

    public void setNomMunicipio(String nomMunicipio) {
        this.nomMunicipio = nomMunicipio;
    }

    public String getCodEps() {
        return codEps;
    }

    public void setCodEps(String codEps) {
        this.codEps = codEps;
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

    public String getCodTipoDocumento() {
        return codTipoDocumento;
    }

    public void setCodTipoDocumento(String codTipoDocumento) {
        this.codTipoDocumento = codTipoDocumento;
    }

    public String getDocumentoAfiliado() {
        return documentoAfiliado;
    }

    public void setDocumentoAfiliado(String documentoAfiliado) {
        this.documentoAfiliado = documentoAfiliado;
    }

    public Date getFechaNacimientoAfiliado() {
        return fechaNacimientoAfiliado;
    }

    public void setFechaNacimientoAfiliado(Date fechaNacimientoAfiliado) {
        this.fechaNacimientoAfiliado = fechaNacimientoAfiliado;
    }

    public String getCodGenero() {
        return codGenero;
    }

    public void setCodGenero(String codGenero) {
        this.codGenero = codGenero;
    }

    public String getCodMunicipioAfiliado() {
        return codMunicipioAfiliado;
    }

    public void setCodMunicipioAfiliado(String codMunicipioAfiliado) {
        this.codMunicipioAfiliado = codMunicipioAfiliado;
    }

    public String getDireccionAfiliado() {
        return direccionAfiliado;
    }

    public void setDireccionAfiliado(String direccionAfiliado) {
        this.direccionAfiliado = direccionAfiliado;
    }

    public String getTelefonoResidenciaAfiliado() {
        return telefonoResidenciaAfiliado;
    }

    public void setTelefonoResidenciaAfiliado(String telefonoResidenciaAfiliado) {
        this.telefonoResidenciaAfiliado = telefonoResidenciaAfiliado;
    }

    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    public String getCorreoAfiliado() {
        return correoAfiliado;
    }

    public void setCorreoAfiliado(String correoAfiliado) {
        this.correoAfiliado = correoAfiliado;
    }

    public String getPlanAnexo3() {
        return planAnexo3;
    }

    public void setPlanAnexo3(String planAnexo3) {
        this.planAnexo3 = planAnexo3;
    }

    public String getMotivoConsulta() {
        return motivoConsulta;
    }

    public void setMotivoConsulta(String motivoConsulta) {
        this.motivoConsulta = motivoConsulta;
    }

    public String getTipoDeServiciosSolicitados() {
        return tipoDeServiciosSolicitados;
    }

    public void setTipoDeServiciosSolicitados(String tipoDeServiciosSolicitados) {
        this.tipoDeServiciosSolicitados = tipoDeServiciosSolicitados;
    }

    public String getPrioridadDeLaAutorizacion() {
        return prioridadDeLaAutorizacion;
    }

    public void setPrioridadDeLaAutorizacion(String prioridadDeLaAutorizacion) {
        this.prioridadDeLaAutorizacion = prioridadDeLaAutorizacion;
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

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getJustificacionClinica() {
        return justificacionClinica;
    }

    public void setJustificacionClinica(String justificacionClinica) {
        this.justificacionClinica = justificacionClinica;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public String getDescServicio() {
        return descServicio;
    }

    public void setDescServicio(String descServicio) {
        this.descServicio = descServicio;
    }

    public String getCodDiagnostico() {
        return codDiagnostico;
    }

    public void setCodDiagnostico(String codDiagnostico) {
        this.codDiagnostico = codDiagnostico;
    }

    public String getDescDiagnostico() {
        return descDiagnostico;
    }

    public void setDescDiagnostico(String descDiagnostico) {
        this.descDiagnostico = descDiagnostico;
    }

    public String getCodDiagnosticoRelacionado1() {
        return codDiagnosticoRelacionado1;
    }

    public void setCodDiagnosticoRelacionado1(String codDiagnosticoRelacionado1) {
        this.codDiagnosticoRelacionado1 = codDiagnosticoRelacionado1;
    }

    public String getDescDiagnosticoRelacionado1() {
        return descDiagnosticoRelacionado1;
    }

    public void setDescDiagnosticoRelacionado1(String descDiagnosticoRelacionado1) {
        this.descDiagnosticoRelacionado1 = descDiagnosticoRelacionado1;
    }

    public String getCodDiagnosticoRelacionado2() {
        return codDiagnosticoRelacionado2;
    }

    public void setCodDiagnosticoRelacionado2(String codDiagnosticoRelacionado2) {
        this.codDiagnosticoRelacionado2 = codDiagnosticoRelacionado2;
    }

    public String getDescDiagnosticoRelacionado2() {
        return descDiagnosticoRelacionado2;
    }

    public void setDescDiagnosticoRelacionado2(String descDiagnosticoRelacionado2) {
        this.descDiagnosticoRelacionado2 = descDiagnosticoRelacionado2;
    }

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public String getCargoSolicitante() {
        return cargoSolicitante;
    }

    public void setCargoSolicitante(String cargoSolicitante) {
        this.cargoSolicitante = cargoSolicitante;
    }

    public String getTelefonoSolicitante() {
        return telefonoSolicitante;
    }

    public void setTelefonoSolicitante(String telefonoSolicitante) {
        this.telefonoSolicitante = telefonoSolicitante;
    }

    public String getCelularSolicitante() {
        return celularSolicitante;
    }

    public void setCelularSolicitante(String celularSolicitante) {
        this.celularSolicitante = celularSolicitante;
    }

    public String getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public void setEstadoSolicitud(String estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }

    public String getCama() {
        return cama;
    }

    public void setCama(String cama) {
        this.cama = cama;
    }

    public String getNombreUsuarioIngresaAlSistema() {
        return nombreUsuarioIngresaAlSistema;
    }

    public void setNombreUsuarioIngresaAlSistema(String nombreUsuarioIngresaAlSistema) {
        this.nombreUsuarioIngresaAlSistema = nombreUsuarioIngresaAlSistema;
    }

    public AfAfiliado getAfiliado() {
        return afiliado;
    }

    public void setAfiliado(AfAfiliado afiliado) {
        this.afiliado = afiliado;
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

    public List<AuAnexo4Obj> getAuAnexo4List() {
        return auAnexo4List;
    }

    public void setAuAnexo4List(List<AuAnexo4Obj> auAnexo4List) {
        this.auAnexo4List = auAnexo4List;
    }

    @Override
    public String toString() {
        return "AuAnexo3{" + "id=" + id + ", contratoAfil=" + contratoAfil + ", codHabilitacionSede=" + codHabilitacionSede + ", autorizacion=" + autorizacion + ", numeroDeSolicitud=" + numeroDeSolicitud + ", fechaYHora=" + fechaYHora + ", nomDepartamento=" + nomDepartamento + ", nomMunicipio=" + nomMunicipio + ", codEps=" + codEps + ", primerApellido=" + primerApellido + ", segundoApellido=" + segundoApellido + ", primerNombre=" + primerNombre + ", segundoNombre=" + segundoNombre + ", codTipoDocumento=" + codTipoDocumento + ", documentoAfiliado=" + documentoAfiliado + ", fechaNacimientoAfiliado=" + fechaNacimientoAfiliado + ", codGenero=" + codGenero + ", codMunicipioAfiliado=" + codMunicipioAfiliado + ", direccionAfiliado=" + direccionAfiliado + ", telefonoResidenciaAfiliado=" + telefonoResidenciaAfiliado + ", telefonoContacto=" + telefonoContacto + ", correoAfiliado=" + correoAfiliado + ", planAnexo3=" + planAnexo3 + ", motivoConsulta=" + motivoConsulta + ", tipoDeServiciosSolicitados=" + tipoDeServiciosSolicitados + ", prioridadDeLaAutorizacion=" + prioridadDeLaAutorizacion + ", ubicacionDePaciente=" + ubicacionDePaciente + ", guia=" + guia + ", codServicio=" + codServicio + ", justificacionClinica=" + justificacionClinica + ", cantidad=" + cantidad + ", descServicio=" + descServicio + ", codDiagnostico=" + codDiagnostico + ", descDiagnostico=" + descDiagnostico + ", codDiagnosticoRelacionado1=" + codDiagnosticoRelacionado1 + ", descDiagnosticoRelacionado1=" + descDiagnosticoRelacionado1 + ", codDiagnosticoRelacionado2=" + codDiagnosticoRelacionado2 + ", descDiagnosticoRelacionado2=" + descDiagnosticoRelacionado2 + ", nombreSolicitante=" + nombreSolicitante + ", cargoSolicitante=" + cargoSolicitante + ", telefonoSolicitante=" + telefonoSolicitante + ", celularSolicitante=" + celularSolicitante + ", estadoSolicitud=" + estadoSolicitud + ", cama=" + cama + ", nombreUsuarioIngresaAlSistema=" + nombreUsuarioIngresaAlSistema + ", afiliado=" + afiliado + ", ipsSede=" + ipsSede + ", diagnostico=" + diagnostico + ", diagnostico1=" + diagnostico1 + ", diagnostico2=" + diagnostico2 + ", municipio=" + municipio + ", servicio=" + servicio + ", auAnexo4List=" + auAnexo4List + '}';
    }
    
    

       
}
