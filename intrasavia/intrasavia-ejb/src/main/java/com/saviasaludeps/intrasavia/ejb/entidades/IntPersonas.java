/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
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
@Table(name = "int_personas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "IntPersonas.findAll", query = "SELECT i FROM IntPersonas i"),
    @NamedQuery(name = "IntPersonas.findById", query = "SELECT i FROM IntPersonas i WHERE i.id = :id"),
    @NamedQuery(name = "IntPersonas.findByUsuarioAsignado", query = "SELECT i FROM IntPersonas i WHERE i.usuarioAsignado = :usuarioAsignado"),
    @NamedQuery(name = "IntPersonas.findByMaeTipoId", query = "SELECT i FROM IntPersonas i WHERE i.maeTipoId = :maeTipoId"),
    @NamedQuery(name = "IntPersonas.findByMaeTipoCodigo", query = "SELECT i FROM IntPersonas i WHERE i.maeTipoCodigo = :maeTipoCodigo"),
    @NamedQuery(name = "IntPersonas.findByMaeTipoValor", query = "SELECT i FROM IntPersonas i WHERE i.maeTipoValor = :maeTipoValor"),
    @NamedQuery(name = "IntPersonas.findByMaeTipoDocumentoId", query = "SELECT i FROM IntPersonas i WHERE i.maeTipoDocumentoId = :maeTipoDocumentoId"),
    @NamedQuery(name = "IntPersonas.findByMaeTipoDocumentoCodigo", query = "SELECT i FROM IntPersonas i WHERE i.maeTipoDocumentoCodigo = :maeTipoDocumentoCodigo"),
    @NamedQuery(name = "IntPersonas.findByMaeTipoDocumentoValor", query = "SELECT i FROM IntPersonas i WHERE i.maeTipoDocumentoValor = :maeTipoDocumentoValor"),
    @NamedQuery(name = "IntPersonas.findByDocumento", query = "SELECT i FROM IntPersonas i WHERE i.documento = :documento"),
    @NamedQuery(name = "IntPersonas.findByNombres", query = "SELECT i FROM IntPersonas i WHERE i.nombres = :nombres"),
    @NamedQuery(name = "IntPersonas.findByApellidos", query = "SELECT i FROM IntPersonas i WHERE i.apellidos = :apellidos"),
    @NamedQuery(name = "IntPersonas.findByNombreCompleto", query = "SELECT i FROM IntPersonas i WHERE i.nombreCompleto = :nombreCompleto"),
    @NamedQuery(name = "IntPersonas.findByMaeEstadoId", query = "SELECT i FROM IntPersonas i WHERE i.maeEstadoId = :maeEstadoId"),
    @NamedQuery(name = "IntPersonas.findByMaeEstadoCodigo", query = "SELECT i FROM IntPersonas i WHERE i.maeEstadoCodigo = :maeEstadoCodigo"),
    @NamedQuery(name = "IntPersonas.findByMaeEstadoValor", query = "SELECT i FROM IntPersonas i WHERE i.maeEstadoValor = :maeEstadoValor"),
    @NamedQuery(name = "IntPersonas.findByMaeCargoId", query = "SELECT i FROM IntPersonas i WHERE i.maeCargoId = :maeCargoId"),
    @NamedQuery(name = "IntPersonas.findByMaeCargoCodigo", query = "SELECT i FROM IntPersonas i WHERE i.maeCargoCodigo = :maeCargoCodigo"),
    @NamedQuery(name = "IntPersonas.findByMaeCargoValor", query = "SELECT i FROM IntPersonas i WHERE i.maeCargoValor = :maeCargoValor"),
    @NamedQuery(name = "IntPersonas.findByMaeSedeId", query = "SELECT i FROM IntPersonas i WHERE i.maeSedeId = :maeSedeId"),
    @NamedQuery(name = "IntPersonas.findByMaeSedeCodigo", query = "SELECT i FROM IntPersonas i WHERE i.maeSedeCodigo = :maeSedeCodigo"),
    @NamedQuery(name = "IntPersonas.findByMaeSedeValor", query = "SELECT i FROM IntPersonas i WHERE i.maeSedeValor = :maeSedeValor"),
    @NamedQuery(name = "IntPersonas.findByCorreoElectronico", query = "SELECT i FROM IntPersonas i WHERE i.correoElectronico = :correoElectronico"),
    @NamedQuery(name = "IntPersonas.findByTelefono", query = "SELECT i FROM IntPersonas i WHERE i.telefono = :telefono"),
    @NamedQuery(name = "IntPersonas.findByCelular", query = "SELECT i FROM IntPersonas i WHERE i.celular = :celular"),
    @NamedQuery(name = "IntPersonas.findByFechaNacimiento", query = "SELECT i FROM IntPersonas i WHERE i.fechaNacimiento = :fechaNacimiento"),
    @NamedQuery(name = "IntPersonas.findByFechaIngreso", query = "SELECT i FROM IntPersonas i WHERE i.fechaIngreso = :fechaIngreso"),
    @NamedQuery(name = "IntPersonas.findByModProyectos", query = "SELECT i FROM IntPersonas i WHERE i.modProyectos = :modProyectos"),
    @NamedQuery(name = "IntPersonas.findByModSolicitudesDesarrollo", query = "SELECT i FROM IntPersonas i WHERE i.modSolicitudesDesarrollo = :modSolicitudesDesarrollo"),
    @NamedQuery(name = "IntPersonas.findByModContratos", query = "SELECT i FROM IntPersonas i WHERE i.modContratos = :modContratos"),
    @NamedQuery(name = "IntPersonas.findByModSistemas", query = "SELECT i FROM IntPersonas i WHERE i.modSistemas = :modSistemas"),
    @NamedQuery(name = "IntPersonas.findByModMesaServicio", query = "SELECT i FROM IntPersonas i WHERE i.modMesaServicio = :modMesaServicio"),
    @NamedQuery(name = "IntPersonas.findByUsuarioCrea", query = "SELECT i FROM IntPersonas i WHERE i.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "IntPersonas.findByTerminalCrea", query = "SELECT i FROM IntPersonas i WHERE i.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "IntPersonas.findByFechaHoraCrea", query = "SELECT i FROM IntPersonas i WHERE i.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "IntPersonas.findByUsuarioModifica", query = "SELECT i FROM IntPersonas i WHERE i.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "IntPersonas.findByTerminalModifica", query = "SELECT i FROM IntPersonas i WHERE i.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "IntPersonas.findByFechaHoraModifica", query = "SELECT i FROM IntPersonas i WHERE i.fechaHoraModifica = :fechaHoraModifica")})
public class IntPersonas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "usuario_asignado")
    private boolean usuarioAsignado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_tipo_id")
    private int maeTipoId;
    @Size(max = 16)
    @Column(name = "mae_tipo_codigo")
    private String maeTipoCodigo;
    @Size(max = 128)
    @Column(name = "mae_tipo_valor")
    private String maeTipoValor;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_tipo_documento_id")
    private int maeTipoDocumentoId;
    @Size(max = 16)
    @Column(name = "mae_tipo_documento_codigo")
    private String maeTipoDocumentoCodigo;
    @Size(max = 128)
    @Column(name = "mae_tipo_documento_valor")
    private String maeTipoDocumentoValor;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "documento")
    private String documento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "nombres")
    private String nombres;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "apellidos")
    private String apellidos;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 257)
    @Column(name = "nombre_completo")
    private String nombreCompleto;
    @Column(name = "mae_estado_id")
    private Integer maeEstadoId;
    @Size(max = 16)
    @Column(name = "mae_estado_codigo")
    private String maeEstadoCodigo;
    @Size(max = 128)
    @Column(name = "mae_estado_valor")
    private String maeEstadoValor;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_cargo_id")
    private int maeCargoId;
    @Size(max = 16)
    @Column(name = "mae_cargo_codigo")
    private String maeCargoCodigo;
    @Size(max = 128)
    @Column(name = "mae_cargo_valor")
    private String maeCargoValor;
    @Column(name = "mae_sede_id")
    private Integer maeSedeId;
    @Size(max = 16)
    @Column(name = "mae_sede_codigo")
    private String maeSedeCodigo;
    @Size(max = 128)
    @Column(name = "mae_sede_valor")
    private String maeSedeValor;
    @Size(max = 128)
    @Column(name = "correo_electronico")
    private String correoElectronico;
    @Size(max = 16)
    @Column(name = "telefono")
    private String telefono;
    @Size(max = 16)
    @Column(name = "celular")
    private String celular;
    @Column(name = "fecha_nacimiento")
    @Temporal(TemporalType.DATE)
    private Date fechaNacimiento;
    @Column(name = "fecha_ingreso")
    @Temporal(TemporalType.DATE)
    private Date fechaIngreso;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mod_proyectos")
    private boolean modProyectos;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mod_solicitudes_desarrollo")
    private boolean modSolicitudesDesarrollo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mod_contratos")
    private boolean modContratos;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mod_sistemas")
    private boolean modSistemas;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mod_mesa_servicio")
    private boolean modMesaServicio;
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
    @Size(max = 128)
    @Column(name = "usuario_modifica")
    private String usuarioModifica;
    @Size(max = 16)
    @Column(name = "terminal_modifica")
    private String terminalModifica;
    @Column(name = "fecha_hora_modifica")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraModifica;
    @OneToMany(mappedBy = "solicitaId", fetch = FetchType.LAZY)
    private List<FiOrdenes> fiOrdenesList;
    @OneToMany(mappedBy = "revisaId", fetch = FetchType.LAZY)
    private List<FiOrdenes> fiOrdenesList1;
    @OneToMany(mappedBy = "apruebaId", fetch = FetchType.LAZY)
    private List<FiOrdenes> fiOrdenesList2;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId", fetch = FetchType.LAZY)
    private List<GpProyectos> gpProyectosList;
    @OneToMany(mappedBy = "personasIdCrea", fetch = FetchType.LAZY)
    private List<GpProyectos> gpProyectosList1;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "intPersonasId", fetch = FetchType.LAZY)
    private List<PcContratos> pcContratosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId", fetch = FetchType.LAZY)
    private List<GpSolicitudHistoricos> gpSolicitudHistoricosList;
    @OneToMany(mappedBy = "personasId", fetch = FetchType.LAZY)
    private List<IntSistemas> intSistemasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId", fetch = FetchType.LAZY)
    private List<IntRecursos> intRecursosList;
    @OneToMany(mappedBy = "personasId", fetch = FetchType.LAZY)
    private List<IntSistemaModulos> intSistemaModulosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId", fetch = FetchType.LAZY)
    private List<DailyTareas> dailyTareasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId", fetch = FetchType.LAZY)
    private List<IntPersonaHistoricos> intPersonaHistoricosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId", fetch = FetchType.LAZY)
    private List<IntPersonaNovedades> intPersonaNovedadesList;
    @OneToMany(mappedBy = "personasId", fetch = FetchType.LAZY)
    private List<GpTareas> gpTareasList;
    @OneToMany(mappedBy = "personasIdCrea", fetch = FetchType.LAZY)
    private List<GpTareas> gpTareasList1;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId", fetch = FetchType.LAZY)
    private List<IntTareas> intTareasList;
    @JoinColumn(name = "areas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntAreas areasId;
    @JoinColumn(name = "empresas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GnEmpresas empresasId;
    @JoinColumn(name = "usuarios_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private GnUsuarios usuariosId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId", fetch = FetchType.LAZY)
    private List<GpActividades> gpActividadesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "asignadoPersonasId", fetch = FetchType.LAZY)
    private List<GpSolicitudes> gpSolicitudesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "solicitantePersonasId", fetch = FetchType.LAZY)
    private List<GpSolicitudes> gpSolicitudesList1;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "sistemaPersonasId", fetch = FetchType.LAZY)
    private List<GpSolicitudes> gpSolicitudesList2;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "directivoPersonasId", fetch = FetchType.LAZY)
    private List<GpSolicitudes> gpSolicitudesList3;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "intPersonasIdSolicita", fetch = FetchType.LAZY)
    private List<MsSolicitudes> msSolicitudesList;
    @OneToMany(mappedBy = "personasId", fetch = FetchType.LAZY)
    private List<IntAreas> intAreasList;
    @OneToMany(mappedBy = "personasId", fetch = FetchType.LAZY)
    private List<GpConfiguracion> gpConfiguracionList;

    public IntPersonas() {
    }

    public IntPersonas(Integer id) {
        this.id = id;
    }

    public IntPersonas(Integer id, boolean usuarioAsignado, int maeTipoId, int maeTipoDocumentoId, String documento, String nombres, String apellidos, String nombreCompleto, int maeCargoId, boolean modProyectos, boolean modSolicitudesDesarrollo, boolean modContratos, boolean modSistemas, boolean modMesaServicio, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.usuarioAsignado = usuarioAsignado;
        this.maeTipoId = maeTipoId;
        this.maeTipoDocumentoId = maeTipoDocumentoId;
        this.documento = documento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.nombreCompleto = nombreCompleto;
        this.maeCargoId = maeCargoId;
        this.modProyectos = modProyectos;
        this.modSolicitudesDesarrollo = modSolicitudesDesarrollo;
        this.modContratos = modContratos;
        this.modSistemas = modSistemas;
        this.modMesaServicio = modMesaServicio;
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

    public boolean getUsuarioAsignado() {
        return usuarioAsignado;
    }

    public void setUsuarioAsignado(boolean usuarioAsignado) {
        this.usuarioAsignado = usuarioAsignado;
    }

    public int getMaeTipoId() {
        return maeTipoId;
    }

    public void setMaeTipoId(int maeTipoId) {
        this.maeTipoId = maeTipoId;
    }

    public String getMaeTipoCodigo() {
        return maeTipoCodigo;
    }

    public void setMaeTipoCodigo(String maeTipoCodigo) {
        this.maeTipoCodigo = maeTipoCodigo;
    }

    public String getMaeTipoValor() {
        return maeTipoValor;
    }

    public void setMaeTipoValor(String maeTipoValor) {
        this.maeTipoValor = maeTipoValor;
    }

    public int getMaeTipoDocumentoId() {
        return maeTipoDocumentoId;
    }

    public void setMaeTipoDocumentoId(int maeTipoDocumentoId) {
        this.maeTipoDocumentoId = maeTipoDocumentoId;
    }

    public String getMaeTipoDocumentoCodigo() {
        return maeTipoDocumentoCodigo;
    }

    public void setMaeTipoDocumentoCodigo(String maeTipoDocumentoCodigo) {
        this.maeTipoDocumentoCodigo = maeTipoDocumentoCodigo;
    }

    public String getMaeTipoDocumentoValor() {
        return maeTipoDocumentoValor;
    }

    public void setMaeTipoDocumentoValor(String maeTipoDocumentoValor) {
        this.maeTipoDocumentoValor = maeTipoDocumentoValor;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public Integer getMaeEstadoId() {
        return maeEstadoId;
    }

    public void setMaeEstadoId(Integer maeEstadoId) {
        this.maeEstadoId = maeEstadoId;
    }

    public String getMaeEstadoCodigo() {
        return maeEstadoCodigo;
    }

    public void setMaeEstadoCodigo(String maeEstadoCodigo) {
        this.maeEstadoCodigo = maeEstadoCodigo;
    }

    public String getMaeEstadoValor() {
        return maeEstadoValor;
    }

    public void setMaeEstadoValor(String maeEstadoValor) {
        this.maeEstadoValor = maeEstadoValor;
    }

    public int getMaeCargoId() {
        return maeCargoId;
    }

    public void setMaeCargoId(int maeCargoId) {
        this.maeCargoId = maeCargoId;
    }

    public String getMaeCargoCodigo() {
        return maeCargoCodigo;
    }

    public void setMaeCargoCodigo(String maeCargoCodigo) {
        this.maeCargoCodigo = maeCargoCodigo;
    }

    public String getMaeCargoValor() {
        return maeCargoValor;
    }

    public void setMaeCargoValor(String maeCargoValor) {
        this.maeCargoValor = maeCargoValor;
    }

    public Integer getMaeSedeId() {
        return maeSedeId;
    }

    public void setMaeSedeId(Integer maeSedeId) {
        this.maeSedeId = maeSedeId;
    }

    public String getMaeSedeCodigo() {
        return maeSedeCodigo;
    }

    public void setMaeSedeCodigo(String maeSedeCodigo) {
        this.maeSedeCodigo = maeSedeCodigo;
    }

    public String getMaeSedeValor() {
        return maeSedeValor;
    }

    public void setMaeSedeValor(String maeSedeValor) {
        this.maeSedeValor = maeSedeValor;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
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

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public boolean getModProyectos() {
        return modProyectos;
    }

    public void setModProyectos(boolean modProyectos) {
        this.modProyectos = modProyectos;
    }

    public boolean getModSolicitudesDesarrollo() {
        return modSolicitudesDesarrollo;
    }

    public void setModSolicitudesDesarrollo(boolean modSolicitudesDesarrollo) {
        this.modSolicitudesDesarrollo = modSolicitudesDesarrollo;
    }

    public boolean getModContratos() {
        return modContratos;
    }

    public void setModContratos(boolean modContratos) {
        this.modContratos = modContratos;
    }

    public boolean getModSistemas() {
        return modSistemas;
    }

    public void setModSistemas(boolean modSistemas) {
        this.modSistemas = modSistemas;
    }

    public boolean getModMesaServicio() {
        return modMesaServicio;
    }

    public void setModMesaServicio(boolean modMesaServicio) {
        this.modMesaServicio = modMesaServicio;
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

    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    public String getTerminalModifica() {
        return terminalModifica;
    }

    public void setTerminalModifica(String terminalModifica) {
        this.terminalModifica = terminalModifica;
    }

    public Date getFechaHoraModifica() {
        return fechaHoraModifica;
    }

    public void setFechaHoraModifica(Date fechaHoraModifica) {
        this.fechaHoraModifica = fechaHoraModifica;
    }

    @XmlTransient
    public List<FiOrdenes> getFiOrdenesList() {
        return fiOrdenesList;
    }

    public void setFiOrdenesList(List<FiOrdenes> fiOrdenesList) {
        this.fiOrdenesList = fiOrdenesList;
    }

    @XmlTransient
    public List<FiOrdenes> getFiOrdenesList1() {
        return fiOrdenesList1;
    }

    public void setFiOrdenesList1(List<FiOrdenes> fiOrdenesList1) {
        this.fiOrdenesList1 = fiOrdenesList1;
    }

    @XmlTransient
    public List<FiOrdenes> getFiOrdenesList2() {
        return fiOrdenesList2;
    }

    public void setFiOrdenesList2(List<FiOrdenes> fiOrdenesList2) {
        this.fiOrdenesList2 = fiOrdenesList2;
    }

    @XmlTransient
    public List<GpProyectos> getGpProyectosList() {
        return gpProyectosList;
    }

    public void setGpProyectosList(List<GpProyectos> gpProyectosList) {
        this.gpProyectosList = gpProyectosList;
    }

    @XmlTransient
    public List<GpProyectos> getGpProyectosList1() {
        return gpProyectosList1;
    }

    public void setGpProyectosList1(List<GpProyectos> gpProyectosList1) {
        this.gpProyectosList1 = gpProyectosList1;
    }

    @XmlTransient
    public List<PcContratos> getPcContratosList() {
        return pcContratosList;
    }

    public void setPcContratosList(List<PcContratos> pcContratosList) {
        this.pcContratosList = pcContratosList;
    }

    @XmlTransient
    public List<GpSolicitudHistoricos> getGpSolicitudHistoricosList() {
        return gpSolicitudHistoricosList;
    }

    public void setGpSolicitudHistoricosList(List<GpSolicitudHistoricos> gpSolicitudHistoricosList) {
        this.gpSolicitudHistoricosList = gpSolicitudHistoricosList;
    }

    @XmlTransient
    public List<IntSistemas> getIntSistemasList() {
        return intSistemasList;
    }

    public void setIntSistemasList(List<IntSistemas> intSistemasList) {
        this.intSistemasList = intSistemasList;
    }

    @XmlTransient
    public List<IntRecursos> getIntRecursosList() {
        return intRecursosList;
    }

    public void setIntRecursosList(List<IntRecursos> intRecursosList) {
        this.intRecursosList = intRecursosList;
    }

    @XmlTransient
    public List<IntSistemaModulos> getIntSistemaModulosList() {
        return intSistemaModulosList;
    }

    public void setIntSistemaModulosList(List<IntSistemaModulos> intSistemaModulosList) {
        this.intSistemaModulosList = intSistemaModulosList;
    }

    @XmlTransient
    public List<DailyTareas> getDailyTareasList() {
        return dailyTareasList;
    }

    public void setDailyTareasList(List<DailyTareas> dailyTareasList) {
        this.dailyTareasList = dailyTareasList;
    }

    @XmlTransient
    public List<IntPersonaHistoricos> getIntPersonaHistoricosList() {
        return intPersonaHistoricosList;
    }

    public void setIntPersonaHistoricosList(List<IntPersonaHistoricos> intPersonaHistoricosList) {
        this.intPersonaHistoricosList = intPersonaHistoricosList;
    }

    @XmlTransient
    public List<IntPersonaNovedades> getIntPersonaNovedadesList() {
        return intPersonaNovedadesList;
    }

    public void setIntPersonaNovedadesList(List<IntPersonaNovedades> intPersonaNovedadesList) {
        this.intPersonaNovedadesList = intPersonaNovedadesList;
    }

    @XmlTransient
    public List<GpTareas> getGpTareasList() {
        return gpTareasList;
    }

    public void setGpTareasList(List<GpTareas> gpTareasList) {
        this.gpTareasList = gpTareasList;
    }

    @XmlTransient
    public List<GpTareas> getGpTareasList1() {
        return gpTareasList1;
    }

    public void setGpTareasList1(List<GpTareas> gpTareasList1) {
        this.gpTareasList1 = gpTareasList1;
    }

    @XmlTransient
    public List<IntTareas> getIntTareasList() {
        return intTareasList;
    }

    public void setIntTareasList(List<IntTareas> intTareasList) {
        this.intTareasList = intTareasList;
    }

    public IntAreas getAreasId() {
        return areasId;
    }

    public void setAreasId(IntAreas areasId) {
        this.areasId = areasId;
    }

    public GnEmpresas getEmpresasId() {
        return empresasId;
    }

    public void setEmpresasId(GnEmpresas empresasId) {
        this.empresasId = empresasId;
    }

    public GnUsuarios getUsuariosId() {
        return usuariosId;
    }

    public void setUsuariosId(GnUsuarios usuariosId) {
        this.usuariosId = usuariosId;
    }

    @XmlTransient
    public List<GpActividades> getGpActividadesList() {
        return gpActividadesList;
    }

    public void setGpActividadesList(List<GpActividades> gpActividadesList) {
        this.gpActividadesList = gpActividadesList;
    }

    @XmlTransient
    public List<GpSolicitudes> getGpSolicitudesList() {
        return gpSolicitudesList;
    }

    public void setGpSolicitudesList(List<GpSolicitudes> gpSolicitudesList) {
        this.gpSolicitudesList = gpSolicitudesList;
    }

    @XmlTransient
    public List<GpSolicitudes> getGpSolicitudesList1() {
        return gpSolicitudesList1;
    }

    public void setGpSolicitudesList1(List<GpSolicitudes> gpSolicitudesList1) {
        this.gpSolicitudesList1 = gpSolicitudesList1;
    }

    @XmlTransient
    public List<GpSolicitudes> getGpSolicitudesList2() {
        return gpSolicitudesList2;
    }

    public void setGpSolicitudesList2(List<GpSolicitudes> gpSolicitudesList2) {
        this.gpSolicitudesList2 = gpSolicitudesList2;
    }

    @XmlTransient
    public List<GpSolicitudes> getGpSolicitudesList3() {
        return gpSolicitudesList3;
    }

    public void setGpSolicitudesList3(List<GpSolicitudes> gpSolicitudesList3) {
        this.gpSolicitudesList3 = gpSolicitudesList3;
    }

    @XmlTransient
    public List<MsSolicitudes> getMsSolicitudesList() {
        return msSolicitudesList;
    }

    public void setMsSolicitudesList(List<MsSolicitudes> msSolicitudesList) {
        this.msSolicitudesList = msSolicitudesList;
    }

    @XmlTransient
    public List<IntAreas> getIntAreasList() {
        return intAreasList;
    }

    public void setIntAreasList(List<IntAreas> intAreasList) {
        this.intAreasList = intAreasList;
    }

    @XmlTransient
    public List<GpConfiguracion> getGpConfiguracionList() {
        return gpConfiguracionList;
    }

    public void setGpConfiguracionList(List<GpConfiguracion> gpConfiguracionList) {
        this.gpConfiguracionList = gpConfiguracionList;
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
        if (!(object instanceof IntPersonas)) {
            return false;
        }
        IntPersonas other = (IntPersonas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.IntPersonas[ id=" + id + " ]";
    }
    
}
