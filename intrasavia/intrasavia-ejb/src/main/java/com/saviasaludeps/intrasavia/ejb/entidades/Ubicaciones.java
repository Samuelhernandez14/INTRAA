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
 * @author jyperez
 */
@Entity
@Table(name = "ubicaciones")
@XmlRootElement
@NamedQueries({
<<<<<<< intrasavia/intrasavia-ejb/src/main/java/com/saviasaludeps/intrasavia/ejb/entidades/Ubicaciones.java
    @NamedQuery(name = "Ubicaciones.findAll", query = "SELECT u FROM Ubicaciones u"),
    @NamedQuery(name = "Ubicaciones.findById", query = "SELECT u FROM Ubicaciones u WHERE u.id = :id"),
    @NamedQuery(name = "Ubicaciones.findByNombre", query = "SELECT u FROM Ubicaciones u WHERE u.nombre = :nombre"),
    @NamedQuery(name = "Ubicaciones.findByTipo", query = "SELECT u FROM Ubicaciones u WHERE u.tipo = :tipo"),
    @NamedQuery(name = "Ubicaciones.findByDescripcion", query = "SELECT u FROM Ubicaciones u WHERE u.descripcion = :descripcion"),
    @NamedQuery(name = "Ubicaciones.findByPrefijo", query = "SELECT u FROM Ubicaciones u WHERE u.prefijo = :prefijo"),
    @NamedQuery(name = "Ubicaciones.findByIndicativo", query = "SELECT u FROM Ubicaciones u WHERE u.indicativo = :indicativo"),
    @NamedQuery(name = "Ubicaciones.findByCodigoPostal", query = "SELECT u FROM Ubicaciones u WHERE u.codigoPostal = :codigoPostal"),
    @NamedQuery(name = "Ubicaciones.findByGpsCoordenadas", query = "SELECT u FROM Ubicaciones u WHERE u.gpsCoordenadas = :gpsCoordenadas"),
    @NamedQuery(name = "Ubicaciones.findByGpsProfundidad", query = "SELECT u FROM Ubicaciones u WHERE u.gpsProfundidad = :gpsProfundidad"),
    @NamedQuery(name = "Ubicaciones.findByUsuarioCrea", query = "SELECT u FROM Ubicaciones u WHERE u.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "Ubicaciones.findByTerminalCrea", query = "SELECT u FROM Ubicaciones u WHERE u.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "Ubicaciones.findByFechaHoraCrea", query = "SELECT u FROM Ubicaciones u WHERE u.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "Ubicaciones.findByUsuarioModifica", query = "SELECT u FROM Ubicaciones u WHERE u.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "Ubicaciones.findByTerminalModifica", query = "SELECT u FROM Ubicaciones u WHERE u.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "Ubicaciones.findByFechaHoraModifica", query = "SELECT u FROM Ubicaciones u WHERE u.fechaHoraModifica = :fechaHoraModifica"),
    @NamedQuery(name = "Ubicaciones.findByCobertura", query = "SELECT u FROM Ubicaciones u WHERE u.cobertura = :cobertura")})
=======
    @NamedQuery(name = "Ubicaciones.findAll", query = "SELECT u FROM Ubicaciones u")
    , @NamedQuery(name = "Ubicaciones.findById", query = "SELECT u FROM Ubicaciones u WHERE u.id = :id")
    , @NamedQuery(name = "Ubicaciones.findByNombre", query = "SELECT u FROM Ubicaciones u WHERE u.nombre = :nombre")
    , @NamedQuery(name = "Ubicaciones.findByTipo", query = "SELECT u FROM Ubicaciones u WHERE u.tipo = :tipo")
    , @NamedQuery(name = "Ubicaciones.findByDescripcion", query = "SELECT u FROM Ubicaciones u WHERE u.descripcion = :descripcion")
    , @NamedQuery(name = "Ubicaciones.findByPrefijo", query = "SELECT u FROM Ubicaciones u WHERE u.prefijo = :prefijo")
    , @NamedQuery(name = "Ubicaciones.findByIndicativo", query = "SELECT u FROM Ubicaciones u WHERE u.indicativo = :indicativo")
    , @NamedQuery(name = "Ubicaciones.findByCodigoPostal", query = "SELECT u FROM Ubicaciones u WHERE u.codigoPostal = :codigoPostal")
    , @NamedQuery(name = "Ubicaciones.findByGpsCoordenadas", query = "SELECT u FROM Ubicaciones u WHERE u.gpsCoordenadas = :gpsCoordenadas")
    , @NamedQuery(name = "Ubicaciones.findByGpsProfundidad", query = "SELECT u FROM Ubicaciones u WHERE u.gpsProfundidad = :gpsProfundidad")
    , @NamedQuery(name = "Ubicaciones.findByUsuarioCrea", query = "SELECT u FROM Ubicaciones u WHERE u.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "Ubicaciones.findByTerminalCrea", query = "SELECT u FROM Ubicaciones u WHERE u.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "Ubicaciones.findByFechaHoraCrea", query = "SELECT u FROM Ubicaciones u WHERE u.fechaHoraCrea = :fechaHoraCrea")
    , @NamedQuery(name = "Ubicaciones.findByUsuarioModifica", query = "SELECT u FROM Ubicaciones u WHERE u.usuarioModifica = :usuarioModifica")
    , @NamedQuery(name = "Ubicaciones.findByTerminalModifica", query = "SELECT u FROM Ubicaciones u WHERE u.terminalModifica = :terminalModifica")
    , @NamedQuery(name = "Ubicaciones.findByFechaHoraModifica", query = "SELECT u FROM Ubicaciones u WHERE u.fechaHoraModifica = :fechaHoraModifica")
    , @NamedQuery(name = "Ubicaciones.findByCobertura", query = "SELECT u FROM Ubicaciones u WHERE u.cobertura = :cobertura")})
>>>>>>> intrasavia/intrasavia-ejb/src/main/java/com/saviasaludeps/intrasavia/ejb/entidades/Ubicaciones.java
public class Ubicaciones implements Serializable {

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
    @Column(name = "cobertura")
    private Boolean cobertura;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "ubicacionesId")
    private List<AsegPortabilidad> asegPortabilidadList;
    @OneToMany(mappedBy = "nacimientoUbicacionesId")
    private List<AsegAfiliados> asegAfiliadosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "afiliacionUbicacionesId")
    private List<AsegAfiliados> asegAfiliadosList1;
    @OneToMany(mappedBy = "ubicacionesId")
    private List<Ubicaciones> ubicacionesList;
    @JoinColumn(name = "ubicaciones_id", referencedColumnName = "id")
    @ManyToOne
    private Ubicaciones ubicacionesId;
    @JoinColumn(name = "zonas_horarias_id", referencedColumnName = "id")
    @ManyToOne
    private ZonasHorarias zonasHorariasId;

    public Ubicaciones() {
    }

    public Ubicaciones(Integer id) {
        this.id = id;
    }

    public Ubicaciones(Integer id, String nombre, int tipo, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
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

    public Boolean getCobertura() {
        return cobertura;
<<<<<<< intrasavia/intrasavia-ejb/src/main/java/com/saviasaludeps/intrasavia/ejb/entidades/Ubicaciones.java
=======
    }

    public void setCobertura(Boolean cobertura) {
        this.cobertura = cobertura;
    }

    @XmlTransient
    public List<Sedes> getSedesList() {
        return sedesList;
    }

    public void setSedesList(List<Sedes> sedesList) {
        this.sedesList = sedesList;
    }

    @XmlTransient
    public List<Proveedores> getProveedoresList() {
        return proveedoresList;
    }

    public void setProveedoresList(List<Proveedores> proveedoresList) {
        this.proveedoresList = proveedoresList;
    }

    @XmlTransient
    public List<FeProveedores> getFeProveedoresList() {
        return feProveedoresList;
    }

    public void setFeProveedoresList(List<FeProveedores> feProveedoresList) {
        this.feProveedoresList = feProveedoresList;
    }

    @XmlTransient
    public List<GsZonas> getGsZonasList() {
        return gsZonasList;
>>>>>>> intrasavia/intrasavia-ejb/src/main/java/com/saviasaludeps/intrasavia/ejb/entidades/Ubicaciones.java
    }

    public void setCobertura(Boolean cobertura) {
        this.cobertura = cobertura;
    }

    @XmlTransient
    public List<AsegPortabilidad> getAsegPortabilidadList() {
        return asegPortabilidadList;
    }

    public void setAsegPortabilidadList(List<AsegPortabilidad> asegPortabilidadList) {
        this.asegPortabilidadList = asegPortabilidadList;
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
    public List<Ubicaciones> getUbicacionesList() {
        return ubicacionesList;
    }

    public void setUbicacionesList(List<Ubicaciones> ubicacionesList) {
        this.ubicacionesList = ubicacionesList;
    }

    public Ubicaciones getUbicacionesId() {
        return ubicacionesId;
    }

    public void setUbicacionesId(Ubicaciones ubicacionesId) {
        this.ubicacionesId = ubicacionesId;
    }

    public ZonasHorarias getZonasHorariasId() {
        return zonasHorariasId;
    }

    public void setZonasHorariasId(ZonasHorarias zonasHorariasId) {
        this.zonasHorariasId = zonasHorariasId;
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
        if (!(object instanceof Ubicaciones)) {
            return false;
        }
        Ubicaciones other = (Ubicaciones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.Ubicaciones[ id=" + id + " ]";
    }
    
}
