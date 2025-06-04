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
@Table(name = "modulos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Modulos.findAll", query = "SELECT m FROM Modulos m"),
    @NamedQuery(name = "Modulos.findById", query = "SELECT m FROM Modulos m WHERE m.id = :id"),
    @NamedQuery(name = "Modulos.findByNombre", query = "SELECT m FROM Modulos m WHERE m.nombre = :nombre"),
    @NamedQuery(name = "Modulos.findByTipo", query = "SELECT m FROM Modulos m WHERE m.tipo = :tipo"),
    @NamedQuery(name = "Modulos.findByDescripcion", query = "SELECT m FROM Modulos m WHERE m.descripcion = :descripcion"),
    @NamedQuery(name = "Modulos.findByActivo", query = "SELECT m FROM Modulos m WHERE m.activo = :activo"),
    @NamedQuery(name = "Modulos.findByPrivilegios", query = "SELECT m FROM Modulos m WHERE m.privilegios = :privilegios"),
    @NamedQuery(name = "Modulos.findByOrden", query = "SELECT m FROM Modulos m WHERE m.orden = :orden"),
    @NamedQuery(name = "Modulos.findByUrl", query = "SELECT m FROM Modulos m WHERE m.url = :url"),
    @NamedQuery(name = "Modulos.findByIcono", query = "SELECT m FROM Modulos m WHERE m.icono = :icono"),
    @NamedQuery(name = "Modulos.findByAmbiente", query = "SELECT m FROM Modulos m WHERE m.ambiente = :ambiente"),
    @NamedQuery(name = "Modulos.findByVersion", query = "SELECT m FROM Modulos m WHERE m.version = :version"),
    @NamedQuery(name = "Modulos.findByFechaVersion", query = "SELECT m FROM Modulos m WHERE m.fechaVersion = :fechaVersion"),
    @NamedQuery(name = "Modulos.findByAdicional1Nombre", query = "SELECT m FROM Modulos m WHERE m.adicional1Nombre = :adicional1Nombre"),
    @NamedQuery(name = "Modulos.findByAdicional2Nombre", query = "SELECT m FROM Modulos m WHERE m.adicional2Nombre = :adicional2Nombre"),
    @NamedQuery(name = "Modulos.findByAdicional3Nombre", query = "SELECT m FROM Modulos m WHERE m.adicional3Nombre = :adicional3Nombre"),
    @NamedQuery(name = "Modulos.findByAdicional4Nombre", query = "SELECT m FROM Modulos m WHERE m.adicional4Nombre = :adicional4Nombre"),
    @NamedQuery(name = "Modulos.findByAdicional5Nombre", query = "SELECT m FROM Modulos m WHERE m.adicional5Nombre = :adicional5Nombre"),
    @NamedQuery(name = "Modulos.findByAdicional6Nombre", query = "SELECT m FROM Modulos m WHERE m.adicional6Nombre = :adicional6Nombre"),
    @NamedQuery(name = "Modulos.findByAdicional7Nombre", query = "SELECT m FROM Modulos m WHERE m.adicional7Nombre = :adicional7Nombre"),
    @NamedQuery(name = "Modulos.findByAdicional8Nombre", query = "SELECT m FROM Modulos m WHERE m.adicional8Nombre = :adicional8Nombre"),
    @NamedQuery(name = "Modulos.findByAdicional9Nombre", query = "SELECT m FROM Modulos m WHERE m.adicional9Nombre = :adicional9Nombre"),
    @NamedQuery(name = "Modulos.findByAdicional10Nombre", query = "SELECT m FROM Modulos m WHERE m.adicional10Nombre = :adicional10Nombre"),
    @NamedQuery(name = "Modulos.findByAdicional11Nombre", query = "SELECT m FROM Modulos m WHERE m.adicional11Nombre = :adicional11Nombre"),
    @NamedQuery(name = "Modulos.findByUsuarioCrea", query = "SELECT m FROM Modulos m WHERE m.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "Modulos.findByTerminalCrea", query = "SELECT m FROM Modulos m WHERE m.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "Modulos.findByFechaHoraCrea", query = "SELECT m FROM Modulos m WHERE m.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "Modulos.findByUsuarioModifica", query = "SELECT m FROM Modulos m WHERE m.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "Modulos.findByTerminalModifica", query = "SELECT m FROM Modulos m WHERE m.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "Modulos.findByFechaHoraModifica", query = "SELECT m FROM Modulos m WHERE m.fechaHoraModifica = :fechaHoraModifica")})
public class Modulos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 32)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "tipo")
    private String tipo;
    @Size(max = 512)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "activo")
    private boolean activo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "privilegios")
    private String privilegios;
    @Basic(optional = false)
    @NotNull
    @Column(name = "orden")
    private int orden;
    @Size(max = 128)
    @Column(name = "url")
    private String url;
    @Size(max = 32)
    @Column(name = "icono")
    private String icono;
    @Basic(optional = false)
    @NotNull
    @Column(name = "ambiente")
    private int ambiente;
    @Size(max = 8)
    @Column(name = "version")
    private String version;
    @Column(name = "fecha_version")
    @Temporal(TemporalType.DATE)
    private Date fechaVersion;
    @Size(max = 45)
    @Column(name = "adicional1_nombre")
    private String adicional1Nombre;
    @Size(max = 45)
    @Column(name = "adicional2_nombre")
    private String adicional2Nombre;
    @Size(max = 45)
    @Column(name = "adicional3_nombre")
    private String adicional3Nombre;
    @Size(max = 45)
    @Column(name = "adicional4_nombre")
    private String adicional4Nombre;
    @Size(max = 45)
    @Column(name = "adicional5_nombre")
    private String adicional5Nombre;
    @Size(max = 45)
    @Column(name = "adicional6_nombre")
    private String adicional6Nombre;
    @Size(max = 45)
    @Column(name = "adicional7_nombre")
    private String adicional7Nombre;
    @Size(max = 45)
    @Column(name = "adicional8_nombre")
    private String adicional8Nombre;
    @Size(max = 45)
    @Column(name = "adicional9_nombre")
    private String adicional9Nombre;
    @Size(max = 45)
    @Column(name = "adicional10_nombre")
    private String adicional10Nombre;
    @Size(max = 45)
    @Column(name = "adicional11_nombre")
    private String adicional11Nombre;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "modulos", fetch = FetchType.LAZY)
    private List<Permisos> permisosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "modulosId", fetch = FetchType.LAZY)
    private List<ModuloManuales> moduloManualesList;
    @OneToMany(mappedBy = "modulosId", fetch = FetchType.LAZY)
    private List<Modulos> modulosList;
    @JoinColumn(name = "modulos_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Modulos modulosId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "modulosId", fetch = FetchType.LAZY)
    private List<ModuloVersiones> moduloVersionesList;

    public Modulos() {
    }

    public Modulos(Integer id) {
        this.id = id;
    }

    public Modulos(Integer id, String nombre, String tipo, boolean activo, String privilegios, int orden, int ambiente, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.activo = activo;
        this.privilegios = privilegios;
        this.orden = orden;
        this.ambiente = ambiente;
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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public String getPrivilegios() {
        return privilegios;
    }

    public void setPrivilegios(String privilegios) {
        this.privilegios = privilegios;
    }

    public int getOrden() {
        return orden;
    }

    public void setOrden(int orden) {
        this.orden = orden;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getIcono() {
        return icono;
    }

    public void setIcono(String icono) {
        this.icono = icono;
    }

    public int getAmbiente() {
        return ambiente;
    }

    public void setAmbiente(int ambiente) {
        this.ambiente = ambiente;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public Date getFechaVersion() {
        return fechaVersion;
    }

    public void setFechaVersion(Date fechaVersion) {
        this.fechaVersion = fechaVersion;
    }

    public String getAdicional1Nombre() {
        return adicional1Nombre;
    }

    public void setAdicional1Nombre(String adicional1Nombre) {
        this.adicional1Nombre = adicional1Nombre;
    }

    public String getAdicional2Nombre() {
        return adicional2Nombre;
    }

    public void setAdicional2Nombre(String adicional2Nombre) {
        this.adicional2Nombre = adicional2Nombre;
    }

    public String getAdicional3Nombre() {
        return adicional3Nombre;
    }

    public void setAdicional3Nombre(String adicional3Nombre) {
        this.adicional3Nombre = adicional3Nombre;
    }

    public String getAdicional4Nombre() {
        return adicional4Nombre;
    }

    public void setAdicional4Nombre(String adicional4Nombre) {
        this.adicional4Nombre = adicional4Nombre;
    }

    public String getAdicional5Nombre() {
        return adicional5Nombre;
    }

    public void setAdicional5Nombre(String adicional5Nombre) {
        this.adicional5Nombre = adicional5Nombre;
    }

    public String getAdicional6Nombre() {
        return adicional6Nombre;
    }

    public void setAdicional6Nombre(String adicional6Nombre) {
        this.adicional6Nombre = adicional6Nombre;
    }

    public String getAdicional7Nombre() {
        return adicional7Nombre;
    }

    public void setAdicional7Nombre(String adicional7Nombre) {
        this.adicional7Nombre = adicional7Nombre;
    }

    public String getAdicional8Nombre() {
        return adicional8Nombre;
    }

    public void setAdicional8Nombre(String adicional8Nombre) {
        this.adicional8Nombre = adicional8Nombre;
    }

    public String getAdicional9Nombre() {
        return adicional9Nombre;
    }

    public void setAdicional9Nombre(String adicional9Nombre) {
        this.adicional9Nombre = adicional9Nombre;
    }

    public String getAdicional10Nombre() {
        return adicional10Nombre;
    }

    public void setAdicional10Nombre(String adicional10Nombre) {
        this.adicional10Nombre = adicional10Nombre;
    }

    public String getAdicional11Nombre() {
        return adicional11Nombre;
    }

    public void setAdicional11Nombre(String adicional11Nombre) {
        this.adicional11Nombre = adicional11Nombre;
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
    public List<Permisos> getPermisosList() {
        return permisosList;
    }

    public void setPermisosList(List<Permisos> permisosList) {
        this.permisosList = permisosList;
    }

    @XmlTransient
    public List<ModuloManuales> getModuloManualesList() {
        return moduloManualesList;
    }

    public void setModuloManualesList(List<ModuloManuales> moduloManualesList) {
        this.moduloManualesList = moduloManualesList;
    }

    @XmlTransient
    public List<Modulos> getModulosList() {
        return modulosList;
    }

    public void setModulosList(List<Modulos> modulosList) {
        this.modulosList = modulosList;
    }

    public Modulos getModulosId() {
        return modulosId;
    }

    public void setModulosId(Modulos modulosId) {
        this.modulosId = modulosId;
    }

    @XmlTransient
    public List<ModuloVersiones> getModuloVersionesList() {
        return moduloVersionesList;
    }

    public void setModuloVersionesList(List<ModuloVersiones> moduloVersionesList) {
        this.moduloVersionesList = moduloVersionesList;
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
        if (!(object instanceof Modulos)) {
            return false;
        }
        Modulos other = (Modulos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.Modulos[ id=" + id + " ]";
    }
    
}
