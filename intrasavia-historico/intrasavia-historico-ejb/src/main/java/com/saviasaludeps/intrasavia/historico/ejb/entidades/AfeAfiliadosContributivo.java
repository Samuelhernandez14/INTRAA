/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "afe_afiliados_contributivo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfeAfiliadosContributivo.findAll", query = "SELECT a FROM AfeAfiliadosContributivo a"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByIdAfeAfiliadoContributivo", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.idAfeAfiliadoContributivo = :idAfeAfiliadoContributivo"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findBySerialBdua", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.serialBdua = :serialBdua"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByTipoIdentificacion", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.tipoIdentificacion = :tipoIdentificacion"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByNumeroIdentificacion", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.numeroIdentificacion = :numeroIdentificacion"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByPrimerNombre", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.primerNombre = :primerNombre"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findBySegundoNombre", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.segundoNombre = :segundoNombre"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByPrimerApellido", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.primerApellido = :primerApellido"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findBySegundoApellido", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.segundoApellido = :segundoApellido"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByFecNacimiento", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.fecNacimiento = :fecNacimiento"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByGenero", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.genero = :genero"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByEdad", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.edad = :edad"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByTelefono", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.telefono = :telefono"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByCelular", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.celular = :celular"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByEstado", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.estado = :estado"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByPrograma", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.programa = :programa"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByEpsAnterior", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.epsAnterior = :epsAnterior"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByTipoVinculacion", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.tipoVinculacion = :tipoVinculacion"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByIps", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.ips = :ips"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByNomIps", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.nomIps = :nomIps"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByEstrato", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.estrato = :estrato"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByCiudad", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.ciudad = :ciudad"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByBarrio", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.barrio = :barrio"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByDirAfiliado", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.dirAfiliado = :dirAfiliado"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByFecSello", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.fecSello = :fecSello"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByFecRetiro", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.fecRetiro = :fecRetiro"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByFecProceso", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.fecProceso = :fecProceso"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByFecIngresoEmpresa", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.fecIngresoEmpresa = :fecIngresoEmpresa"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByFecPrimerAporte", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.fecPrimerAporte = :fecPrimerAporte"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findBySalario", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.salario = :salario"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByTipoIdentificacionEmpresa", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.tipoIdentificacionEmpresa = :tipoIdentificacionEmpresa"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByNitEmpresa", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.nitEmpresa = :nitEmpresa"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByRazonSocial", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.razonSocial = :razonSocial"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByDigitoVerificacion", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.digitoVerificacion = :digitoVerificacion"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByTipoIdentificacionCot", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.tipoIdentificacionCot = :tipoIdentificacionCot"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByDocumentoCotizante", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.documentoCotizante = :documentoCotizante"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByTipoDiscapacidad", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.tipoDiscapacidad = :tipoDiscapacidad"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByUsuarioVin", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.usuarioVin = :usuarioVin"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByUsuarioNom", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.usuarioNom = :usuarioNom"),
    @NamedQuery(name = "AfeAfiliadosContributivo.findByCorreoFinal", query = "SELECT a FROM AfeAfiliadosContributivo a WHERE a.correoFinal = :correoFinal")})
public class AfeAfiliadosContributivo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_afe_afiliado_contributivo")
    private Integer idAfeAfiliadoContributivo;
    @Size(max = 50)
    @Column(name = "serial_bdua")
    private String serialBdua;
    @Size(max = 50)
    @Column(name = "tipo_identificacion")
    private String tipoIdentificacion;
    @Size(max = 50)
    @Column(name = "numero_identificacion")
    private String numeroIdentificacion;
    @Size(max = 50)
    @Column(name = "primer_nombre")
    private String primerNombre;
    @Size(max = 50)
    @Column(name = "segundo_nombre")
    private String segundoNombre;
    @Size(max = 50)
    @Column(name = "primer_apellido")
    private String primerApellido;
    @Size(max = 50)
    @Column(name = "segundo_apellido")
    private String segundoApellido;
    @Size(max = 50)
    @Column(name = "fec_nacimiento")
    private String fecNacimiento;
    @Size(max = 50)
    @Column(name = "genero")
    private String genero;
    @Column(name = "edad")
    private Integer edad;
    @Size(max = 50)
    @Column(name = "telefono")
    private String telefono;
    @Size(max = 50)
    @Column(name = "celular")
    private String celular;
    @Size(max = 50)
    @Column(name = "estado")
    private String estado;
    @Size(max = 50)
    @Column(name = "programa")
    private String programa;
    @Size(max = 50)
    @Column(name = "eps_anterior")
    private String epsAnterior;
    @Size(max = 50)
    @Column(name = "tipo_vinculacion")
    private String tipoVinculacion;
    @Size(max = 50)
    @Column(name = "ips")
    private String ips;
    @Size(max = 50)
    @Column(name = "nom_ips")
    private String nomIps;
    @Size(max = 50)
    @Column(name = "estrato")
    private String estrato;
    @Size(max = 50)
    @Column(name = "ciudad")
    private String ciudad;
    @Size(max = 50)
    @Column(name = "barrio")
    private String barrio;
    @Size(max = 50)
    @Column(name = "dir_afiliado")
    private String dirAfiliado;
    @Size(max = 50)
    @Column(name = "fec_sello")
    private String fecSello;
    @Size(max = 50)
    @Column(name = "fec_retiro")
    private String fecRetiro;
    @Size(max = 50)
    @Column(name = "fec_proceso")
    private String fecProceso;
    @Size(max = 50)
    @Column(name = "fec_ingreso_empresa")
    private String fecIngresoEmpresa;
    @Size(max = 50)
    @Column(name = "fec_primer_aporte")
    private String fecPrimerAporte;
    @Column(name = "salario")
    private Integer salario;
    @Size(max = 50)
    @Column(name = "tipo_identificacion_empresa")
    private String tipoIdentificacionEmpresa;
    @Size(max = 50)
    @Column(name = "nit_empresa")
    private String nitEmpresa;
    @Size(max = 50)
    @Column(name = "razon_social")
    private String razonSocial;
    @Size(max = 50)
    @Column(name = "digito_verificacion")
    private String digitoVerificacion;
    @Size(max = 50)
    @Column(name = "tipo_identificacion_cot")
    private String tipoIdentificacionCot;
    @Size(max = 50)
    @Column(name = "documento_cotizante")
    private String documentoCotizante;
    @Size(max = 50)
    @Column(name = "tipo_discapacidad")
    private String tipoDiscapacidad;
    @Size(max = 50)
    @Column(name = "usuario_vin")
    private String usuarioVin;
    @Size(max = 50)
    @Column(name = "usuario_nom")
    private String usuarioNom;
    @Size(max = 50)
    @Column(name = "correo_final")
    private String correoFinal;

    public AfeAfiliadosContributivo() {
    }

    public AfeAfiliadosContributivo(Integer idAfeAfiliadoContributivo) {
        this.idAfeAfiliadoContributivo = idAfeAfiliadoContributivo;
    }

    public Integer getIdAfeAfiliadoContributivo() {
        return idAfeAfiliadoContributivo;
    }

    public void setIdAfeAfiliadoContributivo(Integer idAfeAfiliadoContributivo) {
        this.idAfeAfiliadoContributivo = idAfeAfiliadoContributivo;
    }

    public String getSerialBdua() {
        return serialBdua;
    }

    public void setSerialBdua(String serialBdua) {
        this.serialBdua = serialBdua;
    }

    public String getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    public void setTipoIdentificacion(String tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    public void setNumeroIdentificacion(String numeroIdentificacion) {
        this.numeroIdentificacion = numeroIdentificacion;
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

    public String getFecNacimiento() {
        return fecNacimiento;
    }

    public void setFecNacimiento(String fecNacimiento) {
        this.fecNacimiento = fecNacimiento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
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

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getPrograma() {
        return programa;
    }

    public void setPrograma(String programa) {
        this.programa = programa;
    }

    public String getEpsAnterior() {
        return epsAnterior;
    }

    public void setEpsAnterior(String epsAnterior) {
        this.epsAnterior = epsAnterior;
    }

    public String getTipoVinculacion() {
        return tipoVinculacion;
    }

    public void setTipoVinculacion(String tipoVinculacion) {
        this.tipoVinculacion = tipoVinculacion;
    }

    public String getIps() {
        return ips;
    }

    public void setIps(String ips) {
        this.ips = ips;
    }

    public String getNomIps() {
        return nomIps;
    }

    public void setNomIps(String nomIps) {
        this.nomIps = nomIps;
    }

    public String getEstrato() {
        return estrato;
    }

    public void setEstrato(String estrato) {
        this.estrato = estrato;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getBarrio() {
        return barrio;
    }

    public void setBarrio(String barrio) {
        this.barrio = barrio;
    }

    public String getDirAfiliado() {
        return dirAfiliado;
    }

    public void setDirAfiliado(String dirAfiliado) {
        this.dirAfiliado = dirAfiliado;
    }

    public String getFecSello() {
        return fecSello;
    }

    public void setFecSello(String fecSello) {
        this.fecSello = fecSello;
    }

    public String getFecRetiro() {
        return fecRetiro;
    }

    public void setFecRetiro(String fecRetiro) {
        this.fecRetiro = fecRetiro;
    }

    public String getFecProceso() {
        return fecProceso;
    }

    public void setFecProceso(String fecProceso) {
        this.fecProceso = fecProceso;
    }

    public String getFecIngresoEmpresa() {
        return fecIngresoEmpresa;
    }

    public void setFecIngresoEmpresa(String fecIngresoEmpresa) {
        this.fecIngresoEmpresa = fecIngresoEmpresa;
    }

    public String getFecPrimerAporte() {
        return fecPrimerAporte;
    }

    public void setFecPrimerAporte(String fecPrimerAporte) {
        this.fecPrimerAporte = fecPrimerAporte;
    }

    public Integer getSalario() {
        return salario;
    }

    public void setSalario(Integer salario) {
        this.salario = salario;
    }

    public String getTipoIdentificacionEmpresa() {
        return tipoIdentificacionEmpresa;
    }

    public void setTipoIdentificacionEmpresa(String tipoIdentificacionEmpresa) {
        this.tipoIdentificacionEmpresa = tipoIdentificacionEmpresa;
    }

    public String getNitEmpresa() {
        return nitEmpresa;
    }

    public void setNitEmpresa(String nitEmpresa) {
        this.nitEmpresa = nitEmpresa;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getDigitoVerificacion() {
        return digitoVerificacion;
    }

    public void setDigitoVerificacion(String digitoVerificacion) {
        this.digitoVerificacion = digitoVerificacion;
    }

    public String getTipoIdentificacionCot() {
        return tipoIdentificacionCot;
    }

    public void setTipoIdentificacionCot(String tipoIdentificacionCot) {
        this.tipoIdentificacionCot = tipoIdentificacionCot;
    }

    public String getDocumentoCotizante() {
        return documentoCotizante;
    }

    public void setDocumentoCotizante(String documentoCotizante) {
        this.documentoCotizante = documentoCotizante;
    }

    public String getTipoDiscapacidad() {
        return tipoDiscapacidad;
    }

    public void setTipoDiscapacidad(String tipoDiscapacidad) {
        this.tipoDiscapacidad = tipoDiscapacidad;
    }

    public String getUsuarioVin() {
        return usuarioVin;
    }

    public void setUsuarioVin(String usuarioVin) {
        this.usuarioVin = usuarioVin;
    }

    public String getUsuarioNom() {
        return usuarioNom;
    }

    public void setUsuarioNom(String usuarioNom) {
        this.usuarioNom = usuarioNom;
    }

    public String getCorreoFinal() {
        return correoFinal;
    }

    public void setCorreoFinal(String correoFinal) {
        this.correoFinal = correoFinal;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAfeAfiliadoContributivo != null ? idAfeAfiliadoContributivo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfeAfiliadosContributivo)) {
            return false;
        }
        AfeAfiliadosContributivo other = (AfeAfiliadosContributivo) object;
        if ((this.idAfeAfiliadoContributivo == null && other.idAfeAfiliadoContributivo != null) || (this.idAfeAfiliadoContributivo != null && !this.idAfeAfiliadoContributivo.equals(other.idAfeAfiliadoContributivo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfeAfiliadosContributivo[ idAfeAfiliadoContributivo=" + idAfeAfiliadoContributivo + " ]";
    }
    
}
