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
 * @author ccmartinez
 */
@Entity
@Table(name = "v_aseg_maestro_subsidiado")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "VAsegMaestroSubsidiado.findAll", query = "SELECT v FROM VAsegMaestroSubsidiado v"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByCodigoEps", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.codigoEps = :codigoEps"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByTipoDocumento", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.tipoDocumento = :tipoDocumento"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByNumeroDocumento", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.numeroDocumento = :numeroDocumento"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByPrimerApellido", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.primerApellido = :primerApellido"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findBySegundoApellido", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.segundoApellido = :segundoApellido"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByPrimerNombre", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.primerNombre = :primerNombre"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findBySegundoNombre", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.segundoNombre = :segundoNombre"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByFechaNacimiento", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.fechaNacimiento = :fechaNacimiento"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findBySexo", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.sexo = :sexo"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByCodigoDepartamento", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.codigoDepartamento = :codigoDepartamento"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByCodigoMunicipio", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.codigoMunicipio = :codigoMunicipio"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByZona", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.zona = :zona"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByFechaAfiliacionEps", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.fechaAfiliacionEps = :fechaAfiliacionEps"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByGrupoPoblacional", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.grupoPoblacional = :grupoPoblacional"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByNivelSisben", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.nivelSisben = :nivelSisben"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByCodigoHabilitacionSede", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.codigoHabilitacionSede = :codigoHabilitacionSede"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByContratoAfiliado", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.contratoAfiliado = :contratoAfiliado"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByEstadoAfiliacion", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.estadoAfiliacion = :estadoAfiliacion"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByTipoDocumentoBdua", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.tipoDocumentoBdua = :tipoDocumentoBdua"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByNumeroDocumentoBdua", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.numeroDocumentoBdua = :numeroDocumentoBdua"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByOrigenAfiliado", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.origenAfiliado = :origenAfiliado"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByFechaHoraCrea", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByUsuarioCrea", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByFechaMarcacion", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.fechaMarcacion = :fechaMarcacion"),
    @NamedQuery(name = "VAsegMaestroSubsidiado.findByIdReporte", query = "SELECT v FROM VAsegMaestroSubsidiado v WHERE v.idReporte = :idReporte")})
public class VAsegMaestroSubsidiado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 6)
    @Column(name = "codigo_eps")
    private String codigoEps;
    @Size(max = 16)
    @Column(name = "tipo_documento")
    private String tipoDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "numero_documento")
    private String numeroDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "primer_apellido")
    private String primerApellido;
    @Size(max = 64)
    @Column(name = "segundo_apellido")
    private String segundoApellido;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "primer_nombre")
    private String primerNombre;
    @Size(max = 64)
    @Column(name = "segundo_nombre")
    private String segundoNombre;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_nacimiento")
    @Temporal(TemporalType.DATE)
    private Date fechaNacimiento;
    @Size(max = 16)
    @Column(name = "sexo")
    private String sexo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "codigo_departamento")
    private String codigoDepartamento;
    @Size(max = 5)
    @Column(name = "codigo_municipio")
    private String codigoMunicipio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "zona")
    private String zona;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_afiliacion_eps")
    @Temporal(TemporalType.DATE)
    private Date fechaAfiliacionEps;
    @Size(max = 16)
    @Column(name = "grupo_poblacional")
    private String grupoPoblacional;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "nivel_sisben")
    private String nivelSisben;
    @Size(max = 16)
    @Column(name = "codigo_habilitacion_sede")
    private String codigoHabilitacionSede;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "contrato_afiliado")
    private String contratoAfiliado;
    @Size(max = 512)
    @Column(name = "estado_afiliacion")
    private String estadoAfiliacion;
    @Size(max = 16)
    @Column(name = "tipo_documento_bdua")
    private String tipoDocumentoBdua;
    @Size(max = 16)
    @Column(name = "numero_documento_bdua")
    private String numeroDocumentoBdua;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 512)
    @Column(name = "origen_afiliado")
    private String origenAfiliado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Column(name = "fecha_marcacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaMarcacion;
    @Column(name = "id_reporte")
    private Integer idReporte;

    public VAsegMaestroSubsidiado() {
    }

    public String getCodigoEps() {
        return codigoEps;
    }

    public void setCodigoEps(String codigoEps) {
        this.codigoEps = codigoEps;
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

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getCodigoDepartamento() {
        return codigoDepartamento;
    }

    public void setCodigoDepartamento(String codigoDepartamento) {
        this.codigoDepartamento = codigoDepartamento;
    }

    public String getCodigoMunicipio() {
        return codigoMunicipio;
    }

    public void setCodigoMunicipio(String codigoMunicipio) {
        this.codigoMunicipio = codigoMunicipio;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public Date getFechaAfiliacionEps() {
        return fechaAfiliacionEps;
    }

    public void setFechaAfiliacionEps(Date fechaAfiliacionEps) {
        this.fechaAfiliacionEps = fechaAfiliacionEps;
    }

    public String getGrupoPoblacional() {
        return grupoPoblacional;
    }

    public void setGrupoPoblacional(String grupoPoblacional) {
        this.grupoPoblacional = grupoPoblacional;
    }

    public String getNivelSisben() {
        return nivelSisben;
    }

    public void setNivelSisben(String nivelSisben) {
        this.nivelSisben = nivelSisben;
    }

    public String getCodigoHabilitacionSede() {
        return codigoHabilitacionSede;
    }

    public void setCodigoHabilitacionSede(String codigoHabilitacionSede) {
        this.codigoHabilitacionSede = codigoHabilitacionSede;
    }

    public String getContratoAfiliado() {
        return contratoAfiliado;
    }

    public void setContratoAfiliado(String contratoAfiliado) {
        this.contratoAfiliado = contratoAfiliado;
    }

    public String getEstadoAfiliacion() {
        return estadoAfiliacion;
    }

    public void setEstadoAfiliacion(String estadoAfiliacion) {
        this.estadoAfiliacion = estadoAfiliacion;
    }

    public String getTipoDocumentoBdua() {
        return tipoDocumentoBdua;
    }

    public void setTipoDocumentoBdua(String tipoDocumentoBdua) {
        this.tipoDocumentoBdua = tipoDocumentoBdua;
    }

    public String getNumeroDocumentoBdua() {
        return numeroDocumentoBdua;
    }

    public void setNumeroDocumentoBdua(String numeroDocumentoBdua) {
        this.numeroDocumentoBdua = numeroDocumentoBdua;
    }

    public String getOrigenAfiliado() {
        return origenAfiliado;
    }

    public void setOrigenAfiliado(String origenAfiliado) {
        this.origenAfiliado = origenAfiliado;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public Date getFechaMarcacion() {
        return fechaMarcacion;
    }

    public void setFechaMarcacion(Date fechaMarcacion) {
        this.fechaMarcacion = fechaMarcacion;
    }

    public Integer getIdReporte() {
        return idReporte;
    }

    public void setIdReporte(Integer idReporte) {
        this.idReporte = idReporte;
    }
    
}
