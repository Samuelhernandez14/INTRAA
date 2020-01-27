/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.recobrostutela;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Fabian Coronel
 */
public class RecobroTutela extends Auditoria {

    
    private Integer id;
    
    private String autorizacion;
    private String regimen;
    private String tipoDocumento;
    private String documentoAfiliado;
    private String primerNombre;
    private String segundoNombre;
    private String primerApellido;
    private String segundoApellido;
    private String codSexo;
    private String edadCal;
    private String municipio;
    private String region;
    private String cobertura;
    private String prioridad;
    private String razonSocialIpsOrigen;
    private String municipioIpsOrigen;
    private String regionIpsOrigen;
    private String razonSocialIpsAsignada;
    private String municipioIpsAsignada;
    private String regionIpsAsignada;
    private String codDx;
    private String diagnostico;
    private String tecnologia;
    private String costoTotal;
    private String cantidadServicios;
  
    private String tutelaIntegra;
    private String redicadoJudicialFallo;
    private String resumenFallo;
    private String dxTutela;
    private String numeroPrescripcionMipres;
    private String detallePrescripcion;
    private String entrega;
    private String tiempoCubierto;
    private Date prescripcionCubreHasta;
    private String resumenClinico;
   
    private String indicacionesInvima;
    private String argumentoFinal;
    private String registroMipres;
    
    private String correosEnviadosGestion;
    private String observaciones;
    private Integer grupoRiesgo;
    private Integer tecnologiaSolicitada;
    private Integer decisionRecobro;
    private Usuario evaluador;
    private Integer controlGestion;
    private Integer ambito;
    private Usuario gestor;
    private Integer falloPlataforma;
    private Integer tecnologiaCubiertaFallo;
    private Integer estadoTecnologiaFallo;
    private Integer tecnologiaRecobrable;
    private Integer prescripcionFormula;
    private Integer decisionEvaluadorIntegra;
    private Usuario medicoAuditor;
    
    private Date fechaGestion;
    private Date fechaIncidente;
    private Date fechaHoraGestionMedicoAuditor;
    private Date fechaPrescripcion;
    private Date fechaFallo;
    private Date fechaAuto;
    private Date fechaHoraGestionQf;
    private Date fechaNacimiento;
     
    public static final int ESTADO_NO_EVALUADO =  1;
    public static final int ESTADO_GESTIONADO_POR_GESTOR     = 2;
    public static final int ESTADO_GESTIONADO_POR_EVALUADOR = 3;
    public static final int ESTADO_GESTIONADO_POR_MEDICO = 4;
    
    public int idEstado;
    
    private boolean esEditableRegistro = true;
    
    /**
     * Gestor
     */
    private int idGrupoRiesgo;
    private Integer idGestor;
    private int idTecnologiaSolicitada;
    private int idAmbito;
    private int idFalloPlataforma;
    private int idTecnologiaCubirtaFallo;
    private int idEstadoTecnologiaFallo;
    private int idDecisionEvaluadorIntegra;
    private int idPrescripcionFormula;
   
    /**
     * Evaluador
     */
    private Integer idEvaluador;
    /**
     * Medico Evaluador
     */
    private Integer idMedicoAuditor;
    private int idDecisionRecobro;

  
    public RecobroTutela() {
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }
    public Date getFechaAuto() {
        return fechaAuto;
    }

    public void setFechaAuto(Date fechaAuto) {
        this.fechaAuto = fechaAuto;
    }

    public String getAutorizacion() {
        return autorizacion;
    }

    public void setAutorizacion(String autorizacion) {
        this.autorizacion = autorizacion;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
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

    public String getCodSexo() {
        return codSexo;
    }

    public void setCodSexo(String codSexo) {
        this.codSexo = codSexo;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getEdadCal() {
        return edadCal;
    }

    public void setEdadCal(String edadCal) {
        this.edadCal = edadCal;
    }
    
    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCobertura() {
        return cobertura;
    }
    public int getIdPrescripcionFormula() {
        return idPrescripcionFormula;
    }

    public void setIdPrescripcionFormula(int idPrescripcionFormula) {
        this.idPrescripcionFormula = idPrescripcionFormula;
    }
    

    public void setCobertura(String cobertura) {
        this.cobertura = cobertura;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }
    
    public int getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(int idEstado) {
        this.idEstado = idEstado;
    }
    

    public String getRazonSocialIpsOrigen() {
        return razonSocialIpsOrigen;
    }

    public void setRazonSocialIpsOrigen(String razonSocialIpsOrigen) {
        this.razonSocialIpsOrigen = razonSocialIpsOrigen;
    }

    public String getMunicipioIpsOrigen() {
        return municipioIpsOrigen;
    }

    public void setMunicipioIpsOrigen(String municipioIpsOrigen) {
        this.municipioIpsOrigen = municipioIpsOrigen;
    }

    public String getRegionIpsOrigen() {
        return regionIpsOrigen;
    }

    public void setRegionIpsOrigen(String regionIpsOrigen) {
        this.regionIpsOrigen = regionIpsOrigen;
    }

    public String getRazonSocialIpsAsignada() {
        return razonSocialIpsAsignada;
    }

    public void setRazonSocialIpsAsignada(String razonSocialIpsAsignada) {
        this.razonSocialIpsAsignada = razonSocialIpsAsignada;
    }

    public String getMunicipioIpsAsignada() {
        return municipioIpsAsignada;
    }

    public void setMunicipioIpsAsignada(String municipioIpsAsignada) {
        this.municipioIpsAsignada = municipioIpsAsignada;
    }

    public String getRegionIpsAsignada() {
        return regionIpsAsignada;
    }

    public void setRegionIpsAsignada(String regionIpsAsignada) {
        this.regionIpsAsignada = regionIpsAsignada;
    }

    public String getCodDx() {
        return codDx;
    }

    public void setCodDx(String codDx) {
        this.codDx = codDx;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getTecnologia() {
        return tecnologia;
    }

    public void setTecnologia(String tecnologia) {
        this.tecnologia = tecnologia;
    }

    public String getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(String costoTotal) {
        this.costoTotal = costoTotal;
    }

    public String getCantidadServicios() {
        return cantidadServicios;
    }

    public void setCantidadServicios(String cantidadServicios) {
        this.cantidadServicios = cantidadServicios;
    }

    public Date getFechaGestion() {
        return fechaGestion;
    }

    public void setFechaGestion(Date fechaGestion) {
        this.fechaGestion = fechaGestion;
    }

    public String getTutelaIntegra() {
        return tutelaIntegra;
    }

    public void setTutelaIntegra(String tutelaIntegra) {
        this.tutelaIntegra = tutelaIntegra;
    }

    public String getRedicadoJudicialFallo() {
        return redicadoJudicialFallo;
    }

    public void setRedicadoJudicialFallo(String redicadoJudicialFallo) {
        this.redicadoJudicialFallo = redicadoJudicialFallo;
    }

    public Date getFechaFallo() {
        return fechaFallo;
    }

    public void setFechaFallo(Date fechaFallo) {
        this.fechaFallo = fechaFallo;
    }

    public String getResumenFallo() {
        return resumenFallo;
    }

    public void setResumenFallo(String resumenFallo) {
        this.resumenFallo = resumenFallo;
    }

    public Date getFechaIncidente() {
        return fechaIncidente;
    }

    public void setFechaIncidente(Date fechaIncidente) {
        this.fechaIncidente = fechaIncidente;
    }

    public String getDxTutela() {
        return dxTutela;
    }

    public void setDxTutela(String dxTutela) {
        this.dxTutela = dxTutela;
    }

    public String getNumeroPrescripcionMipres() {
        return numeroPrescripcionMipres;
    }

    public void setNumeroPrescripcionMipres(String numeroPrescripcionMipres) {
        this.numeroPrescripcionMipres = numeroPrescripcionMipres;
    }

    public Date getFechaPrescripcion() {
        return fechaPrescripcion;
    }

    public void setFechaPrescripcion(Date fechaPrescripcion) {
        this.fechaPrescripcion = fechaPrescripcion;
    }

    public String getDetallePrescripcion() {
        return detallePrescripcion;
    }

    public void setDetallePrescripcion(String detallePrescripcion) {
        this.detallePrescripcion = detallePrescripcion;
    }

    public String getEntrega() {
        return entrega;
    }

    public void setEntrega(String entrega) {
        this.entrega = entrega;
    }

    public String getTiempoCubierto() {
        return tiempoCubierto;
    }

    public void setTiempoCubierto(String tiempoCubierto) {
        this.tiempoCubierto = tiempoCubierto;
    }

    public Date getPrescripcionCubreHasta() {
        return prescripcionCubreHasta;
    }

    public void setPrescripcionCubreHasta(Date prescripcionCubreHasta) {
        this.prescripcionCubreHasta = prescripcionCubreHasta;
    }

    public String getResumenClinico() {
        return resumenClinico;
    }

    public void setResumenClinico(String resumenClinico) {
        this.resumenClinico = resumenClinico;
    }

    public Date getFechaHoraGestionQf() {
        return fechaHoraGestionQf;
    }

    public void setFechaHoraGestionQf(Date fechaHoraGestionQf) {
        this.fechaHoraGestionQf = fechaHoraGestionQf;
    }

    public String getIndicacionesInvima() {
        return indicacionesInvima;
    }

    public void setIndicacionesInvima(String indicacionesInvima) {
        this.indicacionesInvima = indicacionesInvima;
    }

    public String getArgumentoFinal() {
        return argumentoFinal;
    }

    public void setArgumentoFinal(String argumentoFinal) {
        this.argumentoFinal = argumentoFinal;
    }

    public String getRegistroMipres() {
        return registroMipres;
    }

    public void setRegistroMipres(String registroMipres) {
        this.registroMipres = registroMipres;
    }

    public Date getFechaHoraGestionMedicoAuditor() {
        return fechaHoraGestionMedicoAuditor;
    }

    public void setFechaHoraGestionMedicoAuditor(Date fechaHoraGestionMedicoAuditor) {
        this.fechaHoraGestionMedicoAuditor = fechaHoraGestionMedicoAuditor;
    }

    public String getCorreosEnviadosGestion() {
        return correosEnviadosGestion;
    }

    public void setCorreosEnviadosGestion(String correosEnviadosGestion) {
        this.correosEnviadosGestion = correosEnviadosGestion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Usuario getEvaluador() {
        if(evaluador == null){
           evaluador = new Usuario(0);
        }
        return evaluador;
    }

    public void setEvaluador(Usuario evaluador) {
        this.evaluador = evaluador;
    }
    
    public Integer getIdEvaluador() {
        return idEvaluador;
    }

    public void setIdEvaluador(Integer idEvaluador) {
        this.idEvaluador = idEvaluador;
    }

    public Integer getIdGestor() {
        return idGestor;
    }

    public void setIdGestor(Integer idGestor) {
        this.idGestor = idGestor;
    }

    public Integer getIdMedicoAuditor() {
        return idMedicoAuditor;
    }

    public void setIdMedicoAuditor(Integer idMedicoAuditor) {
        this.idMedicoAuditor = idMedicoAuditor;
    }
    
    public int getIdTecnologiaSolicitada() {
        return idTecnologiaSolicitada;
    }

    public void setIdTecnologiaSolicitada(int idTecnologiaSolicitada) {
        this.idTecnologiaSolicitada = idTecnologiaSolicitada;
    }

    public int getIdGrupoRiesgo() {
        return idGrupoRiesgo;
    }

    public void setIdGrupoRiesgo(int idGrupoRiesgo) {
        this.idGrupoRiesgo = idGrupoRiesgo;
    }

    public int getIdAmbito() {
        return idAmbito;
    }

    public void setIdAmbito(int idAmbito) {
        this.idAmbito = idAmbito;
    }

    public int getIdFalloPlataforma() {
        return idFalloPlataforma;
    }

    public void setIdFalloPlataforma(int idFalloPlataforma) {
        this.idFalloPlataforma = idFalloPlataforma;
    }

    public int getIdTecnologiaCubirtaFallo() {
        return idTecnologiaCubirtaFallo;
    }

    public void setIdTecnologiaCubirtaFallo(int idTecnologiaCubirtaFallo) {
        this.idTecnologiaCubirtaFallo = idTecnologiaCubirtaFallo;
    }

    public int getIdEstadoTecnologiaFallo() {
        return idEstadoTecnologiaFallo;
    }

    public void setIdEstadoTecnologiaFallo(int idEstadoTecnologiaFallo) {
        this.idEstadoTecnologiaFallo = idEstadoTecnologiaFallo;
    }

    public int getIdDecisionEvaluadorIntegra() {
        return idDecisionEvaluadorIntegra;
    }

    public void setIdDecisionEvaluadorIntegra(int idDecisionEvaluadorIntegra) {
        this.idDecisionEvaluadorIntegra = idDecisionEvaluadorIntegra;
    }
    
        
    public Usuario getGestor() {
        if(gestor == null){
            gestor = new Usuario(0);
        }
        return gestor;
    }

    public void setGestor(Usuario gestor) {
        this.gestor = gestor;
    }

    public Integer getGrupoRiesgo() {
        return grupoRiesgo;
    }

    public void setGrupoRiesgo(Integer grupoRiesgo) {
        this.grupoRiesgo = grupoRiesgo;
    }

    public Integer getTecnologiaSolicitada() {
        return tecnologiaSolicitada;
    }

    public void setTecnologiaSolicitada(Integer tecnologiaSolicitada) {
        this.tecnologiaSolicitada = tecnologiaSolicitada;
    }

    public Integer getDecisionRecobro() {
        return decisionRecobro;
    }

    public void setDecisionRecobro(Integer decisionRecobro) {
        this.decisionRecobro = decisionRecobro;
    }

    public Integer getControlGestion() {
        return controlGestion;
    }

    public void setControlGestion(Integer controlGestion) {
        this.controlGestion = controlGestion;
    }

    public Integer getAmbito() {
        return ambito;
    }

    public void setAmbito(Integer ambito) {
        this.ambito = ambito;
    }

    public Integer getFalloPlataforma() {
        return falloPlataforma;
    }

    public void setFalloPlataforma(Integer falloPlataforma) {
        this.falloPlataforma = falloPlataforma;
    }

    public Integer getTecnologiaCubiertaFallo() {
        return tecnologiaCubiertaFallo;
    }

    public void setTecnologiaCubiertaFallo(Integer tecnologiaCubiertaFallo) {
        this.tecnologiaCubiertaFallo = tecnologiaCubiertaFallo;
    }

    public Integer getEstadoTecnologiaFallo() {
        return estadoTecnologiaFallo;
    }

    public void setEstadoTecnologiaFallo(Integer estadoTecnologiaFallo) {
        this.estadoTecnologiaFallo = estadoTecnologiaFallo;
    }

    public Integer getTecnologiaRecobrable() {
        return tecnologiaRecobrable;
    }

    public void setTecnologiaRecobrable(Integer tecnologiaRecobrable) {
        this.tecnologiaRecobrable = tecnologiaRecobrable;
    }

    public Integer getPrescripcionFormula() {
        return prescripcionFormula;
    }

    public void setPrescripcionFormula(Integer prescripcionFormula) {
        this.prescripcionFormula = prescripcionFormula;
    }

    public Integer getDecisionEvaluadorIntegra() {
        return decisionEvaluadorIntegra;
    }

    public void setDecisionEvaluadorIntegra(Integer decisionEvaluadorIntegra) {
        this.decisionEvaluadorIntegra = decisionEvaluadorIntegra;
    }

    public Usuario getMedicoAuditor() {
        if(medicoAuditor == null){
            medicoAuditor = new Usuario(0);
        }
        return medicoAuditor;
    }

    public void setMedicoAuditor(Usuario medicoAuditor) {
        this.medicoAuditor = medicoAuditor;
    }
    
    public int getIdDecisionRecobro() {
        return idDecisionRecobro;
    }

    public void setIdDecisionRecobro(int idDecisionRecobro) {
        this.idDecisionRecobro = idDecisionRecobro;
    }
    
    public boolean isEsEditableRegistro() {
        return esEditableRegistro;
    }

    public void setEsEditableRegistro(boolean esEditableRegistro) {
        this.esEditableRegistro = esEditableRegistro;
    }
      
     public static String getEstadoRecobroStr(int tipo) {
        String str;
        switch (tipo) {
            case ESTADO_NO_EVALUADO:
                str = "No Evaluado";
                break;
            case ESTADO_GESTIONADO_POR_GESTOR:
                str = "Gestionado Por Gestor";
                break;
            case ESTADO_GESTIONADO_POR_EVALUADOR:
                str = "Gestionado Por Evaluador";
                break;
            case ESTADO_GESTIONADO_POR_MEDICO:
                str = "Gestionado Por Médico";
                break;
            default:
                str = "Ninguno";
                break;
        }
        return str;
    }

    public  String getTipoEstadoStr() {
        return RecobroTutela.getEstadoRecobroStr(getIdEstado());
    }
    
    
    public static Map< String, Integer> getTiposEstadoRecobro() {
        Map< String, Integer> tiposEstado = new HashMap<>();
        tiposEstado.put(RecobroTutela.getEstadoRecobroStr(RecobroTutela.ESTADO_GESTIONADO_POR_GESTOR), RecobroTutela.ESTADO_GESTIONADO_POR_GESTOR);
        tiposEstado.put(RecobroTutela.getEstadoRecobroStr(RecobroTutela.ESTADO_GESTIONADO_POR_MEDICO), RecobroTutela.ESTADO_GESTIONADO_POR_MEDICO); 
        tiposEstado.put(RecobroTutela.getEstadoRecobroStr(RecobroTutela.ESTADO_GESTIONADO_POR_EVALUADOR), RecobroTutela.ESTADO_GESTIONADO_POR_EVALUADOR); 
        tiposEstado.put(RecobroTutela.getEstadoRecobroStr(RecobroTutela.ESTADO_NO_EVALUADO), RecobroTutela.ESTADO_NO_EVALUADO);
        return tiposEstado;
    }
    
     public static Map<Integer, String> getTiposHashEstadoRecobro() {
        Map<Integer, String> tiposEstado = new HashMap<>();
        tiposEstado.put(RecobroTutela.ESTADO_GESTIONADO_POR_GESTOR, RecobroTutela.getEstadoRecobroStr(RecobroTutela.ESTADO_GESTIONADO_POR_GESTOR) );
        tiposEstado.put(RecobroTutela.ESTADO_GESTIONADO_POR_MEDICO, RecobroTutela.getEstadoRecobroStr(RecobroTutela.ESTADO_GESTIONADO_POR_MEDICO));
        tiposEstado.put(RecobroTutela.ESTADO_GESTIONADO_POR_EVALUADOR, RecobroTutela.getEstadoRecobroStr(RecobroTutela.ESTADO_GESTIONADO_POR_EVALUADOR));
        tiposEstado.put(RecobroTutela.ESTADO_NO_EVALUADO, RecobroTutela.getEstadoRecobroStr(RecobroTutela.ESTADO_NO_EVALUADO));

        return tiposEstado;
    }

    @Override
    public String toString() {
        return "RecobroTutela{" + "id=" + id + ", fechaAuto=" + fechaAuto + ", autorizacion=" + autorizacion + ", regimen=" + regimen + ", tipoDocumento=" + tipoDocumento + ", documentoAfiliado=" + documentoAfiliado + ", primerNombre=" + primerNombre + ", segundoNombre=" + segundoNombre + ", primerApellido=" + primerApellido + ", segundoApellido=" + segundoApellido + ", codSexo=" + codSexo + ", fechaNacimiento=" + fechaNacimiento + ", municipio=" + municipio + ", region=" + region + ", cobertura=" + cobertura + ", prioridad=" + prioridad + ", razonSocialIpsOrigen=" + razonSocialIpsOrigen + ", municipioIpsOrigen=" + municipioIpsOrigen + ", regionIpsOrigen=" + regionIpsOrigen + ", razonSocialIpsAsignada=" + razonSocialIpsAsignada + ", municipioIpsAsignada=" + municipioIpsAsignada + ", regionIpsAsignada=" + regionIpsAsignada + ", codDx=" + codDx + ", diagnostico=" + diagnostico + ", tecnologia=" + tecnologia + ", costoTotal=" + costoTotal + ", cantidadServicios=" + cantidadServicios + ", fechaGestion=" + fechaGestion + ", tutelaIntegra=" + tutelaIntegra + ", redicadoJudicialFallo=" + redicadoJudicialFallo + ", fechaFallo=" + fechaFallo + ", resumenFallo=" + resumenFallo + ", fechaIncidente=" + fechaIncidente + ", dxTutela=" + dxTutela + ", numeroPrescripcionMipres=" + numeroPrescripcionMipres + ", fechaPrescripcion=" + fechaPrescripcion + ", detallePrescripcion=" + detallePrescripcion + ", entrega=" + entrega + ", tiempoCubierto=" + tiempoCubierto + ", prescripcionCubreHasta=" + prescripcionCubreHasta + ", resumenClinico=" + resumenClinico + ", fechaHoraGestionQf=" + fechaHoraGestionQf + ", indicacionesInvima=" + indicacionesInvima + ", argumentoFinal=" + argumentoFinal + ", registroMipres=" + registroMipres + ", fechaHoraGestionMedicoAuditor=" + fechaHoraGestionMedicoAuditor + ", correosEnviadosGestion=" + correosEnviadosGestion + ", observaciones=" + observaciones + ", grupoRiesgo=" + grupoRiesgo + ", tecnologiaSolicitada=" + tecnologiaSolicitada + ", decisionRecobro=" + decisionRecobro + ", evaluador=" + evaluador + ", controlGestion=" + controlGestion + ", ambito=" + ambito + ", gestor=" + gestor + ", falloPlataforma=" + falloPlataforma + ", tecnologiaCubiertaFallo=" + tecnologiaCubiertaFallo + ", estadoTecnologiaFallo=" + estadoTecnologiaFallo + ", tecnologiaRecobrable=" + tecnologiaRecobrable + ", prescripcionFormula=" + prescripcionFormula + ", decisionEvaluadorIntegra=" + decisionEvaluadorIntegra + ", medicoAuditor=" + medicoAuditor + '}';
    }

}
