/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class CrAccion extends Auditoria{

    private Integer id;
    private BigInteger numContacto;
    private Date fecAccion;
    private String codMunicipioReporte;
    private String codHabilitacionSede;
    private String otraIps;
    private String medico;
    private String respuesta;
    private String remitido;
    private String nomUsuarioAccion;
    private String motivoCierre;
    private Date fecLlegadaIps;
    private String codEspecialidad;
    private String obsAccion;
    private String telefonoQuienAceptaRemision;
    private String celularQuienAceptaRemision;
    private String cargoQuienAceptaRemision;
    private String estadoRemision;
    private String nomQuienRecibePaciente;
    private String telefonoQuienRecibePaciente;
    private String celularQuienRecibePaciente;
    private String cargoQuienRecibePaciente;
    private Date fecIngreso;
    private String motivoCancelacion;
    private CoIpsSede ipsSede;
    private CrContacto contacto;
    private MaEspecialidad especialidad;
    private MaMunicipio municipio;
    private String aceptaRemisionString;
    private String recibePacienteString;

    public CrAccion() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public CoIpsSede getIpsSede() {
        return ipsSede;
    }

    public void setIpsSede(CoIpsSede ipsSede) {
        this.ipsSede = ipsSede;
    }

    public CrContacto getContacto() {
        return contacto;
    }

    public void setContacto(CrContacto contacto) {
        this.contacto = contacto;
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

    public String getAceptaRemisionString() {
        return aceptaRemisionString;
    }

    public void setAceptaRemisionString(String aceptaRemisionString) {
        this.aceptaRemisionString = aceptaRemisionString;
    }

    public String getRecibePacienteString() {
        return recibePacienteString;
    }

    public void setRecibePacienteString(String recibePacienteString) {
        this.recibePacienteString = recibePacienteString;
    }
    
    @Override
    public String toString() {
        return "CrAccion{" + "id=" + id + ", numContacto=" + numContacto + ", fecAccion=" + fecAccion + ", codMunicipioReporte=" + codMunicipioReporte + ", codHabilitacionSede=" + codHabilitacionSede + ", otraIps=" + otraIps + ", medico=" + medico + ", respuesta=" + respuesta + ", remitido=" + remitido + ", nomUsuarioAccion=" + nomUsuarioAccion + ", motivoCierre=" + motivoCierre + ", fecLlegadaIps=" + fecLlegadaIps + ", codEspecialidad=" + codEspecialidad + ", obsAccion=" + obsAccion + ", telefonoQuienAceptaRemision=" + telefonoQuienAceptaRemision + ", celularQuienAceptaRemision=" + celularQuienAceptaRemision + ", cargoQuienAceptaRemision=" + cargoQuienAceptaRemision + ", estadoRemision=" + estadoRemision + ", nomQuienRecibePaciente=" + nomQuienRecibePaciente + ", telefonoQuienRecibePaciente=" + telefonoQuienRecibePaciente + ", celularQuienRecibePaciente=" + celularQuienRecibePaciente + ", cargoQuienRecibePaciente=" + cargoQuienRecibePaciente + ", fecIngreso=" + fecIngreso + ", motivoCancelacion=" + motivoCancelacion + ", ipsSede=" + ipsSede + ", contacto=" + contacto + ", especialidad=" + especialidad + ", municipio=" + municipio + '}';
    }
    
}
