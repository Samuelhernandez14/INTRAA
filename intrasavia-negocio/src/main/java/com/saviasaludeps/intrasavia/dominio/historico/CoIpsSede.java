/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.historico.CoIps;
import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author Fabian Coronel
 */
public class CoIpsSede implements Serializable {

    private Integer id;
    private String codHabilitacionSede;
    private String codHabilitacionIps;
    private String nomSede;
    private String tipoPrestador;
    private String localidad;
    private Integer idMunicipio;
    private String codMunicipioSede;
    private String barrioSede;
    private String direccionSede;
    private String telefonoSede;
    private String faxSede;
    private String emailSede;
    private String numSede;
    private String actividadEconomica;
    private String director;
    private String fecIncripcion;
    private String fecVencimiento;
    private String numActo;
    private String fechaActo;
    private String fecRenovacion;
    private String interrupcionVoluntariaEmbarazo;
    private String sedePrincipal;
    private String codZonaGeografica;
    private String autorizaSinContrato;
    private String estadoSedeIps;
    private String emailAlterno1;
    private String emailAlterno2;
    private String prefijoFacturacionDian;
    private String obsIpsSede;
    private CoIps idIps;

    public CoIpsSede() {
    }

    public CoIpsSede(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodHabilitacionSede() {
        return codHabilitacionSede;
    }

    public void setCodHabilitacionSede(String codHabilitacionSede) {
        this.codHabilitacionSede = codHabilitacionSede;
    }

    public String getCodHabilitacionIps() {
        return codHabilitacionIps;
    }

    public void setCodHabilitacionIps(String codHabilitacionIps) {
        this.codHabilitacionIps = codHabilitacionIps;
    }

    public String getNomSede() {
        return nomSede;
    }

    public void setNomSede(String nomSede) {
        this.nomSede = nomSede;
    }

    public String getTipoPrestador() {
        return tipoPrestador;
    }

    public void setTipoPrestador(String tipoPrestador) {
        this.tipoPrestador = tipoPrestador;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public Integer getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(Integer idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public String getCodMunicipioSede() {
        return codMunicipioSede;
    }

    public void setCodMunicipioSede(String codMunicipioSede) {
        this.codMunicipioSede = codMunicipioSede;
    }

    public String getBarrioSede() {
        return barrioSede;
    }

    public void setBarrioSede(String barrioSede) {
        this.barrioSede = barrioSede;
    }

    public String getDireccionSede() {
        return direccionSede;
    }

    public void setDireccionSede(String direccionSede) {
        this.direccionSede = direccionSede;
    }

    public String getTelefonoSede() {
        return telefonoSede;
    }

    public void setTelefonoSede(String telefonoSede) {
        this.telefonoSede = telefonoSede;
    }

    public String getFaxSede() {
        return faxSede;
    }

    public void setFaxSede(String faxSede) {
        this.faxSede = faxSede;
    }

    public String getEmailSede() {
        return emailSede;
    }

    public void setEmailSede(String emailSede) {
        this.emailSede = emailSede;
    }

    public String getNumSede() {
        return numSede;
    }

    public void setNumSede(String numSede) {
        this.numSede = numSede;
    }

    public String getActividadEconomica() {
        return actividadEconomica;
    }

    public void setActividadEconomica(String actividadEconomica) {
        this.actividadEconomica = actividadEconomica;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getFecIncripcion() {
        return fecIncripcion;
    }

    public void setFecIncripcion(String fecIncripcion) {
        this.fecIncripcion = fecIncripcion;
    }

    public String getFecVencimiento() {
        return fecVencimiento;
    }

    public void setFecVencimiento(String fecVencimiento) {
        this.fecVencimiento = fecVencimiento;
    }

    public String getNumActo() {
        return numActo;
    }

    public void setNumActo(String numActo) {
        this.numActo = numActo;
    }

    public String getFechaActo() {
        return fechaActo;
    }

    public void setFechaActo(String fechaActo) {
        this.fechaActo = fechaActo;
    }

    public String getFecRenovacion() {
        return fecRenovacion;
    }

    public void setFecRenovacion(String fecRenovacion) {
        this.fecRenovacion = fecRenovacion;
    }

    public String getInterrupcionVoluntariaEmbarazo() {
        return interrupcionVoluntariaEmbarazo;
    }

    public void setInterrupcionVoluntariaEmbarazo(String interrupcionVoluntariaEmbarazo) {
        this.interrupcionVoluntariaEmbarazo = interrupcionVoluntariaEmbarazo;
    }

    public String getSedePrincipal() {
        return sedePrincipal;
    }

    public void setSedePrincipal(String sedePrincipal) {
        this.sedePrincipal = sedePrincipal;
    }

    public String getCodZonaGeografica() {
        return codZonaGeografica;
    }

    public void setCodZonaGeografica(String codZonaGeografica) {
        this.codZonaGeografica = codZonaGeografica;
    }

    public String getAutorizaSinContrato() {
        return autorizaSinContrato;
    }

    public void setAutorizaSinContrato(String autorizaSinContrato) {
        this.autorizaSinContrato = autorizaSinContrato;
    }

    public String getEstadoSedeIps() {
        return estadoSedeIps;
    }

    public void setEstadoSedeIps(String estadoSedeIps) {
        this.estadoSedeIps = estadoSedeIps;
    }

    public String getEmailAlterno1() {
        return emailAlterno1;
    }

    public void setEmailAlterno1(String emailAlterno1) {
        this.emailAlterno1 = emailAlterno1;
    }

    public String getEmailAlterno2() {
        return emailAlterno2;
    }

    public void setEmailAlterno2(String emailAlterno2) {
        this.emailAlterno2 = emailAlterno2;
    }

    public String getPrefijoFacturacionDian() {
        return prefijoFacturacionDian;
    }

    public void setPrefijoFacturacionDian(String prefijoFacturacionDian) {
        this.prefijoFacturacionDian = prefijoFacturacionDian;
    }

    public String getObsIpsSede() {
        return obsIpsSede;
    }

    public void setObsIpsSede(String obsIpsSede) {
        this.obsIpsSede = obsIpsSede;
    }

    public CoIps getIdIps() {
        return idIps;
    }

    public void setIdIps(CoIps idIps) {
        this.idIps = idIps;
    }

    @Override
    public String toString() {
        return "CoIpsSedes{" + "id=" + id + ", codHabilitacionSede=" + codHabilitacionSede + ", codHabilitacionIps=" + codHabilitacionIps + ", nomSede=" + nomSede + ", tipoPrestador=" + tipoPrestador + ", localidad=" + localidad + ", idMunicipio=" + idMunicipio + ", codMunicipioSede=" + codMunicipioSede + ", barrioSede=" + barrioSede + ", direccionSede=" + direccionSede + ", telefonoSede=" + telefonoSede + ", faxSede=" + faxSede + ", emailSede=" + emailSede + ", numSede=" + numSede + ", actividadEconomica=" + actividadEconomica + ", director=" + director + ", fecIncripcion=" + fecIncripcion + ", fecVencimiento=" + fecVencimiento + ", numActo=" + numActo + ", fechaActo=" + fechaActo + ", fecRenovacion=" + fecRenovacion + ", interrupcionVoluntariaEmbarazo=" + interrupcionVoluntariaEmbarazo + ", sedePrincipal=" + sedePrincipal + ", codZonaGeografica=" + codZonaGeografica + ", autorizaSinContrato=" + autorizaSinContrato + ", estadoSedeIps=" + estadoSedeIps + ", emailAlterno1=" + emailAlterno1 + ", emailAlterno2=" + emailAlterno2 + ", prefijoFacturacionDian=" + prefijoFacturacionDian + ", obsIpsSede=" + obsIpsSede + ", idIps=" + idIps + '}';
    }
    
}
