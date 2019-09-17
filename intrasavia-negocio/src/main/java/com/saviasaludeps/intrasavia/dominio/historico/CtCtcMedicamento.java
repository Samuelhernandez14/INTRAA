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
public class CtCtcMedicamento extends Auditoria{
    
    private Integer id;
    private int numActa;
    private int numCaso;
    private Date fecActa;
    private Date fecRadicacion;
    private String nomEps;
    private String numActaEps;
    private String tipoDocumento;
    private String documentoAfiliado;
    private String nomAfiliado;
    private String sexo;
    private Date fecNacimiento;
    private String municipioAfiliado;
    private String ipsSedeTratante;
    private String codigoHabilitacion;
    private String numeroHistoriaClinica;
    private String resumenHistoriaClinica;
    private String analisisCaso;
    private Date fecOrdenMedica;
    private String medicoTratante;
    private String registroMedico;
    private String especialidad;
    private String codDiagnostico;
    private String nomDiagnostico;
    private boolean enfermedadAltocosto;
    private String tratamiento;
    private String codServicio;
    private String nomServicio;
    private String posologia;
    private String formaFarmaceutica;
    private String dosisDia;
    private Integer cantidad;
    private Integer tiempoMes;
    private String codigocum;
    private String codServicioHomologo;
    private String nomServicioHomologo;
    private String posologiaHomologo;
    private String formaFarmaHomologo;
    private String dosisDiaHomologo;
    private Integer cantidadHomologo;
    private Integer tiempoMesHomologo;
    private String objetivo;
    private String justificacion;
    private String observacion;
    private String conclusion;
    private String numeroAutorizacion;
    private AfAfiliado afiliado;
    private AuAnexo4Obj anexo4;
    private CoIpsSede ipsSede;
    private MaDiagnostico diagnostico;
    private MaEspecialidad maEspecialidad;
    private MaMunicipio municipio;
    private MaServicio servicio;
    private MaServicio servicioHomologo;

    public CtCtcMedicamento() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getNumActa() {
        return numActa;
    }

    public void setNumActa(int numActa) {
        this.numActa = numActa;
    }

    public int getNumCaso() {
        return numCaso;
    }

    public void setNumCaso(int numCaso) {
        this.numCaso = numCaso;
    }

    public Date getFecActa() {
        return fecActa;
    }

    public void setFecActa(Date fecActa) {
        this.fecActa = fecActa;
    }

    public Date getFecRadicacion() {
        return fecRadicacion;
    }

    public void setFecRadicacion(Date fecRadicacion) {
        this.fecRadicacion = fecRadicacion;
    }

    public String getNomEps() {
        return nomEps;
    }

    public void setNomEps(String nomEps) {
        this.nomEps = nomEps;
    }

    public String getNumActaEps() {
        return numActaEps;
    }

    public void setNumActaEps(String numActaEps) {
        this.numActaEps = numActaEps;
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

    public Date getFecNacimiento() {
        return fecNacimiento;
    }

    public void setFecNacimiento(Date fecNacimiento) {
        this.fecNacimiento = fecNacimiento;
    }

    public String getMunicipioAfiliado() {
        return municipioAfiliado;
    }

    public void setMunicipioAfiliado(String municipioAfiliado) {
        this.municipioAfiliado = municipioAfiliado;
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

    public String getNumeroHistoriaClinica() {
        return numeroHistoriaClinica;
    }

    public void setNumeroHistoriaClinica(String numeroHistoriaClinica) {
        this.numeroHistoriaClinica = numeroHistoriaClinica;
    }

    public String getResumenHistoriaClinica() {
        return resumenHistoriaClinica;
    }

    public void setResumenHistoriaClinica(String resumenHistoriaClinica) {
        this.resumenHistoriaClinica = resumenHistoriaClinica;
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

    public String getRegistroMedico() {
        return registroMedico;
    }

    public void setRegistroMedico(String registroMedico) {
        this.registroMedico = registroMedico;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getCodDiagnostico() {
        return codDiagnostico;
    }

    public void setCodDiagnostico(String codDiagnostico) {
        this.codDiagnostico = codDiagnostico;
    }

    public String getNomDiagnostico() {
        return nomDiagnostico;
    }

    public void setNomDiagnostico(String nomDiagnostico) {
        this.nomDiagnostico = nomDiagnostico;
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

    public String getPosologia() {
        return posologia;
    }

    public void setPosologia(String posologia) {
        this.posologia = posologia;
    }

    public String getFormaFarmaceutica() {
        return formaFarmaceutica;
    }

    public void setFormaFarmaceutica(String formaFarmaceutica) {
        this.formaFarmaceutica = formaFarmaceutica;
    }

    public String getDosisDia() {
        return dosisDia;
    }

    public void setDosisDia(String dosisDia) {
        this.dosisDia = dosisDia;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Integer getTiempoMes() {
        return tiempoMes;
    }

    public void setTiempoMes(Integer tiempoMes) {
        this.tiempoMes = tiempoMes;
    }

    public String getCodigocum() {
        return codigocum;
    }

    public void setCodigocum(String codigocum) {
        this.codigocum = codigocum;
    }

    public String getCodServicioHomologo() {
        return codServicioHomologo;
    }

    public void setCodServicioHomologo(String codServicioHomologo) {
        this.codServicioHomologo = codServicioHomologo;
    }

    public String getNomServicioHomologo() {
        return nomServicioHomologo;
    }

    public void setNomServicioHomologo(String nomServicioHomologo) {
        this.nomServicioHomologo = nomServicioHomologo;
    }

    public String getPosologiaHomologo() {
        return posologiaHomologo;
    }

    public void setPosologiaHomologo(String posologiaHomologo) {
        this.posologiaHomologo = posologiaHomologo;
    }

    public String getFormaFarmaHomologo() {
        return formaFarmaHomologo;
    }

    public void setFormaFarmaHomologo(String formaFarmaHomologo) {
        this.formaFarmaHomologo = formaFarmaHomologo;
    }

    public String getDosisDiaHomologo() {
        return dosisDiaHomologo;
    }

    public void setDosisDiaHomologo(String dosisDiaHomologo) {
        this.dosisDiaHomologo = dosisDiaHomologo;
    }

    public Integer getCantidadHomologo() {
        return cantidadHomologo;
    }

    public void setCantidadHomologo(Integer cantidadHomologo) {
        this.cantidadHomologo = cantidadHomologo;
    }

    public Integer getTiempoMesHomologo() {
        return tiempoMesHomologo;
    }

    public void setTiempoMesHomologo(Integer tiempoMesHomologo) {
        this.tiempoMesHomologo = tiempoMesHomologo;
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

    public String getNumeroAutorizacion() {
        return numeroAutorizacion;
    }

    public void setNumeroAutorizacion(String numeroAutorizacion) {
        this.numeroAutorizacion = numeroAutorizacion;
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

    public MaEspecialidad getMaEspecialidad() {
        return maEspecialidad;
    }

    public void setMaEspecialidad(MaEspecialidad maEspecialidad) {
        this.maEspecialidad = maEspecialidad;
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
        return "CtCtcMedicamentos{" + "id=" + id + ", numActa=" + numActa + ", numCaso=" + numCaso + ", fecActa=" + fecActa + ", fecRadicacion=" + fecRadicacion + ", nomEps=" + nomEps + ", numActaEps=" + numActaEps + ", tipoDocumento=" + tipoDocumento + ", documentoAfiliado=" + documentoAfiliado + ", nomAfiliado=" + nomAfiliado + ", sexo=" + sexo + ", fecNacimiento=" + fecNacimiento + ", municipioAfiliado=" + municipioAfiliado + ", ipsSedeTratante=" + ipsSedeTratante + ", codigoHabilitacion=" + codigoHabilitacion + ", numeroHistoriaClinica=" + numeroHistoriaClinica + ", resumenHistoriaClinica=" + resumenHistoriaClinica + ", analisisCaso=" + analisisCaso + ", fecOrdenMedica=" + fecOrdenMedica + ", medicoTratante=" + medicoTratante + ", registroMedico=" + registroMedico + ", especialidad=" + especialidad + ", codDiagnostico=" + codDiagnostico + ", nomDiagnostico=" + nomDiagnostico + ", enfermedadAltocosto=" + enfermedadAltocosto + ", tratamiento=" + tratamiento + ", codServicio=" + codServicio + ", nomServicio=" + nomServicio + ", posologia=" + posologia + ", formaFarmaceutica=" + formaFarmaceutica + ", dosisDia=" + dosisDia + ", cantidad=" + cantidad + ", tiempoMes=" + tiempoMes + ", codigocum=" + codigocum + ", codServicioHomologo=" + codServicioHomologo + ", nomServicioHomologo=" + nomServicioHomologo + ", posologiaHomologo=" + posologiaHomologo + ", formaFarmaHomologo=" + formaFarmaHomologo + ", dosisDiaHomologo=" + dosisDiaHomologo + ", cantidadHomologo=" + cantidadHomologo + ", tiempoMesHomologo=" + tiempoMesHomologo + ", objetivo=" + objetivo + ", justificacion=" + justificacion + ", observacion=" + observacion + ", conclusion=" + conclusion + ", numeroAutorizacion=" + numeroAutorizacion + ", afiliado=" + afiliado + ", anexo4=" + anexo4 + ", ipsSede=" + ipsSede + ", diagnostico=" + diagnostico + ", maEspecialidad=" + maEspecialidad + ", municipio=" + municipio + ", servicio=" + servicio + ", servicioHomologo=" + servicioHomologo + '}';
    }
    
}
