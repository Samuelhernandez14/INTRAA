/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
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
 * @author jyperez
 */
@Entity
@Table(name = "v_aseg_novedades")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "VAsegNovedades.findAll", query = "SELECT v FROM VAsegNovedades v"),
    @NamedQuery(name = "VAsegNovedades.findById", query = "SELECT v FROM VAsegNovedades v WHERE v.id = :id"),
    @NamedQuery(name = "VAsegNovedades.findByTipoDocumento", query = "SELECT v FROM VAsegNovedades v WHERE v.tipoDocumento = :tipoDocumento"),
    @NamedQuery(name = "VAsegNovedades.findByNumeroDocumento", query = "SELECT v FROM VAsegNovedades v WHERE v.numeroDocumento = :numeroDocumento"),
    @NamedQuery(name = "VAsegNovedades.findByFechaExpedicionDocumento", query = "SELECT v FROM VAsegNovedades v WHERE v.fechaExpedicionDocumento = :fechaExpedicionDocumento"),
    @NamedQuery(name = "VAsegNovedades.findByPrimerApellido", query = "SELECT v FROM VAsegNovedades v WHERE v.primerApellido = :primerApellido"),
    @NamedQuery(name = "VAsegNovedades.findBySegundoApellido", query = "SELECT v FROM VAsegNovedades v WHERE v.segundoApellido = :segundoApellido"),
    @NamedQuery(name = "VAsegNovedades.findByPrimerNombre", query = "SELECT v FROM VAsegNovedades v WHERE v.primerNombre = :primerNombre"),
    @NamedQuery(name = "VAsegNovedades.findBySegundoNombre", query = "SELECT v FROM VAsegNovedades v WHERE v.segundoNombre = :segundoNombre"),
    @NamedQuery(name = "VAsegNovedades.findByFechaNacimiento", query = "SELECT v FROM VAsegNovedades v WHERE v.fechaNacimiento = :fechaNacimiento"),
    @NamedQuery(name = "VAsegNovedades.findBySexo", query = "SELECT v FROM VAsegNovedades v WHERE v.sexo = :sexo"),
    @NamedQuery(name = "VAsegNovedades.findByDepartamentoAfiliacion", query = "SELECT v FROM VAsegNovedades v WHERE v.departamentoAfiliacion = :departamentoAfiliacion"),
    @NamedQuery(name = "VAsegNovedades.findByMunicipioAfiliacion", query = "SELECT v FROM VAsegNovedades v WHERE v.municipioAfiliacion = :municipioAfiliacion"),
    @NamedQuery(name = "VAsegNovedades.findByEstadoAfiliacion", query = "SELECT v FROM VAsegNovedades v WHERE v.estadoAfiliacion = :estadoAfiliacion"),
    @NamedQuery(name = "VAsegNovedades.findByContratoAfiliado", query = "SELECT v FROM VAsegNovedades v WHERE v.contratoAfiliado = :contratoAfiliado"),
    @NamedQuery(name = "VAsegNovedades.findByZona", query = "SELECT v FROM VAsegNovedades v WHERE v.zona = :zona"),
    @NamedQuery(name = "VAsegNovedades.findByDireccionAfiliado", query = "SELECT v FROM VAsegNovedades v WHERE v.direccionAfiliado = :direccionAfiliado"),
    @NamedQuery(name = "VAsegNovedades.findByTelefono", query = "SELECT v FROM VAsegNovedades v WHERE v.telefono = :telefono"),
    @NamedQuery(name = "VAsegNovedades.findByCelular", query = "SELECT v FROM VAsegNovedades v WHERE v.celular = :celular"),
    @NamedQuery(name = "VAsegNovedades.findByEmail", query = "SELECT v FROM VAsegNovedades v WHERE v.email = :email"),
    @NamedQuery(name = "VAsegNovedades.findByObservacion", query = "SELECT v FROM VAsegNovedades v WHERE v.observacion = :observacion"),
    @NamedQuery(name = "VAsegNovedades.findByFechaHoraNotificacion", query = "SELECT v FROM VAsegNovedades v WHERE v.fechaHoraNotificacion = :fechaHoraNotificacion")})
public class VAsegNovedades implements Serializable {

    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id")
    @Id
    private int id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "tipo_documento")
    private String tipoDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "numero_documento")
    private String numeroDocumento;
    @Column(name = "fecha_expedicion_documento")
    @Temporal(TemporalType.DATE)
    private Date fechaExpedicionDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 35)
    @Column(name = "primer_apellido")
    private String primerApellido;
    @Size(max = 35)
    @Column(name = "segundo_apellido")
    private String segundoApellido;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 35)
    @Column(name = "primer_nombre")
    private String primerNombre;
    @Size(max = 35)
    @Column(name = "segundo_nombre")
    private String segundoNombre;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_nacimiento")
    @Temporal(TemporalType.DATE)
    private Date fechaNacimiento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "sexo")
    private String sexo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 32)
    @Column(name = "departamento_afiliacion")
    private String departamentoAfiliacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 32)
    @Column(name = "municipio_afiliacion")
    private String municipioAfiliacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 35)
    @Column(name = "estado_afiliacion")
    private String estadoAfiliacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 35)
    @Column(name = "contrato_afiliado")
    private String contratoAfiliado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "zona")
    private String zona;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 150)
    @Column(name = "direccion_afiliado")
    private String direccionAfiliado;
    @Size(max = 7)
    @Column(name = "telefono")
    private String telefono;
    @Size(max = 10)
    @Column(name = "celular")
    private String celular;
    // @Pattern(regexp="[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?", message="Invalid email")//if the field contains email address consider using this annotation to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 150)
    @Column(name = "email")
    private String email;
    @Size(max = 1000)
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "fecha_hora_notificacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraNotificacion;

    public VAsegNovedades() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public Date getFechaExpedicionDocumento() {
        return fechaExpedicionDocumento;
    }

    public void setFechaExpedicionDocumento(Date fechaExpedicionDocumento) {
        this.fechaExpedicionDocumento = fechaExpedicionDocumento;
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

    public String getEstadoAfiliacion() {
        return estadoAfiliacion;
    }

    public void setEstadoAfiliacion(String estadoAfiliacion) {
        this.estadoAfiliacion = estadoAfiliacion;
    }

    public String getContratoAfiliado() {
        return contratoAfiliado;
    }

    public void setContratoAfiliado(String contratoAfiliado) {
        this.contratoAfiliado = contratoAfiliado;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public String getDireccionAfiliado() {
        return direccionAfiliado;
    }

    public void setDireccionAfiliado(String direccionAfiliado) {
        this.direccionAfiliado = direccionAfiliado;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Date getFechaHoraNotificacion() {
        return fechaHoraNotificacion;
    }

    public void setFechaHoraNotificacion(Date fechaHoraNotificacion) {
        this.fechaHoraNotificacion = fechaHoraNotificacion;
    }
    
}
