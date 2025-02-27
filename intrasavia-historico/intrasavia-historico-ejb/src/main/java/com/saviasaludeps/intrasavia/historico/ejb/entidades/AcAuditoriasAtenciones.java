/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "ac_auditorias_atenciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AcAuditoriasAtenciones.findAll", query = "SELECT a FROM AcAuditoriasAtenciones a"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByIdAtencion", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.idAtencion = :idAtencion"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByNumAuditoria", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.numAuditoria = :numAuditoria"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByCodHabilitacionIps", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.codHabilitacionIps = :codHabilitacionIps"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByUbicacionAtencion", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.ubicacionAtencion = :ubicacionAtencion"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByCamaAtencion", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.camaAtencion = :camaAtencion"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByConductaAtencion", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.conductaAtencion = :conductaAtencion"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByMotivoConsulta", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.motivoConsulta = :motivoConsulta"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByDiagnosticoMedico", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.diagnosticoMedico = :diagnosticoMedico"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByCondicion", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.condicion = :condicion"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByDestino", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.destino = :destino"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByFecIngresoPaciente", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.fecIngresoPaciente = :fecIngresoPaciente"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByFecEgresoPaciente", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.fecEgresoPaciente = :fecEgresoPaciente"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByObsAtencion", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.obsAtencion = :obsAtencion"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByDescDiagnosticoEgreso", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.descDiagnosticoEgreso = :descDiagnosticoEgreso"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByFecProcesoAtencion", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.fecProcesoAtencion = :fecProcesoAtencion"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByEstanciaProlonga", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.estanciaProlonga = :estanciaProlonga"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByCodEspecialidad", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.codEspecialidad = :codEspecialidad"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByAltoCosto", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.altoCosto = :altoCosto"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByPatologiaAltoCosto", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.patologiaAltoCosto = :patologiaAltoCosto"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByCostoCenso", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.costoCenso = :costoCenso"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByUsuarioRegistraAtencion", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.usuarioRegistraAtencion = :usuarioRegistraAtencion"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByAltaTemprana", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.altaTemprana = :altaTemprana"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByJustificacionAltaTemprana", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.justificacionAltaTemprana = :justificacionAltaTemprana"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByIndiceCharlson", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.indiceCharlson = :indiceCharlson"),
    @NamedQuery(name = "AcAuditoriasAtenciones.findByPeso", query = "SELECT a FROM AcAuditoriasAtenciones a WHERE a.peso = :peso")})
public class AcAuditoriasAtenciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_atencion")
    private Integer idAtencion;
    @Column(name = "num_auditoria")
    private Long numAuditoria;
    @Size(max = 13)
    @Column(name = "cod_habilitacion_ips")
    private String codHabilitacionIps;
    @Size(max = 200)
    @Column(name = "ubicacion_atencion")
    private String ubicacionAtencion;
    @Size(max = 100)
    @Column(name = "cama_atencion")
    private String camaAtencion;
    @Size(max = 200)
    @Column(name = "conducta_atencion")
    private String conductaAtencion;
    @Size(max = 50)
    @Column(name = "motivo_consulta")
    private String motivoConsulta;
    @Size(max = 1024)
    @Column(name = "diagnostico_medico")
    private String diagnosticoMedico;
    @Size(max = 200)
    @Column(name = "condicion")
    private String condicion;
    @Size(max = 200)
    @Column(name = "destino")
    private String destino;
    @Column(name = "fec_ingreso_paciente")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecIngresoPaciente;
    @Column(name = "fec_egreso_paciente")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecEgresoPaciente;
    @Size(max = 1024)
    @Column(name = "obs_atencion")
    private String obsAtencion;
    @Size(max = 1024)
    @Column(name = "desc_diagnostico_egreso")
    private String descDiagnosticoEgreso;
    @Column(name = "fec_proceso_atencion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecProcesoAtencion;
    @Size(max = 1014)
    @Column(name = "estancia_prolonga")
    private String estanciaProlonga;
    @Size(max = 3)
    @Column(name = "cod_especialidad")
    private String codEspecialidad;
    @Size(max = 2)
    @Column(name = "alto_costo")
    private String altoCosto;
    @Size(max = 100)
    @Column(name = "patologia_alto_costo")
    private String patologiaAltoCosto;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "costo_censo")
    private BigDecimal costoCenso;
    @Size(max = 50)
    @Column(name = "usuario_registra_atencion")
    private String usuarioRegistraAtencion;
    @Size(max = 50)
    @Column(name = "alta_temprana")
    private String altaTemprana;
    @Size(max = 1024)
    @Column(name = "justificacion_alta_temprana")
    private String justificacionAltaTemprana;
    @Size(max = 50)
    @Column(name = "indice_charlson")
    private String indiceCharlson;
    @Column(name = "peso")
    private Integer peso;
    @JoinColumn(name = "id_especialidad", referencedColumnName = "id_especialidad")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaEspecialidades idEspecialidad;
    @JoinColumn(name = "id_auditoria", referencedColumnName = "id_auditoria")
    @ManyToOne(fetch = FetchType.LAZY)
    private AcAuditorias idAuditoria;
    @JoinColumn(name = "id_usuario_sistema", referencedColumnName = "id_usuario_sistema")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaUsuariosSistema idUsuarioSistema;
    @JoinColumn(name = "id_ips", referencedColumnName = "id_ips")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIps idIps;

    public AcAuditoriasAtenciones() {
    }

    public AcAuditoriasAtenciones(Integer idAtencion) {
        this.idAtencion = idAtencion;
    }

    public Integer getIdAtencion() {
        return idAtencion;
    }

    public void setIdAtencion(Integer idAtencion) {
        this.idAtencion = idAtencion;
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

    public MaEspecialidades getIdEspecialidad() {
        return idEspecialidad;
    }

    public void setIdEspecialidad(MaEspecialidades idEspecialidad) {
        this.idEspecialidad = idEspecialidad;
    }

    public AcAuditorias getIdAuditoria() {
        return idAuditoria;
    }

    public void setIdAuditoria(AcAuditorias idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    public MaUsuariosSistema getIdUsuarioSistema() {
        return idUsuarioSistema;
    }

    public void setIdUsuarioSistema(MaUsuariosSistema idUsuarioSistema) {
        this.idUsuarioSistema = idUsuarioSistema;
    }

    public CoIps getIdIps() {
        return idIps;
    }

    public void setIdIps(CoIps idIps) {
        this.idIps = idIps;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAtencion != null ? idAtencion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AcAuditoriasAtenciones)) {
            return false;
        }
        AcAuditoriasAtenciones other = (AcAuditoriasAtenciones) object;
        if ((this.idAtencion == null && other.idAtencion != null) || (this.idAtencion != null && !this.idAtencion.equals(other.idAtencion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AcAuditoriasAtenciones[ idAtencion=" + idAtencion + " ]";
    }
    
}
