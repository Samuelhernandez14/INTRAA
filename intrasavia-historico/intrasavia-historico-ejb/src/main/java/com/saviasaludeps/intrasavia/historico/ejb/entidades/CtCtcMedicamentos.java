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
@Table(name = "ct_ctc_medicamentos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CtCtcMedicamentos.findAll", query = "SELECT c FROM CtCtcMedicamentos c"),
    @NamedQuery(name = "CtCtcMedicamentos.findByIdCtcMedicamento", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.idCtcMedicamento = :idCtcMedicamento"),
    @NamedQuery(name = "CtCtcMedicamentos.findByIdServicioHomologo", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.idServicioHomologo = :idServicioHomologo"),
    @NamedQuery(name = "CtCtcMedicamentos.findByNumActa", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.numActa = :numActa"),
    @NamedQuery(name = "CtCtcMedicamentos.findByNumCaso", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.numCaso = :numCaso"),
    @NamedQuery(name = "CtCtcMedicamentos.findByFecActa", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.fecActa = :fecActa"),
    @NamedQuery(name = "CtCtcMedicamentos.findByFecRadicacion", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.fecRadicacion = :fecRadicacion"),
    @NamedQuery(name = "CtCtcMedicamentos.findByNomEps", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.nomEps = :nomEps"),
    @NamedQuery(name = "CtCtcMedicamentos.findByNumActaEps", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.numActaEps = :numActaEps"),
    @NamedQuery(name = "CtCtcMedicamentos.findByTipoDocumento", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.tipoDocumento = :tipoDocumento"),
    @NamedQuery(name = "CtCtcMedicamentos.findByDocumentoAfiliado", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.documentoAfiliado = :documentoAfiliado"),
    @NamedQuery(name = "CtCtcMedicamentos.findByNomAfiliado", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.nomAfiliado = :nomAfiliado"),
    @NamedQuery(name = "CtCtcMedicamentos.findBySexo", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.sexo = :sexo"),
    @NamedQuery(name = "CtCtcMedicamentos.findByFecNacimiento", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.fecNacimiento = :fecNacimiento"),
    @NamedQuery(name = "CtCtcMedicamentos.findByMunicipioAfiliado", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.municipioAfiliado = :municipioAfiliado"),
    @NamedQuery(name = "CtCtcMedicamentos.findByIpsSedeTratante", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.ipsSedeTratante = :ipsSedeTratante"),
    @NamedQuery(name = "CtCtcMedicamentos.findByCodigoHabilitacion", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.codigoHabilitacion = :codigoHabilitacion"),
    @NamedQuery(name = "CtCtcMedicamentos.findByNumeroHistoriaClinica", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.numeroHistoriaClinica = :numeroHistoriaClinica"),
    @NamedQuery(name = "CtCtcMedicamentos.findByResumenHistoriaClinica", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.resumenHistoriaClinica = :resumenHistoriaClinica"),
    @NamedQuery(name = "CtCtcMedicamentos.findByAnalisisCaso", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.analisisCaso = :analisisCaso"),
    @NamedQuery(name = "CtCtcMedicamentos.findByFecOrdenMedica", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.fecOrdenMedica = :fecOrdenMedica"),
    @NamedQuery(name = "CtCtcMedicamentos.findByMedicoTratante", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.medicoTratante = :medicoTratante"),
    @NamedQuery(name = "CtCtcMedicamentos.findByRegistroMedico", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.registroMedico = :registroMedico"),
    @NamedQuery(name = "CtCtcMedicamentos.findByEspecialidad", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.especialidad = :especialidad"),
    @NamedQuery(name = "CtCtcMedicamentos.findByCodDiagnostico", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.codDiagnostico = :codDiagnostico"),
    @NamedQuery(name = "CtCtcMedicamentos.findByNomDiagnostico", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.nomDiagnostico = :nomDiagnostico"),
    @NamedQuery(name = "CtCtcMedicamentos.findByEnfermedadAltocosto", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.enfermedadAltocosto = :enfermedadAltocosto"),
    @NamedQuery(name = "CtCtcMedicamentos.findByTratamiento", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.tratamiento = :tratamiento"),
    @NamedQuery(name = "CtCtcMedicamentos.findByCodServicio", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.codServicio = :codServicio"),
    @NamedQuery(name = "CtCtcMedicamentos.findByNomServicio", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.nomServicio = :nomServicio"),
    @NamedQuery(name = "CtCtcMedicamentos.findByPosologia", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.posologia = :posologia"),
    @NamedQuery(name = "CtCtcMedicamentos.findByFormaFarmaceutica", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.formaFarmaceutica = :formaFarmaceutica"),
    @NamedQuery(name = "CtCtcMedicamentos.findByDosisDia", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.dosisDia = :dosisDia"),
    @NamedQuery(name = "CtCtcMedicamentos.findByCantidad", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.cantidad = :cantidad"),
    @NamedQuery(name = "CtCtcMedicamentos.findByTiempoMes", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.tiempoMes = :tiempoMes"),
    @NamedQuery(name = "CtCtcMedicamentos.findByCodigocum", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.codigocum = :codigocum"),
    @NamedQuery(name = "CtCtcMedicamentos.findByCodServicioHomologo", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.codServicioHomologo = :codServicioHomologo"),
    @NamedQuery(name = "CtCtcMedicamentos.findByNomServicioHomologo", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.nomServicioHomologo = :nomServicioHomologo"),
    @NamedQuery(name = "CtCtcMedicamentos.findByPosologiaHomologo", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.posologiaHomologo = :posologiaHomologo"),
    @NamedQuery(name = "CtCtcMedicamentos.findByFormaFarmaHomologo", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.formaFarmaHomologo = :formaFarmaHomologo"),
    @NamedQuery(name = "CtCtcMedicamentos.findByDosisDiaHomologo", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.dosisDiaHomologo = :dosisDiaHomologo"),
    @NamedQuery(name = "CtCtcMedicamentos.findByCantidadHomologo", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.cantidadHomologo = :cantidadHomologo"),
    @NamedQuery(name = "CtCtcMedicamentos.findByTiempoMesHomologo", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.tiempoMesHomologo = :tiempoMesHomologo"),
    @NamedQuery(name = "CtCtcMedicamentos.findByObjetivo", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.objetivo = :objetivo"),
    @NamedQuery(name = "CtCtcMedicamentos.findByJustificacion", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.justificacion = :justificacion"),
    @NamedQuery(name = "CtCtcMedicamentos.findByObservacion", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.observacion = :observacion"),
    @NamedQuery(name = "CtCtcMedicamentos.findByConclusion", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.conclusion = :conclusion"),
    @NamedQuery(name = "CtCtcMedicamentos.findByNumeroAutorizacion", query = "SELECT c FROM CtCtcMedicamentos c WHERE c.numeroAutorizacion = :numeroAutorizacion")})
public class CtCtcMedicamentos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_ctc_medicamento")
    private Integer idCtcMedicamento;
    @Column(name = "id_servicio_homologo")
    private Integer idServicioHomologo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_acta")
    private int numActa;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_caso")
    private int numCaso;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_acta")
    @Temporal(TemporalType.DATE)
    private Date fecActa;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_radicacion")
    @Temporal(TemporalType.DATE)
    private Date fecRadicacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "nom_eps")
    private String nomEps;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "num_acta_eps")
    private String numActaEps;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 3)
    @Column(name = "tipo_documento")
    private String tipoDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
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
    @Column(name = "fec_nacimiento")
    @Temporal(TemporalType.DATE)
    private Date fecNacimiento;
    @Size(max = 100)
    @Column(name = "municipio_afiliado")
    private String municipioAfiliado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 250)
    @Column(name = "ips_sede_tratante")
    private String ipsSedeTratante;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 15)
    @Column(name = "codigo_habilitacion")
    private String codigoHabilitacion;
    @Size(max = 20)
    @Column(name = "numero_historia_clinica")
    private String numeroHistoriaClinica;
    @Size(max = 2147483647)
    @Column(name = "resumen_historia_clinica")
    private String resumenHistoriaClinica;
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
    @Column(name = "registro_medico")
    private String registroMedico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 150)
    @Column(name = "especialidad")
    private String especialidad;
    @Size(max = 10)
    @Column(name = "cod_diagnostico")
    private String codDiagnostico;
    @Size(max = 255)
    @Column(name = "nom_diagnostico")
    private String nomDiagnostico;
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
    @Size(max = 50)
    @Column(name = "posologia")
    private String posologia;
    @Size(max = 50)
    @Column(name = "forma_farmaceutica")
    private String formaFarmaceutica;
    @Size(max = 50)
    @Column(name = "dosis_dia")
    private String dosisDia;
    @Column(name = "cantidad")
    private Integer cantidad;
    @Column(name = "tiempo_mes")
    private Integer tiempoMes;
    @Size(max = 50)
    @Column(name = "Codigo_cum")
    private String codigocum;
    @Size(max = 20)
    @Column(name = "cod_servicio_homologo")
    private String codServicioHomologo;
    @Size(max = 255)
    @Column(name = "nom_servicio_homologo")
    private String nomServicioHomologo;
    @Size(max = 50)
    @Column(name = "posologia_homologo")
    private String posologiaHomologo;
    @Size(max = 50)
    @Column(name = "forma_farma_homologo")
    private String formaFarmaHomologo;
    @Size(max = 50)
    @Column(name = "dosis_dia_homologo")
    private String dosisDiaHomologo;
    @Column(name = "cantidad_homologo")
    private Integer cantidadHomologo;
    @Column(name = "tiempo_mes_homologo")
    private Integer tiempoMesHomologo;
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
    @Column(name = "numero_autorizacion")
    private String numeroAutorizacion;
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

    public CtCtcMedicamentos() {
    }

    public CtCtcMedicamentos(Integer idCtcMedicamento) {
        this.idCtcMedicamento = idCtcMedicamento;
    }

    public CtCtcMedicamentos(Integer idCtcMedicamento, int numActa, int numCaso, Date fecActa, Date fecRadicacion, String nomEps, String numActaEps, String tipoDocumento, String documentoAfiliado, String nomAfiliado, String sexo, Date fecNacimiento, String ipsSedeTratante, String codigoHabilitacion, String especialidad, boolean enfermedadAltocosto, String tratamiento, String codServicio, String nomServicio, String conclusion) {
        this.idCtcMedicamento = idCtcMedicamento;
        this.numActa = numActa;
        this.numCaso = numCaso;
        this.fecActa = fecActa;
        this.fecRadicacion = fecRadicacion;
        this.nomEps = nomEps;
        this.numActaEps = numActaEps;
        this.tipoDocumento = tipoDocumento;
        this.documentoAfiliado = documentoAfiliado;
        this.nomAfiliado = nomAfiliado;
        this.sexo = sexo;
        this.fecNacimiento = fecNacimiento;
        this.ipsSedeTratante = ipsSedeTratante;
        this.codigoHabilitacion = codigoHabilitacion;
        this.especialidad = especialidad;
        this.enfermedadAltocosto = enfermedadAltocosto;
        this.tratamiento = tratamiento;
        this.codServicio = codServicio;
        this.nomServicio = nomServicio;
        this.conclusion = conclusion;
    }

    public Integer getIdCtcMedicamento() {
        return idCtcMedicamento;
    }

    public void setIdCtcMedicamento(Integer idCtcMedicamento) {
        this.idCtcMedicamento = idCtcMedicamento;
    }

    public Integer getIdServicioHomologo() {
        return idServicioHomologo;
    }

    public void setIdServicioHomologo(Integer idServicioHomologo) {
        this.idServicioHomologo = idServicioHomologo;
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
        hash += (idCtcMedicamento != null ? idCtcMedicamento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CtCtcMedicamentos)) {
            return false;
        }
        CtCtcMedicamentos other = (CtCtcMedicamentos) object;
        if ((this.idCtcMedicamento == null && other.idCtcMedicamento != null) || (this.idCtcMedicamento != null && !this.idCtcMedicamento.equals(other.idCtcMedicamento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CtCtcMedicamentos[ idCtcMedicamento=" + idCtcMedicamento + " ]";
    }
    
}
