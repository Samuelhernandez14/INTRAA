package com.saviasaludeps.intrasavia.dominio.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

public class CntPrestadorSede extends Auditoria {

    private Integer id;
    private String municipioDivipola;
    private String codigoPrestador;
    private String direccion;
    private String nombreSede;
    private String codigoSede;
    private String codigoHabilitacionSede;
    private String zonaPrecedencia;
    private String estadoSede;
    private String nivelAtencion;
    private String clasePrestador;
    private String descMunicipio;
    private String descDepartamento;
    private String descZonaPrecedencia;
    private String descEstadoSede;
    private String descNivelAtencion;
    private String descClasePrestador;
    private String fax;
    private String telefonoCitas;
    private String correoElectronico;
    private String telefonoAdministrativo;
    private CntPrestador cntPrestador;

    public CntPrestadorSede() {
    }

    public CntPrestadorSede(Integer id) {
        this.id = id;
    }

    public CntPrestadorSede(Integer id, String nombreSede, CntPrestador cntPrestador) {
        this.id = id;
        this.nombreSede = nombreSede;
        this.cntPrestador = cntPrestador;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMunicipioDivipola() {
        return municipioDivipola;
    }

    public void setMunicipioDivipola(String municipioDivipola) {
        this.municipioDivipola = municipioDivipola;
    }

    public String getCodigoPrestador() {
        return codigoPrestador;
    }

    public void setCodigoPrestador(String codigoPrestador) {
        this.codigoPrestador = codigoPrestador;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombreSede() {
        return nombreSede;
    }

    public void setNombreSede(String nombreSede) {
        this.nombreSede = nombreSede;
    }

    public String getCodigoSede() {
        return codigoSede;
    }

    public void setCodigoSede(String codigoSede) {
        this.codigoSede = codigoSede;
    }

    public String getCodigoHabilitacionSede() {
        return codigoHabilitacionSede;
    }

    public void setCodigoHabilitacionSede(String codigoHabilitacionSede) {
        this.codigoHabilitacionSede = codigoHabilitacionSede;
    }

    public String getZonaPrecedencia() {
        return zonaPrecedencia;
    }

    public void setZonaPrecedencia(String zonaPrecedencia) {
        this.zonaPrecedencia = zonaPrecedencia;
    }

    public String getEstadoSede() {
        return estadoSede;
    }

    public void setEstadoSede(String estadoSede) {
        this.estadoSede = estadoSede;
    }

    public String getNivelAtencion() {
        return nivelAtencion;
    }

    public void setNivelAtencion(String nivelAtencion) {
        this.nivelAtencion = nivelAtencion;
    }

    public String getClasePrestador() {
        return clasePrestador;
    }

    public void setClasePrestador(String clasePrestador) {
        this.clasePrestador = clasePrestador;
    }

    public String getDescMunicipio() {
        return descMunicipio;
    }

    public void setDescMunicipio(String descMunicipio) {
        this.descMunicipio = descMunicipio;
    }

    public String getDescDepartamento() {
        return descDepartamento;
    }

    public void setDescDepartamento(String descDepartamento) {
        this.descDepartamento = descDepartamento;
    }

    public String getDescZonaPrecedencia() {
        return descZonaPrecedencia;
    }

    public void setDescZonaPrecedencia(String descZonaPrecedencia) {
        this.descZonaPrecedencia = descZonaPrecedencia;
    }

    public String getDescEstadoSede() {
        return descEstadoSede;
    }

    public void setDescEstadoSede(String descEstadoSede) {
        this.descEstadoSede = descEstadoSede;
    }

    public String getDescNivelAtencion() {
        return descNivelAtencion;
    }

    public void setDescNivelAtencion(String descNivelAtencion) {
        this.descNivelAtencion = descNivelAtencion;
    }

    public String getDescClasePrestador() {
        return descClasePrestador;
    }

    public void setDescClasePrestador(String descClasePrestador) {
        this.descClasePrestador = descClasePrestador;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getTelefonoCitas() {
        return telefonoCitas;
    }

    public void setTelefonoCitas(String telefonoCitas) {
        this.telefonoCitas = telefonoCitas;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getTelefonoAdministrativo() {
        return telefonoAdministrativo;
    }

    public void setTelefonoAdministrativo(String telefonoAdministrativo) {
        this.telefonoAdministrativo = telefonoAdministrativo;
    }

    public CntPrestador getCntPrestador() {
        return cntPrestador;
    }

    public void setCntPrestador(CntPrestador cntPrestador) {
        this.cntPrestador = cntPrestador;
    }

    @Override
    public String toString() {
        return "CntPrestadorSede{" + "id=" + id + ", municipioDivipola=" + municipioDivipola + ", codigoPrestador=" + codigoPrestador + ", direccion=" + direccion + ", nombreSede=" + nombreSede + ", codigoSede=" + codigoSede + ", codigoHabilitacionSede=" + codigoHabilitacionSede + ", zonaPrecedencia=" + zonaPrecedencia + ", estadoSede=" + estadoSede + ", nivelAtencion=" + nivelAtencion + ", clasePrestador=" + clasePrestador + ", descMunicipio=" + descMunicipio + ", descDepartamento=" + descDepartamento + ", descZonaPrecedencia=" + descZonaPrecedencia + ", descEstadoSede=" + descEstadoSede + ", descNivelAtencion=" + descNivelAtencion + ", descClasePrestador=" + descClasePrestador + ", fax=" + fax + ", telefonoCitas=" + telefonoCitas + ", correoElectronico=" + correoElectronico + ", telefonoAdministrativo=" + telefonoAdministrativo + ", cntPrestador=" + cntPrestador + '}';
    }
    
}
