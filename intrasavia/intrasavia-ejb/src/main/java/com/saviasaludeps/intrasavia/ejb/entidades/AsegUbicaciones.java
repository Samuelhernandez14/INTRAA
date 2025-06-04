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
@Table(name = "aseg_ubicaciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AsegUbicaciones.findAll", query = "SELECT a FROM AsegUbicaciones a"),
    @NamedQuery(name = "AsegUbicaciones.findById", query = "SELECT a FROM AsegUbicaciones a WHERE a.id = :id"),
    @NamedQuery(name = "AsegUbicaciones.findByNombre", query = "SELECT a FROM AsegUbicaciones a WHERE a.nombre = :nombre"),
    @NamedQuery(name = "AsegUbicaciones.findByTipo", query = "SELECT a FROM AsegUbicaciones a WHERE a.tipo = :tipo"),
    @NamedQuery(name = "AsegUbicaciones.findByCobertura", query = "SELECT a FROM AsegUbicaciones a WHERE a.cobertura = :cobertura"),
    @NamedQuery(name = "AsegUbicaciones.findByDescripcion", query = "SELECT a FROM AsegUbicaciones a WHERE a.descripcion = :descripcion"),
    @NamedQuery(name = "AsegUbicaciones.findByPrefijo", query = "SELECT a FROM AsegUbicaciones a WHERE a.prefijo = :prefijo"),
    @NamedQuery(name = "AsegUbicaciones.findByIndicativo", query = "SELECT a FROM AsegUbicaciones a WHERE a.indicativo = :indicativo"),
    @NamedQuery(name = "AsegUbicaciones.findByCodigoPostal", query = "SELECT a FROM AsegUbicaciones a WHERE a.codigoPostal = :codigoPostal"),
    @NamedQuery(name = "AsegUbicaciones.findByGpsCoordenadas", query = "SELECT a FROM AsegUbicaciones a WHERE a.gpsCoordenadas = :gpsCoordenadas"),
    @NamedQuery(name = "AsegUbicaciones.findByGpsProfundidad", query = "SELECT a FROM AsegUbicaciones a WHERE a.gpsProfundidad = :gpsProfundidad"),
    @NamedQuery(name = "AsegUbicaciones.findByZonasHorariasId", query = "SELECT a FROM AsegUbicaciones a WHERE a.zonasHorariasId = :zonasHorariasId"),
    @NamedQuery(name = "AsegUbicaciones.findByUsuarioCrea", query = "SELECT a FROM AsegUbicaciones a WHERE a.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "AsegUbicaciones.findByTerminalCrea", query = "SELECT a FROM AsegUbicaciones a WHERE a.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "AsegUbicaciones.findByFechaHoraCrea", query = "SELECT a FROM AsegUbicaciones a WHERE a.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "AsegUbicaciones.findByUsuarioModifica", query = "SELECT a FROM AsegUbicaciones a WHERE a.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "AsegUbicaciones.findByTerminalModifica", query = "SELECT a FROM AsegUbicaciones a WHERE a.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "AsegUbicaciones.findByFechaHoraModifica", query = "SELECT a FROM AsegUbicaciones a WHERE a.fechaHoraModifica = :fechaHoraModifica")})
public class AsegUbicaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo")
    private int tipo;
    @Column(name = "cobertura")
    private Boolean cobertura;
    @Size(max = 512)
    @Column(name = "descripcion")
    private String descripcion;
    @Size(max = 5)
    @Column(name = "prefijo")
    private String prefijo;
    @Size(max = 5)
    @Column(name = "indicativo")
    private String indicativo;
    @Size(max = 8)
    @Column(name = "codigo_postal")
    private String codigoPostal;
    @Size(max = 64)
    @Column(name = "gps_coordenadas")
    private String gpsCoordenadas;
    @Column(name = "gps_profundidad")
    private Integer gpsProfundidad;
    @Column(name = "zonas_horarias_id")
    private Integer zonasHorariasId;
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
    @Size(max = 15)
    @Column(name = "terminal_modifica")
    private String terminalModifica;
    @Column(name = "fecha_hora_modifica")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraModifica;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "ubicacionesId", fetch = FetchType.LAZY)
    private List<AsegPortabilidades> asegPortabilidadesList;
    @OneToMany(mappedBy = "ubicacionesId", fetch = FetchType.LAZY)
    private List<AsegUbicaciones> asegUbicacionesList;
    @JoinColumn(name = "ubicaciones_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private AsegUbicaciones ubicacionesId;
    @OneToMany(mappedBy = "nacimientoUbicacionesId", fetch = FetchType.LAZY)
    private List<AsegAfiliados> asegAfiliadosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "afiliacionUbicacionesId", fetch = FetchType.LAZY)
    private List<AsegAfiliados> asegAfiliadosList1;
    @OneToMany(mappedBy = "residenciaUbicacionId", fetch = FetchType.LAZY)
    private List<AsegAfiliados> asegAfiliadosList2;

    public AsegUbicaciones() {
    }

    public AsegUbicaciones(Integer id) {
        this.id = id;
    }

    public AsegUbicaciones(Integer id, String nombre, int tipo, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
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

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public Boolean getCobertura() {
        return cobertura;
    }

    public void setCobertura(Boolean cobertura) {
        this.cobertura = cobertura;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPrefijo() {
        return prefijo;
    }

    public void setPrefijo(String prefijo) {
        this.prefijo = prefijo;
    }

    public String getIndicativo() {
        return indicativo;
    }

    public void setIndicativo(String indicativo) {
        this.indicativo = indicativo;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getGpsCoordenadas() {
        return gpsCoordenadas;
    }

    public void setGpsCoordenadas(String gpsCoordenadas) {
        this.gpsCoordenadas = gpsCoordenadas;
    }

    public Integer getGpsProfundidad() {
        return gpsProfundidad;
    }

    public void setGpsProfundidad(Integer gpsProfundidad) {
        this.gpsProfundidad = gpsProfundidad;
    }

    public Integer getZonasHorariasId() {
        return zonasHorariasId;
    }

    public void setZonasHorariasId(Integer zonasHorariasId) {
        this.zonasHorariasId = zonasHorariasId;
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
    public List<AsegPortabilidades> getAsegPortabilidadesList() {
        return asegPortabilidadesList;
    }

    public void setAsegPortabilidadesList(List<AsegPortabilidades> asegPortabilidadesList) {
        this.asegPortabilidadesList = asegPortabilidadesList;
    }

    @XmlTransient
    public List<AsegUbicaciones> getAsegUbicacionesList() {
        return asegUbicacionesList;
    }

    public void setAsegUbicacionesList(List<AsegUbicaciones> asegUbicacionesList) {
        this.asegUbicacionesList = asegUbicacionesList;
    }

    public AsegUbicaciones getUbicacionesId() {
        return ubicacionesId;
    }

    public void setUbicacionesId(AsegUbicaciones ubicacionesId) {
        this.ubicacionesId = ubicacionesId;
    }

    @XmlTransient
    public List<AsegAfiliados> getAsegAfiliadosList() {
        return asegAfiliadosList;
    }

    public void setAsegAfiliadosList(List<AsegAfiliados> asegAfiliadosList) {
        this.asegAfiliadosList = asegAfiliadosList;
    }

    @XmlTransient
    public List<AsegAfiliados> getAsegAfiliadosList1() {
        return asegAfiliadosList1;
    }

    public void setAsegAfiliadosList1(List<AsegAfiliados> asegAfiliadosList1) {
        this.asegAfiliadosList1 = asegAfiliadosList1;
    }

    @XmlTransient
    public List<AsegAfiliados> getAsegAfiliadosList2() {
        return asegAfiliadosList2;
    }

    public void setAsegAfiliadosList2(List<AsegAfiliados> asegAfiliadosList2) {
        this.asegAfiliadosList2 = asegAfiliadosList2;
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
        if (!(object instanceof AsegUbicaciones)) {
            return false;
        }
        AsegUbicaciones other = (AsegUbicaciones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.AsegUbicaciones[ id=" + id + " ]";
    }
    
}
