/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author jyperez
 */
public class VAsegPortabilidad extends Auditoria {

    private int radicadoPortabilidad;
    private Date fechaRadicacion;
    private String contratoAfiliado;
    private String tipoDocumento;
    private String numeroDocumento;
    private String primerNombre;
    private String segundoNombre;
    private String primerApellido;
    private String segundoApellido;
    private Date fechaNacimiento;
    private String departamentoAfiliacion;
    private String municipioAfiliacion;
    private String direccionResidencia;
    private String telefono1Afiliado;
    private String telefono2Afiliado;
    private String telefono3Portabilidad;
    private String telefono4Portabilidad;
    private String correoElectronicoPortabilidad;
    private String grupoPoblacional;
    private String estadoPortabilidad;
    private String ipsPrimariaSede;
    private String departamentoPortabilidad;
    private String municipioPortabilidad;
    private String codigoHabilitacionIpsPortabilidad;
    private String ipsPortabilidad;
    private String fichaSisben;
    private String descMigracion;
    private Date periodoInicial;
    private Date periodoFinal;
    private BigInteger duracion;
    private String usuarioCrea;
    private String observacionAseguramiento;
    
    // campos adicionales
    private boolean novedadActualizada;

    public VAsegPortabilidad() {
    }

    public int getRadicadoPortabilidad() {
        return radicadoPortabilidad;
    }

    public void setRadicadoPortabilidad(int radicadoPortabilidad) {
        this.radicadoPortabilidad = radicadoPortabilidad;
    }

    public Date getFechaRadicacion() {
        return fechaRadicacion;
    }

    public void setFechaRadicacion(Date fechaRadicacion) {
        this.fechaRadicacion = fechaRadicacion;
    }

    public String getContratoAfiliado() {
        return contratoAfiliado;
    }

    public void setContratoAfiliado(String contratoAfiliado) {
        this.contratoAfiliado = contratoAfiliado;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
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

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getDepartamentoAfiliacion() {
        return departamentoAfiliacion;
    }

    public void setDepartamentoAfiliacion(String departamentoAfiliacion) {
        this.departamentoAfiliacion = departamentoAfiliacion;
    }

    public String getMunicipioAfiliacion() {
        return municipioAfiliacion;
    }

    public void setMunicipioAfiliacion(String municipioAfiliacion) {
        this.municipioAfiliacion = municipioAfiliacion;
    }

    public String getDireccionResidencia() {
        return direccionResidencia;
    }

    public void setDireccionResidencia(String direccionResidencia) {
        this.direccionResidencia = direccionResidencia;
    }

    public String getTelefono1Afiliado() {
        return telefono1Afiliado;
    }

    public void setTelefono1Afiliado(String telefono1Afiliado) {
        this.telefono1Afiliado = telefono1Afiliado;
    }

    public String getTelefono2Afiliado() {
        return telefono2Afiliado;
    }

    public void setTelefono2Afiliado(String telefono2Afiliado) {
        this.telefono2Afiliado = telefono2Afiliado;
    }

    public String getTelefono3Portabilidad() {
        return telefono3Portabilidad;
    }

    public void setTelefono3Portabilidad(String telefono3Portabilidad) {
        this.telefono3Portabilidad = telefono3Portabilidad;
    }

    public String getTelefono4Portabilidad() {
        return telefono4Portabilidad;
    }

    public void setTelefono4Portabilidad(String telefono4Portabilidad) {
        this.telefono4Portabilidad = telefono4Portabilidad;
    }

    public String getCorreoElectronicoPortabilidad() {
        return correoElectronicoPortabilidad;
    }

    public void setCorreoElectronicoPortabilidad(String correoElectronicoPortabilidad) {
        this.correoElectronicoPortabilidad = correoElectronicoPortabilidad;
    }

    public String getGrupoPoblacional() {
        return grupoPoblacional;
    }

    public void setGrupoPoblacional(String grupoPoblacional) {
        this.grupoPoblacional = grupoPoblacional;
    }

    public String getEstadoPortabilidad() {
        return estadoPortabilidad;
    }

    public void setEstadoPortabilidad(String estadoPortabilidad) {
        this.estadoPortabilidad = estadoPortabilidad;
    }

    public String getIpsPrimariaSede() {
        return ipsPrimariaSede;
    }

    public void setIpsPrimariaSede(String ipsPrimariaSede) {
        this.ipsPrimariaSede = ipsPrimariaSede;
    }

    public String getDepartamentoPortabilidad() {
        return departamentoPortabilidad;
    }

    public void setDepartamentoPortabilidad(String departamentoPortabilidad) {
        this.departamentoPortabilidad = departamentoPortabilidad;
    }

    public String getMunicipioPortabilidad() {
        return municipioPortabilidad;
    }

    public void setMunicipioPortabilidad(String municipioPortabilidad) {
        this.municipioPortabilidad = municipioPortabilidad;
    }

    public String getCodigoHabilitacionIpsPortabilidad() {
        return codigoHabilitacionIpsPortabilidad;
    }

    public void setCodigoHabilitacionIpsPortabilidad(String codigoHabilitacionIpsPortabilidad) {
        this.codigoHabilitacionIpsPortabilidad = codigoHabilitacionIpsPortabilidad;
    }

    public String getIpsPortabilidad() {
        return ipsPortabilidad;
    }

    public void setIpsPortabilidad(String ipsPortabilidad) {
        this.ipsPortabilidad = ipsPortabilidad;
    }

    public String getFichaSisben() {
        return fichaSisben;
    }

    public void setFichaSisben(String fichaSisben) {
        this.fichaSisben = fichaSisben;
    }

    public String getDescMigracion() {
        return descMigracion;
    }

    public void setDescMigracion(String descMigracion) {
        this.descMigracion = descMigracion;
    }

    public Date getPeriodoInicial() {
        return periodoInicial;
    }

    public void setPeriodoInicial(Date periodoInicial) {
        this.periodoInicial = periodoInicial;
    }

    public Date getPeriodoFinal() {
        return periodoFinal;
    }

    public void setPeriodoFinal(Date periodoFinal) {
        this.periodoFinal = periodoFinal;
    }

    public BigInteger getDuracion() {
        return duracion;
    }

    public void setDuracion(BigInteger duracion) {
        this.duracion = duracion;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public String getObservacionAseguramiento() {
        return observacionAseguramiento;
    }

    public void setObservacionAseguramiento(String observacionAseguramiento) {
        this.observacionAseguramiento = observacionAseguramiento;
    }

    /**
     * @return the novedadActualizada
     */
    public boolean isNovedadActualizada() {
        return novedadActualizada;
    }

    /**
     * @param novedadActualizada the novedadActualizada to set
     */
    public void setNovedadActualizada(boolean novedadActualizada) {
        this.novedadActualizada = novedadActualizada;
    }
    
    @Override
    public String toString() {
        String mensaje = radicadoPortabilidad + "," +
        fechaRadicacion + "," +
        contratoAfiliado + "," +
        tipoDocumento + "," +
        numeroDocumento + "," +
        primerNombre + "," +
        segundoNombre + "," +
        primerApellido + "," +
        segundoApellido + "," +
        fechaNacimiento + "," +
        departamentoAfiliacion + "," +
        municipioAfiliacion + "," +
        direccionResidencia + "," +
        telefono1Afiliado + "," +
        telefono2Afiliado + "," +
        telefono3Portabilidad + "," +
        telefono4Portabilidad + "," +
        correoElectronicoPortabilidad + "," +
        grupoPoblacional + "," +
        estadoPortabilidad + "," +
        ipsPrimariaSede + "," +
        departamentoPortabilidad + "," +
        municipioPortabilidad + "," +
        codigoHabilitacionIpsPortabilidad + "," +
        ipsPortabilidad + "," +
        fichaSisben + "," +
        descMigracion + "," +
        periodoInicial + "," +
        periodoFinal + "," +
        duracion + "," +
        usuarioCrea + ",";
        if (observacionAseguramiento != null) {
            mensaje = mensaje + observacionAseguramiento.replace("\n", "").replace("\r", "") + "\n";
        } else {
            mensaje = mensaje + "\n";
        }
        return mensaje;
    }
    
}
