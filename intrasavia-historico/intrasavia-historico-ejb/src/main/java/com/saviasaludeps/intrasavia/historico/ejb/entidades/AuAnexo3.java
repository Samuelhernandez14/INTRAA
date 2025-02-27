/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "au_anexo3")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AuAnexo3.findAll", query = "SELECT a FROM AuAnexo3 a"),
    @NamedQuery(name = "AuAnexo3.findByIdAnexo3", query = "SELECT a FROM AuAnexo3 a WHERE a.idAnexo3 = :idAnexo3"),
    @NamedQuery(name = "AuAnexo3.findByContratoAfil", query = "SELECT a FROM AuAnexo3 a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AuAnexo3.findByCodHabilitacionSede", query = "SELECT a FROM AuAnexo3 a WHERE a.codHabilitacionSede = :codHabilitacionSede"),
    @NamedQuery(name = "AuAnexo3.findByAutorizacion", query = "SELECT a FROM AuAnexo3 a WHERE a.autorizacion = :autorizacion"),
    @NamedQuery(name = "AuAnexo3.findByNumeroDeSolicitud", query = "SELECT a FROM AuAnexo3 a WHERE a.numeroDeSolicitud = :numeroDeSolicitud"),
    @NamedQuery(name = "AuAnexo3.findByFechaYHora", query = "SELECT a FROM AuAnexo3 a WHERE a.fechaYHora = :fechaYHora"),
    @NamedQuery(name = "AuAnexo3.findByNomDepartamento", query = "SELECT a FROM AuAnexo3 a WHERE a.nomDepartamento = :nomDepartamento"),
    @NamedQuery(name = "AuAnexo3.findByNomMunicipio", query = "SELECT a FROM AuAnexo3 a WHERE a.nomMunicipio = :nomMunicipio"),
    @NamedQuery(name = "AuAnexo3.findByCodEps", query = "SELECT a FROM AuAnexo3 a WHERE a.codEps = :codEps"),
    @NamedQuery(name = "AuAnexo3.findByPrimerApellido", query = "SELECT a FROM AuAnexo3 a WHERE a.primerApellido = :primerApellido"),
    @NamedQuery(name = "AuAnexo3.findBySegundoApellido", query = "SELECT a FROM AuAnexo3 a WHERE a.segundoApellido = :segundoApellido"),
    @NamedQuery(name = "AuAnexo3.findByPrimerNombre", query = "SELECT a FROM AuAnexo3 a WHERE a.primerNombre = :primerNombre"),
    @NamedQuery(name = "AuAnexo3.findBySegundoNombre", query = "SELECT a FROM AuAnexo3 a WHERE a.segundoNombre = :segundoNombre"),
    @NamedQuery(name = "AuAnexo3.findByCodTipoDocumento", query = "SELECT a FROM AuAnexo3 a WHERE a.codTipoDocumento = :codTipoDocumento"),
    @NamedQuery(name = "AuAnexo3.findByDocumentoAfiliado", query = "SELECT a FROM AuAnexo3 a WHERE a.documentoAfiliado = :documentoAfiliado"),
    @NamedQuery(name = "AuAnexo3.findByFechaNacimientoAfiliado", query = "SELECT a FROM AuAnexo3 a WHERE a.fechaNacimientoAfiliado = :fechaNacimientoAfiliado"),
    @NamedQuery(name = "AuAnexo3.findByCodGenero", query = "SELECT a FROM AuAnexo3 a WHERE a.codGenero = :codGenero"),
    @NamedQuery(name = "AuAnexo3.findByCodMunicipioAfiliado", query = "SELECT a FROM AuAnexo3 a WHERE a.codMunicipioAfiliado = :codMunicipioAfiliado"),
    @NamedQuery(name = "AuAnexo3.findByDireccionAfiliado", query = "SELECT a FROM AuAnexo3 a WHERE a.direccionAfiliado = :direccionAfiliado"),
    @NamedQuery(name = "AuAnexo3.findByTelefonoResidenciaAfiliado", query = "SELECT a FROM AuAnexo3 a WHERE a.telefonoResidenciaAfiliado = :telefonoResidenciaAfiliado"),
    @NamedQuery(name = "AuAnexo3.findByTelefonoContacto", query = "SELECT a FROM AuAnexo3 a WHERE a.telefonoContacto = :telefonoContacto"),
    @NamedQuery(name = "AuAnexo3.findByCorreoAfiliado", query = "SELECT a FROM AuAnexo3 a WHERE a.correoAfiliado = :correoAfiliado"),
    @NamedQuery(name = "AuAnexo3.findByPlanAnexo3", query = "SELECT a FROM AuAnexo3 a WHERE a.planAnexo3 = :planAnexo3"),
    @NamedQuery(name = "AuAnexo3.findByMotivoConsulta", query = "SELECT a FROM AuAnexo3 a WHERE a.motivoConsulta = :motivoConsulta"),
    @NamedQuery(name = "AuAnexo3.findByTipoDeServiciosSolicitados", query = "SELECT a FROM AuAnexo3 a WHERE a.tipoDeServiciosSolicitados = :tipoDeServiciosSolicitados"),
    @NamedQuery(name = "AuAnexo3.findByPrioridadDeLaAutorizacion", query = "SELECT a FROM AuAnexo3 a WHERE a.prioridadDeLaAutorizacion = :prioridadDeLaAutorizacion"),
    @NamedQuery(name = "AuAnexo3.findByUbicacionDePaciente", query = "SELECT a FROM AuAnexo3 a WHERE a.ubicacionDePaciente = :ubicacionDePaciente"),
    @NamedQuery(name = "AuAnexo3.findByGuia", query = "SELECT a FROM AuAnexo3 a WHERE a.guia = :guia"),
    @NamedQuery(name = "AuAnexo3.findByCodServicio", query = "SELECT a FROM AuAnexo3 a WHERE a.codServicio = :codServicio"),
    @NamedQuery(name = "AuAnexo3.findByJustificacionClinica", query = "SELECT a FROM AuAnexo3 a WHERE a.justificacionClinica = :justificacionClinica"),
    @NamedQuery(name = "AuAnexo3.findByCantidad", query = "SELECT a FROM AuAnexo3 a WHERE a.cantidad = :cantidad"),
    @NamedQuery(name = "AuAnexo3.findByDescServicio", query = "SELECT a FROM AuAnexo3 a WHERE a.descServicio = :descServicio"),
    @NamedQuery(name = "AuAnexo3.findByCodDiagnostico", query = "SELECT a FROM AuAnexo3 a WHERE a.codDiagnostico = :codDiagnostico"),
    @NamedQuery(name = "AuAnexo3.findByDescDiagnostico", query = "SELECT a FROM AuAnexo3 a WHERE a.descDiagnostico = :descDiagnostico"),
    @NamedQuery(name = "AuAnexo3.findByCodDiagnosticoRelacionado1", query = "SELECT a FROM AuAnexo3 a WHERE a.codDiagnosticoRelacionado1 = :codDiagnosticoRelacionado1"),
    @NamedQuery(name = "AuAnexo3.findByDescDiagnosticoRelacionado1", query = "SELECT a FROM AuAnexo3 a WHERE a.descDiagnosticoRelacionado1 = :descDiagnosticoRelacionado1"),
    @NamedQuery(name = "AuAnexo3.findByCodDiagnosticoRelacionado2", query = "SELECT a FROM AuAnexo3 a WHERE a.codDiagnosticoRelacionado2 = :codDiagnosticoRelacionado2"),
    @NamedQuery(name = "AuAnexo3.findByDescDiagnosticoRelacionado2", query = "SELECT a FROM AuAnexo3 a WHERE a.descDiagnosticoRelacionado2 = :descDiagnosticoRelacionado2"),
    @NamedQuery(name = "AuAnexo3.findByNombreSolicitante", query = "SELECT a FROM AuAnexo3 a WHERE a.nombreSolicitante = :nombreSolicitante"),
    @NamedQuery(name = "AuAnexo3.findByCargoSolicitante", query = "SELECT a FROM AuAnexo3 a WHERE a.cargoSolicitante = :cargoSolicitante"),
    @NamedQuery(name = "AuAnexo3.findByTelefonoSolicitante", query = "SELECT a FROM AuAnexo3 a WHERE a.telefonoSolicitante = :telefonoSolicitante"),
    @NamedQuery(name = "AuAnexo3.findByCelularSolicitante", query = "SELECT a FROM AuAnexo3 a WHERE a.celularSolicitante = :celularSolicitante"),
    @NamedQuery(name = "AuAnexo3.findByEstadoSolicitud", query = "SELECT a FROM AuAnexo3 a WHERE a.estadoSolicitud = :estadoSolicitud"),
    @NamedQuery(name = "AuAnexo3.findByCama", query = "SELECT a FROM AuAnexo3 a WHERE a.cama = :cama"),
    @NamedQuery(name = "AuAnexo3.findByNombreUsuarioIngresaAlSistema", query = "SELECT a FROM AuAnexo3 a WHERE a.nombreUsuarioIngresaAlSistema = :nombreUsuarioIngresaAlSistema")})
public class AuAnexo3 implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_anexo3")
    private Integer idAnexo3;
    @Size(max = 20)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Size(max = 13)
    @Column(name = "cod_habilitacion_sede")
    private String codHabilitacionSede;
    @Size(max = 20)
    @Column(name = "autorizacion")
    private String autorizacion;
    @Size(max = 25)
    @Column(name = "numero_de_solicitud")
    private String numeroDeSolicitud;
    @Column(name = "fecha_y_hora")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaYHora;
    @Size(max = 100)
    @Column(name = "nom_departamento")
    private String nomDepartamento;
    @Size(max = 100)
    @Column(name = "nom_municipio")
    private String nomMunicipio;
    @Size(max = 6)
    @Column(name = "cod_eps")
    private String codEps;
    @Size(max = 30)
    @Column(name = "primer_apellido")
    private String primerApellido;
    @Size(max = 30)
    @Column(name = "segundo_apellido")
    private String segundoApellido;
    @Size(max = 30)
    @Column(name = "primer_nombre")
    private String primerNombre;
    @Size(max = 30)
    @Column(name = "segundo_nombre")
    private String segundoNombre;
    @Size(max = 3)
    @Column(name = "cod_tipo_documento")
    private String codTipoDocumento;
    @Size(max = 20)
    @Column(name = "documento_afiliado")
    private String documentoAfiliado;
    @Column(name = "fecha_nacimiento_afiliado")
    @Temporal(TemporalType.DATE)
    private Date fechaNacimientoAfiliado;
    @Size(max = 1)
    @Column(name = "cod_genero")
    private String codGenero;
    @Size(max = 5)
    @Column(name = "cod_municipio_afiliado")
    private String codMunicipioAfiliado;
    @Size(max = 150)
    @Column(name = "direccion_afiliado")
    private String direccionAfiliado;
    @Size(max = 30)
    @Column(name = "telefono_residencia_afiliado")
    private String telefonoResidenciaAfiliado;
    @Size(max = 18)
    @Column(name = "telefono_contacto")
    private String telefonoContacto;
    @Size(max = 50)
    @Column(name = "correo_afiliado")
    private String correoAfiliado;
    @Size(max = 40)
    @Column(name = "plan_anexo3")
    private String planAnexo3;
    @Size(max = 50)
    @Column(name = "motivo_consulta")
    private String motivoConsulta;
    @Size(max = 50)
    @Column(name = "tipo_de_servicios_solicitados")
    private String tipoDeServiciosSolicitados;
    @Size(max = 50)
    @Column(name = "prioridad_de_la_autorizacion")
    private String prioridadDeLaAutorizacion;
    @Size(max = 50)
    @Column(name = "ubicacion_de_paciente")
    private String ubicacionDePaciente;
    @Size(max = 30)
    @Column(name = "guia")
    private String guia;
    @Size(max = 20)
    @Column(name = "cod_servicio")
    private String codServicio;
    @Size(max = 8000)
    @Column(name = "justificacion_clinica")
    private String justificacionClinica;
    @Column(name = "cantidad")
    private Integer cantidad;
    @Size(max = 254)
    @Column(name = "desc_servicio")
    private String descServicio;
    @Size(max = 10)
    @Column(name = "cod_diagnostico")
    private String codDiagnostico;
    @Size(max = 1000)
    @Column(name = "desc_diagnostico")
    private String descDiagnostico;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_relacionado_1")
    private String codDiagnosticoRelacionado1;
    @Size(max = 1000)
    @Column(name = "desc_diagnostico_relacionado_1")
    private String descDiagnosticoRelacionado1;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_relacionado_2")
    private String codDiagnosticoRelacionado2;
    @Size(max = 1000)
    @Column(name = "desc_diagnostico_relacionado_2")
    private String descDiagnosticoRelacionado2;
    @Size(max = 150)
    @Column(name = "nombre_solicitante")
    private String nombreSolicitante;
    @Size(max = 150)
    @Column(name = "cargo_solicitante")
    private String cargoSolicitante;
    @Size(max = 20)
    @Column(name = "telefono_solicitante")
    private String telefonoSolicitante;
    @Size(max = 10)
    @Column(name = "celular_solicitante")
    private String celularSolicitante;
    @Size(max = 35)
    @Column(name = "estado_solicitud")
    private String estadoSolicitud;
    @Size(max = 10)
    @Column(name = "cama")
    private String cama;
    @Size(max = 40)
    @Column(name = "nombre_usuario_ingresa_al_sistema")
    private String nombreUsuarioIngresaAlSistema;
    @JoinColumn(name = "id_municipio", referencedColumnName = "id_municipio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaMunicipios idMunicipio;
    @JoinColumn(name = "id_afiliado", referencedColumnName = "id_afiliado")
    @ManyToOne(fetch = FetchType.LAZY)
    private AfAfiliados idAfiliado;
    @JoinColumn(name = "id_diagnostico", referencedColumnName = "id_diagnostico")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaDiagnosticos idDiagnostico;
    @JoinColumn(name = "id_diagnostico2", referencedColumnName = "id_diagnostico")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaDiagnosticos idDiagnostico2;
    @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaServicios idServicio;
    @JoinColumn(name = "id_ips_sede", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSede;
    @JoinColumn(name = "id_diagnostico1", referencedColumnName = "id_diagnostico")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaDiagnosticos idDiagnostico1;
    @OneToMany(mappedBy = "idAnexo3", fetch = FetchType.LAZY)
    private List<AuAnexo4> auAnexo4List;

    public AuAnexo3() {
    }

    public AuAnexo3(Integer idAnexo3) {
        this.idAnexo3 = idAnexo3;
    }

    public Integer getIdAnexo3() {
        return idAnexo3;
    }

    public void setIdAnexo3(Integer idAnexo3) {
        this.idAnexo3 = idAnexo3;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getCodHabilitacionSede() {
        return codHabilitacionSede;
    }

    public void setCodHabilitacionSede(String codHabilitacionSede) {
        this.codHabilitacionSede = codHabilitacionSede;
    }

    public String getAutorizacion() {
        return autorizacion;
    }

    public void setAutorizacion(String autorizacion) {
        this.autorizacion = autorizacion;
    }

    public String getNumeroDeSolicitud() {
        return numeroDeSolicitud;
    }

    public void setNumeroDeSolicitud(String numeroDeSolicitud) {
        this.numeroDeSolicitud = numeroDeSolicitud;
    }

    public Date getFechaYHora() {
        return fechaYHora;
    }

    public void setFechaYHora(Date fechaYHora) {
        this.fechaYHora = fechaYHora;
    }

    public String getNomDepartamento() {
        return nomDepartamento;
    }

    public void setNomDepartamento(String nomDepartamento) {
        this.nomDepartamento = nomDepartamento;
    }

    public String getNomMunicipio() {
        return nomMunicipio;
    }

    public void setNomMunicipio(String nomMunicipio) {
        this.nomMunicipio = nomMunicipio;
    }

    public String getCodEps() {
        return codEps;
    }

    public void setCodEps(String codEps) {
        this.codEps = codEps;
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

    public String getCodTipoDocumento() {
        return codTipoDocumento;
    }

    public void setCodTipoDocumento(String codTipoDocumento) {
        this.codTipoDocumento = codTipoDocumento;
    }

    public String getDocumentoAfiliado() {
        return documentoAfiliado;
    }

    public void setDocumentoAfiliado(String documentoAfiliado) {
        this.documentoAfiliado = documentoAfiliado;
    }

    public Date getFechaNacimientoAfiliado() {
        return fechaNacimientoAfiliado;
    }

    public void setFechaNacimientoAfiliado(Date fechaNacimientoAfiliado) {
        this.fechaNacimientoAfiliado = fechaNacimientoAfiliado;
    }

    public String getCodGenero() {
        return codGenero;
    }

    public void setCodGenero(String codGenero) {
        this.codGenero = codGenero;
    }

    public String getCodMunicipioAfiliado() {
        return codMunicipioAfiliado;
    }

    public void setCodMunicipioAfiliado(String codMunicipioAfiliado) {
        this.codMunicipioAfiliado = codMunicipioAfiliado;
    }

    public String getDireccionAfiliado() {
        return direccionAfiliado;
    }

    public void setDireccionAfiliado(String direccionAfiliado) {
        this.direccionAfiliado = direccionAfiliado;
    }

    public String getTelefonoResidenciaAfiliado() {
        return telefonoResidenciaAfiliado;
    }

    public void setTelefonoResidenciaAfiliado(String telefonoResidenciaAfiliado) {
        this.telefonoResidenciaAfiliado = telefonoResidenciaAfiliado;
    }

    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    public String getCorreoAfiliado() {
        return correoAfiliado;
    }

    public void setCorreoAfiliado(String correoAfiliado) {
        this.correoAfiliado = correoAfiliado;
    }

    public String getPlanAnexo3() {
        return planAnexo3;
    }

    public void setPlanAnexo3(String planAnexo3) {
        this.planAnexo3 = planAnexo3;
    }

    public String getMotivoConsulta() {
        return motivoConsulta;
    }

    public void setMotivoConsulta(String motivoConsulta) {
        this.motivoConsulta = motivoConsulta;
    }

    public String getTipoDeServiciosSolicitados() {
        return tipoDeServiciosSolicitados;
    }

    public void setTipoDeServiciosSolicitados(String tipoDeServiciosSolicitados) {
        this.tipoDeServiciosSolicitados = tipoDeServiciosSolicitados;
    }

    public String getPrioridadDeLaAutorizacion() {
        return prioridadDeLaAutorizacion;
    }

    public void setPrioridadDeLaAutorizacion(String prioridadDeLaAutorizacion) {
        this.prioridadDeLaAutorizacion = prioridadDeLaAutorizacion;
    }

    public String getUbicacionDePaciente() {
        return ubicacionDePaciente;
    }

    public void setUbicacionDePaciente(String ubicacionDePaciente) {
        this.ubicacionDePaciente = ubicacionDePaciente;
    }

    public String getGuia() {
        return guia;
    }

    public void setGuia(String guia) {
        this.guia = guia;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getJustificacionClinica() {
        return justificacionClinica;
    }

    public void setJustificacionClinica(String justificacionClinica) {
        this.justificacionClinica = justificacionClinica;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public String getDescServicio() {
        return descServicio;
    }

    public void setDescServicio(String descServicio) {
        this.descServicio = descServicio;
    }

    public String getCodDiagnostico() {
        return codDiagnostico;
    }

    public void setCodDiagnostico(String codDiagnostico) {
        this.codDiagnostico = codDiagnostico;
    }

    public String getDescDiagnostico() {
        return descDiagnostico;
    }

    public void setDescDiagnostico(String descDiagnostico) {
        this.descDiagnostico = descDiagnostico;
    }

    public String getCodDiagnosticoRelacionado1() {
        return codDiagnosticoRelacionado1;
    }

    public void setCodDiagnosticoRelacionado1(String codDiagnosticoRelacionado1) {
        this.codDiagnosticoRelacionado1 = codDiagnosticoRelacionado1;
    }

    public String getDescDiagnosticoRelacionado1() {
        return descDiagnosticoRelacionado1;
    }

    public void setDescDiagnosticoRelacionado1(String descDiagnosticoRelacionado1) {
        this.descDiagnosticoRelacionado1 = descDiagnosticoRelacionado1;
    }

    public String getCodDiagnosticoRelacionado2() {
        return codDiagnosticoRelacionado2;
    }

    public void setCodDiagnosticoRelacionado2(String codDiagnosticoRelacionado2) {
        this.codDiagnosticoRelacionado2 = codDiagnosticoRelacionado2;
    }

    public String getDescDiagnosticoRelacionado2() {
        return descDiagnosticoRelacionado2;
    }

    public void setDescDiagnosticoRelacionado2(String descDiagnosticoRelacionado2) {
        this.descDiagnosticoRelacionado2 = descDiagnosticoRelacionado2;
    }

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public String getCargoSolicitante() {
        return cargoSolicitante;
    }

    public void setCargoSolicitante(String cargoSolicitante) {
        this.cargoSolicitante = cargoSolicitante;
    }

    public String getTelefonoSolicitante() {
        return telefonoSolicitante;
    }

    public void setTelefonoSolicitante(String telefonoSolicitante) {
        this.telefonoSolicitante = telefonoSolicitante;
    }

    public String getCelularSolicitante() {
        return celularSolicitante;
    }

    public void setCelularSolicitante(String celularSolicitante) {
        this.celularSolicitante = celularSolicitante;
    }

    public String getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public void setEstadoSolicitud(String estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }

    public String getCama() {
        return cama;
    }

    public void setCama(String cama) {
        this.cama = cama;
    }

    public String getNombreUsuarioIngresaAlSistema() {
        return nombreUsuarioIngresaAlSistema;
    }

    public void setNombreUsuarioIngresaAlSistema(String nombreUsuarioIngresaAlSistema) {
        this.nombreUsuarioIngresaAlSistema = nombreUsuarioIngresaAlSistema;
    }

    public MaMunicipios getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(MaMunicipios idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public AfAfiliados getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(AfAfiliados idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public MaDiagnosticos getIdDiagnostico() {
        return idDiagnostico;
    }

    public void setIdDiagnostico(MaDiagnosticos idDiagnostico) {
        this.idDiagnostico = idDiagnostico;
    }

    public MaDiagnosticos getIdDiagnostico2() {
        return idDiagnostico2;
    }

    public void setIdDiagnostico2(MaDiagnosticos idDiagnostico2) {
        this.idDiagnostico2 = idDiagnostico2;
    }

    public MaServicios getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(MaServicios idServicio) {
        this.idServicio = idServicio;
    }

    public CoIpsSedes getIdIpsSede() {
        return idIpsSede;
    }

    public void setIdIpsSede(CoIpsSedes idIpsSede) {
        this.idIpsSede = idIpsSede;
    }

    public MaDiagnosticos getIdDiagnostico1() {
        return idDiagnostico1;
    }

    public void setIdDiagnostico1(MaDiagnosticos idDiagnostico1) {
        this.idDiagnostico1 = idDiagnostico1;
    }

    @XmlTransient
    public List<AuAnexo4> getAuAnexo4List() {
        return auAnexo4List;
    }

    public void setAuAnexo4List(List<AuAnexo4> auAnexo4List) {
        this.auAnexo4List = auAnexo4List;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAnexo3 != null ? idAnexo3.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AuAnexo3)) {
            return false;
        }
        AuAnexo3 other = (AuAnexo3) object;
        if ((this.idAnexo3 == null && other.idAnexo3 != null) || (this.idAnexo3 != null && !this.idAnexo3.equals(other.idAnexo3))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AuAnexo3[ idAnexo3=" + idAnexo3 + " ]";
    }
    
}
