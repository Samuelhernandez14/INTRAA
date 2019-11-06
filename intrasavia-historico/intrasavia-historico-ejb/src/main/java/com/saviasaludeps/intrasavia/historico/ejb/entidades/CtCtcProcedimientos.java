/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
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
 * @author Fabian Coronel
 */
@Entity
@Table(name = "ct_ctc_procedimientos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CtCtcProcedimientos.findAll", query = "SELECT c FROM CtCtcProcedimientos c"),
    @NamedQuery(name = "CtCtcProcedimientos.findByIdCtcProcedimiento", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.idCtcProcedimiento = :idCtcProcedimiento"),
    @NamedQuery(name = "CtCtcProcedimientos.findByIdServicioHomologo", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.idServicioHomologo = :idServicioHomologo"),
    @NamedQuery(name = "CtCtcProcedimientos.findByNomEps", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.nomEps = :nomEps"),
    @NamedQuery(name = "CtCtcProcedimientos.findByTipoDocumento", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.tipoDocumento = :tipoDocumento"),
    @NamedQuery(name = "CtCtcProcedimientos.findByDocumentoAfiliado", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.documentoAfiliado = :documentoAfiliado"),
    @NamedQuery(name = "CtCtcProcedimientos.findByNomAfiliado", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.nomAfiliado = :nomAfiliado"),
    @NamedQuery(name = "CtCtcProcedimientos.findBySexo", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.sexo = :sexo"),
    @NamedQuery(name = "CtCtcProcedimientos.findByFechaNacimiento", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.fechaNacimiento = :fechaNacimiento"),
    @NamedQuery(name = "CtCtcProcedimientos.findByMunicipioAfiliado", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.municipioAfiliado = :municipioAfiliado"),
    @NamedQuery(name = "CtCtcProcedimientos.findByFecRadicacion", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.fecRadicacion = :fecRadicacion"),
    @NamedQuery(name = "CtCtcProcedimientos.findByNumeroActa", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.numeroActa = :numeroActa"),
    @NamedQuery(name = "CtCtcProcedimientos.findByNumeroCaso", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.numeroCaso = :numeroCaso"),
    @NamedQuery(name = "CtCtcProcedimientos.findByFecActa", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.fecActa = :fecActa"),
    @NamedQuery(name = "CtCtcProcedimientos.findByNumActaeps", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.numActaeps = :numActaeps"),
    @NamedQuery(name = "CtCtcProcedimientos.findByIpsSedeTratante", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.ipsSedeTratante = :ipsSedeTratante"),
    @NamedQuery(name = "CtCtcProcedimientos.findByCodigoHabilitacion", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.codigoHabilitacion = :codigoHabilitacion"),
    @NamedQuery(name = "CtCtcProcedimientos.findByNumHistoriaClinica", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.numHistoriaClinica = :numHistoriaClinica"),
    @NamedQuery(name = "CtCtcProcedimientos.findByResHistoriaClinica", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.resHistoriaClinica = :resHistoriaClinica"),
    @NamedQuery(name = "CtCtcProcedimientos.findByAnalisisCaso", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.analisisCaso = :analisisCaso"),
    @NamedQuery(name = "CtCtcProcedimientos.findByFecOrdenMedica", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.fecOrdenMedica = :fecOrdenMedica"),
    @NamedQuery(name = "CtCtcProcedimientos.findByMedicoTratante", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.medicoTratante = :medicoTratante"),
    @NamedQuery(name = "CtCtcProcedimientos.findByRegMedico", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.regMedico = :regMedico"),
    @NamedQuery(name = "CtCtcProcedimientos.findByNomEspecialidad", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.nomEspecialidad = :nomEspecialidad"),
    @NamedQuery(name = "CtCtcProcedimientos.findByNomDiagnostico", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.nomDiagnostico = :nomDiagnostico"),
    @NamedQuery(name = "CtCtcProcedimientos.findByCodDiagnostico", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.codDiagnostico = :codDiagnostico"),
    @NamedQuery(name = "CtCtcProcedimientos.findByEnfermedadAltocosto", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.enfermedadAltocosto = :enfermedadAltocosto"),
    @NamedQuery(name = "CtCtcProcedimientos.findByTratamiento", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.tratamiento = :tratamiento"),
    @NamedQuery(name = "CtCtcProcedimientos.findByCodServicio", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.codServicio = :codServicio"),
    @NamedQuery(name = "CtCtcProcedimientos.findByNomServicio", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.nomServicio = :nomServicio"),
    @NamedQuery(name = "CtCtcProcedimientos.findByFrecuenciaUso", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.frecuenciaUso = :frecuenciaUso"),
    @NamedQuery(name = "CtCtcProcedimientos.findByCantidad", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.cantidad = :cantidad"),
    @NamedQuery(name = "CtCtcProcedimientos.findByNomServicioHomologo", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.nomServicioHomologo = :nomServicioHomologo"),
    @NamedQuery(name = "CtCtcProcedimientos.findByCodServicioHomologo", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.codServicioHomologo = :codServicioHomologo"),
    @NamedQuery(name = "CtCtcProcedimientos.findByFrecuenciaHomologo", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.frecuenciaHomologo = :frecuenciaHomologo"),
    @NamedQuery(name = "CtCtcProcedimientos.findByCantidadHomologo", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.cantidadHomologo = :cantidadHomologo"),
    @NamedQuery(name = "CtCtcProcedimientos.findByPactObjUnicoHomologo", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.pactObjUnicoHomologo = :pactObjUnicoHomologo"),
    @NamedQuery(name = "CtCtcProcedimientos.findByPactObjReptHomologo", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.pactObjReptHomologo = :pactObjReptHomologo"),
    @NamedQuery(name = "CtCtcProcedimientos.findByPactMotivoHomologo", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.pactMotivoHomologo = :pactMotivoHomologo"),
    @NamedQuery(name = "CtCtcProcedimientos.findByObjetivo", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.objetivo = :objetivo"),
    @NamedQuery(name = "CtCtcProcedimientos.findByJustificacion", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.justificacion = :justificacion"),
    @NamedQuery(name = "CtCtcProcedimientos.findByObservacion", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.observacion = :observacion"),
    @NamedQuery(name = "CtCtcProcedimientos.findByConclusion", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.conclusion = :conclusion"),
    @NamedQuery(name = "CtCtcProcedimientos.findByNumAutorizacion", query = "SELECT c FROM CtCtcProcedimientos c WHERE c.numAutorizacion = :numAutorizacion")})
public class CtCtcProcedimientos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_ctc_procedimiento")
    private Integer idCtcProcedimiento;
    @Column(name = "id_servicio_homologo")
    private Integer idServicioHomologo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "nom_eps")
    private String nomEps;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "tipo_documento")
    private String tipoDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "documento_afiliado")
    private String documentoAfiliado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 150)
    @Column(name = "nom_afiliado")
    private String nomAfiliado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "sexo")
    private String sexo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_nacimiento")
    @Temporal(TemporalType.DATE)
    private Date fechaNacimiento;
    @Size(max = 100)
    @Column(name = "municipio_afiliado")
    private String municipioAfiliado;
    @Column(name = "fec_radicacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecRadicacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "numero_acta")
    private int numeroActa;
    @Basic(optional = false)
    @NotNull
    @Column(name = "numero_caso")
    private int numeroCaso;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_acta")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecActa;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "num_actaeps")
    private String numActaeps;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 250)
    @Column(name = "ips_sede_tratante")
    private String ipsSedeTratante;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "codigo_habilitacion")
    private String codigoHabilitacion;
    @Size(max = 20)
    @Column(name = "num_historia_clinica")
    private String numHistoriaClinica;
    @Size(max = 2147483647)
    @Column(name = "res_historia_clinica")
    private String resHistoriaClinica;
    @Size(max = 8000)
    @Column(name = "analisis_caso")
    private String analisisCaso;
    @Column(name = "fec_orden_medica")
    @Temporal(TemporalType.DATE)
    private Date fecOrdenMedica;
    @Size(max = 50)
    @Column(name = "medico_tratante")
    private String medicoTratante;
    @Size(max = 10)
    @Column(name = "reg_medico")
    private String regMedico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 150)
    @Column(name = "nom_especialidad")
    private String nomEspecialidad;
    @Size(max = 255)
    @Column(name = "nom_diagnostico")
    private String nomDiagnostico;
    @Size(max = 10)
    @Column(name = "cod_diagnostico")
    private String codDiagnostico;
    @Basic(optional = false)
    @NotNull
    @Column(name = "enfermedad_altocosto")
    private boolean enfermedadAltocosto;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "tratamiento")
    private String tratamiento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "cod_servicio")
    private String codServicio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "nom_servicio")
    private String nomServicio;
    @Column(name = "frecuencia_uso")
    private Integer frecuenciaUso;
    @Column(name = "cantidad")
    private Integer cantidad;
    @Size(max = 255)
    @Column(name = "nom_servicio_homologo")
    private String nomServicioHomologo;
    @Size(max = 20)
    @Column(name = "cod_servicio_homologo")
    private String codServicioHomologo;
    @Column(name = "frecuencia_homologo")
    private Integer frecuenciaHomologo;
    @Column(name = "cantidad_homologo")
    private Integer cantidadHomologo;
    @Column(name = "pact_obj_unico_homologo")
    private Integer pactObjUnicoHomologo;
    @Column(name = "pact_obj_rept_homologo")
    private Integer pactObjReptHomologo;
    @Column(name = "pact_motivo_homologo")
    private Integer pactMotivoHomologo;
    @Size(max = 80)
    @Column(name = "objetivo")
    private String objetivo;
    @Size(max = 2147483647)
    @Column(name = "justificacion")
    private String justificacion;
    @Size(max = 255)
    @Column(name = "observacion")
    private String observacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "conclusion")
    private String conclusion;
    @Size(max = 20)
    @Column(name = "num_autorizacion")
    private String numAutorizacion;
    @JoinColumn(name = "id_afiliado", referencedColumnName = "id_afiliado")
    @ManyToOne
    private AfAfiliados idAfiliado;
    @JoinColumn(name = "id_anexo4", referencedColumnName = "id_anexo4")
    @ManyToOne
    private AuAnexo4 idAnexo4;
    @JoinColumn(name = "id_ips_sede", referencedColumnName = "id_ips_sede")
    @ManyToOne
    private CoIpsSedes idIpsSede;
    @JoinColumn(name = "id_diagnostico", referencedColumnName = "id_diagnostico")
    @ManyToOne
    private MaDiagnosticos idDiagnostico;
    @JoinColumn(name = "id_especialidad", referencedColumnName = "id_especialidad")
    @ManyToOne
    private MaEspecialidades idEspecialidad;
    @JoinColumn(name = "id_municipio", referencedColumnName = "id_municipio")
    @ManyToOne
    private MaMunicipios idMunicipio;
    @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio")
    @ManyToOne
    private MaServicios idServicio;

    public CtCtcProcedimientos() {
    }

    public CtCtcProcedimientos(Integer idCtcProcedimiento) {
        this.idCtcProcedimiento = idCtcProcedimiento;
    }

    public CtCtcProcedimientos(Integer idCtcProcedimiento, String nomEps, String tipoDocumento, String documentoAfiliado, String nomAfiliado, String sexo, Date fechaNacimiento, int numeroActa, int numeroCaso, Date fecActa, String numActaeps, String ipsSedeTratante, String codigoHabilitacion, String nomEspecialidad, boolean enfermedadAltocosto, String tratamiento, String codServicio, String nomServicio, String conclusion) {
        this.idCtcProcedimiento = idCtcProcedimiento;
        this.nomEps = nomEps;
        this.tipoDocumento = tipoDocumento;
        this.documentoAfiliado = documentoAfiliado;
        this.nomAfiliado = nomAfiliado;
        this.sexo = sexo;
        this.fechaNacimiento = fechaNacimiento;
        this.numeroActa = numeroActa;
        this.numeroCaso = numeroCaso;
        this.fecActa = fecActa;
        this.numActaeps = numActaeps;
        this.ipsSedeTratante = ipsSedeTratante;
        this.codigoHabilitacion = codigoHabilitacion;
        this.nomEspecialidad = nomEspecialidad;
        this.enfermedadAltocosto = enfermedadAltocosto;
        this.tratamiento = tratamiento;
        this.codServicio = codServicio;
        this.nomServicio = nomServicio;
        this.conclusion = conclusion;
    }

    public Integer getIdCtcProcedimiento() {
        return idCtcProcedimiento;
    }

    public void setIdCtcProcedimiento(Integer idCtcProcedimiento) {
        this.idCtcProcedimiento = idCtcProcedimiento;
    }

    public Integer getIdServicioHomologo() {
        return idServicioHomologo;
    }

    public void setIdServicioHomologo(Integer idServicioHomologo) {
        this.idServicioHomologo = idServicioHomologo;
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

    public boolean getEnfermedadAltocosto() {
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

    public AfAfiliados getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(AfAfiliados idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public AuAnexo4 getIdAnexo4() {
        return idAnexo4;
    }

    public void setIdAnexo4(AuAnexo4 idAnexo4) {
        this.idAnexo4 = idAnexo4;
    }

    public CoIpsSedes getIdIpsSede() {
        return idIpsSede;
    }

    public void setIdIpsSede(CoIpsSedes idIpsSede) {
        this.idIpsSede = idIpsSede;
    }

    public MaDiagnosticos getIdDiagnostico() {
        return idDiagnostico;
    }

    public void setIdDiagnostico(MaDiagnosticos idDiagnostico) {
        this.idDiagnostico = idDiagnostico;
    }

    public MaEspecialidades getIdEspecialidad() {
        return idEspecialidad;
    }

    public void setIdEspecialidad(MaEspecialidades idEspecialidad) {
        this.idEspecialidad = idEspecialidad;
    }

    public MaMunicipios getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(MaMunicipios idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public MaServicios getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(MaServicios idServicio) {
        this.idServicio = idServicio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCtcProcedimiento != null ? idCtcProcedimiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CtCtcProcedimientos)) {
            return false;
        }
        CtCtcProcedimientos other = (CtCtcProcedimientos) object;
        if ((this.idCtcProcedimiento == null && other.idCtcProcedimiento != null) || (this.idCtcProcedimiento != null && !this.idCtcProcedimiento.equals(other.idCtcProcedimiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CtCtcProcedimientos[ idCtcProcedimiento=" + idCtcProcedimiento + " ]";
    }
    
}
