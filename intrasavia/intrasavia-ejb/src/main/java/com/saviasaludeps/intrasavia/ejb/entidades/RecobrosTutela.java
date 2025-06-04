/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "recobros_tutela")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "RecobrosTutela.findAll", query = "SELECT r FROM RecobrosTutela r"),
    @NamedQuery(name = "RecobrosTutela.findById", query = "SELECT r FROM RecobrosTutela r WHERE r.id = :id"),
    @NamedQuery(name = "RecobrosTutela.findByFechaAuto", query = "SELECT r FROM RecobrosTutela r WHERE r.fechaAuto = :fechaAuto"),
    @NamedQuery(name = "RecobrosTutela.findByAutorizacion", query = "SELECT r FROM RecobrosTutela r WHERE r.autorizacion = :autorizacion"),
    @NamedQuery(name = "RecobrosTutela.findByRegimen", query = "SELECT r FROM RecobrosTutela r WHERE r.regimen = :regimen"),
    @NamedQuery(name = "RecobrosTutela.findByTipoDocumento", query = "SELECT r FROM RecobrosTutela r WHERE r.tipoDocumento = :tipoDocumento"),
    @NamedQuery(name = "RecobrosTutela.findByDocumentoAfiliado", query = "SELECT r FROM RecobrosTutela r WHERE r.documentoAfiliado = :documentoAfiliado"),
    @NamedQuery(name = "RecobrosTutela.findByPrimerNombre", query = "SELECT r FROM RecobrosTutela r WHERE r.primerNombre = :primerNombre"),
    @NamedQuery(name = "RecobrosTutela.findBySegundoNombre", query = "SELECT r FROM RecobrosTutela r WHERE r.segundoNombre = :segundoNombre"),
    @NamedQuery(name = "RecobrosTutela.findByPrimerApellido", query = "SELECT r FROM RecobrosTutela r WHERE r.primerApellido = :primerApellido"),
    @NamedQuery(name = "RecobrosTutela.findBySegundoApellido", query = "SELECT r FROM RecobrosTutela r WHERE r.segundoApellido = :segundoApellido"),
    @NamedQuery(name = "RecobrosTutela.findByCodSexo", query = "SELECT r FROM RecobrosTutela r WHERE r.codSexo = :codSexo"),
    @NamedQuery(name = "RecobrosTutela.findByFechaNacimiento", query = "SELECT r FROM RecobrosTutela r WHERE r.fechaNacimiento = :fechaNacimiento"),
    @NamedQuery(name = "RecobrosTutela.findByMunicipio", query = "SELECT r FROM RecobrosTutela r WHERE r.municipio = :municipio"),
    @NamedQuery(name = "RecobrosTutela.findByRegion", query = "SELECT r FROM RecobrosTutela r WHERE r.region = :region"),
    @NamedQuery(name = "RecobrosTutela.findByCobertura", query = "SELECT r FROM RecobrosTutela r WHERE r.cobertura = :cobertura"),
    @NamedQuery(name = "RecobrosTutela.findByPrioridad", query = "SELECT r FROM RecobrosTutela r WHERE r.prioridad = :prioridad"),
    @NamedQuery(name = "RecobrosTutela.findByRazonSocialIpsOrigen", query = "SELECT r FROM RecobrosTutela r WHERE r.razonSocialIpsOrigen = :razonSocialIpsOrigen"),
    @NamedQuery(name = "RecobrosTutela.findByMunicipioIpsOrigen", query = "SELECT r FROM RecobrosTutela r WHERE r.municipioIpsOrigen = :municipioIpsOrigen"),
    @NamedQuery(name = "RecobrosTutela.findByRegionIpsOrigen", query = "SELECT r FROM RecobrosTutela r WHERE r.regionIpsOrigen = :regionIpsOrigen"),
    @NamedQuery(name = "RecobrosTutela.findByRazonSocialIpsAsignada", query = "SELECT r FROM RecobrosTutela r WHERE r.razonSocialIpsAsignada = :razonSocialIpsAsignada"),
    @NamedQuery(name = "RecobrosTutela.findByMunicipioIpsAsignada", query = "SELECT r FROM RecobrosTutela r WHERE r.municipioIpsAsignada = :municipioIpsAsignada"),
    @NamedQuery(name = "RecobrosTutela.findByRegionIpsAsignada", query = "SELECT r FROM RecobrosTutela r WHERE r.regionIpsAsignada = :regionIpsAsignada"),
    @NamedQuery(name = "RecobrosTutela.findByCodDx", query = "SELECT r FROM RecobrosTutela r WHERE r.codDx = :codDx"),
    @NamedQuery(name = "RecobrosTutela.findByDiagnostico", query = "SELECT r FROM RecobrosTutela r WHERE r.diagnostico = :diagnostico"),
    @NamedQuery(name = "RecobrosTutela.findByTecnologia", query = "SELECT r FROM RecobrosTutela r WHERE r.tecnologia = :tecnologia"),
    @NamedQuery(name = "RecobrosTutela.findByCostoTotal", query = "SELECT r FROM RecobrosTutela r WHERE r.costoTotal = :costoTotal"),
    @NamedQuery(name = "RecobrosTutela.findByCantidadServicios", query = "SELECT r FROM RecobrosTutela r WHERE r.cantidadServicios = :cantidadServicios"),
    @NamedQuery(name = "RecobrosTutela.findByFechaGestion", query = "SELECT r FROM RecobrosTutela r WHERE r.fechaGestion = :fechaGestion"),
    @NamedQuery(name = "RecobrosTutela.findByTecnologiaSolicitada", query = "SELECT r FROM RecobrosTutela r WHERE r.tecnologiaSolicitada = :tecnologiaSolicitada"),
    @NamedQuery(name = "RecobrosTutela.findByGrupoRiesgo", query = "SELECT r FROM RecobrosTutela r WHERE r.grupoRiesgo = :grupoRiesgo"),
    @NamedQuery(name = "RecobrosTutela.findByAmbito", query = "SELECT r FROM RecobrosTutela r WHERE r.ambito = :ambito"),
    @NamedQuery(name = "RecobrosTutela.findByTutelaIntegra", query = "SELECT r FROM RecobrosTutela r WHERE r.tutelaIntegra = :tutelaIntegra"),
    @NamedQuery(name = "RecobrosTutela.findByRedicadoJudicialFallo", query = "SELECT r FROM RecobrosTutela r WHERE r.redicadoJudicialFallo = :redicadoJudicialFallo"),
    @NamedQuery(name = "RecobrosTutela.findByFechaFallo", query = "SELECT r FROM RecobrosTutela r WHERE r.fechaFallo = :fechaFallo"),
    @NamedQuery(name = "RecobrosTutela.findByResumenFallo", query = "SELECT r FROM RecobrosTutela r WHERE r.resumenFallo = :resumenFallo"),
    @NamedQuery(name = "RecobrosTutela.findByFechaIncidente", query = "SELECT r FROM RecobrosTutela r WHERE r.fechaIncidente = :fechaIncidente"),
    @NamedQuery(name = "RecobrosTutela.findByFalloPlataforma", query = "SELECT r FROM RecobrosTutela r WHERE r.falloPlataforma = :falloPlataforma"),
    @NamedQuery(name = "RecobrosTutela.findByTecnologiaCubiertaFallo", query = "SELECT r FROM RecobrosTutela r WHERE r.tecnologiaCubiertaFallo = :tecnologiaCubiertaFallo"),
    @NamedQuery(name = "RecobrosTutela.findByEstadoTecnologiaFallo", query = "SELECT r FROM RecobrosTutela r WHERE r.estadoTecnologiaFallo = :estadoTecnologiaFallo"),
    @NamedQuery(name = "RecobrosTutela.findByTecnologiaRecobrable", query = "SELECT r FROM RecobrosTutela r WHERE r.tecnologiaRecobrable = :tecnologiaRecobrable"),
    @NamedQuery(name = "RecobrosTutela.findByDxTutela", query = "SELECT r FROM RecobrosTutela r WHERE r.dxTutela = :dxTutela"),
    @NamedQuery(name = "RecobrosTutela.findByPrescripcionFormula", query = "SELECT r FROM RecobrosTutela r WHERE r.prescripcionFormula = :prescripcionFormula"),
    @NamedQuery(name = "RecobrosTutela.findByNumeroPrescripcionMipres", query = "SELECT r FROM RecobrosTutela r WHERE r.numeroPrescripcionMipres = :numeroPrescripcionMipres"),
    @NamedQuery(name = "RecobrosTutela.findByFechaPrescripcion", query = "SELECT r FROM RecobrosTutela r WHERE r.fechaPrescripcion = :fechaPrescripcion"),
    @NamedQuery(name = "RecobrosTutela.findByDetallePrescripcion", query = "SELECT r FROM RecobrosTutela r WHERE r.detallePrescripcion = :detallePrescripcion"),
    @NamedQuery(name = "RecobrosTutela.findByDecisionEvaluadorIntegra", query = "SELECT r FROM RecobrosTutela r WHERE r.decisionEvaluadorIntegra = :decisionEvaluadorIntegra"),
    @NamedQuery(name = "RecobrosTutela.findByEntrega", query = "SELECT r FROM RecobrosTutela r WHERE r.entrega = :entrega"),
    @NamedQuery(name = "RecobrosTutela.findByTiempoCubierto", query = "SELECT r FROM RecobrosTutela r WHERE r.tiempoCubierto = :tiempoCubierto"),
    @NamedQuery(name = "RecobrosTutela.findByPrescripcionCubreHasta", query = "SELECT r FROM RecobrosTutela r WHERE r.prescripcionCubreHasta = :prescripcionCubreHasta"),
    @NamedQuery(name = "RecobrosTutela.findByResumenClinico", query = "SELECT r FROM RecobrosTutela r WHERE r.resumenClinico = :resumenClinico"),
    @NamedQuery(name = "RecobrosTutela.findByFechaHoraGestionQf", query = "SELECT r FROM RecobrosTutela r WHERE r.fechaHoraGestionQf = :fechaHoraGestionQf"),
    @NamedQuery(name = "RecobrosTutela.findByIndicacionesInvima", query = "SELECT r FROM RecobrosTutela r WHERE r.indicacionesInvima = :indicacionesInvima"),
    @NamedQuery(name = "RecobrosTutela.findByArgumentoFinal", query = "SELECT r FROM RecobrosTutela r WHERE r.argumentoFinal = :argumentoFinal"),
    @NamedQuery(name = "RecobrosTutela.findByRegistroMipres", query = "SELECT r FROM RecobrosTutela r WHERE r.registroMipres = :registroMipres"),
    @NamedQuery(name = "RecobrosTutela.findByDecisionRecobro", query = "SELECT r FROM RecobrosTutela r WHERE r.decisionRecobro = :decisionRecobro"),
    @NamedQuery(name = "RecobrosTutela.findByFechaHoraGestionMedicoAuditor", query = "SELECT r FROM RecobrosTutela r WHERE r.fechaHoraGestionMedicoAuditor = :fechaHoraGestionMedicoAuditor"),
    @NamedQuery(name = "RecobrosTutela.findByCorreosEnviadosGestion", query = "SELECT r FROM RecobrosTutela r WHERE r.correosEnviadosGestion = :correosEnviadosGestion"),
    @NamedQuery(name = "RecobrosTutela.findByControlGestion", query = "SELECT r FROM RecobrosTutela r WHERE r.controlGestion = :controlGestion"),
    @NamedQuery(name = "RecobrosTutela.findByObservaciones", query = "SELECT r FROM RecobrosTutela r WHERE r.observaciones = :observaciones")})
public class RecobrosTutela implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "fecha_auto")
    @Temporal(TemporalType.DATE)
    private Date fechaAuto;
    @Size(max = 45)
    @Column(name = "autorizacion")
    private String autorizacion;
    @Size(max = 45)
    @Column(name = "regimen")
    private String regimen;
    @Size(max = 2)
    @Column(name = "tipo_documento")
    private String tipoDocumento;
    @Size(max = 20)
    @Column(name = "documento_afiliado")
    private String documentoAfiliado;
    @Size(max = 20)
    @Column(name = "primer_nombre")
    private String primerNombre;
    @Size(max = 20)
    @Column(name = "segundo_nombre")
    private String segundoNombre;
    @Size(max = 20)
    @Column(name = "primer_apellido")
    private String primerApellido;
    @Size(max = 20)
    @Column(name = "segundo_apellido")
    private String segundoApellido;
    @Size(max = 45)
    @Column(name = "cod_sexo")
    private String codSexo;
    @Column(name = "fecha_nacimiento")
    @Temporal(TemporalType.DATE)
    private Date fechaNacimiento;
    @Size(max = 45)
    @Column(name = "municipio")
    private String municipio;
    @Size(max = 45)
    @Column(name = "region")
    private String region;
    @Size(max = 45)
    @Column(name = "cobertura")
    private String cobertura;
    @Size(max = 45)
    @Column(name = "prioridad")
    private String prioridad;
    @Size(max = 200)
    @Column(name = "razon_social_ips_origen")
    private String razonSocialIpsOrigen;
    @Size(max = 45)
    @Column(name = "municipio_ips_origen")
    private String municipioIpsOrigen;
    @Size(max = 45)
    @Column(name = "region_ips_origen")
    private String regionIpsOrigen;
    @Size(max = 45)
    @Column(name = "razon_social_ips_asignada")
    private String razonSocialIpsAsignada;
    @Size(max = 45)
    @Column(name = "municipio_ips_asignada")
    private String municipioIpsAsignada;
    @Size(max = 45)
    @Column(name = "region_ips_asignada")
    private String regionIpsAsignada;
    @Size(max = 45)
    @Column(name = "cod_dx")
    private String codDx;
    @Size(max = 45)
    @Column(name = "diagnostico")
    private String diagnostico;
    @Size(max = 45)
    @Column(name = "tecnologia")
    private String tecnologia;
    @Size(max = 45)
    @Column(name = "costo_total")
    private String costoTotal;
    @Size(max = 45)
    @Column(name = "cantidad_servicios")
    private String cantidadServicios;
    @Column(name = "fecha_gestion")
    @Temporal(TemporalType.DATE)
    private Date fechaGestion;
    @Column(name = "tecnologia_solicitada")
    private Integer tecnologiaSolicitada;
    @Column(name = "grupo_riesgo")
    private Integer grupoRiesgo;
    @Column(name = "ambito")
    private Integer ambito;
    @Size(max = 45)
    @Column(name = "tutela_integra")
    private String tutelaIntegra;
    @Size(max = 45)
    @Column(name = "redicado_judicial_fallo")
    private String redicadoJudicialFallo;
    @Column(name = "fecha_fallo")
    @Temporal(TemporalType.DATE)
    private Date fechaFallo;
    @Size(max = 250)
    @Column(name = "resumen_fallo")
    private String resumenFallo;
    @Column(name = "fecha_incidente")
    @Temporal(TemporalType.DATE)
    private Date fechaIncidente;
    @Column(name = "fallo_plataforma")
    private Integer falloPlataforma;
    @Column(name = "tecnologia_cubierta_fallo")
    private Integer tecnologiaCubiertaFallo;
    @Column(name = "estado_tecnologia_fallo")
    private Integer estadoTecnologiaFallo;
    @Column(name = "tecnologia_recobrable")
    private Integer tecnologiaRecobrable;
    @Size(max = 45)
    @Column(name = "dx_tutela")
    private String dxTutela;
    @Column(name = "prescripcion_formula")
    private Integer prescripcionFormula;
    @Size(max = 45)
    @Column(name = "numero_prescripcion_mipres")
    private String numeroPrescripcionMipres;
    @Column(name = "fecha_prescripcion")
    @Temporal(TemporalType.DATE)
    private Date fechaPrescripcion;
    @Size(max = 45)
    @Column(name = "detalle_prescripcion")
    private String detallePrescripcion;
    @Column(name = "decision_evaluador_integra")
    private Integer decisionEvaluadorIntegra;
    @Size(max = 45)
    @Column(name = "entrega")
    private String entrega;
    @Size(max = 45)
    @Column(name = "tiempo_cubierto")
    private String tiempoCubierto;
    @Column(name = "prescripcion_cubre_hasta")
    @Temporal(TemporalType.DATE)
    private Date prescripcionCubreHasta;
    @Size(max = 1500)
    @Column(name = "resumen_clinico")
    private String resumenClinico;
    @Column(name = "fecha_hora_gestion_qf")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraGestionQf;
    @Size(max = 45)
    @Column(name = "indicaciones_invima")
    private String indicacionesInvima;
    @Size(max = 1500)
    @Column(name = "argumento_final")
    private String argumentoFinal;
    @Size(max = 45)
    @Column(name = "registro_mipres")
    private String registroMipres;
    @Column(name = "decision_recobro")
    private Integer decisionRecobro;
    @Column(name = "fecha_hora_gestion_medico_auditor")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraGestionMedicoAuditor;
    @Size(max = 250)
    @Column(name = "correos_enviados_gestion")
    private String correosEnviadosGestion;
    @Column(name = "control_gestion")
    private Integer controlGestion;
    @Size(max = 1500)
    @Column(name = "observaciones")
    private String observaciones;
    @JoinColumn(name = "gestor", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Usuarios gestor;
    @JoinColumn(name = "evaluador", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Usuarios evaluador;
    @JoinColumn(name = "medico_auditor", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Usuarios medicoAuditor;

    public RecobrosTutela() {
    }

    public RecobrosTutela(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public void setCobertura(String cobertura) {
        this.cobertura = cobertura;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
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

    public Integer getTecnologiaSolicitada() {
        return tecnologiaSolicitada;
    }

    public void setTecnologiaSolicitada(Integer tecnologiaSolicitada) {
        this.tecnologiaSolicitada = tecnologiaSolicitada;
    }

    public Integer getGrupoRiesgo() {
        return grupoRiesgo;
    }

    public void setGrupoRiesgo(Integer grupoRiesgo) {
        this.grupoRiesgo = grupoRiesgo;
    }

    public Integer getAmbito() {
        return ambito;
    }

    public void setAmbito(Integer ambito) {
        this.ambito = ambito;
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

    public String getDxTutela() {
        return dxTutela;
    }

    public void setDxTutela(String dxTutela) {
        this.dxTutela = dxTutela;
    }

    public Integer getPrescripcionFormula() {
        return prescripcionFormula;
    }

    public void setPrescripcionFormula(Integer prescripcionFormula) {
        this.prescripcionFormula = prescripcionFormula;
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

    public Integer getDecisionEvaluadorIntegra() {
        return decisionEvaluadorIntegra;
    }

    public void setDecisionEvaluadorIntegra(Integer decisionEvaluadorIntegra) {
        this.decisionEvaluadorIntegra = decisionEvaluadorIntegra;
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

    public Integer getDecisionRecobro() {
        return decisionRecobro;
    }

    public void setDecisionRecobro(Integer decisionRecobro) {
        this.decisionRecobro = decisionRecobro;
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

    public Integer getControlGestion() {
        return controlGestion;
    }

    public void setControlGestion(Integer controlGestion) {
        this.controlGestion = controlGestion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Usuarios getGestor() {
        return gestor;
    }

    public void setGestor(Usuarios gestor) {
        this.gestor = gestor;
    }

    public Usuarios getEvaluador() {
        return evaluador;
    }

    public void setEvaluador(Usuarios evaluador) {
        this.evaluador = evaluador;
    }

    public Usuarios getMedicoAuditor() {
        return medicoAuditor;
    }

    public void setMedicoAuditor(Usuarios medicoAuditor) {
        this.medicoAuditor = medicoAuditor;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof RecobrosTutela)) {
            return false;
        }
        RecobrosTutela other = (RecobrosTutela) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.RecobrosTutela[ id=" + id + " ]";
    }
    
}
