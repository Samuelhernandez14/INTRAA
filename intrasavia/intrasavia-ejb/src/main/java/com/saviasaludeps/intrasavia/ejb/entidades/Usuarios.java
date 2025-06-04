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
@Table(name = "usuarios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Usuarios.findAll", query = "SELECT u FROM Usuarios u"),
    @NamedQuery(name = "Usuarios.findById", query = "SELECT u FROM Usuarios u WHERE u.id = :id"),
    @NamedQuery(name = "Usuarios.findByNombre", query = "SELECT u FROM Usuarios u WHERE u.nombre = :nombre"),
    @NamedQuery(name = "Usuarios.findByUsuario", query = "SELECT u FROM Usuarios u WHERE u.usuario = :usuario"),
    @NamedQuery(name = "Usuarios.findByCorreoElectronico", query = "SELECT u FROM Usuarios u WHERE u.correoElectronico = :correoElectronico"),
    @NamedQuery(name = "Usuarios.findByContrasena", query = "SELECT u FROM Usuarios u WHERE u.contrasena = :contrasena"),
    @NamedQuery(name = "Usuarios.findByTelefono", query = "SELECT u FROM Usuarios u WHERE u.telefono = :telefono"),
    @NamedQuery(name = "Usuarios.findByCelular", query = "SELECT u FROM Usuarios u WHERE u.celular = :celular"),
    @NamedQuery(name = "Usuarios.findByActivo", query = "SELECT u FROM Usuarios u WHERE u.activo = :activo"),
    @NamedQuery(name = "Usuarios.findByFechaUltimoIngreso", query = "SELECT u FROM Usuarios u WHERE u.fechaUltimoIngreso = :fechaUltimoIngreso"),
    @NamedQuery(name = "Usuarios.findByIntentos", query = "SELECT u FROM Usuarios u WHERE u.intentos = :intentos"),
    @NamedQuery(name = "Usuarios.findByBloqueado", query = "SELECT u FROM Usuarios u WHERE u.bloqueado = :bloqueado"),
    @NamedQuery(name = "Usuarios.findByFechaInicio", query = "SELECT u FROM Usuarios u WHERE u.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "Usuarios.findByFechaFin", query = "SELECT u FROM Usuarios u WHERE u.fechaFin = :fechaFin"),
    @NamedQuery(name = "Usuarios.findByUsuarioCrea", query = "SELECT u FROM Usuarios u WHERE u.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "Usuarios.findByTerminalCrea", query = "SELECT u FROM Usuarios u WHERE u.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "Usuarios.findByFechaHoraCrea", query = "SELECT u FROM Usuarios u WHERE u.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "Usuarios.findByUsuarioModifica", query = "SELECT u FROM Usuarios u WHERE u.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "Usuarios.findByTerminalModifica", query = "SELECT u FROM Usuarios u WHERE u.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "Usuarios.findByFechaHoraModifica", query = "SELECT u FROM Usuarios u WHERE u.fechaHoraModifica = :fechaHoraModifica")})
public class Usuarios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 12)
    @Column(name = "usuario")
    private String usuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "correo_electronico")
    private String correoElectronico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 512)
    @Column(name = "contrasena")
    private String contrasena;
    @Size(max = 16)
    @Column(name = "telefono")
    private String telefono;
    @Size(max = 16)
    @Column(name = "celular")
    private String celular;
    @Basic(optional = false)
    @NotNull
    @Column(name = "activo")
    private boolean activo;
    @Column(name = "fecha_ultimo_ingreso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaUltimoIngreso;
    @Column(name = "intentos")
    private Integer intentos;
    @Column(name = "bloqueado")
    private Boolean bloqueado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_inicio")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Column(name = "fecha_fin")
    @Temporal(TemporalType.DATE)
    private Date fechaFin;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "usuariosId", fetch = FetchType.LAZY)
    private List<PeUsuariosProgramas> peUsuariosProgramasList;
    @OneToMany(mappedBy = "usuariosId", fetch = FetchType.LAZY)
    private List<Personas> personasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "usuariosId", fetch = FetchType.LAZY)
    private List<PeProgramas> peProgramasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "usuariosId", fetch = FetchType.LAZY)
    private List<RolesUsuario> rolesUsuarioList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "usuariosId", fetch = FetchType.LAZY)
    private List<GsZonaUsuarios> gsZonaUsuariosList;
    @OneToMany(mappedBy = "usuariosId", fetch = FetchType.LAZY)
    private List<GsSolicitudes> gsSolicitudesList;
    @OneToMany(mappedBy = "usuariosId", fetch = FetchType.LAZY)
    private List<PeAfiliadosProgramas> peAfiliadosProgramasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "usuariosId", fetch = FetchType.LAZY)
    private List<PeGestiones> peGestionesList;
    @JoinColumn(name = "empresas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Empresas empresasId;
    @JoinColumn(name = "perfiles_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Perfiles perfilesId;
    @JoinColumn(name = "roles_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Roles rolesId;
    @JoinColumn(name = "zonas_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Zonas zonasId;
    @JoinColumn(name = "zonas_horarias_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private ZonasHorarias zonasHorariasId;
    @OneToMany(mappedBy = "gestor", fetch = FetchType.LAZY)
    private List<RecobrosTutela> recobrosTutelaList;
    @OneToMany(mappedBy = "evaluador", fetch = FetchType.LAZY)
    private List<RecobrosTutela> recobrosTutelaList1;
    @OneToMany(mappedBy = "medicoAuditor", fetch = FetchType.LAZY)
    private List<RecobrosTutela> recobrosTutelaList2;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "usuariosId", fetch = FetchType.LAZY)
    private List<GsGestiones> gsGestionesList;

    public Usuarios() {
    }

    public Usuarios(Integer id) {
        this.id = id;
    }

    public Usuarios(Integer id, String nombre, String usuario, String correoElectronico, String contrasena, boolean activo, Date fechaInicio, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombre = nombre;
        this.usuario = usuario;
        this.correoElectronico = correoElectronico;
        this.contrasena = contrasena;
        this.activo = activo;
        this.fechaInicio = fechaInicio;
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

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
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

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Date getFechaUltimoIngreso() {
        return fechaUltimoIngreso;
    }

    public void setFechaUltimoIngreso(Date fechaUltimoIngreso) {
        this.fechaUltimoIngreso = fechaUltimoIngreso;
    }

    public Integer getIntentos() {
        return intentos;
    }

    public void setIntentos(Integer intentos) {
        this.intentos = intentos;
    }

    public Boolean getBloqueado() {
        return bloqueado;
    }

    public void setBloqueado(Boolean bloqueado) {
        this.bloqueado = bloqueado;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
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
    public List<PeUsuariosProgramas> getPeUsuariosProgramasList() {
        return peUsuariosProgramasList;
    }

    public void setPeUsuariosProgramasList(List<PeUsuariosProgramas> peUsuariosProgramasList) {
        this.peUsuariosProgramasList = peUsuariosProgramasList;
    }

    @XmlTransient
    public List<Personas> getPersonasList() {
        return personasList;
    }

    public void setPersonasList(List<Personas> personasList) {
        this.personasList = personasList;
    }

    @XmlTransient
    public List<PeProgramas> getPeProgramasList() {
        return peProgramasList;
    }

    public void setPeProgramasList(List<PeProgramas> peProgramasList) {
        this.peProgramasList = peProgramasList;
    }

    @XmlTransient
    public List<RolesUsuario> getRolesUsuarioList() {
        return rolesUsuarioList;
    }

    public void setRolesUsuarioList(List<RolesUsuario> rolesUsuarioList) {
        this.rolesUsuarioList = rolesUsuarioList;
    }

    @XmlTransient
    public List<GsZonaUsuarios> getGsZonaUsuariosList() {
        return gsZonaUsuariosList;
    }

    public void setGsZonaUsuariosList(List<GsZonaUsuarios> gsZonaUsuariosList) {
        this.gsZonaUsuariosList = gsZonaUsuariosList;
    }

    @XmlTransient
    public List<GsSolicitudes> getGsSolicitudesList() {
        return gsSolicitudesList;
    }

    public void setGsSolicitudesList(List<GsSolicitudes> gsSolicitudesList) {
        this.gsSolicitudesList = gsSolicitudesList;
    }

    @XmlTransient
    public List<PeAfiliadosProgramas> getPeAfiliadosProgramasList() {
        return peAfiliadosProgramasList;
    }

    public void setPeAfiliadosProgramasList(List<PeAfiliadosProgramas> peAfiliadosProgramasList) {
        this.peAfiliadosProgramasList = peAfiliadosProgramasList;
    }

    @XmlTransient
    public List<PeGestiones> getPeGestionesList() {
        return peGestionesList;
    }

    public void setPeGestionesList(List<PeGestiones> peGestionesList) {
        this.peGestionesList = peGestionesList;
    }

    public Empresas getEmpresasId() {
        return empresasId;
    }

    public void setEmpresasId(Empresas empresasId) {
        this.empresasId = empresasId;
    }

    public Perfiles getPerfilesId() {
        return perfilesId;
    }

    public void setPerfilesId(Perfiles perfilesId) {
        this.perfilesId = perfilesId;
    }

    public Roles getRolesId() {
        return rolesId;
    }

    public void setRolesId(Roles rolesId) {
        this.rolesId = rolesId;
    }

    public Zonas getZonasId() {
        return zonasId;
    }

    public void setZonasId(Zonas zonasId) {
        this.zonasId = zonasId;
    }

    public ZonasHorarias getZonasHorariasId() {
        return zonasHorariasId;
    }

    public void setZonasHorariasId(ZonasHorarias zonasHorariasId) {
        this.zonasHorariasId = zonasHorariasId;
    }

    @XmlTransient
    public List<RecobrosTutela> getRecobrosTutelaList() {
        return recobrosTutelaList;
    }

    public void setRecobrosTutelaList(List<RecobrosTutela> recobrosTutelaList) {
        this.recobrosTutelaList = recobrosTutelaList;
    }

    @XmlTransient
    public List<RecobrosTutela> getRecobrosTutelaList1() {
        return recobrosTutelaList1;
    }

    public void setRecobrosTutelaList1(List<RecobrosTutela> recobrosTutelaList1) {
        this.recobrosTutelaList1 = recobrosTutelaList1;
    }

    @XmlTransient
    public List<RecobrosTutela> getRecobrosTutelaList2() {
        return recobrosTutelaList2;
    }

    public void setRecobrosTutelaList2(List<RecobrosTutela> recobrosTutelaList2) {
        this.recobrosTutelaList2 = recobrosTutelaList2;
    }

    @XmlTransient
    public List<GsGestiones> getGsGestionesList() {
        return gsGestionesList;
    }

    public void setGsGestionesList(List<GsGestiones> gsGestionesList) {
        this.gsGestionesList = gsGestionesList;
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
        if (!(object instanceof Usuarios)) {
            return false;
        }
        Usuarios other = (Usuarios) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.Usuarios[ id=" + id + " ]";
    }
    
}
