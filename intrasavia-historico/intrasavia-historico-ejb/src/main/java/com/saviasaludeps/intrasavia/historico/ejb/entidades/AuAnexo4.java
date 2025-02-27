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
@Table(name = "au_anexo4")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AuAnexo4.findAll", query = "SELECT a FROM AuAnexo4 a"),
    @NamedQuery(name = "AuAnexo4.findByIdAnexo4", query = "SELECT a FROM AuAnexo4 a WHERE a.idAnexo4 = :idAnexo4"),
    @NamedQuery(name = "AuAnexo4.findByNumeroDeSolicitud", query = "SELECT a FROM AuAnexo4 a WHERE a.numeroDeSolicitud = :numeroDeSolicitud"),
    @NamedQuery(name = "AuAnexo4.findByAutorizacion", query = "SELECT a FROM AuAnexo4 a WHERE a.autorizacion = :autorizacion"),
    @NamedQuery(name = "AuAnexo4.findByContratoAfil", query = "SELECT a FROM AuAnexo4 a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AuAnexo4.findByCodHabilitacionSede", query = "SELECT a FROM AuAnexo4 a WHERE a.codHabilitacionSede = :codHabilitacionSede"),
    @NamedQuery(name = "AuAnexo4.findByFechaYHoraSolicitud", query = "SELECT a FROM AuAnexo4 a WHERE a.fechaYHoraSolicitud = :fechaYHoraSolicitud"),
    @NamedQuery(name = "AuAnexo4.findByEstadoSolicitud", query = "SELECT a FROM AuAnexo4 a WHERE a.estadoSolicitud = :estadoSolicitud"),
    @NamedQuery(name = "AuAnexo4.findByFechaAutorizacion", query = "SELECT a FROM AuAnexo4 a WHERE a.fechaAutorizacion = :fechaAutorizacion"),
    @NamedQuery(name = "AuAnexo4.findByTipoAutorizacion", query = "SELECT a FROM AuAnexo4 a WHERE a.tipoAutorizacion = :tipoAutorizacion"),
    @NamedQuery(name = "AuAnexo4.findByCodEps", query = "SELECT a FROM AuAnexo4 a WHERE a.codEps = :codEps"),
    @NamedQuery(name = "AuAnexo4.findByNombreEps", query = "SELECT a FROM AuAnexo4 a WHERE a.nombreEps = :nombreEps"),
    @NamedQuery(name = "AuAnexo4.findByPrimerApe", query = "SELECT a FROM AuAnexo4 a WHERE a.primerApe = :primerApe"),
    @NamedQuery(name = "AuAnexo4.findBySegundoApe", query = "SELECT a FROM AuAnexo4 a WHERE a.segundoApe = :segundoApe"),
    @NamedQuery(name = "AuAnexo4.findByPrimerNom", query = "SELECT a FROM AuAnexo4 a WHERE a.primerNom = :primerNom"),
    @NamedQuery(name = "AuAnexo4.findBySegundoNom", query = "SELECT a FROM AuAnexo4 a WHERE a.segundoNom = :segundoNom"),
    @NamedQuery(name = "AuAnexo4.findByCodTipoDocumento", query = "SELECT a FROM AuAnexo4 a WHERE a.codTipoDocumento = :codTipoDocumento"),
    @NamedQuery(name = "AuAnexo4.findByDocAfiliado", query = "SELECT a FROM AuAnexo4 a WHERE a.docAfiliado = :docAfiliado"),
    @NamedQuery(name = "AuAnexo4.findByFechaNacAfil", query = "SELECT a FROM AuAnexo4 a WHERE a.fechaNacAfil = :fechaNacAfil"),
    @NamedQuery(name = "AuAnexo4.findByCodGenero", query = "SELECT a FROM AuAnexo4 a WHERE a.codGenero = :codGenero"),
    @NamedQuery(name = "AuAnexo4.findByDireccionafiliado", query = "SELECT a FROM AuAnexo4 a WHERE a.direccionafiliado = :direccionafiliado"),
    @NamedQuery(name = "AuAnexo4.findByNomDeparAfil", query = "SELECT a FROM AuAnexo4 a WHERE a.nomDeparAfil = :nomDeparAfil"),
    @NamedQuery(name = "AuAnexo4.findByNomCiudadAfil", query = "SELECT a FROM AuAnexo4 a WHERE a.nomCiudadAfil = :nomCiudadAfil"),
    @NamedQuery(name = "AuAnexo4.findByTelresAfil", query = "SELECT a FROM AuAnexo4 a WHERE a.telresAfil = :telresAfil"),
    @NamedQuery(name = "AuAnexo4.findByEmailAfil", query = "SELECT a FROM AuAnexo4 a WHERE a.emailAfil = :emailAfil"),
    @NamedQuery(name = "AuAnexo4.findByUbicacionDePaciente", query = "SELECT a FROM AuAnexo4 a WHERE a.ubicacionDePaciente = :ubicacionDePaciente"),
    @NamedQuery(name = "AuAnexo4.findByGuia", query = "SELECT a FROM AuAnexo4 a WHERE a.guia = :guia"),
    @NamedQuery(name = "AuAnexo4.findByCantidadAut", query = "SELECT a FROM AuAnexo4 a WHERE a.cantidadAut = :cantidadAut"),
    @NamedQuery(name = "AuAnexo4.findByCodServicio", query = "SELECT a FROM AuAnexo4 a WHERE a.codServicio = :codServicio"),
    @NamedQuery(name = "AuAnexo4.findByCodGrupo", query = "SELECT a FROM AuAnexo4 a WHERE a.codGrupo = :codGrupo"),
    @NamedQuery(name = "AuAnexo4.findByObservaciones", query = "SELECT a FROM AuAnexo4 a WHERE a.observaciones = :observaciones"),
    @NamedQuery(name = "AuAnexo4.findByDescrServicio", query = "SELECT a FROM AuAnexo4 a WHERE a.descrServicio = :descrServicio"),
    @NamedQuery(name = "AuAnexo4.findByCodDiagnostico", query = "SELECT a FROM AuAnexo4 a WHERE a.codDiagnostico = :codDiagnostico"),
    @NamedQuery(name = "AuAnexo4.findByDescrDiagnostico", query = "SELECT a FROM AuAnexo4 a WHERE a.descrDiagnostico = :descrDiagnostico"),
    @NamedQuery(name = "AuAnexo4.findByCodEspecialidad", query = "SELECT a FROM AuAnexo4 a WHERE a.codEspecialidad = :codEspecialidad"),
    @NamedQuery(name = "AuAnexo4.findByValorCopago", query = "SELECT a FROM AuAnexo4 a WHERE a.valorCopago = :valorCopago"),
    @NamedQuery(name = "AuAnexo4.findByValorCuotaModeradora", query = "SELECT a FROM AuAnexo4 a WHERE a.valorCuotaModeradora = :valorCuotaModeradora"),
    @NamedQuery(name = "AuAnexo4.findByNombreSolicitante", query = "SELECT a FROM AuAnexo4 a WHERE a.nombreSolicitante = :nombreSolicitante"),
    @NamedQuery(name = "AuAnexo4.findByTelefonoSolicitante", query = "SELECT a FROM AuAnexo4 a WHERE a.telefonoSolicitante = :telefonoSolicitante"),
    @NamedQuery(name = "AuAnexo4.findByCargoSolicitante", query = "SELECT a FROM AuAnexo4 a WHERE a.cargoSolicitante = :cargoSolicitante"),
    @NamedQuery(name = "AuAnexo4.findByCelularSolicitante", query = "SELECT a FROM AuAnexo4 a WHERE a.celularSolicitante = :celularSolicitante"),
    @NamedQuery(name = "AuAnexo4.findBySemanasAfiliado", query = "SELECT a FROM AuAnexo4 a WHERE a.semanasAfiliado = :semanasAfiliado"),
    @NamedQuery(name = "AuAnexo4.findByRegimen", query = "SELECT a FROM AuAnexo4 a WHERE a.regimen = :regimen"),
    @NamedQuery(name = "AuAnexo4.findByCama", query = "SELECT a FROM AuAnexo4 a WHERE a.cama = :cama"),
    @NamedQuery(name = "AuAnexo4.findByUsuarioAutoriza", query = "SELECT a FROM AuAnexo4 a WHERE a.usuarioAutoriza = :usuarioAutoriza"),
    @NamedQuery(name = "AuAnexo4.findByOrdenPaga", query = "SELECT a FROM AuAnexo4 a WHERE a.ordenPaga = :ordenPaga"),
    @NamedQuery(name = "AuAnexo4.findByNotaAuditor", query = "SELECT a FROM AuAnexo4 a WHERE a.notaAuditor = :notaAuditor"),
    @NamedQuery(name = "AuAnexo4.findByFechaProcesoNota", query = "SELECT a FROM AuAnexo4 a WHERE a.fechaProcesoNota = :fechaProcesoNota"),
    @NamedQuery(name = "AuAnexo4.findByCostoServicio", query = "SELECT a FROM AuAnexo4 a WHERE a.costoServicio = :costoServicio")})
public class AuAnexo4 implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_anexo4")
    private Integer idAnexo4;
    @Size(max = 25)
    @Column(name = "numero_de_solicitud")
    private String numeroDeSolicitud;
    @Size(max = 20)
    @Column(name = "autorizacion")
    private String autorizacion;
    @Size(max = 20)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Size(max = 13)
    @Column(name = "cod_habilitacion_sede")
    private String codHabilitacionSede;
    @Column(name = "fecha_y_hora_solicitud")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaYHoraSolicitud;
    @Size(max = 35)
    @Column(name = "estado_solicitud")
    private String estadoSolicitud;
    @Column(name = "fecha_autorizacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAutorizacion;
    @Size(max = 30)
    @Column(name = "tipo_autorizacion")
    private String tipoAutorizacion;
    @Size(max = 10)
    @Column(name = "cod_eps")
    private String codEps;
    @Size(max = 50)
    @Column(name = "nombre_eps")
    private String nombreEps;
    @Size(max = 30)
    @Column(name = "primer_ape")
    private String primerApe;
    @Size(max = 30)
    @Column(name = "segundo_ape")
    private String segundoApe;
    @Size(max = 30)
    @Column(name = "primer_nom")
    private String primerNom;
    @Size(max = 30)
    @Column(name = "segundo_nom")
    private String segundoNom;
    @Size(max = 3)
    @Column(name = "cod_tipo_documento")
    private String codTipoDocumento;
    @Size(max = 20)
    @Column(name = "doc_afiliado")
    private String docAfiliado;
    @Column(name = "fecha_nac_afil")
    @Temporal(TemporalType.DATE)
    private Date fechaNacAfil;
    @Size(max = 1)
    @Column(name = "cod_genero")
    private String codGenero;
    @Size(max = 50)
    @Column(name = "direccionafiliado")
    private String direccionafiliado;
    @Size(max = 30)
    @Column(name = "nom_depar_afil")
    private String nomDeparAfil;
    @Size(max = 30)
    @Column(name = "nom_ciudad_afil")
    private String nomCiudadAfil;
    @Size(max = 30)
    @Column(name = "telres_afil")
    private String telresAfil;
    @Size(max = 50)
    @Column(name = "email_afil")
    private String emailAfil;
    @Size(max = 50)
    @Column(name = "ubicacion_de_paciente")
    private String ubicacionDePaciente;
    @Size(max = 30)
    @Column(name = "guia")
    private String guia;
    @Column(name = "cantidad_aut")
    private Integer cantidadAut;
    @Size(max = 18)
    @Column(name = "cod_servicio")
    private String codServicio;
    @Size(max = 100)
    @Column(name = "cod_grupo")
    private String codGrupo;
    @Size(max = 8000)
    @Column(name = "observaciones")
    private String observaciones;
    @Size(max = 254)
    @Column(name = "descr_servicio")
    private String descrServicio;
    @Size(max = 10)
    @Column(name = "cod_diagnostico")
    private String codDiagnostico;
    @Size(max = 254)
    @Column(name = "descr_diagnostico")
    private String descrDiagnostico;
    @Size(max = 3)
    @Column(name = "cod_especialidad")
    private String codEspecialidad;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "valor_copago")
    private Double valorCopago;
    @Column(name = "valor_cuota_moderadora")
    private Double valorCuotaModeradora;
    @Size(max = 150)
    @Column(name = "nombre_solicitante")
    private String nombreSolicitante;
    @Size(max = 20)
    @Column(name = "telefono_solicitante")
    private String telefonoSolicitante;
    @Size(max = 150)
    @Column(name = "cargo_solicitante")
    private String cargoSolicitante;
    @Size(max = 10)
    @Column(name = "celular_solicitante")
    private String celularSolicitante;
    @Column(name = "semanas_afiliado")
    private Integer semanasAfiliado;
    @Size(max = 40)
    @Column(name = "regimen")
    private String regimen;
    @Size(max = 10)
    @Column(name = "cama")
    private String cama;
    @Size(max = 40)
    @Column(name = "usuario_autoriza")
    private String usuarioAutoriza;
    @Size(max = 2)
    @Column(name = "orden_paga")
    private String ordenPaga;
    @Size(max = 1024)
    @Column(name = "nota_auditor")
    private String notaAuditor;
    @Column(name = "fecha_proceso_nota")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaProcesoNota;
    @Column(name = "costo_servicio")
    private Long costoServicio;
    @OneToMany(mappedBy = "idAnexo4", fetch = FetchType.LAZY)
    private List<AuAnexo4LogAutorizaciones> auAnexo4LogAutorizacionesList;
    @OneToMany(mappedBy = "idAnexo4", fetch = FetchType.LAZY)
    private List<CtCtcMedicamentos> ctCtcMedicamentosList;
    @OneToMany(mappedBy = "idAutorizacion", fetch = FetchType.LAZY)
    private List<CmCuentasMedicasDetalles> cmCuentasMedicasDetallesList;
    @OneToMany(mappedBy = "idAnexo4", fetch = FetchType.LAZY)
    private List<CrContactos> crContactosList;
    @OneToMany(mappedBy = "idAnexo4", fetch = FetchType.LAZY)
    private List<AuAnexo4LogAnulaciones> auAnexo4LogAnulacionesList;
    @JoinColumn(name = "id_especialidad", referencedColumnName = "id_especialidad")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaEspecialidades idEspecialidad;
    @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaServicios idServicio;
    @JoinColumn(name = "id_anexo3", referencedColumnName = "id_anexo3")
    @ManyToOne(fetch = FetchType.LAZY)
    private AuAnexo3 idAnexo3;
    @JoinColumn(name = "id_diagnostico", referencedColumnName = "id_diagnostico")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaDiagnosticos idDiagnostico;
    @JoinColumn(name = "id_municipio", referencedColumnName = "id_municipio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaMunicipios idMunicipio;
    @JoinColumn(name = "id_afiliado", referencedColumnName = "id_afiliado")
    @ManyToOne(fetch = FetchType.LAZY)
    private AfAfiliados idAfiliado;
    @JoinColumn(name = "id_ips_sede", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSede;
    @OneToMany(mappedBy = "idAnexo4", fetch = FetchType.LAZY)
    private List<AuAnexo4Anexos> auAnexo4AnexosList;
    @OneToMany(mappedBy = "idAnexo4", fetch = FetchType.LAZY)
    private List<CtCtcProcedimientos> ctCtcProcedimientosList;

    public AuAnexo4() {
    }

    public AuAnexo4(Integer idAnexo4) {
        this.idAnexo4 = idAnexo4;
    }

    public Integer getIdAnexo4() {
        return idAnexo4;
    }

    public void setIdAnexo4(Integer idAnexo4) {
        this.idAnexo4 = idAnexo4;
    }

    public String getNumeroDeSolicitud() {
        return numeroDeSolicitud;
    }

    public void setNumeroDeSolicitud(String numeroDeSolicitud) {
        this.numeroDeSolicitud = numeroDeSolicitud;
    }

    public String getAutorizacion() {
        return autorizacion;
    }

    public void setAutorizacion(String autorizacion) {
        this.autorizacion = autorizacion;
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

    public Date getFechaYHoraSolicitud() {
        return fechaYHoraSolicitud;
    }

    public void setFechaYHoraSolicitud(Date fechaYHoraSolicitud) {
        this.fechaYHoraSolicitud = fechaYHoraSolicitud;
    }

    public String getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public void setEstadoSolicitud(String estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }

    public Date getFechaAutorizacion() {
        return fechaAutorizacion;
    }

    public void setFechaAutorizacion(Date fechaAutorizacion) {
        this.fechaAutorizacion = fechaAutorizacion;
    }

    public String getTipoAutorizacion() {
        return tipoAutorizacion;
    }

    public void setTipoAutorizacion(String tipoAutorizacion) {
        this.tipoAutorizacion = tipoAutorizacion;
    }

    public String getCodEps() {
        return codEps;
    }

    public void setCodEps(String codEps) {
        this.codEps = codEps;
    }

    public String getNombreEps() {
        return nombreEps;
    }

    public void setNombreEps(String nombreEps) {
        this.nombreEps = nombreEps;
    }

    public String getPrimerApe() {
        return primerApe;
    }

    public void setPrimerApe(String primerApe) {
        this.primerApe = primerApe;
    }

    public String getSegundoApe() {
        return segundoApe;
    }

    public void setSegundoApe(String segundoApe) {
        this.segundoApe = segundoApe;
    }

    public String getPrimerNom() {
        return primerNom;
    }

    public void setPrimerNom(String primerNom) {
        this.primerNom = primerNom;
    }

    public String getSegundoNom() {
        return segundoNom;
    }

    public void setSegundoNom(String segundoNom) {
        this.segundoNom = segundoNom;
    }

    public String getCodTipoDocumento() {
        return codTipoDocumento;
    }

    public void setCodTipoDocumento(String codTipoDocumento) {
        this.codTipoDocumento = codTipoDocumento;
    }

    public String getDocAfiliado() {
        return docAfiliado;
    }

    public void setDocAfiliado(String docAfiliado) {
        this.docAfiliado = docAfiliado;
    }

    public Date getFechaNacAfil() {
        return fechaNacAfil;
    }

    public void setFechaNacAfil(Date fechaNacAfil) {
        this.fechaNacAfil = fechaNacAfil;
    }

    public String getCodGenero() {
        return codGenero;
    }

    public void setCodGenero(String codGenero) {
        this.codGenero = codGenero;
    }

    public String getDireccionafiliado() {
        return direccionafiliado;
    }

    public void setDireccionafiliado(String direccionafiliado) {
        this.direccionafiliado = direccionafiliado;
    }

    public String getNomDeparAfil() {
        return nomDeparAfil;
    }

    public void setNomDeparAfil(String nomDeparAfil) {
        this.nomDeparAfil = nomDeparAfil;
    }

    public String getNomCiudadAfil() {
        return nomCiudadAfil;
    }

    public void setNomCiudadAfil(String nomCiudadAfil) {
        this.nomCiudadAfil = nomCiudadAfil;
    }

    public String getTelresAfil() {
        return telresAfil;
    }

    public void setTelresAfil(String telresAfil) {
        this.telresAfil = telresAfil;
    }

    public String getEmailAfil() {
        return emailAfil;
    }

    public void setEmailAfil(String emailAfil) {
        this.emailAfil = emailAfil;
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

    public Integer getCantidadAut() {
        return cantidadAut;
    }

    public void setCantidadAut(Integer cantidadAut) {
        this.cantidadAut = cantidadAut;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getCodGrupo() {
        return codGrupo;
    }

    public void setCodGrupo(String codGrupo) {
        this.codGrupo = codGrupo;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getDescrServicio() {
        return descrServicio;
    }

    public void setDescrServicio(String descrServicio) {
        this.descrServicio = descrServicio;
    }

    public String getCodDiagnostico() {
        return codDiagnostico;
    }

    public void setCodDiagnostico(String codDiagnostico) {
        this.codDiagnostico = codDiagnostico;
    }

    public String getDescrDiagnostico() {
        return descrDiagnostico;
    }

    public void setDescrDiagnostico(String descrDiagnostico) {
        this.descrDiagnostico = descrDiagnostico;
    }

    public String getCodEspecialidad() {
        return codEspecialidad;
    }

    public void setCodEspecialidad(String codEspecialidad) {
        this.codEspecialidad = codEspecialidad;
    }

    public Double getValorCopago() {
        return valorCopago;
    }

    public void setValorCopago(Double valorCopago) {
        this.valorCopago = valorCopago;
    }

    public Double getValorCuotaModeradora() {
        return valorCuotaModeradora;
    }

    public void setValorCuotaModeradora(Double valorCuotaModeradora) {
        this.valorCuotaModeradora = valorCuotaModeradora;
    }

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public String getTelefonoSolicitante() {
        return telefonoSolicitante;
    }

    public void setTelefonoSolicitante(String telefonoSolicitante) {
        this.telefonoSolicitante = telefonoSolicitante;
    }

    public String getCargoSolicitante() {
        return cargoSolicitante;
    }

    public void setCargoSolicitante(String cargoSolicitante) {
        this.cargoSolicitante = cargoSolicitante;
    }

    public String getCelularSolicitante() {
        return celularSolicitante;
    }

    public void setCelularSolicitante(String celularSolicitante) {
        this.celularSolicitante = celularSolicitante;
    }

    public Integer getSemanasAfiliado() {
        return semanasAfiliado;
    }

    public void setSemanasAfiliado(Integer semanasAfiliado) {
        this.semanasAfiliado = semanasAfiliado;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public String getCama() {
        return cama;
    }

    public void setCama(String cama) {
        this.cama = cama;
    }

    public String getUsuarioAutoriza() {
        return usuarioAutoriza;
    }

    public void setUsuarioAutoriza(String usuarioAutoriza) {
        this.usuarioAutoriza = usuarioAutoriza;
    }

    public String getOrdenPaga() {
        return ordenPaga;
    }

    public void setOrdenPaga(String ordenPaga) {
        this.ordenPaga = ordenPaga;
    }

    public String getNotaAuditor() {
        return notaAuditor;
    }

    public void setNotaAuditor(String notaAuditor) {
        this.notaAuditor = notaAuditor;
    }

    public Date getFechaProcesoNota() {
        return fechaProcesoNota;
    }

    public void setFechaProcesoNota(Date fechaProcesoNota) {
        this.fechaProcesoNota = fechaProcesoNota;
    }

    public Long getCostoServicio() {
        return costoServicio;
    }

    public void setCostoServicio(Long costoServicio) {
        this.costoServicio = costoServicio;
    }

    @XmlTransient
    public List<AuAnexo4LogAutorizaciones> getAuAnexo4LogAutorizacionesList() {
        return auAnexo4LogAutorizacionesList;
    }

    public void setAuAnexo4LogAutorizacionesList(List<AuAnexo4LogAutorizaciones> auAnexo4LogAutorizacionesList) {
        this.auAnexo4LogAutorizacionesList = auAnexo4LogAutorizacionesList;
    }

    @XmlTransient
    public List<CtCtcMedicamentos> getCtCtcMedicamentosList() {
        return ctCtcMedicamentosList;
    }

    public void setCtCtcMedicamentosList(List<CtCtcMedicamentos> ctCtcMedicamentosList) {
        this.ctCtcMedicamentosList = ctCtcMedicamentosList;
    }

    @XmlTransient
    public List<CmCuentasMedicasDetalles> getCmCuentasMedicasDetallesList() {
        return cmCuentasMedicasDetallesList;
    }

    public void setCmCuentasMedicasDetallesList(List<CmCuentasMedicasDetalles> cmCuentasMedicasDetallesList) {
        this.cmCuentasMedicasDetallesList = cmCuentasMedicasDetallesList;
    }

    @XmlTransient
    public List<CrContactos> getCrContactosList() {
        return crContactosList;
    }

    public void setCrContactosList(List<CrContactos> crContactosList) {
        this.crContactosList = crContactosList;
    }

    @XmlTransient
    public List<AuAnexo4LogAnulaciones> getAuAnexo4LogAnulacionesList() {
        return auAnexo4LogAnulacionesList;
    }

    public void setAuAnexo4LogAnulacionesList(List<AuAnexo4LogAnulaciones> auAnexo4LogAnulacionesList) {
        this.auAnexo4LogAnulacionesList = auAnexo4LogAnulacionesList;
    }

    public MaEspecialidades getIdEspecialidad() {
        return idEspecialidad;
    }

    public void setIdEspecialidad(MaEspecialidades idEspecialidad) {
        this.idEspecialidad = idEspecialidad;
    }

    public MaServicios getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(MaServicios idServicio) {
        this.idServicio = idServicio;
    }

    public AuAnexo3 getIdAnexo3() {
        return idAnexo3;
    }

    public void setIdAnexo3(AuAnexo3 idAnexo3) {
        this.idAnexo3 = idAnexo3;
    }

    public MaDiagnosticos getIdDiagnostico() {
        return idDiagnostico;
    }

    public void setIdDiagnostico(MaDiagnosticos idDiagnostico) {
        this.idDiagnostico = idDiagnostico;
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

    public CoIpsSedes getIdIpsSede() {
        return idIpsSede;
    }

    public void setIdIpsSede(CoIpsSedes idIpsSede) {
        this.idIpsSede = idIpsSede;
    }

    @XmlTransient
    public List<AuAnexo4Anexos> getAuAnexo4AnexosList() {
        return auAnexo4AnexosList;
    }

    public void setAuAnexo4AnexosList(List<AuAnexo4Anexos> auAnexo4AnexosList) {
        this.auAnexo4AnexosList = auAnexo4AnexosList;
    }

    @XmlTransient
    public List<CtCtcProcedimientos> getCtCtcProcedimientosList() {
        return ctCtcProcedimientosList;
    }

    public void setCtCtcProcedimientosList(List<CtCtcProcedimientos> ctCtcProcedimientosList) {
        this.ctCtcProcedimientosList = ctCtcProcedimientosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAnexo4 != null ? idAnexo4.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AuAnexo4)) {
            return false;
        }
        AuAnexo4 other = (AuAnexo4) object;
        if ((this.idAnexo4 == null && other.idAnexo4 != null) || (this.idAnexo4 != null && !this.idAnexo4.equals(other.idAnexo4))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AuAnexo4[ idAnexo4=" + idAnexo4 + " ]";
    }
    
}
