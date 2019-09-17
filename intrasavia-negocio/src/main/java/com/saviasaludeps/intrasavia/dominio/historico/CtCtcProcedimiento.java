/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class CtCtcProcedimiento extends Auditoria{

    private Integer id;
    private String nomEps;
    private String tipoDocumento;
    private String documentoAfiliado;
    private String nomAfiliado;
    private String sexo;
    private Date fechaNacimiento;
    private String municipioAfiliado;
    private Date fecRadicacion;
    private int numeroActa;
    private int numeroCaso;
    private Date fecActa;
    private String numActaeps;
    private String ipsSedeTratante;
    private String codigoHabilitacion;
    private String numHistoriaClinica;
    private String resHistoriaClinica;
    private String analisisCaso;
    private Date fecOrdenMedica;
    private String medicoTratante;
    private String regMedico;
    private String nomEspecialidad;
    private String nomDiagnostico;
    private String codDiagnostico;
    private boolean enfermedadAltocosto;
    private String tratamiento;
    private String codServicio;
    private String nomServicio;
    private Integer frecuenciaUso;
    private Integer cantidad;
    private String nomServicioHomologo;
    private String codServicioHomologo;
    private Integer frecuenciaHomologo;
    private Integer cantidadHomologo;
    private Integer pactObjUnicoHomologo;
    private Integer pactObjReptHomologo;
    private Integer pactMotivoHomologo;
    private String objetivo;
    private String justificacion;
    private String observacion;
    private String conclusion;
    private String numAutorizacion;
    private AfAfiliado afiliado;
    private AuAnexo4Obj anexo4;
    private CoIpsSede ipsSede;
    private MaDiagnostico diagnostico;
    private MaEspecialidad especialidad;
    private MaMunicipio municipio;
    private MaServicio servicio;
    private MaServicio servicioHomologo;

    public CtCtcProcedimiento() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNomEps() {
        return nomEps;
    }

    public void setNomEps(String nomEps) {
        this.nomEps = nomEps;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getDocumentoAfiliado() {
        return documentoAfiliado;
    }

    public void setDocumentoAfiliado(String documentoAfiliado) {
        this.documentoAfiliado = documentoAfiliado;
    }

    public String getNomAfiliado() {
        return nomAfiliado;
    }

    public void setNomAfiliado(String nomAfiliado) {
        this.nomAfiliado = nomAfiliado;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getMunicipioAfiliado() {
        return municipioAfiliado;
    }

    public void setMunicipioAfiliado(String municipioAfiliado) {
        this.municipioAfiliado = municipioAfiliado;
    }

    public Date getFecRadicacion() {
        return fecRadicacion;
    }

    public void setFecRadicacion(Date fecRadicacion) {
        this.fecRadicacion = fecRadicacion;
    }

    public int getNumeroActa() {
        return numeroActa;
    }

    public void setNumeroActa(int numeroActa) {
        this.numeroActa = numeroActa;
    }

    public int getNumeroCaso() {
        return numeroCaso;
    }

    public void setNumeroCaso(int numeroCaso) {
        this.numeroCaso = numeroCaso;
    }

    public Date getFecActa() {
        return fecActa;
    }

    public void setFecActa(Date fecActa) {
        this.fecActa = fecActa;
    }

    public String getNumActaeps() {
        return numActaeps;
    }

    public void setNumActaeps(String numActaeps) {
        this.numActaeps = numActaeps;
    }

    public String getIpsSedeTratante() {
        return ipsSedeTratante;
    }

    public void setIpsSedeTratante(String ipsSedeTratante) {
        this.ipsSedeTratante = ipsSedeTratante;
    }

    public String getCodigoHabilitacion() {
        return codigoHabilitacion;
    }

    public void setCodigoHabilitacion(String codigoHabilitacion) {
        this.codigoHabilitacion = codigoHabilitacion;
    }

    public String getNumHistoriaClinica() {
        return numHistoriaClinica;
    }

    public void setNumHistoriaClinica(String numHistoriaClinica) {
        this.numHistoriaClinica = numHistoriaClinica;
    }

    public String getResHistoriaClinica() {
        return resHistoriaClinica;
    }

    public void setResHistoriaClinica(String resHistoriaClinica) {
        this.resHistoriaClinica = resHistoriaClinica;
    }

    public String getAnalisisCaso() {
        return analisisCaso;
    }

    public void setAnalisisCaso(String analisisCaso) {
        this.analisisCaso = analisisCaso;
    }

    public Date getFecOrdenMedica() {
        return fecOrdenMedica;
    }

    public void setFecOrdenMedica(Date fecOrdenMedica) {
        this.fecOrdenMedica = fecOrdenMedica;
    }

    public String getMedicoTratante() {
        return medicoTratante;
    }

    public void setMedicoTratante(String medicoTratante) {
        this.medicoTratante = medicoTratante;
    }

    public String getRegMedico() {
        return regMedico;
    }

    public void setRegMedico(String regMedico) {
        this.regMedico = regMedico;
    }

    public String getNomEspecialidad() {
        return nomEspecialidad;
    }

    public void setNomEspecialidad(String nomEspecialidad) {
        this.nomEspecialidad = nomEspecialidad;
    }

    public String getNomDiagnostico() {
        return nomDiagnostico;
    }

    public void setNomDiagnostico(String nomDiagnostico) {
        this.nomDiagnostico = nomDiagnostico;
    }

    public String getCodDiagnostico() {
        return codDiagnostico;
    }

    public void setCodDiagnostico(String codDiagnostico) {
        this.codDiagnostico = codDiagnostico;
    }

    public boolean isEnfermedadAltocosto() {
        return enfermedadAltocosto;
    }

    public void setEnfermedadAltocosto(boolean enfermedadAltocosto) {
        this.enfermedadAltocosto = enfermedadAltocosto;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getNomServicio() {
        return nomServicio;
    }

    public void setNomServicio(String nomServicio) {
        this.nomServicio = nomServicio;
    }

    public Integer getFrecuenciaUso() {
        return frecuenciaUso;
    }

    public void setFrecuenciaUso(Integer frecuenciaUso) {
        this.frecuenciaUso = frecuenciaUso;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public String getNomServicioHomologo() {
        return nomServicioHomologo;
    }

    public void setNomServicioHomologo(String nomServicioHomologo) {
        this.nomServicioHomologo = nomServicioHomologo;
    }

    public String getCodServicioHomologo() {
        return codServicioHomologo;
    }

    public void setCodServicioHomologo(String codServicioHomologo) {
        this.codServicioHomologo = codServicioHomologo;
    }

    public Integer getFrecuenciaHomologo() {
        return frecuenciaHomologo;
    }

    public void setFrecuenciaHomologo(Integer frecuenciaHomologo) {
        this.frecuenciaHomologo = frecuenciaHomologo;
    }

    public Integer getCantidadHomologo() {
        return cantidadHomologo;
    }

    public void setCantidadHomologo(Integer cantidadHomologo) {
        this.cantidadHomologo = cantidadHomologo;
    }

    public Integer getPactObjUnicoHomologo() {
        return pactObjUnicoHomologo;
    }

    public void setPactObjUnicoHomologo(Integer pactObjUnicoHomologo) {
        this.pactObjUnicoHomologo = pactObjUnicoHomologo;
    }

    public Integer getPactObjReptHomologo() {
        return pactObjReptHomologo;
    }

    public void setPactObjReptHomologo(Integer pactObjReptHomologo) {
        this.pactObjReptHomologo = pactObjReptHomologo;
    }

    public Integer getPactMotivoHomologo() {
        return pactMotivoHomologo;
    }

    public void setPactMotivoHomologo(Integer pactMotivoHomologo) {
        this.pactMotivoHomologo = pactMotivoHomologo;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public String getJustificacion() {
        return justificacion;
    }

    public void setJustificacion(String justificacion) {
        this.justificacion = justificacion;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getConclusion() {
        return conclusion;
    }

    public void setConclusion(String conclusion) {
        this.conclusion = conclusion;
    }

    public String getNumAutorizacion() {
        return numAutorizacion;
    }

    public void setNumAutorizacion(String numAutorizacion) {
        this.numAutorizacion = numAutorizacion;
    }

    public AfAfiliado getAfiliado() {
        return afiliado;
    }

    public void setAfiliado(AfAfiliado afiliado) {
        this.afiliado = afiliado;
    }

    public AuAnexo4Obj getAnexo4() {
        return anexo4;
    }

    public void setAnexo4(AuAnexo4Obj anexo4) {
        this.anexo4 = anexo4;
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

    public MaServicio getServicioHomologo() {
        return servicioHomologo;
    }

    public void setServicioHomologo(MaServicio servicioHomologo) {
        this.servicioHomologo = servicioHomologo;
    }

    
    
    @Override
    public String toString() {
        return "CtCtcProcedimientos{" + "id=" + id + ", nomEps=" + nomEps + ", tipoDocumento=" + tipoDocumento + ", documentoAfiliado=" + documentoAfiliado + ", nomAfiliado=" + nomAfiliado + ", sexo=" + sexo + ", fechaNacimiento=" + fechaNacimiento + ", municipioAfiliado=" + municipioAfiliado + ", fecRadicacion=" + fecRadicacion + ", numeroActa=" + numeroActa + ", numeroCaso=" + numeroCaso + ", fecActa=" + fecActa + ", numActaeps=" + numActaeps + ", ipsSedeTratante=" + ipsSedeTratante + ", codigoHabilitacion=" + codigoHabilitacion + ", numHistoriaClinica=" + numHistoriaClinica + ", resHistoriaClinica=" + resHistoriaClinica + ", analisisCaso=" + analisisCaso + ", fecOrdenMedica=" + fecOrdenMedica + ", medicoTratante=" + medicoTratante + ", regMedico=" + regMedico + ", nomEspecialidad=" + nomEspecialidad + ", nomDiagnostico=" + nomDiagnostico + ", codDiagnostico=" + codDiagnostico + ", enfermedadAltocosto=" + enfermedadAltocosto + ", tratamiento=" + tratamiento + ", codServicio=" + codServicio + ", nomServicio=" + nomServicio + ", frecuenciaUso=" + frecuenciaUso + ", cantidad=" + cantidad + ", nomServicioHomologo=" + nomServicioHomologo + ", codServicioHomologo=" + codServicioHomologo + ", frecuenciaHomologo=" + frecuenciaHomologo + ", cantidadHomologo=" + cantidadHomologo + ", pactObjUnicoHomologo=" + pactObjUnicoHomologo + ", pactObjReptHomologo=" + pactObjReptHomologo + ", pactMotivoHomologo=" + pactMotivoHomologo + ", objetivo=" + objetivo + ", justificacion=" + justificacion + ", observacion=" + observacion + ", conclusion=" + conclusion + ", numAutorizacion=" + numAutorizacion + ", afiliado=" + afiliado + ", anexo4=" + anexo4 + ", ipsSede=" + ipsSede + ", diagnostico=" + diagnostico + ", especialidad=" + especialidad + ", municipio=" + municipio + ", servicio=" + servicio + ", servicioHomologo=" + servicioHomologo + '}';
    }

    
}
