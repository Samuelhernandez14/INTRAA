/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigInteger;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Fabian Coronel
 */
@Entity
@Table(name = "cr_contactos_datos_clinicos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CrContactosDatosClinicos.findAll", query = "SELECT c FROM CrContactosDatosClinicos c"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByIdContactoDatoClinico", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.idContactoDatoClinico = :idContactoDatoClinico"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByNumContacto", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.numContacto = :numContacto"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByDocumentoMedico", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.documentoMedico = :documentoMedico"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByRegistroMedico", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.registroMedico = :registroMedico"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByNombreMedico", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.nombreMedico = :nombreMedico"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByApellidoMedico", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.apellidoMedico = :apellidoMedico"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByCodDiagnostico", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.codDiagnostico = :codDiagnostico"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByCodDiagnosticoRelacionado1", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.codDiagnosticoRelacionado1 = :codDiagnosticoRelacionado1"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByCodDiagnosticoRelacionado2", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.codDiagnosticoRelacionado2 = :codDiagnosticoRelacionado2"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByCodEspecialidad", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.codEspecialidad = :codEspecialidad"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByTipoRemision", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.tipoRemision = :tipoRemision"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByObsDatosClinicos", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.obsDatosClinicos = :obsDatosClinicos"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByFrecuenciaCardiaca", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.frecuenciaCardiaca = :frecuenciaCardiaca"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByFrecuenciaRespiratoria", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.frecuenciaRespiratoria = :frecuenciaRespiratoria"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByTemperatura", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.temperatura = :temperatura"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByPresionArterial", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.presionArterial = :presionArterial"),
    @NamedQuery(name = "CrContactosDatosClinicos.findBySistemaNeurologico", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.sistemaNeurologico = :sistemaNeurologico"),
    @NamedQuery(name = "CrContactosDatosClinicos.findBySistemaOrgSentidos", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.sistemaOrgSentidos = :sistemaOrgSentidos"),
    @NamedQuery(name = "CrContactosDatosClinicos.findBySistemaCardiovascular", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.sistemaCardiovascular = :sistemaCardiovascular"),
    @NamedQuery(name = "CrContactosDatosClinicos.findBySistemaRespiratorio", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.sistemaRespiratorio = :sistemaRespiratorio"),
    @NamedQuery(name = "CrContactosDatosClinicos.findBySistemaDigestivo", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.sistemaDigestivo = :sistemaDigestivo"),
    @NamedQuery(name = "CrContactosDatosClinicos.findBySistemaGenitoUrinario", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.sistemaGenitoUrinario = :sistemaGenitoUrinario"),
    @NamedQuery(name = "CrContactosDatosClinicos.findBySistemaOsteomuscular", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.sistemaOsteomuscular = :sistemaOsteomuscular"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByAyudaDiagnostica", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.ayudaDiagnostica = :ayudaDiagnostica"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByTratamiento", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.tratamiento = :tratamiento"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByConductaRemision", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.conductaRemision = :conductaRemision"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByPresionArterialDiastolica", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.presionArterialDiastolica = :presionArterialDiastolica"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByTalla", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.talla = :talla"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByPeso", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.peso = :peso"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByMaterna", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.materna = :materna"),
    @NamedQuery(name = "CrContactosDatosClinicos.findByNeonato", query = "SELECT c FROM CrContactosDatosClinicos c WHERE c.neonato = :neonato")})
public class CrContactosDatosClinicos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_contacto_dato_clinico")
    private Integer idContactoDatoClinico;
    @Column(name = "num_contacto")
    private BigInteger numContacto;
    @Size(max = 20)
    @Column(name = "documento_medico")
    private String documentoMedico;
    @Size(max = 20)
    @Column(name = "registro_medico")
    private String registroMedico;
    @Size(max = 50)
    @Column(name = "nombre_medico")
    private String nombreMedico;
    @Size(max = 50)
    @Column(name = "apellido_medico")
    private String apellidoMedico;
    @Size(max = 10)
    @Column(name = "cod_diagnostico")
    private String codDiagnostico;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_relacionado_1")
    private String codDiagnosticoRelacionado1;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_relacionado_2")
    private String codDiagnosticoRelacionado2;
    @Size(max = 3)
    @Column(name = "cod_especialidad")
    private String codEspecialidad;
    @Size(max = 20)
    @Column(name = "tipo_remision")
    private String tipoRemision;
    @Size(max = 5000)
    @Column(name = "obs_datos_clinicos")
    private String obsDatosClinicos;
    @Size(max = 20)
    @Column(name = "frecuencia_cardiaca")
    private String frecuenciaCardiaca;
    @Size(max = 10)
    @Column(name = "frecuencia_respiratoria")
    private String frecuenciaRespiratoria;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "temperatura")
    private Float temperatura;
    @Size(max = 10)
    @Column(name = "presion_arterial")
    private String presionArterial;
    @Size(max = 2000)
    @Column(name = "sistema_neurologico")
    private String sistemaNeurologico;
    @Size(max = 2000)
    @Column(name = "sistema_org_sentidos")
    private String sistemaOrgSentidos;
    @Size(max = 2000)
    @Column(name = "sistema_cardiovascular")
    private String sistemaCardiovascular;
    @Size(max = 2000)
    @Column(name = "sistema_respiratorio")
    private String sistemaRespiratorio;
    @Size(max = 2000)
    @Column(name = "sistema_digestivo")
    private String sistemaDigestivo;
    @Size(max = 2000)
    @Column(name = "sistema_genito_urinario")
    private String sistemaGenitoUrinario;
    @Size(max = 2000)
    @Column(name = "sistema_osteomuscular")
    private String sistemaOsteomuscular;
    @Size(max = 2000)
    @Column(name = "ayuda_diagnostica")
    private String ayudaDiagnostica;
    @Size(max = 2000)
    @Column(name = "tratamiento")
    private String tratamiento;
    @Size(max = 50)
    @Column(name = "conducta_remision")
    private String conductaRemision;
    @Size(max = 10)
    @Column(name = "presion_arterial_diastolica")
    private String presionArterialDiastolica;
    @Size(max = 10)
    @Column(name = "talla")
    private String talla;
    @Size(max = 10)
    @Column(name = "peso")
    private String peso;
    @Size(max = 2)
    @Column(name = "materna")
    private String materna;
    @Size(max = 2)
    @Column(name = "neonato")
    private String neonato;
    @JoinColumn(name = "id_contacto", referencedColumnName = "id_contacto")
    @ManyToOne
    private CrContactos idContacto;
    @JoinColumn(name = "id_diagnostico", referencedColumnName = "id_diagnostico")
    @ManyToOne
    private MaDiagnosticos idDiagnostico;
    @JoinColumn(name = "id_diagnostico1", referencedColumnName = "id_diagnostico")
    @ManyToOne
    private MaDiagnosticos idDiagnostico1;
    @JoinColumn(name = "id_diagnostico2", referencedColumnName = "id_diagnostico")
    @ManyToOne
    private MaDiagnosticos idDiagnostico2;
    @JoinColumn(name = "id_especialidad", referencedColumnName = "id_especialidad")
    @ManyToOne
    private MaEspecialidades idEspecialidad;

    public CrContactosDatosClinicos() {
    }

    public CrContactosDatosClinicos(Integer idContactoDatoClinico) {
        this.idContactoDatoClinico = idContactoDatoClinico;
    }

    public Integer getIdContactoDatoClinico() {
        return idContactoDatoClinico;
    }

    public void setIdContactoDatoClinico(Integer idContactoDatoClinico) {
        this.idContactoDatoClinico = idContactoDatoClinico;
    }

    public BigInteger getNumContacto() {
        return numContacto;
    }

    public void setNumContacto(BigInteger numContacto) {
        this.numContacto = numContacto;
    }

    public String getDocumentoMedico() {
        return documentoMedico;
    }

    public void setDocumentoMedico(String documentoMedico) {
        this.documentoMedico = documentoMedico;
    }

    public String getRegistroMedico() {
        return registroMedico;
    }

    public void setRegistroMedico(String registroMedico) {
        this.registroMedico = registroMedico;
    }

    public String getNombreMedico() {
        return nombreMedico;
    }

    public void setNombreMedico(String nombreMedico) {
        this.nombreMedico = nombreMedico;
    }

    public String getApellidoMedico() {
        return apellidoMedico;
    }

    public void setApellidoMedico(String apellidoMedico) {
        this.apellidoMedico = apellidoMedico;
    }

    public String getCodDiagnostico() {
        return codDiagnostico;
    }

    public void setCodDiagnostico(String codDiagnostico) {
        this.codDiagnostico = codDiagnostico;
    }

    public String getCodDiagnosticoRelacionado1() {
        return codDiagnosticoRelacionado1;
    }

    public void setCodDiagnosticoRelacionado1(String codDiagnosticoRelacionado1) {
        this.codDiagnosticoRelacionado1 = codDiagnosticoRelacionado1;
    }

    public String getCodDiagnosticoRelacionado2() {
        return codDiagnosticoRelacionado2;
    }

    public void setCodDiagnosticoRelacionado2(String codDiagnosticoRelacionado2) {
        this.codDiagnosticoRelacionado2 = codDiagnosticoRelacionado2;
    }

    public String getCodEspecialidad() {
        return codEspecialidad;
    }

    public void setCodEspecialidad(String codEspecialidad) {
        this.codEspecialidad = codEspecialidad;
    }

    public String getTipoRemision() {
        return tipoRemision;
    }

    public void setTipoRemision(String tipoRemision) {
        this.tipoRemision = tipoRemision;
    }

    public String getObsDatosClinicos() {
        return obsDatosClinicos;
    }

    public void setObsDatosClinicos(String obsDatosClinicos) {
        this.obsDatosClinicos = obsDatosClinicos;
    }

    public String getFrecuenciaCardiaca() {
        return frecuenciaCardiaca;
    }

    public void setFrecuenciaCardiaca(String frecuenciaCardiaca) {
        this.frecuenciaCardiaca = frecuenciaCardiaca;
    }

    public String getFrecuenciaRespiratoria() {
        return frecuenciaRespiratoria;
    }

    public void setFrecuenciaRespiratoria(String frecuenciaRespiratoria) {
        this.frecuenciaRespiratoria = frecuenciaRespiratoria;
    }

    public Float getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(Float temperatura) {
        this.temperatura = temperatura;
    }

    public String getPresionArterial() {
        return presionArterial;
    }

    public void setPresionArterial(String presionArterial) {
        this.presionArterial = presionArterial;
    }

    public String getSistemaNeurologico() {
        return sistemaNeurologico;
    }

    public void setSistemaNeurologico(String sistemaNeurologico) {
        this.sistemaNeurologico = sistemaNeurologico;
    }

    public String getSistemaOrgSentidos() {
        return sistemaOrgSentidos;
    }

    public void setSistemaOrgSentidos(String sistemaOrgSentidos) {
        this.sistemaOrgSentidos = sistemaOrgSentidos;
    }

    public String getSistemaCardiovascular() {
        return sistemaCardiovascular;
    }

    public void setSistemaCardiovascular(String sistemaCardiovascular) {
        this.sistemaCardiovascular = sistemaCardiovascular;
    }

    public String getSistemaRespiratorio() {
        return sistemaRespiratorio;
    }

    public void setSistemaRespiratorio(String sistemaRespiratorio) {
        this.sistemaRespiratorio = sistemaRespiratorio;
    }

    public String getSistemaDigestivo() {
        return sistemaDigestivo;
    }

    public void setSistemaDigestivo(String sistemaDigestivo) {
        this.sistemaDigestivo = sistemaDigestivo;
    }

    public String getSistemaGenitoUrinario() {
        return sistemaGenitoUrinario;
    }

    public void setSistemaGenitoUrinario(String sistemaGenitoUrinario) {
        this.sistemaGenitoUrinario = sistemaGenitoUrinario;
    }

    public String getSistemaOsteomuscular() {
        return sistemaOsteomuscular;
    }

    public void setSistemaOsteomuscular(String sistemaOsteomuscular) {
        this.sistemaOsteomuscular = sistemaOsteomuscular;
    }

    public String getAyudaDiagnostica() {
        return ayudaDiagnostica;
    }

    public void setAyudaDiagnostica(String ayudaDiagnostica) {
        this.ayudaDiagnostica = ayudaDiagnostica;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public String getConductaRemision() {
        return conductaRemision;
    }

    public void setConductaRemision(String conductaRemision) {
        this.conductaRemision = conductaRemision;
    }

    public String getPresionArterialDiastolica() {
        return presionArterialDiastolica;
    }

    public void setPresionArterialDiastolica(String presionArterialDiastolica) {
        this.presionArterialDiastolica = presionArterialDiastolica;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public String getPeso() {
        return peso;
    }

    public void setPeso(String peso) {
        this.peso = peso;
    }

    public String getMaterna() {
        return materna;
    }

    public void setMaterna(String materna) {
        this.materna = materna;
    }

    public String getNeonato() {
        return neonato;
    }

    public void setNeonato(String neonato) {
        this.neonato = neonato;
    }

    public CrContactos getIdContacto() {
        return idContacto;
    }

    public void setIdContacto(CrContactos idContacto) {
        this.idContacto = idContacto;
    }

    public MaDiagnosticos getIdDiagnostico() {
        return idDiagnostico;
    }

    public void setIdDiagnostico(MaDiagnosticos idDiagnostico) {
        this.idDiagnostico = idDiagnostico;
    }

    public MaDiagnosticos getIdDiagnostico1() {
        return idDiagnostico1;
    }

    public void setIdDiagnostico1(MaDiagnosticos idDiagnostico1) {
        this.idDiagnostico1 = idDiagnostico1;
    }

    public MaDiagnosticos getIdDiagnostico2() {
        return idDiagnostico2;
    }

    public void setIdDiagnostico2(MaDiagnosticos idDiagnostico2) {
        this.idDiagnostico2 = idDiagnostico2;
    }

    public MaEspecialidades getIdEspecialidad() {
        return idEspecialidad;
    }

    public void setIdEspecialidad(MaEspecialidades idEspecialidad) {
        this.idEspecialidad = idEspecialidad;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idContactoDatoClinico != null ? idContactoDatoClinico.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CrContactosDatosClinicos)) {
            return false;
        }
        CrContactosDatosClinicos other = (CrContactosDatosClinicos) object;
        if ((this.idContactoDatoClinico == null && other.idContactoDatoClinico != null) || (this.idContactoDatoClinico != null && !this.idContactoDatoClinico.equals(other.idContactoDatoClinico))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CrContactosDatosClinicos[ idContactoDatoClinico=" + idContactoDatoClinico + " ]";
    }
    
}
