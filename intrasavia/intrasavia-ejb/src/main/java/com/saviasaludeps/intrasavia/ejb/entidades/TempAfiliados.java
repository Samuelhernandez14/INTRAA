/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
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
@Table(name = "temp_afiliados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TempAfiliados.findAll", query = "SELECT t FROM TempAfiliados t"),
    @NamedQuery(name = "TempAfiliados.findById", query = "SELECT t FROM TempAfiliados t WHERE t.id = :id"),
    @NamedQuery(name = "TempAfiliados.findByAsegAfiliadosId", query = "SELECT t FROM TempAfiliados t WHERE t.asegAfiliadosId = :asegAfiliadosId"),
    @NamedQuery(name = "TempAfiliados.findByIdAfiliado", query = "SELECT t FROM TempAfiliados t WHERE t.idAfiliado = :idAfiliado"),
    @NamedQuery(name = "TempAfiliados.findBySerialBdua", query = "SELECT t FROM TempAfiliados t WHERE t.serialBdua = :serialBdua"),
    @NamedQuery(name = "TempAfiliados.findByPrimerNombre", query = "SELECT t FROM TempAfiliados t WHERE t.primerNombre = :primerNombre"),
    @NamedQuery(name = "TempAfiliados.findBySegundoNombre", query = "SELECT t FROM TempAfiliados t WHERE t.segundoNombre = :segundoNombre"),
    @NamedQuery(name = "TempAfiliados.findByPrimerApellido", query = "SELECT t FROM TempAfiliados t WHERE t.primerApellido = :primerApellido"),
    @NamedQuery(name = "TempAfiliados.findBySegundoApellido", query = "SELECT t FROM TempAfiliados t WHERE t.segundoApellido = :segundoApellido"),
    @NamedQuery(name = "TempAfiliados.findByFechaNacimiento", query = "SELECT t FROM TempAfiliados t WHERE t.fechaNacimiento = :fechaNacimiento"),
    @NamedQuery(name = "TempAfiliados.findByGenero", query = "SELECT t FROM TempAfiliados t WHERE t.genero = :genero"),
    @NamedQuery(name = "TempAfiliados.findByTipoDocumento", query = "SELECT t FROM TempAfiliados t WHERE t.tipoDocumento = :tipoDocumento"),
    @NamedQuery(name = "TempAfiliados.findByNumeroDocumento", query = "SELECT t FROM TempAfiliados t WHERE t.numeroDocumento = :numeroDocumento"),
    @NamedQuery(name = "TempAfiliados.findByTelefonoFijo", query = "SELECT t FROM TempAfiliados t WHERE t.telefonoFijo = :telefonoFijo"),
    @NamedQuery(name = "TempAfiliados.findByTelefonoMovil", query = "SELECT t FROM TempAfiliados t WHERE t.telefonoMovil = :telefonoMovil"),
    @NamedQuery(name = "TempAfiliados.findByTelefonoFijo1", query = "SELECT t FROM TempAfiliados t WHERE t.telefonoFijo1 = :telefonoFijo1"),
    @NamedQuery(name = "TempAfiliados.findByTelefonoFijo2", query = "SELECT t FROM TempAfiliados t WHERE t.telefonoFijo2 = :telefonoFijo2"),
    @NamedQuery(name = "TempAfiliados.findByTelefonoFijo3", query = "SELECT t FROM TempAfiliados t WHERE t.telefonoFijo3 = :telefonoFijo3"),
    @NamedQuery(name = "TempAfiliados.findByTelefonoFijo4", query = "SELECT t FROM TempAfiliados t WHERE t.telefonoFijo4 = :telefonoFijo4"),
    @NamedQuery(name = "TempAfiliados.findByTelefonoMovil1", query = "SELECT t FROM TempAfiliados t WHERE t.telefonoMovil1 = :telefonoMovil1"),
    @NamedQuery(name = "TempAfiliados.findByTelefonoMovil2", query = "SELECT t FROM TempAfiliados t WHERE t.telefonoMovil2 = :telefonoMovil2"),
    @NamedQuery(name = "TempAfiliados.findByTelefonoMovil3", query = "SELECT t FROM TempAfiliados t WHERE t.telefonoMovil3 = :telefonoMovil3"),
    @NamedQuery(name = "TempAfiliados.findByTelefonoMovil4", query = "SELECT t FROM TempAfiliados t WHERE t.telefonoMovil4 = :telefonoMovil4"),
    @NamedQuery(name = "TempAfiliados.findByTelefonoFijoNi", query = "SELECT t FROM TempAfiliados t WHERE t.telefonoFijoNi = :telefonoFijoNi"),
    @NamedQuery(name = "TempAfiliados.findByTelefonoMovilNi", query = "SELECT t FROM TempAfiliados t WHERE t.telefonoMovilNi = :telefonoMovilNi"),
    @NamedQuery(name = "TempAfiliados.findByEmail", query = "SELECT t FROM TempAfiliados t WHERE t.email = :email"),
    @NamedQuery(name = "TempAfiliados.findByAfiliacionUbicacionId", query = "SELECT t FROM TempAfiliados t WHERE t.afiliacionUbicacionId = :afiliacionUbicacionId"),
    @NamedQuery(name = "TempAfiliados.findByAfiliacionUbicacionNombre", query = "SELECT t FROM TempAfiliados t WHERE t.afiliacionUbicacionNombre = :afiliacionUbicacionNombre"),
    @NamedQuery(name = "TempAfiliados.findByResidenciaUbicacionId", query = "SELECT t FROM TempAfiliados t WHERE t.residenciaUbicacionId = :residenciaUbicacionId"),
    @NamedQuery(name = "TempAfiliados.findByResidenciaUbicacionNombre", query = "SELECT t FROM TempAfiliados t WHERE t.residenciaUbicacionNombre = :residenciaUbicacionNombre"),
    @NamedQuery(name = "TempAfiliados.findByResidenciaDireccion", query = "SELECT t FROM TempAfiliados t WHERE t.residenciaDireccion = :residenciaDireccion"),
    @NamedQuery(name = "TempAfiliados.findByResidenciaDireccionNueva", query = "SELECT t FROM TempAfiliados t WHERE t.residenciaDireccionNueva = :residenciaDireccionNueva"),
    @NamedQuery(name = "TempAfiliados.findByResidenciaZona", query = "SELECT t FROM TempAfiliados t WHERE t.residenciaZona = :residenciaZona"),
    @NamedQuery(name = "TempAfiliados.findByResidenciaBarrio", query = "SELECT t FROM TempAfiliados t WHERE t.residenciaBarrio = :residenciaBarrio"),
    @NamedQuery(name = "TempAfiliados.findByRegimen", query = "SELECT t FROM TempAfiliados t WHERE t.regimen = :regimen"),
    @NamedQuery(name = "TempAfiliados.findByEstado", query = "SELECT t FROM TempAfiliados t WHERE t.estado = :estado"),
    @NamedQuery(name = "TempAfiliados.findByFechaHoraProceso", query = "SELECT t FROM TempAfiliados t WHERE t.fechaHoraProceso = :fechaHoraProceso")})
public class TempAfiliados implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "aseg_afiliados_id")
    private Integer asegAfiliadosId;
    @Size(max = 45)
    @Column(name = "id_afiliado")
    private String idAfiliado;
    @Column(name = "serial_bdua")
    private BigInteger serialBdua;
    @Size(max = 64)
    @Column(name = "primer_nombre")
    private String primerNombre;
    @Size(max = 64)
    @Column(name = "segundo_nombre")
    private String segundoNombre;
    @Size(max = 64)
    @Column(name = "primer_apellido")
    private String primerApellido;
    @Size(max = 64)
    @Column(name = "segundo_apellido")
    private String segundoApellido;
    @Column(name = "fecha_nacimiento")
    @Temporal(TemporalType.DATE)
    private Date fechaNacimiento;
    @Size(max = 16)
    @Column(name = "genero")
    private String genero;
    @Size(max = 4)
    @Column(name = "tipo_documento")
    private String tipoDocumento;
    @Lob
    @Column(name = "tipo_documento_nombre")
    private byte[] tipoDocumentoNombre;
    @Size(max = 16)
    @Column(name = "numero_documento")
    private String numeroDocumento;
    @Size(max = 32)
    @Column(name = "telefono_fijo")
    private String telefonoFijo;
    @Size(max = 32)
    @Column(name = "telefono_movil")
    private String telefonoMovil;
    @Size(max = 16)
    @Column(name = "telefono_fijo_1")
    private String telefonoFijo1;
    @Size(max = 16)
    @Column(name = "telefono_fijo_2")
    private String telefonoFijo2;
    @Size(max = 16)
    @Column(name = "telefono_fijo_3")
    private String telefonoFijo3;
    @Size(max = 16)
    @Column(name = "telefono_fijo_4")
    private String telefonoFijo4;
    @Size(max = 16)
    @Column(name = "telefono_movil_1")
    private String telefonoMovil1;
    @Size(max = 16)
    @Column(name = "telefono_movil_2")
    private String telefonoMovil2;
    @Size(max = 16)
    @Column(name = "telefono_movil_3")
    private String telefonoMovil3;
    @Size(max = 16)
    @Column(name = "telefono_movil_4")
    private String telefonoMovil4;
    @Size(max = 32)
    @Column(name = "telefono_fijo_ni")
    private String telefonoFijoNi;
    @Size(max = 32)
    @Column(name = "telefono_movil_ni")
    private String telefonoMovilNi;
    // @Pattern(regexp="[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?", message="Invalid email")//if the field contains email address consider using this annotation to enforce field validation
    @Size(max = 512)
    @Column(name = "email")
    private String email;
    @Column(name = "afiliacion_ubicacion_id")
    private Integer afiliacionUbicacionId;
    @Size(max = 1024)
    @Column(name = "afiliacion_ubicacion_nombre")
    private String afiliacionUbicacionNombre;
    @Column(name = "residencia_ubicacion_id")
    private Integer residenciaUbicacionId;
    @Size(max = 1024)
    @Column(name = "residencia_ubicacion_nombre")
    private String residenciaUbicacionNombre;
    @Size(max = 512)
    @Column(name = "residencia_direccion")
    private String residenciaDireccion;
    @Size(max = 512)
    @Column(name = "residencia_direccion_nueva")
    private String residenciaDireccionNueva;
    @Size(max = 8)
    @Column(name = "residencia_zona")
    private String residenciaZona;
    @Size(max = 64)
    @Column(name = "residencia_barrio")
    private String residenciaBarrio;
    @Size(max = 16)
    @Column(name = "regimen")
    private String regimen;
    @Size(max = 32)
    @Column(name = "estado")
    private String estado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_proceso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraProceso;

    public TempAfiliados() {
    }

    public TempAfiliados(Integer id) {
        this.id = id;
    }

    public TempAfiliados(Integer id, Date fechaHoraProceso) {
        this.id = id;
        this.fechaHoraProceso = fechaHoraProceso;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getAsegAfiliadosId() {
        return asegAfiliadosId;
    }

    public void setAsegAfiliadosId(Integer asegAfiliadosId) {
        this.asegAfiliadosId = asegAfiliadosId;
    }

    public String getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(String idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public BigInteger getSerialBdua() {
        return serialBdua;
    }

    public void setSerialBdua(BigInteger serialBdua) {
        this.serialBdua = serialBdua;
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

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public byte[] getTipoDocumentoNombre() {
        return tipoDocumentoNombre;
    }

    public void setTipoDocumentoNombre(byte[] tipoDocumentoNombre) {
        this.tipoDocumentoNombre = tipoDocumentoNombre;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getTelefonoFijo() {
        return telefonoFijo;
    }

    public void setTelefonoFijo(String telefonoFijo) {
        this.telefonoFijo = telefonoFijo;
    }

    public String getTelefonoMovil() {
        return telefonoMovil;
    }

    public void setTelefonoMovil(String telefonoMovil) {
        this.telefonoMovil = telefonoMovil;
    }

    public String getTelefonoFijo1() {
        return telefonoFijo1;
    }

    public void setTelefonoFijo1(String telefonoFijo1) {
        this.telefonoFijo1 = telefonoFijo1;
    }

    public String getTelefonoFijo2() {
        return telefonoFijo2;
    }

    public void setTelefonoFijo2(String telefonoFijo2) {
        this.telefonoFijo2 = telefonoFijo2;
    }

    public String getTelefonoFijo3() {
        return telefonoFijo3;
    }

    public void setTelefonoFijo3(String telefonoFijo3) {
        this.telefonoFijo3 = telefonoFijo3;
    }

    public String getTelefonoFijo4() {
        return telefonoFijo4;
    }

    public void setTelefonoFijo4(String telefonoFijo4) {
        this.telefonoFijo4 = telefonoFijo4;
    }

    public String getTelefonoMovil1() {
        return telefonoMovil1;
    }

    public void setTelefonoMovil1(String telefonoMovil1) {
        this.telefonoMovil1 = telefonoMovil1;
    }

    public String getTelefonoMovil2() {
        return telefonoMovil2;
    }

    public void setTelefonoMovil2(String telefonoMovil2) {
        this.telefonoMovil2 = telefonoMovil2;
    }

    public String getTelefonoMovil3() {
        return telefonoMovil3;
    }

    public void setTelefonoMovil3(String telefonoMovil3) {
        this.telefonoMovil3 = telefonoMovil3;
    }

    public String getTelefonoMovil4() {
        return telefonoMovil4;
    }

    public void setTelefonoMovil4(String telefonoMovil4) {
        this.telefonoMovil4 = telefonoMovil4;
    }

    public String getTelefonoFijoNi() {
        return telefonoFijoNi;
    }

    public void setTelefonoFijoNi(String telefonoFijoNi) {
        this.telefonoFijoNi = telefonoFijoNi;
    }

    public String getTelefonoMovilNi() {
        return telefonoMovilNi;
    }

    public void setTelefonoMovilNi(String telefonoMovilNi) {
        this.telefonoMovilNi = telefonoMovilNi;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAfiliacionUbicacionId() {
        return afiliacionUbicacionId;
    }

    public void setAfiliacionUbicacionId(Integer afiliacionUbicacionId) {
        this.afiliacionUbicacionId = afiliacionUbicacionId;
    }

    public String getAfiliacionUbicacionNombre() {
        return afiliacionUbicacionNombre;
    }

    public void setAfiliacionUbicacionNombre(String afiliacionUbicacionNombre) {
        this.afiliacionUbicacionNombre = afiliacionUbicacionNombre;
    }

    public Integer getResidenciaUbicacionId() {
        return residenciaUbicacionId;
    }

    public void setResidenciaUbicacionId(Integer residenciaUbicacionId) {
        this.residenciaUbicacionId = residenciaUbicacionId;
    }

    public String getResidenciaUbicacionNombre() {
        return residenciaUbicacionNombre;
    }

    public void setResidenciaUbicacionNombre(String residenciaUbicacionNombre) {
        this.residenciaUbicacionNombre = residenciaUbicacionNombre;
    }

    public String getResidenciaDireccion() {
        return residenciaDireccion;
    }

    public void setResidenciaDireccion(String residenciaDireccion) {
        this.residenciaDireccion = residenciaDireccion;
    }

    public String getResidenciaDireccionNueva() {
        return residenciaDireccionNueva;
    }

    public void setResidenciaDireccionNueva(String residenciaDireccionNueva) {
        this.residenciaDireccionNueva = residenciaDireccionNueva;
    }

    public String getResidenciaZona() {
        return residenciaZona;
    }

    public void setResidenciaZona(String residenciaZona) {
        this.residenciaZona = residenciaZona;
    }

    public String getResidenciaBarrio() {
        return residenciaBarrio;
    }

    public void setResidenciaBarrio(String residenciaBarrio) {
        this.residenciaBarrio = residenciaBarrio;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Date getFechaHoraProceso() {
        return fechaHoraProceso;
    }

    public void setFechaHoraProceso(Date fechaHoraProceso) {
        this.fechaHoraProceso = fechaHoraProceso;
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
        if (!(object instanceof TempAfiliados)) {
            return false;
        }
        TempAfiliados other = (TempAfiliados) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.TempAfiliados[ id=" + id + " ]";
    }
    
}
