/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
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
@Table(name = "gp_proyectos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GpProyectos.findAll", query = "SELECT g FROM GpProyectos g"),
    @NamedQuery(name = "GpProyectos.findById", query = "SELECT g FROM GpProyectos g WHERE g.id = :id"),
    @NamedQuery(name = "GpProyectos.findByTipoGenerico", query = "SELECT g FROM GpProyectos g WHERE g.tipoGenerico = :tipoGenerico"),
    @NamedQuery(name = "GpProyectos.findByNombre", query = "SELECT g FROM GpProyectos g WHERE g.nombre = :nombre"),
    @NamedQuery(name = "GpProyectos.findByDescripcion", query = "SELECT g FROM GpProyectos g WHERE g.descripcion = :descripcion"),
    @NamedQuery(name = "GpProyectos.findByFechaInicio", query = "SELECT g FROM GpProyectos g WHERE g.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "GpProyectos.findByFechaFin", query = "SELECT g FROM GpProyectos g WHERE g.fechaFin = :fechaFin"),
    @NamedQuery(name = "GpProyectos.findByFechaInicioReal", query = "SELECT g FROM GpProyectos g WHERE g.fechaInicioReal = :fechaInicioReal"),
    @NamedQuery(name = "GpProyectos.findByFechaFinReal", query = "SELECT g FROM GpProyectos g WHERE g.fechaFinReal = :fechaFinReal"),
    @NamedQuery(name = "GpProyectos.findByAvance", query = "SELECT g FROM GpProyectos g WHERE g.avance = :avance"),
    @NamedQuery(name = "GpProyectos.findByCosto", query = "SELECT g FROM GpProyectos g WHERE g.costo = :costo"),
    @NamedQuery(name = "GpProyectos.findByEstado", query = "SELECT g FROM GpProyectos g WHERE g.estado = :estado"),
    @NamedQuery(name = "GpProyectos.findByUsuarioCrea", query = "SELECT g FROM GpProyectos g WHERE g.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "GpProyectos.findByTerminalCrea", query = "SELECT g FROM GpProyectos g WHERE g.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "GpProyectos.findByFechaHoraCrea", query = "SELECT g FROM GpProyectos g WHERE g.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "GpProyectos.findByUsuarioModifica", query = "SELECT g FROM GpProyectos g WHERE g.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "GpProyectos.findByTerminalModifica", query = "SELECT g FROM GpProyectos g WHERE g.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "GpProyectos.findByFechaHoraModifica", query = "SELECT g FROM GpProyectos g WHERE g.fechaHoraModifica = :fechaHoraModifica")})
public class GpProyectos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo_generico")
    private boolean tipoGenerico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 256)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2048)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_inicio")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Column(name = "fecha_fin")
    @Temporal(TemporalType.DATE)
    private Date fechaFin;
    @Column(name = "fecha_inicio_real")
    @Temporal(TemporalType.DATE)
    private Date fechaInicioReal;
    @Column(name = "fecha_fin_real")
    @Temporal(TemporalType.DATE)
    private Date fechaFinReal;
    @Basic(optional = false)
    @NotNull
    @Column(name = "avance")
    private int avance;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "costo")
    private BigDecimal costo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "estado")
    private int estado;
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
    @JoinColumn(name = "areas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntAreas areasId;
    @JoinColumn(name = "empresas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GnEmpresas empresasId;
    @JoinColumn(name = "pc_contratos_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private PcContratos pcContratosId;
    @JoinColumn(name = "personas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntPersonas personasId;
    @JoinColumn(name = "personas_id_crea", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private IntPersonas personasIdCrea;
    @JoinColumn(name = "proveedores_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private IntProveedores proveedoresId;
    @JoinColumn(name = "sistemas_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private IntSistemas sistemasId;
    @OneToMany(mappedBy = "gpProyectosId", fetch = FetchType.LAZY)
    private List<GpAgrupadores> gpAgrupadoresList;

    public GpProyectos() {
    }

    public GpProyectos(Integer id) {
        this.id = id;
    }

    public GpProyectos(Integer id, boolean tipoGenerico, String nombre, String descripcion, Date fechaInicio, int avance, BigDecimal costo, int estado, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.tipoGenerico = tipoGenerico;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.avance = avance;
        this.costo = costo;
        this.estado = estado;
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

    public boolean getTipoGenerico() {
        return tipoGenerico;
    }

    public void setTipoGenerico(boolean tipoGenerico) {
        this.tipoGenerico = tipoGenerico;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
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

    public Date getFechaInicioReal() {
        return fechaInicioReal;
    }

    public void setFechaInicioReal(Date fechaInicioReal) {
        this.fechaInicioReal = fechaInicioReal;
    }

    public Date getFechaFinReal() {
        return fechaFinReal;
    }

    public void setFechaFinReal(Date fechaFinReal) {
        this.fechaFinReal = fechaFinReal;
    }

    public int getAvance() {
        return avance;
    }

    public void setAvance(int avance) {
        this.avance = avance;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    public void setCosto(BigDecimal costo) {
        this.costo = costo;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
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

    public PcContratos getPcContratosId() {
        return pcContratosId;
    }

    public void setPcContratosId(PcContratos pcContratosId) {
        this.pcContratosId = pcContratosId;
    }

    public IntPersonas getPersonasId() {
        return personasId;
    }

    public void setPersonasId(IntPersonas personasId) {
        this.personasId = personasId;
    }

    public IntPersonas getPersonasIdCrea() {
        return personasIdCrea;
    }

    public void setPersonasIdCrea(IntPersonas personasIdCrea) {
        this.personasIdCrea = personasIdCrea;
    }

    public IntProveedores getProveedoresId() {
        return proveedoresId;
    }

    public void setProveedoresId(IntProveedores proveedoresId) {
        this.proveedoresId = proveedoresId;
    }

    public IntSistemas getSistemasId() {
        return sistemasId;
    }

    public void setSistemasId(IntSistemas sistemasId) {
        this.sistemasId = sistemasId;
    }

    @XmlTransient
    public List<GpAgrupadores> getGpAgrupadoresList() {
        return gpAgrupadoresList;
    }

    public void setGpAgrupadoresList(List<GpAgrupadores> gpAgrupadoresList) {
        this.gpAgrupadoresList = gpAgrupadoresList;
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
        if (!(object instanceof GpProyectos)) {
            return false;
        }
        GpProyectos other = (GpProyectos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.GpProyectos[ id=" + id + " ]";
    }
    
}
