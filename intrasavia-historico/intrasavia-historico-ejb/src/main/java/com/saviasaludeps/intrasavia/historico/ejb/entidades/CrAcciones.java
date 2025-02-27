/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigInteger;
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
@Table(name = "cr_acciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CrAcciones.findAll", query = "SELECT c FROM CrAcciones c"),
    @NamedQuery(name = "CrAcciones.findByIdAccion", query = "SELECT c FROM CrAcciones c WHERE c.idAccion = :idAccion"),
    @NamedQuery(name = "CrAcciones.findByNumContacto", query = "SELECT c FROM CrAcciones c WHERE c.numContacto = :numContacto"),
    @NamedQuery(name = "CrAcciones.findByFecAccion", query = "SELECT c FROM CrAcciones c WHERE c.fecAccion = :fecAccion"),
    @NamedQuery(name = "CrAcciones.findByCodMunicipioReporte", query = "SELECT c FROM CrAcciones c WHERE c.codMunicipioReporte = :codMunicipioReporte"),
    @NamedQuery(name = "CrAcciones.findByCodHabilitacionSede", query = "SELECT c FROM CrAcciones c WHERE c.codHabilitacionSede = :codHabilitacionSede"),
    @NamedQuery(name = "CrAcciones.findByOtraIps", query = "SELECT c FROM CrAcciones c WHERE c.otraIps = :otraIps"),
    @NamedQuery(name = "CrAcciones.findByMedico", query = "SELECT c FROM CrAcciones c WHERE c.medico = :medico"),
    @NamedQuery(name = "CrAcciones.findByRespuesta", query = "SELECT c FROM CrAcciones c WHERE c.respuesta = :respuesta"),
    @NamedQuery(name = "CrAcciones.findByRemitido", query = "SELECT c FROM CrAcciones c WHERE c.remitido = :remitido"),
    @NamedQuery(name = "CrAcciones.findByNomUsuarioAccion", query = "SELECT c FROM CrAcciones c WHERE c.nomUsuarioAccion = :nomUsuarioAccion"),
    @NamedQuery(name = "CrAcciones.findByMotivoCierre", query = "SELECT c FROM CrAcciones c WHERE c.motivoCierre = :motivoCierre"),
    @NamedQuery(name = "CrAcciones.findByFecLlegadaIps", query = "SELECT c FROM CrAcciones c WHERE c.fecLlegadaIps = :fecLlegadaIps"),
    @NamedQuery(name = "CrAcciones.findByCodEspecialidad", query = "SELECT c FROM CrAcciones c WHERE c.codEspecialidad = :codEspecialidad"),
    @NamedQuery(name = "CrAcciones.findByObsAccion", query = "SELECT c FROM CrAcciones c WHERE c.obsAccion = :obsAccion"),
    @NamedQuery(name = "CrAcciones.findByTelefonoQuienAceptaRemision", query = "SELECT c FROM CrAcciones c WHERE c.telefonoQuienAceptaRemision = :telefonoQuienAceptaRemision"),
    @NamedQuery(name = "CrAcciones.findByCelularQuienAceptaRemision", query = "SELECT c FROM CrAcciones c WHERE c.celularQuienAceptaRemision = :celularQuienAceptaRemision"),
    @NamedQuery(name = "CrAcciones.findByCargoQuienAceptaRemision", query = "SELECT c FROM CrAcciones c WHERE c.cargoQuienAceptaRemision = :cargoQuienAceptaRemision"),
    @NamedQuery(name = "CrAcciones.findByEstadoRemision", query = "SELECT c FROM CrAcciones c WHERE c.estadoRemision = :estadoRemision"),
    @NamedQuery(name = "CrAcciones.findByNomQuienRecibePaciente", query = "SELECT c FROM CrAcciones c WHERE c.nomQuienRecibePaciente = :nomQuienRecibePaciente"),
    @NamedQuery(name = "CrAcciones.findByTelefonoQuienRecibePaciente", query = "SELECT c FROM CrAcciones c WHERE c.telefonoQuienRecibePaciente = :telefonoQuienRecibePaciente"),
    @NamedQuery(name = "CrAcciones.findByCelularQuienRecibePaciente", query = "SELECT c FROM CrAcciones c WHERE c.celularQuienRecibePaciente = :celularQuienRecibePaciente"),
    @NamedQuery(name = "CrAcciones.findByCargoQuienRecibePaciente", query = "SELECT c FROM CrAcciones c WHERE c.cargoQuienRecibePaciente = :cargoQuienRecibePaciente"),
    @NamedQuery(name = "CrAcciones.findByFecIngreso", query = "SELECT c FROM CrAcciones c WHERE c.fecIngreso = :fecIngreso"),
    @NamedQuery(name = "CrAcciones.findByMotivoCancelacion", query = "SELECT c FROM CrAcciones c WHERE c.motivoCancelacion = :motivoCancelacion")})
public class CrAcciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_accion")
    private Integer idAccion;
    @Column(name = "num_contacto")
    private BigInteger numContacto;
    @Column(name = "fec_accion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecAccion;
    @Size(max = 5)
    @Column(name = "cod_municipio_reporte")
    private String codMunicipioReporte;
    @Size(max = 13)
    @Column(name = "cod_habilitacion_sede")
    private String codHabilitacionSede;
    @Size(max = 50)
    @Column(name = "otra_ips")
    private String otraIps;
    @Size(max = 50)
    @Column(name = "medico")
    private String medico;
    @Size(max = 3000)
    @Column(name = "respuesta")
    private String respuesta;
    @Size(max = 2)
    @Column(name = "remitido")
    private String remitido;
    @Size(max = 40)
    @Column(name = "nom_usuario_accion")
    private String nomUsuarioAccion;
    @Size(max = 250)
    @Column(name = "motivo_cierre")
    private String motivoCierre;
    @Column(name = "fec_llegada_ips")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecLlegadaIps;
    @Size(max = 3)
    @Column(name = "cod_especialidad")
    private String codEspecialidad;
    @Size(max = 4000)
    @Column(name = "obs_accion")
    private String obsAccion;
    @Size(max = 30)
    @Column(name = "telefono_quien_acepta_remision")
    private String telefonoQuienAceptaRemision;
    @Size(max = 30)
    @Column(name = "celular_quien_acepta_remision")
    private String celularQuienAceptaRemision;
    @Size(max = 30)
    @Column(name = "cargo_quien_acepta_remision")
    private String cargoQuienAceptaRemision;
    @Size(max = 200)
    @Column(name = "estado_remision")
    private String estadoRemision;
    @Size(max = 100)
    @Column(name = "nom_quien_recibe_paciente")
    private String nomQuienRecibePaciente;
    @Size(max = 30)
    @Column(name = "telefono_quien_recibe_paciente")
    private String telefonoQuienRecibePaciente;
    @Size(max = 30)
    @Column(name = "celular_quien_recibe_paciente")
    private String celularQuienRecibePaciente;
    @Size(max = 30)
    @Column(name = "cargo_quien_recibe_paciente")
    private String cargoQuienRecibePaciente;
    @Column(name = "fec_ingreso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecIngreso;
    @Size(max = 30)
    @Column(name = "motivo_cancelacion")
    private String motivoCancelacion;
    @JoinColumn(name = "id_especialidad", referencedColumnName = "id_especialidad")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaEspecialidades idEspecialidad;
    @JoinColumn(name = "id_municipio", referencedColumnName = "id_municipio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaMunicipios idMunicipio;
    @JoinColumn(name = "id_contacto", referencedColumnName = "id_contacto")
    @ManyToOne(fetch = FetchType.LAZY)
    private CrContactos idContacto;
    @JoinColumn(name = "id_ips_sede", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSede;

    public CrAcciones() {
    }

    public CrAcciones(Integer idAccion) {
        this.idAccion = idAccion;
    }

    public Integer getIdAccion() {
        return idAccion;
    }

    public void setIdAccion(Integer idAccion) {
        this.idAccion = idAccion;
    }

    public BigInteger getNumContacto() {
        return numContacto;
    }

    public void setNumContacto(BigInteger numContacto) {
        this.numContacto = numContacto;
    }

    public Date getFecAccion() {
        return fecAccion;
    }

    public void setFecAccion(Date fecAccion) {
        this.fecAccion = fecAccion;
    }

    public String getCodMunicipioReporte() {
        return codMunicipioReporte;
    }

    public void setCodMunicipioReporte(String codMunicipioReporte) {
        this.codMunicipioReporte = codMunicipioReporte;
    }

    public String getCodHabilitacionSede() {
        return codHabilitacionSede;
    }

    public void setCodHabilitacionSede(String codHabilitacionSede) {
        this.codHabilitacionSede = codHabilitacionSede;
    }

    public String getOtraIps() {
        return otraIps;
    }

    public void setOtraIps(String otraIps) {
        this.otraIps = otraIps;
    }

    public String getMedico() {
        return medico;
    }

    public void setMedico(String medico) {
        this.medico = medico;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }

    public String getRemitido() {
        return remitido;
    }

    public void setRemitido(String remitido) {
        this.remitido = remitido;
    }

    public String getNomUsuarioAccion() {
        return nomUsuarioAccion;
    }

    public void setNomUsuarioAccion(String nomUsuarioAccion) {
        this.nomUsuarioAccion = nomUsuarioAccion;
    }

    public String getMotivoCierre() {
        return motivoCierre;
    }

    public void setMotivoCierre(String motivoCierre) {
        this.motivoCierre = motivoCierre;
    }

    public Date getFecLlegadaIps() {
        return fecLlegadaIps;
    }

    public void setFecLlegadaIps(Date fecLlegadaIps) {
        this.fecLlegadaIps = fecLlegadaIps;
    }

    public String getCodEspecialidad() {
        return codEspecialidad;
    }

    public void setCodEspecialidad(String codEspecialidad) {
        this.codEspecialidad = codEspecialidad;
    }

    public String getObsAccion() {
        return obsAccion;
    }

    public void setObsAccion(String obsAccion) {
        this.obsAccion = obsAccion;
    }

    public String getTelefonoQuienAceptaRemision() {
        return telefonoQuienAceptaRemision;
    }

    public void setTelefonoQuienAceptaRemision(String telefonoQuienAceptaRemision) {
        this.telefonoQuienAceptaRemision = telefonoQuienAceptaRemision;
    }

    public String getCelularQuienAceptaRemision() {
        return celularQuienAceptaRemision;
    }

    public void setCelularQuienAceptaRemision(String celularQuienAceptaRemision) {
        this.celularQuienAceptaRemision = celularQuienAceptaRemision;
    }

    public String getCargoQuienAceptaRemision() {
        return cargoQuienAceptaRemision;
    }

    public void setCargoQuienAceptaRemision(String cargoQuienAceptaRemision) {
        this.cargoQuienAceptaRemision = cargoQuienAceptaRemision;
    }

    public String getEstadoRemision() {
        return estadoRemision;
    }

    public void setEstadoRemision(String estadoRemision) {
        this.estadoRemision = estadoRemision;
    }

    public String getNomQuienRecibePaciente() {
        return nomQuienRecibePaciente;
    }

    public void setNomQuienRecibePaciente(String nomQuienRecibePaciente) {
        this.nomQuienRecibePaciente = nomQuienRecibePaciente;
    }

    public String getTelefonoQuienRecibePaciente() {
        return telefonoQuienRecibePaciente;
    }

    public void setTelefonoQuienRecibePaciente(String telefonoQuienRecibePaciente) {
        this.telefonoQuienRecibePaciente = telefonoQuienRecibePaciente;
    }

    public String getCelularQuienRecibePaciente() {
        return celularQuienRecibePaciente;
    }

    public void setCelularQuienRecibePaciente(String celularQuienRecibePaciente) {
        this.celularQuienRecibePaciente = celularQuienRecibePaciente;
    }

    public String getCargoQuienRecibePaciente() {
        return cargoQuienRecibePaciente;
    }

    public void setCargoQuienRecibePaciente(String cargoQuienRecibePaciente) {
        this.cargoQuienRecibePaciente = cargoQuienRecibePaciente;
    }

    public Date getFecIngreso() {
        return fecIngreso;
    }

    public void setFecIngreso(Date fecIngreso) {
        this.fecIngreso = fecIngreso;
    }

    public String getMotivoCancelacion() {
        return motivoCancelacion;
    }

    public void setMotivoCancelacion(String motivoCancelacion) {
        this.motivoCancelacion = motivoCancelacion;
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

    public CrContactos getIdContacto() {
        return idContacto;
    }

    public void setIdContacto(CrContactos idContacto) {
        this.idContacto = idContacto;
    }

    public CoIpsSedes getIdIpsSede() {
        return idIpsSede;
    }

    public void setIdIpsSede(CoIpsSedes idIpsSede) {
        this.idIpsSede = idIpsSede;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAccion != null ? idAccion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CrAcciones)) {
            return false;
        }
        CrAcciones other = (CrAcciones) object;
        if ((this.idAccion == null && other.idAccion != null) || (this.idAccion != null && !this.idAccion.equals(other.idAccion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CrAcciones[ idAccion=" + idAccion + " ]";
    }
    
}
