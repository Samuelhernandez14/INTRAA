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
 * @author drgiraldo
 */
@Entity
@Table(name = "empresas", catalog = "intra_savia", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Empresas.findAll", query = "SELECT e FROM Empresas e")
    , @NamedQuery(name = "Empresas.findById", query = "SELECT e FROM Empresas e WHERE e.id = :id")
    , @NamedQuery(name = "Empresas.findByRazonSocial", query = "SELECT e FROM Empresas e WHERE e.razonSocial = :razonSocial")
    , @NamedQuery(name = "Empresas.findByNit", query = "SELECT e FROM Empresas e WHERE e.nit = :nit")
    , @NamedQuery(name = "Empresas.findByNombreComercial", query = "SELECT e FROM Empresas e WHERE e.nombreComercial = :nombreComercial")
    , @NamedQuery(name = "Empresas.findByDescripcion", query = "SELECT e FROM Empresas e WHERE e.descripcion = :descripcion")
    , @NamedQuery(name = "Empresas.findByAdministradora", query = "SELECT e FROM Empresas e WHERE e.administradora = :administradora")
    , @NamedQuery(name = "Empresas.findByActiva", query = "SELECT e FROM Empresas e WHERE e.activa = :activa")
    , @NamedQuery(name = "Empresas.findByCodigoHabilitacion", query = "SELECT e FROM Empresas e WHERE e.codigoHabilitacion = :codigoHabilitacion")
    , @NamedQuery(name = "Empresas.findByContrasenaLongitudMinimo", query = "SELECT e FROM Empresas e WHERE e.contrasenaLongitudMinimo = :contrasenaLongitudMinimo")
    , @NamedQuery(name = "Empresas.findByContrasenaLongitudMaximo", query = "SELECT e FROM Empresas e WHERE e.contrasenaLongitudMaximo = :contrasenaLongitudMaximo")
    , @NamedQuery(name = "Empresas.findByContrasenaDiasVencimiento", query = "SELECT e FROM Empresas e WHERE e.contrasenaDiasVencimiento = :contrasenaDiasVencimiento")
    , @NamedQuery(name = "Empresas.findByContrasenaDiasNotificacion", query = "SELECT e FROM Empresas e WHERE e.contrasenaDiasNotificacion = :contrasenaDiasNotificacion")
    , @NamedQuery(name = "Empresas.findByContrasenaIntentos", query = "SELECT e FROM Empresas e WHERE e.contrasenaIntentos = :contrasenaIntentos")
    , @NamedQuery(name = "Empresas.findByReceptorUsuario", query = "SELECT e FROM Empresas e WHERE e.receptorUsuario = :receptorUsuario")
    , @NamedQuery(name = "Empresas.findByReceptorContrasena", query = "SELECT e FROM Empresas e WHERE e.receptorContrasena = :receptorContrasena")
    , @NamedQuery(name = "Empresas.findByUsuarioCrea", query = "SELECT e FROM Empresas e WHERE e.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "Empresas.findByTerminalCrea", query = "SELECT e FROM Empresas e WHERE e.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "Empresas.findByFechaHoraCrea", query = "SELECT e FROM Empresas e WHERE e.fechaHoraCrea = :fechaHoraCrea")
    , @NamedQuery(name = "Empresas.findByUsuarioModifica", query = "SELECT e FROM Empresas e WHERE e.usuarioModifica = :usuarioModifica")
    , @NamedQuery(name = "Empresas.findByTerminalModifica", query = "SELECT e FROM Empresas e WHERE e.terminalModifica = :terminalModifica")
    , @NamedQuery(name = "Empresas.findByFechaHoraModifica", query = "SELECT e FROM Empresas e WHERE e.fechaHoraModifica = :fechaHoraModifica")})
public class Empresas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "razon_social")
    private String razonSocial;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "nit")
    private String nit;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "nombre_comercial")
    private String nombreComercial;
    @Size(max = 512)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "administradora")
    private boolean administradora;
    @Basic(optional = false)
    @NotNull
    @Column(name = "activa")
    private boolean activa;
    @Size(max = 13)
    @Column(name = "codigo_habilitacion")
    private String codigoHabilitacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "contrasena_longitud_minimo")
    private int contrasenaLongitudMinimo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "contrasena_longitud_maximo")
    private int contrasenaLongitudMaximo;
    @Column(name = "contrasena_dias_vencimiento")
    private Integer contrasenaDiasVencimiento;
    @Column(name = "contrasena_dias_notificacion")
    private Integer contrasenaDiasNotificacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "contrasena_intentos")
    private int contrasenaIntentos;
    @Size(max = 8)
    @Column(name = "receptor_usuario")
    private String receptorUsuario;
    @Size(max = 8)
    @Column(name = "receptor_contrasena")
    private String receptorContrasena;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empresasId")
    private List<Sedes> sedesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empresasId")
    private List<Areas> areasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empresasId")
    private List<FiOrdenes> fiOrdenesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empresasId")
    private List<Proveedores> proveedoresList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empresasId")
    private List<Zonas> zonasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empresasId")
    private List<Personas> personasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empresasId")
    private List<GpProyectos> gpProyectosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empresasId")
    private List<Proyectos> proyectosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empresasId")
    private List<PcContratos> pcContratosList;
    @JoinColumn(name = "ubicaciones_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Ubicaciones ubicacionesId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empresasId")
    private List<Informes> informesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empresasId")
    private List<FeFacturas> feFacturasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empresasId")
    private List<Usuarios> usuariosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empresasId")
    private List<FeProveedores> feProveedoresList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empresasId")
    private List<CmFacturas> cmFacturasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empresasId")
    private List<CmCierre> cmCierreList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empresasId")
    private List<Sistemas> sistemasList;

    public Empresas() {
    }

    public Empresas(Integer id) {
        this.id = id;
    }

    public Empresas(Integer id, String razonSocial, String nit, String nombreComercial, boolean administradora, boolean activa, int contrasenaLongitudMinimo, int contrasenaLongitudMaximo, int contrasenaIntentos, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.razonSocial = razonSocial;
        this.nit = nit;
        this.nombreComercial = nombreComercial;
        this.administradora = administradora;
        this.activa = activa;
        this.contrasenaLongitudMinimo = contrasenaLongitudMinimo;
        this.contrasenaLongitudMaximo = contrasenaLongitudMaximo;
        this.contrasenaIntentos = contrasenaIntentos;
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

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean getAdministradora() {
        return administradora;
    }

    public void setAdministradora(boolean administradora) {
        this.administradora = administradora;
    }

    public boolean getActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    public String getCodigoHabilitacion() {
        return codigoHabilitacion;
    }

    public void setCodigoHabilitacion(String codigoHabilitacion) {
        this.codigoHabilitacion = codigoHabilitacion;
    }

    public int getContrasenaLongitudMinimo() {
        return contrasenaLongitudMinimo;
    }

    public void setContrasenaLongitudMinimo(int contrasenaLongitudMinimo) {
        this.contrasenaLongitudMinimo = contrasenaLongitudMinimo;
    }

    public int getContrasenaLongitudMaximo() {
        return contrasenaLongitudMaximo;
    }

    public void setContrasenaLongitudMaximo(int contrasenaLongitudMaximo) {
        this.contrasenaLongitudMaximo = contrasenaLongitudMaximo;
    }

    public Integer getContrasenaDiasVencimiento() {
        return contrasenaDiasVencimiento;
    }

    public void setContrasenaDiasVencimiento(Integer contrasenaDiasVencimiento) {
        this.contrasenaDiasVencimiento = contrasenaDiasVencimiento;
    }

    public Integer getContrasenaDiasNotificacion() {
        return contrasenaDiasNotificacion;
    }

    public void setContrasenaDiasNotificacion(Integer contrasenaDiasNotificacion) {
        this.contrasenaDiasNotificacion = contrasenaDiasNotificacion;
    }

    public int getContrasenaIntentos() {
        return contrasenaIntentos;
    }

    public void setContrasenaIntentos(int contrasenaIntentos) {
        this.contrasenaIntentos = contrasenaIntentos;
    }

    public String getReceptorUsuario() {
        return receptorUsuario;
    }

    public void setReceptorUsuario(String receptorUsuario) {
        this.receptorUsuario = receptorUsuario;
    }

    public String getReceptorContrasena() {
        return receptorContrasena;
    }

    public void setReceptorContrasena(String receptorContrasena) {
        this.receptorContrasena = receptorContrasena;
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
    public List<Sedes> getSedesList() {
        return sedesList;
    }

    public void setSedesList(List<Sedes> sedesList) {
        this.sedesList = sedesList;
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
    public List<Proveedores> getProveedoresList() {
        return proveedoresList;
    }

    public void setProveedoresList(List<Proveedores> proveedoresList) {
        this.proveedoresList = proveedoresList;
    }

    @XmlTransient
    public List<Zonas> getZonasList() {
        return zonasList;
    }

    public void setZonasList(List<Zonas> zonasList) {
        this.zonasList = zonasList;
    }

    @XmlTransient
    public List<Personas> getPersonasList() {
        return personasList;
    }

    public void setPersonasList(List<Personas> personasList) {
        this.personasList = personasList;
    }

    @XmlTransient
    public List<GpProyectos> getGpProyectosList() {
        return gpProyectosList;
    }

    public void setGpProyectosList(List<GpProyectos> gpProyectosList) {
        this.gpProyectosList = gpProyectosList;
    }

    @XmlTransient
    public List<Proyectos> getProyectosList() {
        return proyectosList;
    }

    public void setProyectosList(List<Proyectos> proyectosList) {
        this.proyectosList = proyectosList;
    }

    @XmlTransient
    public List<PcContratos> getPcContratosList() {
        return pcContratosList;
    }

    public void setPcContratosList(List<PcContratos> pcContratosList) {
        this.pcContratosList = pcContratosList;
    }

    public Ubicaciones getUbicacionesId() {
        return ubicacionesId;
    }

    public void setUbicacionesId(Ubicaciones ubicacionesId) {
        this.ubicacionesId = ubicacionesId;
    }

    @XmlTransient
    public List<Informes> getInformesList() {
        return informesList;
    }

    public void setInformesList(List<Informes> informesList) {
        this.informesList = informesList;
    }

    @XmlTransient
    public List<FeFacturas> getFeFacturasList() {
        return feFacturasList;
    }

    public void setFeFacturasList(List<FeFacturas> feFacturasList) {
        this.feFacturasList = feFacturasList;
    }

    @XmlTransient
    public List<Usuarios> getUsuariosList() {
        return usuariosList;
    }

    public void setUsuariosList(List<Usuarios> usuariosList) {
        this.usuariosList = usuariosList;
    }

    @XmlTransient
    public List<FeProveedores> getFeProveedoresList() {
        return feProveedoresList;
    }

    public void setFeProveedoresList(List<FeProveedores> feProveedoresList) {
        this.feProveedoresList = feProveedoresList;
    }

    @XmlTransient
    public List<CmFacturas> getCmFacturasList() {
        return cmFacturasList;
    }

    public void setCmFacturasList(List<CmFacturas> cmFacturasList) {
        this.cmFacturasList = cmFacturasList;
    }

    @XmlTransient
    public List<CmCierre> getCmCierreList() {
        return cmCierreList;
    }

    public void setCmCierreList(List<CmCierre> cmCierreList) {
        this.cmCierreList = cmCierreList;
    }

    @XmlTransient
    public List<Sistemas> getSistemasList() {
        return sistemasList;
    }

    public void setSistemasList(List<Sistemas> sistemasList) {
        this.sistemasList = sistemasList;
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
        if (!(object instanceof Empresas)) {
            return false;
        }
        Empresas other = (Empresas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.Empresas[ id=" + id + " ]";
    }
    
}
