/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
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
@Table(name = "aseg_afiliados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AsegAfiliados.findAll", query = "SELECT a FROM AsegAfiliados a"),
    @NamedQuery(name = "AsegAfiliados.findById", query = "SELECT a FROM AsegAfiliados a WHERE a.id = :id"),
    @NamedQuery(name = "AsegAfiliados.findByIdAfiliado", query = "SELECT a FROM AsegAfiliados a WHERE a.idAfiliado = :idAfiliado"),
    @NamedQuery(name = "AsegAfiliados.findBySerialBdua", query = "SELECT a FROM AsegAfiliados a WHERE a.serialBdua = :serialBdua"),
    @NamedQuery(name = "AsegAfiliados.findByRegistroBdua", query = "SELECT a FROM AsegAfiliados a WHERE a.registroBdua = :registroBdua"),
    @NamedQuery(name = "AsegAfiliados.findByPrimerNombre", query = "SELECT a FROM AsegAfiliados a WHERE a.primerNombre = :primerNombre"),
    @NamedQuery(name = "AsegAfiliados.findBySegundoNombre", query = "SELECT a FROM AsegAfiliados a WHERE a.segundoNombre = :segundoNombre"),
    @NamedQuery(name = "AsegAfiliados.findByPrimerApellido", query = "SELECT a FROM AsegAfiliados a WHERE a.primerApellido = :primerApellido"),
    @NamedQuery(name = "AsegAfiliados.findBySegundoApellido", query = "SELECT a FROM AsegAfiliados a WHERE a.segundoApellido = :segundoApellido"),
    @NamedQuery(name = "AsegAfiliados.findByFechaNacimiento", query = "SELECT a FROM AsegAfiliados a WHERE a.fechaNacimiento = :fechaNacimiento"),
    @NamedQuery(name = "AsegAfiliados.findByGenero", query = "SELECT a FROM AsegAfiliados a WHERE a.genero = :genero"),
    @NamedQuery(name = "AsegAfiliados.findByFechaExpedicionCedula", query = "SELECT a FROM AsegAfiliados a WHERE a.fechaExpedicionCedula = :fechaExpedicionCedula"),
    @NamedQuery(name = "AsegAfiliados.findByMaeTipoDocumentoId", query = "SELECT a FROM AsegAfiliados a WHERE a.maeTipoDocumentoId = :maeTipoDocumentoId"),
    @NamedQuery(name = "AsegAfiliados.findByNumeroDocumento", query = "SELECT a FROM AsegAfiliados a WHERE a.numeroDocumento = :numeroDocumento"),
    @NamedQuery(name = "AsegAfiliados.findByMaeTipoDocumentoCfId", query = "SELECT a FROM AsegAfiliados a WHERE a.maeTipoDocumentoCfId = :maeTipoDocumentoCfId"),
    @NamedQuery(name = "AsegAfiliados.findByNumeroDocumentoCf", query = "SELECT a FROM AsegAfiliados a WHERE a.numeroDocumentoCf = :numeroDocumentoCf"),
    @NamedQuery(name = "AsegAfiliados.findByFechaAfiliacionSgsss", query = "SELECT a FROM AsegAfiliados a WHERE a.fechaAfiliacionSgsss = :fechaAfiliacionSgsss"),
    @NamedQuery(name = "AsegAfiliados.findByFechaAfiliacionEps", query = "SELECT a FROM AsegAfiliados a WHERE a.fechaAfiliacionEps = :fechaAfiliacionEps"),
    @NamedQuery(name = "AsegAfiliados.findByAfiliacionLegalizada", query = "SELECT a FROM AsegAfiliados a WHERE a.afiliacionLegalizada = :afiliacionLegalizada"),
    @NamedQuery(name = "AsegAfiliados.findByFechaEgresoEps", query = "SELECT a FROM AsegAfiliados a WHERE a.fechaEgresoEps = :fechaEgresoEps"),
    @NamedQuery(name = "AsegAfiliados.findByFechaCambioEstadoEps", query = "SELECT a FROM AsegAfiliados a WHERE a.fechaCambioEstadoEps = :fechaCambioEstadoEps"),
    @NamedQuery(name = "AsegAfiliados.findByTipoBeneficiario", query = "SELECT a FROM AsegAfiliados a WHERE a.tipoBeneficiario = :tipoBeneficiario"),
    @NamedQuery(name = "AsegAfiliados.findByMaeEstadoAfiliacionId", query = "SELECT a FROM AsegAfiliados a WHERE a.maeEstadoAfiliacionId = :maeEstadoAfiliacionId"),
    @NamedQuery(name = "AsegAfiliados.findByMaeOrigenAfiliadoId", query = "SELECT a FROM AsegAfiliados a WHERE a.maeOrigenAfiliadoId = :maeOrigenAfiliadoId"),
    @NamedQuery(name = "AsegAfiliados.findByParentescoCotizante", query = "SELECT a FROM AsegAfiliados a WHERE a.parentescoCotizante = :parentescoCotizante"),
    @NamedQuery(name = "AsegAfiliados.findByAutorizaEnvioSms", query = "SELECT a FROM AsegAfiliados a WHERE a.autorizaEnvioSms = :autorizaEnvioSms"),
    @NamedQuery(name = "AsegAfiliados.findByAutorizaEnvioEmail", query = "SELECT a FROM AsegAfiliados a WHERE a.autorizaEnvioEmail = :autorizaEnvioEmail"),
    @NamedQuery(name = "AsegAfiliados.findByTelefonoFijo", query = "SELECT a FROM AsegAfiliados a WHERE a.telefonoFijo = :telefonoFijo"),
    @NamedQuery(name = "AsegAfiliados.findByTelefonoMovil", query = "SELECT a FROM AsegAfiliados a WHERE a.telefonoMovil = :telefonoMovil"),
    @NamedQuery(name = "AsegAfiliados.findByEmail", query = "SELECT a FROM AsegAfiliados a WHERE a.email = :email"),
    @NamedQuery(name = "AsegAfiliados.findByZona", query = "SELECT a FROM AsegAfiliados a WHERE a.zona = :zona"),
    @NamedQuery(name = "AsegAfiliados.findByDireccionResidencia", query = "SELECT a FROM AsegAfiliados a WHERE a.direccionResidencia = :direccionResidencia"),
    @NamedQuery(name = "AsegAfiliados.findByBarrio", query = "SELECT a FROM AsegAfiliados a WHERE a.barrio = :barrio"),
    @NamedQuery(name = "AsegAfiliados.findByRegimen", query = "SELECT a FROM AsegAfiliados a WHERE a.regimen = :regimen"),
    @NamedQuery(name = "AsegAfiliados.findByNivelSisben", query = "SELECT a FROM AsegAfiliados a WHERE a.nivelSisben = :nivelSisben"),
    @NamedQuery(name = "AsegAfiliados.findByPuntajeSisben", query = "SELECT a FROM AsegAfiliados a WHERE a.puntajeSisben = :puntajeSisben"),
    @NamedQuery(name = "AsegAfiliados.findByFichaSisben", query = "SELECT a FROM AsegAfiliados a WHERE a.fichaSisben = :fichaSisben"),
    @NamedQuery(name = "AsegAfiliados.findByFechaSisben", query = "SELECT a FROM AsegAfiliados a WHERE a.fechaSisben = :fechaSisben"),
    @NamedQuery(name = "AsegAfiliados.findByCategoriaIbc", query = "SELECT a FROM AsegAfiliados a WHERE a.categoriaIbc = :categoriaIbc"),
    @NamedQuery(name = "AsegAfiliados.findByTienePortabilidad", query = "SELECT a FROM AsegAfiliados a WHERE a.tienePortabilidad = :tienePortabilidad"),
    @NamedQuery(name = "AsegAfiliados.findByFechaPortabilidad", query = "SELECT a FROM AsegAfiliados a WHERE a.fechaPortabilidad = :fechaPortabilidad"),
    @NamedQuery(name = "AsegAfiliados.findByTipoCotizante", query = "SELECT a FROM AsegAfiliados a WHERE a.tipoCotizante = :tipoCotizante"),
    @NamedQuery(name = "AsegAfiliados.findByDiscapacidad", query = "SELECT a FROM AsegAfiliados a WHERE a.discapacidad = :discapacidad"),
    @NamedQuery(name = "AsegAfiliados.findByTipoDiscapacidad", query = "SELECT a FROM AsegAfiliados a WHERE a.tipoDiscapacidad = :tipoDiscapacidad"),
    @NamedQuery(name = "AsegAfiliados.findByCondicionDiscapacidad", query = "SELECT a FROM AsegAfiliados a WHERE a.condicionDiscapacidad = :condicionDiscapacidad"),
    @NamedQuery(name = "AsegAfiliados.findByFechaIniciodiscapacidad", query = "SELECT a FROM AsegAfiliados a WHERE a.fechaIniciodiscapacidad = :fechaIniciodiscapacidad"),
    @NamedQuery(name = "AsegAfiliados.findByFechaFinDiscapacidad", query = "SELECT a FROM AsegAfiliados a WHERE a.fechaFinDiscapacidad = :fechaFinDiscapacidad"),
    @NamedQuery(name = "AsegAfiliados.findByMaeGrupoPoblacionalId", query = "SELECT a FROM AsegAfiliados a WHERE a.maeGrupoPoblacionalId = :maeGrupoPoblacionalId"),
    @NamedQuery(name = "AsegAfiliados.findByVictima", query = "SELECT a FROM AsegAfiliados a WHERE a.victima = :victima"),
    @NamedQuery(name = "AsegAfiliados.findByEtnia", query = "SELECT a FROM AsegAfiliados a WHERE a.etnia = :etnia"),
    @NamedQuery(name = "AsegAfiliados.findByMaeCausaNovedadId", query = "SELECT a FROM AsegAfiliados a WHERE a.maeCausaNovedadId = :maeCausaNovedadId"),
    @NamedQuery(name = "AsegAfiliados.findByFechaReactivacion", query = "SELECT a FROM AsegAfiliados a WHERE a.fechaReactivacion = :fechaReactivacion"),
    @NamedQuery(name = "AsegAfiliados.findByEstadoCivil", query = "SELECT a FROM AsegAfiliados a WHERE a.estadoCivil = :estadoCivil"),
    @NamedQuery(name = "AsegAfiliados.findByFechaMovilidad", query = "SELECT a FROM AsegAfiliados a WHERE a.fechaMovilidad = :fechaMovilidad"),
    @NamedQuery(name = "AsegAfiliados.findByModeloLiquidacion", query = "SELECT a FROM AsegAfiliados a WHERE a.modeloLiquidacion = :modeloLiquidacion"),
    @NamedQuery(name = "AsegAfiliados.findByMaeTipoDocumentoAportanteId", query = "SELECT a FROM AsegAfiliados a WHERE a.maeTipoDocumentoAportanteId = :maeTipoDocumentoAportanteId"),
    @NamedQuery(name = "AsegAfiliados.findByNumeroDocumentoAportante", query = "SELECT a FROM AsegAfiliados a WHERE a.numeroDocumentoAportante = :numeroDocumentoAportante"),
    @NamedQuery(name = "AsegAfiliados.findByMaeActividadEconomicaId", query = "SELECT a FROM AsegAfiliados a WHERE a.maeActividadEconomicaId = :maeActividadEconomicaId"),
    @NamedQuery(name = "AsegAfiliados.findByMaeArlId", query = "SELECT a FROM AsegAfiliados a WHERE a.maeArlId = :maeArlId"),
    @NamedQuery(name = "AsegAfiliados.findByMaeAfpId", query = "SELECT a FROM AsegAfiliados a WHERE a.maeAfpId = :maeAfpId"),
    @NamedQuery(name = "AsegAfiliados.findByMaeCajaCompensacionId", query = "SELECT a FROM AsegAfiliados a WHERE a.maeCajaCompensacionId = :maeCajaCompensacionId"),
    @NamedQuery(name = "AsegAfiliados.findBySincronizado", query = "SELECT a FROM AsegAfiliados a WHERE a.sincronizado = :sincronizado"),
    @NamedQuery(name = "AsegAfiliados.findByObservacion", query = "SELECT a FROM AsegAfiliados a WHERE a.observacion = :observacion"),
    @NamedQuery(name = "AsegAfiliados.findByUsuarioCrea", query = "SELECT a FROM AsegAfiliados a WHERE a.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "AsegAfiliados.findByFechaHoraCrea", query = "SELECT a FROM AsegAfiliados a WHERE a.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "AsegAfiliados.findByTerminalCrea", query = "SELECT a FROM AsegAfiliados a WHERE a.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "AsegAfiliados.findByUsuarioModifica", query = "SELECT a FROM AsegAfiliados a WHERE a.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "AsegAfiliados.findByFechaHoraModifica", query = "SELECT a FROM AsegAfiliados a WHERE a.fechaHoraModifica = :fechaHoraModifica"),
    @NamedQuery(name = "AsegAfiliados.findByTerminalModifica", query = "SELECT a FROM AsegAfiliados a WHERE a.terminalModifica = :terminalModifica")})
public class AsegAfiliados implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "id_afiliado")
    private String idAfiliado;
    @Column(name = "serial_bdua")
    private BigInteger serialBdua;
    @Basic(optional = false)
    @NotNull
    @Column(name = "registro_bdua")
    private boolean registroBdua;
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
    @Size(min = 1, max = 64)
    @Column(name = "primer_apellido")
    private String primerApellido;
    @Size(max = 64)
    @Column(name = "segundo_apellido")
    private String segundoApellido;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_nacimiento")
    @Temporal(TemporalType.DATE)
    private Date fechaNacimiento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "genero")
    private String genero;
    @Column(name = "fecha_expedicion_cedula")
    @Temporal(TemporalType.DATE)
    private Date fechaExpedicionCedula;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_tipo_documento_id")
    private int maeTipoDocumentoId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "numero_documento")
    private String numeroDocumento;
    @Column(name = "mae_tipo_documento_cf_id")
    private Integer maeTipoDocumentoCfId;
    @Size(max = 32)
    @Column(name = "numero_documento_cf")
    private String numeroDocumentoCf;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_afiliacion_sgsss")
    @Temporal(TemporalType.DATE)
    private Date fechaAfiliacionSgsss;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_afiliacion_eps")
    @Temporal(TemporalType.DATE)
    private Date fechaAfiliacionEps;
    @Column(name = "afiliacion_legalizada")
    private Boolean afiliacionLegalizada;
    @Column(name = "fecha_egreso_eps")
    @Temporal(TemporalType.DATE)
    private Date fechaEgresoEps;
    @Column(name = "fecha_cambio_estado_eps")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCambioEstadoEps;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "tipo_beneficiario")
    private String tipoBeneficiario;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_estado_afiliacion_id")
    private int maeEstadoAfiliacionId;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_origen_afiliado_id")
    private int maeOrigenAfiliadoId;
    @Size(max = 16)
    @Column(name = "parentesco_cotizante")
    private String parentescoCotizante;
    @Column(name = "autoriza_envio_sms")
    private Boolean autorizaEnvioSms;
    @Column(name = "autoriza_envio_email")
    private Boolean autorizaEnvioEmail;
    @Size(max = 32)
    @Column(name = "telefono_fijo")
    private String telefonoFijo;
    @Size(max = 32)
    @Column(name = "telefono_movil")
    private String telefonoMovil;
    // @Pattern(regexp="[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?", message="Invalid email")//if the field contains email address consider using this annotation to enforce field validation
    @Size(max = 512)
    @Column(name = "email")
    private String email;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "zona")
    private String zona;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 512)
    @Column(name = "direccion_residencia")
    private String direccionResidencia;
    @Size(max = 64)
    @Column(name = "barrio")
    private String barrio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "regimen")
    private String regimen;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "nivel_sisben")
    private String nivelSisben;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "puntaje_sisben")
    private BigDecimal puntajeSisben;
    @Size(max = 32)
    @Column(name = "ficha_sisben")
    private String fichaSisben;
    @Column(name = "fecha_sisben")
    @Temporal(TemporalType.DATE)
    private Date fechaSisben;
    @Size(max = 16)
    @Column(name = "categoria_ibc")
    private String categoriaIbc;
    @Column(name = "tiene_portabilidad")
    private Boolean tienePortabilidad;
    @Column(name = "fecha_portabilidad")
    @Temporal(TemporalType.DATE)
    private Date fechaPortabilidad;
    @Size(max = 8)
    @Column(name = "tipo_cotizante")
    private String tipoCotizante;
    @Basic(optional = false)
    @NotNull
    @Column(name = "discapacidad")
    private boolean discapacidad;
    @Size(max = 16)
    @Column(name = "tipo_discapacidad")
    private String tipoDiscapacidad;
    @Size(max = 8)
    @Column(name = "condicion_discapacidad")
    private String condicionDiscapacidad;
    @Column(name = "fecha_Inicio_discapacidad")
    @Temporal(TemporalType.DATE)
    private Date fechaIniciodiscapacidad;
    @Column(name = "fecha_fin_discapacidad")
    @Temporal(TemporalType.DATE)
    private Date fechaFinDiscapacidad;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_grupo_poblacional_id")
    private int maeGrupoPoblacionalId;
    @Column(name = "victima")
    private Boolean victima;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 32)
    @Column(name = "etnia")
    private String etnia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_causa_novedad_id")
    private int maeCausaNovedadId;
    @Column(name = "fecha_reactivacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaReactivacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "estado_civil")
    private String estadoCivil;
    @Column(name = "fecha_movilidad")
    @Temporal(TemporalType.DATE)
    private Date fechaMovilidad;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "modelo_liquidacion")
    private String modeloLiquidacion;
    @Column(name = "mae_tipo_documento_aportante_id")
    private Integer maeTipoDocumentoAportanteId;
    @Size(max = 32)
    @Column(name = "numero_documento_aportante")
    private String numeroDocumentoAportante;
    @Column(name = "mae_actividad_economica_id")
    private Integer maeActividadEconomicaId;
    @Column(name = "mae_arl_id")
    private Integer maeArlId;
    @Column(name = "mae_afp_id")
    private Integer maeAfpId;
    @Column(name = "mae_caja_compensacion_id")
    private Integer maeCajaCompensacionId;
    @Column(name = "sincronizado")
    private Integer sincronizado;
    @Size(max = 1024)
    @Column(name = "observacion")
    private String observacion;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "historico_afiliado")
    private String historicoAfiliado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "terminal_crea")
    private String terminalCrea;
    @Size(max = 64)
    @Column(name = "usuario_modifica")
    private String usuarioModifica;
    @Column(name = "fecha_hora_modifica")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraModifica;
    @Size(max = 64)
    @Column(name = "terminal_modifica")
    private String terminalModifica;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "asegAfiliadosId", fetch = FetchType.LAZY)
    private List<AsegPortabilidades> asegPortabilidadesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "asegAfiliadosId", fetch = FetchType.LAZY)
    private List<PeAfiliadosProgramas> peAfiliadosProgramasList;
    @JoinColumn(name = "primaria_cnt_prestador_sedes_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private CntPrestadorSedes primariaCntPrestadorSedesId;
    @JoinColumn(name = "portabilidad_cnt_prestador_sedes_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CntPrestadorSedes portabilidadCntPrestadorSedesId;
    @JoinColumn(name = "nacimiento_ubicaciones_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private AsegUbicaciones nacimientoUbicacionesId;
    @JoinColumn(name = "afiliacion_ubicaciones_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private AsegUbicaciones afiliacionUbicacionesId;
    @JoinColumn(name = "residencia_ubicacion_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private AsegUbicaciones residenciaUbicacionId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "asegAfiliadosId", fetch = FetchType.LAZY)
    private List<PeTelefonos> peTelefonosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "asegAfiliadosId", fetch = FetchType.LAZY)
    private List<AsegTraslados> asegTrasladosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "asegAfiliadosId", fetch = FetchType.LAZY)
    private List<AsegReporteNovedades> asegReporteNovedadesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "asegAfiliadosId", fetch = FetchType.LAZY)
    private List<AsegRadicadoNovedades> asegRadicadoNovedadesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "asegAfiliadosId", fetch = FetchType.LAZY)
    private List<AsegTabulacionEncuestas> asegTabulacionEncuestasList;

    public AsegAfiliados() {
    }

    public AsegAfiliados(Integer id) {
        this.id = id;
    }

    public AsegAfiliados(Integer id, String idAfiliado, boolean registroBdua, String primerNombre, String primerApellido, Date fechaNacimiento, String genero, int maeTipoDocumentoId, String numeroDocumento, Date fechaAfiliacionSgsss, Date fechaAfiliacionEps, String tipoBeneficiario, int maeEstadoAfiliacionId, int maeOrigenAfiliadoId, String zona, String direccionResidencia, String regimen, String nivelSisben, boolean discapacidad, int maeGrupoPoblacionalId, String etnia, int maeCausaNovedadId, String estadoCivil, String modeloLiquidacion, String usuarioCrea, Date fechaHoraCrea, String terminalCrea) {
        this.id = id;
        this.idAfiliado = idAfiliado;
        this.registroBdua = registroBdua;
        this.primerNombre = primerNombre;
        this.primerApellido = primerApellido;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;
        this.maeTipoDocumentoId = maeTipoDocumentoId;
        this.numeroDocumento = numeroDocumento;
        this.fechaAfiliacionSgsss = fechaAfiliacionSgsss;
        this.fechaAfiliacionEps = fechaAfiliacionEps;
        this.tipoBeneficiario = tipoBeneficiario;
        this.maeEstadoAfiliacionId = maeEstadoAfiliacionId;
        this.maeOrigenAfiliadoId = maeOrigenAfiliadoId;
        this.zona = zona;
        this.direccionResidencia = direccionResidencia;
        this.regimen = regimen;
        this.nivelSisben = nivelSisben;
        this.discapacidad = discapacidad;
        this.maeGrupoPoblacionalId = maeGrupoPoblacionalId;
        this.etnia = etnia;
        this.maeCausaNovedadId = maeCausaNovedadId;
        this.estadoCivil = estadoCivil;
        this.modeloLiquidacion = modeloLiquidacion;
        this.usuarioCrea = usuarioCrea;
        this.fechaHoraCrea = fechaHoraCrea;
        this.terminalCrea = terminalCrea;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public boolean getRegistroBdua() {
        return registroBdua;
    }

    public void setRegistroBdua(boolean registroBdua) {
        this.registroBdua = registroBdua;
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

    public Date getFechaExpedicionCedula() {
        return fechaExpedicionCedula;
    }

    public void setFechaExpedicionCedula(Date fechaExpedicionCedula) {
        this.fechaExpedicionCedula = fechaExpedicionCedula;
    }

    public int getMaeTipoDocumentoId() {
        return maeTipoDocumentoId;
    }

    public void setMaeTipoDocumentoId(int maeTipoDocumentoId) {
        this.maeTipoDocumentoId = maeTipoDocumentoId;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public Integer getMaeTipoDocumentoCfId() {
        return maeTipoDocumentoCfId;
    }

    public void setMaeTipoDocumentoCfId(Integer maeTipoDocumentoCfId) {
        this.maeTipoDocumentoCfId = maeTipoDocumentoCfId;
    }

    public String getNumeroDocumentoCf() {
        return numeroDocumentoCf;
    }

    public void setNumeroDocumentoCf(String numeroDocumentoCf) {
        this.numeroDocumentoCf = numeroDocumentoCf;
    }

    public Date getFechaAfiliacionSgsss() {
        return fechaAfiliacionSgsss;
    }

    public void setFechaAfiliacionSgsss(Date fechaAfiliacionSgsss) {
        this.fechaAfiliacionSgsss = fechaAfiliacionSgsss;
    }

    public Date getFechaAfiliacionEps() {
        return fechaAfiliacionEps;
    }

    public void setFechaAfiliacionEps(Date fechaAfiliacionEps) {
        this.fechaAfiliacionEps = fechaAfiliacionEps;
    }

    public Boolean getAfiliacionLegalizada() {
        return afiliacionLegalizada;
    }

    public void setAfiliacionLegalizada(Boolean afiliacionLegalizada) {
        this.afiliacionLegalizada = afiliacionLegalizada;
    }

    public Date getFechaEgresoEps() {
        return fechaEgresoEps;
    }

    public void setFechaEgresoEps(Date fechaEgresoEps) {
        this.fechaEgresoEps = fechaEgresoEps;
    }

    public Date getFechaCambioEstadoEps() {
        return fechaCambioEstadoEps;
    }

    public void setFechaCambioEstadoEps(Date fechaCambioEstadoEps) {
        this.fechaCambioEstadoEps = fechaCambioEstadoEps;
    }

    public String getTipoBeneficiario() {
        return tipoBeneficiario;
    }

    public void setTipoBeneficiario(String tipoBeneficiario) {
        this.tipoBeneficiario = tipoBeneficiario;
    }

    public int getMaeEstadoAfiliacionId() {
        return maeEstadoAfiliacionId;
    }

    public void setMaeEstadoAfiliacionId(int maeEstadoAfiliacionId) {
        this.maeEstadoAfiliacionId = maeEstadoAfiliacionId;
    }

    public int getMaeOrigenAfiliadoId() {
        return maeOrigenAfiliadoId;
    }

    public void setMaeOrigenAfiliadoId(int maeOrigenAfiliadoId) {
        this.maeOrigenAfiliadoId = maeOrigenAfiliadoId;
    }

    public String getParentescoCotizante() {
        return parentescoCotizante;
    }

    public void setParentescoCotizante(String parentescoCotizante) {
        this.parentescoCotizante = parentescoCotizante;
    }

    public Boolean getAutorizaEnvioSms() {
        return autorizaEnvioSms;
    }

    public void setAutorizaEnvioSms(Boolean autorizaEnvioSms) {
        this.autorizaEnvioSms = autorizaEnvioSms;
    }

    public Boolean getAutorizaEnvioEmail() {
        return autorizaEnvioEmail;
    }

    public void setAutorizaEnvioEmail(Boolean autorizaEnvioEmail) {
        this.autorizaEnvioEmail = autorizaEnvioEmail;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public String getDireccionResidencia() {
        return direccionResidencia;
    }

    public void setDireccionResidencia(String direccionResidencia) {
        this.direccionResidencia = direccionResidencia;
    }

    public String getBarrio() {
        return barrio;
    }

    public void setBarrio(String barrio) {
        this.barrio = barrio;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public String getNivelSisben() {
        return nivelSisben;
    }

    public void setNivelSisben(String nivelSisben) {
        this.nivelSisben = nivelSisben;
    }

    public BigDecimal getPuntajeSisben() {
        return puntajeSisben;
    }

    public void setPuntajeSisben(BigDecimal puntajeSisben) {
        this.puntajeSisben = puntajeSisben;
    }

    public String getFichaSisben() {
        return fichaSisben;
    }

    public void setFichaSisben(String fichaSisben) {
        this.fichaSisben = fichaSisben;
    }

    public Date getFechaSisben() {
        return fechaSisben;
    }

    public void setFechaSisben(Date fechaSisben) {
        this.fechaSisben = fechaSisben;
    }

    public String getCategoriaIbc() {
        return categoriaIbc;
    }

    public void setCategoriaIbc(String categoriaIbc) {
        this.categoriaIbc = categoriaIbc;
    }

    public Boolean getTienePortabilidad() {
        return tienePortabilidad;
    }

    public void setTienePortabilidad(Boolean tienePortabilidad) {
        this.tienePortabilidad = tienePortabilidad;
    }

    public Date getFechaPortabilidad() {
        return fechaPortabilidad;
    }

    public void setFechaPortabilidad(Date fechaPortabilidad) {
        this.fechaPortabilidad = fechaPortabilidad;
    }

    public String getTipoCotizante() {
        return tipoCotizante;
    }

    public void setTipoCotizante(String tipoCotizante) {
        this.tipoCotizante = tipoCotizante;
    }

    public boolean getDiscapacidad() {
        return discapacidad;
    }

    public void setDiscapacidad(boolean discapacidad) {
        this.discapacidad = discapacidad;
    }

    public String getTipoDiscapacidad() {
        return tipoDiscapacidad;
    }

    public void setTipoDiscapacidad(String tipoDiscapacidad) {
        this.tipoDiscapacidad = tipoDiscapacidad;
    }

    public String getCondicionDiscapacidad() {
        return condicionDiscapacidad;
    }

    public void setCondicionDiscapacidad(String condicionDiscapacidad) {
        this.condicionDiscapacidad = condicionDiscapacidad;
    }

    public Date getFechaIniciodiscapacidad() {
        return fechaIniciodiscapacidad;
    }

    public void setFechaIniciodiscapacidad(Date fechaIniciodiscapacidad) {
        this.fechaIniciodiscapacidad = fechaIniciodiscapacidad;
    }

    public Date getFechaFinDiscapacidad() {
        return fechaFinDiscapacidad;
    }

    public void setFechaFinDiscapacidad(Date fechaFinDiscapacidad) {
        this.fechaFinDiscapacidad = fechaFinDiscapacidad;
    }

    public int getMaeGrupoPoblacionalId() {
        return maeGrupoPoblacionalId;
    }

    public void setMaeGrupoPoblacionalId(int maeGrupoPoblacionalId) {
        this.maeGrupoPoblacionalId = maeGrupoPoblacionalId;
    }

    public Boolean getVictima() {
        return victima;
    }

    public void setVictima(Boolean victima) {
        this.victima = victima;
    }

    public String getEtnia() {
        return etnia;
    }

    public void setEtnia(String etnia) {
        this.etnia = etnia;
    }

    public int getMaeCausaNovedadId() {
        return maeCausaNovedadId;
    }

    public void setMaeCausaNovedadId(int maeCausaNovedadId) {
        this.maeCausaNovedadId = maeCausaNovedadId;
    }

    public Date getFechaReactivacion() {
        return fechaReactivacion;
    }

    public void setFechaReactivacion(Date fechaReactivacion) {
        this.fechaReactivacion = fechaReactivacion;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public Date getFechaMovilidad() {
        return fechaMovilidad;
    }

    public void setFechaMovilidad(Date fechaMovilidad) {
        this.fechaMovilidad = fechaMovilidad;
    }

    public String getModeloLiquidacion() {
        return modeloLiquidacion;
    }

    public void setModeloLiquidacion(String modeloLiquidacion) {
        this.modeloLiquidacion = modeloLiquidacion;
    }

    public Integer getMaeTipoDocumentoAportanteId() {
        return maeTipoDocumentoAportanteId;
    }

    public void setMaeTipoDocumentoAportanteId(Integer maeTipoDocumentoAportanteId) {
        this.maeTipoDocumentoAportanteId = maeTipoDocumentoAportanteId;
    }

    public String getNumeroDocumentoAportante() {
        return numeroDocumentoAportante;
    }

    public void setNumeroDocumentoAportante(String numeroDocumentoAportante) {
        this.numeroDocumentoAportante = numeroDocumentoAportante;
    }

    public Integer getMaeActividadEconomicaId() {
        return maeActividadEconomicaId;
    }

    public void setMaeActividadEconomicaId(Integer maeActividadEconomicaId) {
        this.maeActividadEconomicaId = maeActividadEconomicaId;
    }

    public Integer getMaeArlId() {
        return maeArlId;
    }

    public void setMaeArlId(Integer maeArlId) {
        this.maeArlId = maeArlId;
    }

    public Integer getMaeAfpId() {
        return maeAfpId;
    }

    public void setMaeAfpId(Integer maeAfpId) {
        this.maeAfpId = maeAfpId;
    }

    public Integer getMaeCajaCompensacionId() {
        return maeCajaCompensacionId;
    }

    public void setMaeCajaCompensacionId(Integer maeCajaCompensacionId) {
        this.maeCajaCompensacionId = maeCajaCompensacionId;
    }

    public Integer getSincronizado() {
        return sincronizado;
    }

    public void setSincronizado(Integer sincronizado) {
        this.sincronizado = sincronizado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getHistoricoAfiliado() {
        return historicoAfiliado;
    }

    public void setHistoricoAfiliado(String historicoAfiliado) {
        this.historicoAfiliado = historicoAfiliado;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public String getTerminalCrea() {
        return terminalCrea;
    }

    public void setTerminalCrea(String terminalCrea) {
        this.terminalCrea = terminalCrea;
    }

    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    public Date getFechaHoraModifica() {
        return fechaHoraModifica;
    }

    public void setFechaHoraModifica(Date fechaHoraModifica) {
        this.fechaHoraModifica = fechaHoraModifica;
    }

    public String getTerminalModifica() {
        return terminalModifica;
    }

    public void setTerminalModifica(String terminalModifica) {
        this.terminalModifica = terminalModifica;
    }

    @XmlTransient
    public List<AsegPortabilidades> getAsegPortabilidadesList() {
        return asegPortabilidadesList;
    }

    public void setAsegPortabilidadesList(List<AsegPortabilidades> asegPortabilidadesList) {
        this.asegPortabilidadesList = asegPortabilidadesList;
    }

    @XmlTransient
    public List<PeAfiliadosProgramas> getPeAfiliadosProgramasList() {
        return peAfiliadosProgramasList;
    }

    public void setPeAfiliadosProgramasList(List<PeAfiliadosProgramas> peAfiliadosProgramasList) {
        this.peAfiliadosProgramasList = peAfiliadosProgramasList;
    }

    public CntPrestadorSedes getPrimariaCntPrestadorSedesId() {
        return primariaCntPrestadorSedesId;
    }

    public void setPrimariaCntPrestadorSedesId(CntPrestadorSedes primariaCntPrestadorSedesId) {
        this.primariaCntPrestadorSedesId = primariaCntPrestadorSedesId;
    }

    public CntPrestadorSedes getPortabilidadCntPrestadorSedesId() {
        return portabilidadCntPrestadorSedesId;
    }

    public void setPortabilidadCntPrestadorSedesId(CntPrestadorSedes portabilidadCntPrestadorSedesId) {
        this.portabilidadCntPrestadorSedesId = portabilidadCntPrestadorSedesId;
    }

    public AsegUbicaciones getNacimientoUbicacionesId() {
        return nacimientoUbicacionesId;
    }

    public void setNacimientoUbicacionesId(AsegUbicaciones nacimientoUbicacionesId) {
        this.nacimientoUbicacionesId = nacimientoUbicacionesId;
    }

    public AsegUbicaciones getAfiliacionUbicacionesId() {
        return afiliacionUbicacionesId;
    }

    public void setAfiliacionUbicacionesId(AsegUbicaciones afiliacionUbicacionesId) {
        this.afiliacionUbicacionesId = afiliacionUbicacionesId;
    }

    public AsegUbicaciones getResidenciaUbicacionId() {
        return residenciaUbicacionId;
    }

    public void setResidenciaUbicacionId(AsegUbicaciones residenciaUbicacionId) {
        this.residenciaUbicacionId = residenciaUbicacionId;
    }

    @XmlTransient
    public List<PeTelefonos> getPeTelefonosList() {
        return peTelefonosList;
    }

    public void setPeTelefonosList(List<PeTelefonos> peTelefonosList) {
        this.peTelefonosList = peTelefonosList;
    }

    @XmlTransient
    public List<AsegTraslados> getAsegTrasladosList() {
        return asegTrasladosList;
    }

    public void setAsegTrasladosList(List<AsegTraslados> asegTrasladosList) {
        this.asegTrasladosList = asegTrasladosList;
    }

    @XmlTransient
    public List<AsegReporteNovedades> getAsegReporteNovedadesList() {
        return asegReporteNovedadesList;
    }

    public void setAsegReporteNovedadesList(List<AsegReporteNovedades> asegReporteNovedadesList) {
        this.asegReporteNovedadesList = asegReporteNovedadesList;
    }

    @XmlTransient
    public List<AsegRadicadoNovedades> getAsegRadicadoNovedadesList() {
        return asegRadicadoNovedadesList;
    }

    public void setAsegRadicadoNovedadesList(List<AsegRadicadoNovedades> asegRadicadoNovedadesList) {
        this.asegRadicadoNovedadesList = asegRadicadoNovedadesList;
    }

    @XmlTransient
    public List<AsegTabulacionEncuestas> getAsegTabulacionEncuestasList() {
        return asegTabulacionEncuestasList;
    }

    public void setAsegTabulacionEncuestasList(List<AsegTabulacionEncuestas> asegTabulacionEncuestasList) {
        this.asegTabulacionEncuestasList = asegTabulacionEncuestasList;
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
        if (!(object instanceof AsegAfiliados)) {
            return false;
        }
        AsegAfiliados other = (AsegAfiliados) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados[ id=" + id + " ]";
    }
    
}
