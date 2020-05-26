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
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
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
 * @author drgiraldo
 */
@Entity
@Table(name = "novedades_aseguramiento", catalog = "intra_savia", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "NovedadesAseguramiento.findAll", query = "SELECT n FROM NovedadesAseguramiento n")
    , @NamedQuery(name = "NovedadesAseguramiento.findById", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.id = :id")
    , @NamedQuery(name = "NovedadesAseguramiento.findByTipoDocumento", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.tipoDocumento = :tipoDocumento")
    , @NamedQuery(name = "NovedadesAseguramiento.findByNumeroDocumento", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.numeroDocumento = :numeroDocumento")
    , @NamedQuery(name = "NovedadesAseguramiento.findByPrimerApellido", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.primerApellido = :primerApellido")
    , @NamedQuery(name = "NovedadesAseguramiento.findBySegundoApellido", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.segundoApellido = :segundoApellido")
    , @NamedQuery(name = "NovedadesAseguramiento.findByPrimerNombre", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.primerNombre = :primerNombre")
    , @NamedQuery(name = "NovedadesAseguramiento.findBySegundoNombre", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.segundoNombre = :segundoNombre")
    , @NamedQuery(name = "NovedadesAseguramiento.findByFechaNacimiento", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.fechaNacimiento = :fechaNacimiento")
    , @NamedQuery(name = "NovedadesAseguramiento.findBySexo", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.sexo = :sexo")
    , @NamedQuery(name = "NovedadesAseguramiento.findByDepartamentoAfiliacion", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.departamentoAfiliacion = :departamentoAfiliacion")
    , @NamedQuery(name = "NovedadesAseguramiento.findByMunicipioAfiliacion", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.municipioAfiliacion = :municipioAfiliacion")
    , @NamedQuery(name = "NovedadesAseguramiento.findByEstadoAfiliacion", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.estadoAfiliacion = :estadoAfiliacion")
    , @NamedQuery(name = "NovedadesAseguramiento.findByContratoAfiliado", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.contratoAfiliado = :contratoAfiliado")
    , @NamedQuery(name = "NovedadesAseguramiento.findByDepartamentoResidencia", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.departamentoResidencia = :departamentoResidencia")
    , @NamedQuery(name = "NovedadesAseguramiento.findByMunicipioResidencia", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.municipioResidencia = :municipioResidencia")
    , @NamedQuery(name = "NovedadesAseguramiento.findByZona", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.zona = :zona")
    , @NamedQuery(name = "NovedadesAseguramiento.findByDireccionAfiliado", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.direccionAfiliado = :direccionAfiliado")
    , @NamedQuery(name = "NovedadesAseguramiento.findByTelefono", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.telefono = :telefono")
    , @NamedQuery(name = "NovedadesAseguramiento.findByCelular", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.celular = :celular")
    , @NamedQuery(name = "NovedadesAseguramiento.findByEmail", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.email = :email")
    , @NamedQuery(name = "NovedadesAseguramiento.findByFechaExpedicionDocumento", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.fechaExpedicionDocumento = :fechaExpedicionDocumento")
    , @NamedQuery(name = "NovedadesAseguramiento.findByObservacion", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.observacion = :observacion")
    , @NamedQuery(name = "NovedadesAseguramiento.findByUsuarioCrea", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "NovedadesAseguramiento.findByTerminalCrea", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "NovedadesAseguramiento.findByFechaHoraCrea", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.fechaHoraCrea = :fechaHoraCrea")
    , @NamedQuery(name = "NovedadesAseguramiento.findByFechaHoraNotificacion", query = "SELECT n FROM NovedadesAseguramiento n WHERE n.fechaHoraNotificacion = :fechaHoraNotificacion")})
public class NovedadesAseguramiento implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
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
    @Size(min = 1, max = 2)
    @Column(name = "departamento_residencia")
    private String departamentoResidencia;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 3)
    @Column(name = "municipio_residencia")
    private String municipioResidencia;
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
    @Column(name = "fecha_expedicion_documento")
    @Temporal(TemporalType.DATE)
    private Date fechaExpedicionDocumento;
    @Size(max = 1000)
    @Column(name = "observacion")
    private String observacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "terminal_crea")
    private String terminalCrea;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @Column(name = "fecha_hora_notificacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraNotificacion;

    public NovedadesAseguramiento() {
    }

    public NovedadesAseguramiento(Integer id) {
        this.id = id;
    }

    public NovedadesAseguramiento(Integer id, String tipoDocumento, String numeroDocumento, String primerApellido, String primerNombre, Date fechaNacimiento, String sexo, String departamentoAfiliacion, String municipioAfiliacion, String estadoAfiliacion, String contratoAfiliado, String departamentoResidencia, String municipioResidencia, String zona, String direccionAfiliado, String email, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.primerApellido = primerApellido;
        this.primerNombre = primerNombre;
        this.fechaNacimiento = fechaNacimiento;
        this.sexo = sexo;
        this.departamentoAfiliacion = departamentoAfiliacion;
        this.municipioAfiliacion = municipioAfiliacion;
        this.estadoAfiliacion = estadoAfiliacion;
        this.contratoAfiliado = contratoAfiliado;
        this.departamentoResidencia = departamentoResidencia;
        this.municipioResidencia = municipioResidencia;
        this.zona = zona;
        this.direccionAfiliado = direccionAfiliado;
        this.email = email;
        this.usuarioCrea = usuarioCrea;
        this.terminalCrea = terminalCrea;
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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

    public String getDepartamentoResidencia() {
        return departamentoResidencia;
    }

    public void setDepartamentoResidencia(String departamentoResidencia) {
        this.departamentoResidencia = departamentoResidencia;
    }

    public String getMunicipioResidencia() {
        return municipioResidencia;
    }

    public void setMunicipioResidencia(String municipioResidencia) {
        this.municipioResidencia = municipioResidencia;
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

    public Date getFechaExpedicionDocumento() {
        return fechaExpedicionDocumento;
    }

    public void setFechaExpedicionDocumento(Date fechaExpedicionDocumento) {
        this.fechaExpedicionDocumento = fechaExpedicionDocumento;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public String getTerminalCrea() {
        return terminalCrea;
    }

    public void setTerminalCrea(String terminalCrea) {
        this.terminalCrea = terminalCrea;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public Date getFechaHoraNotificacion() {
        return fechaHoraNotificacion;
    }

    public void setFechaHoraNotificacion(Date fechaHoraNotificacion) {
        this.fechaHoraNotificacion = fechaHoraNotificacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof NovedadesAseguramiento)) {
            return false;
        }
        NovedadesAseguramiento other = (NovedadesAseguramiento) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.NovedadesAseguramiento[ id=" + id + " ]";
    }
    
}
