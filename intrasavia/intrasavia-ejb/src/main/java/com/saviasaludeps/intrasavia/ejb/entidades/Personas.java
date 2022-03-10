/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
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
 * @author rcorrea
 */
@Entity
@Table(name = "personas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Personas.findAll", query = "SELECT p FROM Personas p")
    , @NamedQuery(name = "Personas.findById", query = "SELECT p FROM Personas p WHERE p.id = :id")
    , @NamedQuery(name = "Personas.findByUsuarioAsignado", query = "SELECT p FROM Personas p WHERE p.usuarioAsignado = :usuarioAsignado")
    , @NamedQuery(name = "Personas.findByMaeTipo", query = "SELECT p FROM Personas p WHERE p.maeTipo = :maeTipo")
    , @NamedQuery(name = "Personas.findByMaeTipoDocumento", query = "SELECT p FROM Personas p WHERE p.maeTipoDocumento = :maeTipoDocumento")
    , @NamedQuery(name = "Personas.findByDocumento", query = "SELECT p FROM Personas p WHERE p.documento = :documento")
    , @NamedQuery(name = "Personas.findByNombres", query = "SELECT p FROM Personas p WHERE p.nombres = :nombres")
    , @NamedQuery(name = "Personas.findByApellidos", query = "SELECT p FROM Personas p WHERE p.apellidos = :apellidos")
    , @NamedQuery(name = "Personas.findByNombreCompleto", query = "SELECT p FROM Personas p WHERE p.nombreCompleto = :nombreCompleto")
    , @NamedQuery(name = "Personas.findByMaeEstado", query = "SELECT p FROM Personas p WHERE p.maeEstado = :maeEstado")
    , @NamedQuery(name = "Personas.findByMaeCargo", query = "SELECT p FROM Personas p WHERE p.maeCargo = :maeCargo")
    , @NamedQuery(name = "Personas.findByIntCargosId", query = "SELECT p FROM Personas p WHERE p.intCargosId = :intCargosId")
    , @NamedQuery(name = "Personas.findByMaeSede", query = "SELECT p FROM Personas p WHERE p.maeSede = :maeSede")
    , @NamedQuery(name = "Personas.findByCorreoElectronico", query = "SELECT p FROM Personas p WHERE p.correoElectronico = :correoElectronico")
    , @NamedQuery(name = "Personas.findByTelefono", query = "SELECT p FROM Personas p WHERE p.telefono = :telefono")
    , @NamedQuery(name = "Personas.findByCelular", query = "SELECT p FROM Personas p WHERE p.celular = :celular")
    , @NamedQuery(name = "Personas.findByFechaNacimiento", query = "SELECT p FROM Personas p WHERE p.fechaNacimiento = :fechaNacimiento")
    , @NamedQuery(name = "Personas.findByFechaIngreso", query = "SELECT p FROM Personas p WHERE p.fechaIngreso = :fechaIngreso")
    , @NamedQuery(name = "Personas.findByModProyectos", query = "SELECT p FROM Personas p WHERE p.modProyectos = :modProyectos")
    , @NamedQuery(name = "Personas.findByModSolicitudesDesarrollo", query = "SELECT p FROM Personas p WHERE p.modSolicitudesDesarrollo = :modSolicitudesDesarrollo")
    , @NamedQuery(name = "Personas.findByModContratos", query = "SELECT p FROM Personas p WHERE p.modContratos = :modContratos")
    , @NamedQuery(name = "Personas.findByModSistemas", query = "SELECT p FROM Personas p WHERE p.modSistemas = :modSistemas")
    , @NamedQuery(name = "Personas.findByModEvaluacionDesempeno", query = "SELECT p FROM Personas p WHERE p.modEvaluacionDesempeno = :modEvaluacionDesempeno")
    , @NamedQuery(name = "Personas.findByUsuarioCrea", query = "SELECT p FROM Personas p WHERE p.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "Personas.findByTerminalCrea", query = "SELECT p FROM Personas p WHERE p.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "Personas.findByFechaHoraCrea", query = "SELECT p FROM Personas p WHERE p.fechaHoraCrea = :fechaHoraCrea")
    , @NamedQuery(name = "Personas.findByUsuarioModifica", query = "SELECT p FROM Personas p WHERE p.usuarioModifica = :usuarioModifica")
    , @NamedQuery(name = "Personas.findByTerminalModifica", query = "SELECT p FROM Personas p WHERE p.terminalModifica = :terminalModifica")
    , @NamedQuery(name = "Personas.findByFechaHoraModifica", query = "SELECT p FROM Personas p WHERE p.fechaHoraModifica = :fechaHoraModifica")})
public class Personas implements Serializable {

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
    @Column(name = "mae_tipo")
    private int maeTipo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_tipo_documento")
    private int maeTipoDocumento;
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
    @Column(name = "mae_estado")
    private Integer maeEstado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_cargo")
    private int maeCargo;
    @Column(name = "int_cargos_id")
    private Integer intCargosId;
    @Column(name = "mae_sede")
    private Integer maeSede;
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
    @Column(name = "mod_evaluacion_desempeno")
    private boolean modEvaluacionDesempeno;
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
    @OneToMany(mappedBy = "personasId")
    private List<Areas> areasList;
    @OneToMany(mappedBy = "solicitaId")
    private List<FiOrdenes> fiOrdenesList;
    @OneToMany(mappedBy = "revisaId")
    private List<FiOrdenes> fiOrdenesList1;
    @OneToMany(mappedBy = "apruebaId")
    private List<FiOrdenes> fiOrdenesList2;
    @OneToMany(mappedBy = "personasId")
    private List<EvdeFormularioAsignaciones> evdeFormularioAsignacionesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId")
    private List<IntPersonaHistoricos> intPersonaHistoricosList;
    @JoinColumn(name = "areas_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Areas areasId;
    @JoinColumn(name = "empresas_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Empresas empresasId;
    @JoinColumn(name = "usuarios_id", referencedColumnName = "id")
    @ManyToOne
    private Usuarios usuariosId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId")
    private List<PcContratoSupervisiones> pcContratoSupervisionesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId")
    private List<GpProyectos> gpProyectosList;
    @OneToMany(mappedBy = "personasIdCrea")
    private List<GpProyectos> gpProyectosList1;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId")
    private List<IntPersonaNovedades> intPersonaNovedadesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId")
    private List<Proyectos> proyectosList;
    @OneToMany(mappedBy = "personasId")
    private List<GpTareas> gpTareasList;
    @OneToMany(mappedBy = "personasIdCrea")
    private List<GpTareas> gpTareasList1;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId")
    private List<PcContratos> pcContratosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId")
    private List<IntTareas> intTareasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId")
    private List<EvdeFormularios> evdeFormulariosList;
    @OneToMany(mappedBy = "personasId")
    private List<SistemaModulos> sistemaModulosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId")
    private List<GpActividades> gpActividadesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId")
    private List<PcContratoSupervisores> pcContratoSupervisoresList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId")
    private List<GpSolicitudHistoricos> gpSolicitudHistoricosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId")
    private List<Actividades> actividadesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "asignadoPersonasId")
    private List<GpSolicitudes> gpSolicitudesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "solicitantePersonasId")
    private List<GpSolicitudes> gpSolicitudesList1;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "sistemaPersonasId")
    private List<GpSolicitudes> gpSolicitudesList2;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "directivoPersonasId")
    private List<GpSolicitudes> gpSolicitudesList3;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId")
    private List<IntRecursos> intRecursosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "personasId")
    private List<Tareas> tareasList;
    @OneToMany(mappedBy = "personasId")
    private List<Sistemas> sistemasList;
    @OneToMany(mappedBy = "personasId")
    private List<GpConfiguracion> gpConfiguracionList;

    public Personas() {
    }

    public Personas(Integer id) {
        this.id = id;
    }

    public Personas(Integer id, boolean usuarioAsignado, int maeTipo, int maeTipoDocumento, String documento, String nombres, String apellidos, String nombreCompleto, int maeCargo, boolean modProyectos, boolean modSolicitudesDesarrollo, boolean modContratos, boolean modSistemas, boolean modEvaluacionDesempeno, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.usuarioAsignado = usuarioAsignado;
        this.maeTipo = maeTipo;
        this.maeTipoDocumento = maeTipoDocumento;
        this.documento = documento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.nombreCompleto = nombreCompleto;
        this.maeCargo = maeCargo;
        this.modProyectos = modProyectos;
        this.modSolicitudesDesarrollo = modSolicitudesDesarrollo;
        this.modContratos = modContratos;
        this.modSistemas = modSistemas;
        this.modEvaluacionDesempeno = modEvaluacionDesempeno;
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

    public int getMaeTipo() {
        return maeTipo;
    }

    public void setMaeTipo(int maeTipo) {
        this.maeTipo = maeTipo;
    }

    public int getMaeTipoDocumento() {
        return maeTipoDocumento;
    }

    public void setMaeTipoDocumento(int maeTipoDocumento) {
        this.maeTipoDocumento = maeTipoDocumento;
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

    public Integer getMaeEstado() {
        return maeEstado;
    }

    public void setMaeEstado(Integer maeEstado) {
        this.maeEstado = maeEstado;
    }

    public int getMaeCargo() {
        return maeCargo;
    }

    public void setMaeCargo(int maeCargo) {
        this.maeCargo = maeCargo;
    }

    public Integer getIntCargosId() {
        return intCargosId;
    }

    public void setIntCargosId(Integer intCargosId) {
        this.intCargosId = intCargosId;
    }

    public Integer getMaeSede() {
        return maeSede;
    }

    public void setMaeSede(Integer maeSede) {
        this.maeSede = maeSede;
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

    public boolean getModEvaluacionDesempeno() {
        return modEvaluacionDesempeno;
    }

    public void setModEvaluacionDesempeno(boolean modEvaluacionDesempeno) {
        this.modEvaluacionDesempeno = modEvaluacionDesempeno;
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
    public List<Areas> getAreasList() {
        return areasList;
    }

    public void setAreasList(List<Areas> areasList) {
        this.areasList = areasList;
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
    public List<EvdeFormularioAsignaciones> getEvdeFormularioAsignacionesList() {
        return evdeFormularioAsignacionesList;
    }

    public void setEvdeFormularioAsignacionesList(List<EvdeFormularioAsignaciones> evdeFormularioAsignacionesList) {
        this.evdeFormularioAsignacionesList = evdeFormularioAsignacionesList;
    }

    @XmlTransient
    public List<IntPersonaHistoricos> getIntPersonaHistoricosList() {
        return intPersonaHistoricosList;
    }

    public void setIntPersonaHistoricosList(List<IntPersonaHistoricos> intPersonaHistoricosList) {
        this.intPersonaHistoricosList = intPersonaHistoricosList;
    }

    public Areas getAreasId() {
        return areasId;
    }

    public void setAreasId(Areas areasId) {
        this.areasId = areasId;
    }

    public Empresas getEmpresasId() {
        return empresasId;
    }

    public void setEmpresasId(Empresas empresasId) {
        this.empresasId = empresasId;
    }

    public Usuarios getUsuariosId() {
        return usuariosId;
    }

    public void setUsuariosId(Usuarios usuariosId) {
        this.usuariosId = usuariosId;
    }

    @XmlTransient
    public List<PcContratoSupervisiones> getPcContratoSupervisionesList() {
        return pcContratoSupervisionesList;
    }

    public void setPcContratoSupervisionesList(List<PcContratoSupervisiones> pcContratoSupervisionesList) {
        this.pcContratoSupervisionesList = pcContratoSupervisionesList;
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
    public List<IntPersonaNovedades> getIntPersonaNovedadesList() {
        return intPersonaNovedadesList;
    }

    public void setIntPersonaNovedadesList(List<IntPersonaNovedades> intPersonaNovedadesList) {
        this.intPersonaNovedadesList = intPersonaNovedadesList;
    }

    @XmlTransient
    public List<Proyectos> getProyectosList() {
        return proyectosList;
    }

    public void setProyectosList(List<Proyectos> proyectosList) {
        this.proyectosList = proyectosList;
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
    public List<PcContratos> getPcContratosList() {
        return pcContratosList;
    }

    public void setPcContratosList(List<PcContratos> pcContratosList) {
        this.pcContratosList = pcContratosList;
    }

    @XmlTransient
    public List<IntTareas> getIntTareasList() {
        return intTareasList;
    }

    public void setIntTareasList(List<IntTareas> intTareasList) {
        this.intTareasList = intTareasList;
    }

    @XmlTransient
    public List<EvdeFormularios> getEvdeFormulariosList() {
        return evdeFormulariosList;
    }

    public void setEvdeFormulariosList(List<EvdeFormularios> evdeFormulariosList) {
        this.evdeFormulariosList = evdeFormulariosList;
    }

    @XmlTransient
    public List<SistemaModulos> getSistemaModulosList() {
        return sistemaModulosList;
    }

    public void setSistemaModulosList(List<SistemaModulos> sistemaModulosList) {
        this.sistemaModulosList = sistemaModulosList;
    }

    @XmlTransient
    public List<GpActividades> getGpActividadesList() {
        return gpActividadesList;
    }

    public void setGpActividadesList(List<GpActividades> gpActividadesList) {
        this.gpActividadesList = gpActividadesList;
    }

    @XmlTransient
    public List<PcContratoSupervisores> getPcContratoSupervisoresList() {
        return pcContratoSupervisoresList;
    }

    public void setPcContratoSupervisoresList(List<PcContratoSupervisores> pcContratoSupervisoresList) {
        this.pcContratoSupervisoresList = pcContratoSupervisoresList;
    }

    @XmlTransient
    public List<GpSolicitudHistoricos> getGpSolicitudHistoricosList() {
        return gpSolicitudHistoricosList;
    }

    public void setGpSolicitudHistoricosList(List<GpSolicitudHistoricos> gpSolicitudHistoricosList) {
        this.gpSolicitudHistoricosList = gpSolicitudHistoricosList;
    }

    @XmlTransient
    public List<Actividades> getActividadesList() {
        return actividadesList;
    }

    public void setActividadesList(List<Actividades> actividadesList) {
        this.actividadesList = actividadesList;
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
    public List<IntRecursos> getIntRecursosList() {
        return intRecursosList;
    }

    public void setIntRecursosList(List<IntRecursos> intRecursosList) {
        this.intRecursosList = intRecursosList;
    }

    @XmlTransient
    public List<Tareas> getTareasList() {
        return tareasList;
    }

    public void setTareasList(List<Tareas> tareasList) {
        this.tareasList = tareasList;
    }

    @XmlTransient
    public List<Sistemas> getSistemasList() {
        return sistemasList;
    }

    public void setSistemasList(List<Sistemas> sistemasList) {
        this.sistemasList = sistemasList;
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
        if (!(object instanceof Personas)) {
            return false;
        }
        Personas other = (Personas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.Personas[ id=" + id + " ]";
    }
    
}
