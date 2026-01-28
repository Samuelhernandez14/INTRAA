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
@Table(name = "gp_solicitudes")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GpSolicitudes.findAll", query = "SELECT g FROM GpSolicitudes g"),
    @NamedQuery(name = "GpSolicitudes.findById", query = "SELECT g FROM GpSolicitudes g WHERE g.id = :id"),
    @NamedQuery(name = "GpSolicitudes.findByNombre", query = "SELECT g FROM GpSolicitudes g WHERE g.nombre = :nombre"),
    @NamedQuery(name = "GpSolicitudes.findByTipo", query = "SELECT g FROM GpSolicitudes g WHERE g.tipo = :tipo"),
    @NamedQuery(name = "GpSolicitudes.findByQue", query = "SELECT g FROM GpSolicitudes g WHERE g.que = :que"),
    @NamedQuery(name = "GpSolicitudes.findByPara", query = "SELECT g FROM GpSolicitudes g WHERE g.para = :para"),
    @NamedQuery(name = "GpSolicitudes.findByComo", query = "SELECT g FROM GpSolicitudes g WHERE g.como = :como"),
    @NamedQuery(name = "GpSolicitudes.findByCriteriosAceptacion", query = "SELECT g FROM GpSolicitudes g WHERE g.criteriosAceptacion = :criteriosAceptacion"),
    @NamedQuery(name = "GpSolicitudes.findByProcesosAfectados", query = "SELECT g FROM GpSolicitudes g WHERE g.procesosAfectados = :procesosAfectados"),
    @NamedQuery(name = "GpSolicitudes.findByPrioridad", query = "SELECT g FROM GpSolicitudes g WHERE g.prioridad = :prioridad"),
    @NamedQuery(name = "GpSolicitudes.findByMaeEstado", query = "SELECT g FROM GpSolicitudes g WHERE g.maeEstado = :maeEstado"),
    @NamedQuery(name = "GpSolicitudes.findByOrden", query = "SELECT g FROM GpSolicitudes g WHERE g.orden = :orden"),
    @NamedQuery(name = "GpSolicitudes.findByUsuarioCrear", query = "SELECT g FROM GpSolicitudes g WHERE g.usuarioCrear = :usuarioCrear"),
    @NamedQuery(name = "GpSolicitudes.findByTerminalCrea", query = "SELECT g FROM GpSolicitudes g WHERE g.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "GpSolicitudes.findByFechaHoraCrea", query = "SELECT g FROM GpSolicitudes g WHERE g.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "GpSolicitudes.findByUsuarioModifica", query = "SELECT g FROM GpSolicitudes g WHERE g.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "GpSolicitudes.findByTerminalModifica", query = "SELECT g FROM GpSolicitudes g WHERE g.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "GpSolicitudes.findByFechaHoraModifica", query = "SELECT g FROM GpSolicitudes g WHERE g.fechaHoraModifica = :fechaHoraModifica")})
public class GpSolicitudes implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 256)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo")
    private int tipo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2048)
    @Column(name = "que")
    private String que;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2048)
    @Column(name = "para")
    private String para;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 4096)
    @Column(name = "como")
    private String como;
    @Size(max = 2048)
    @Column(name = "criterios_aceptacion")
    private String criteriosAceptacion;
    @Size(max = 1024)
    @Column(name = "procesos_afectados")
    private String procesosAfectados;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prioridad")
    private int prioridad;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_estado")
    private int maeEstado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "orden")
    private int orden;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "usuario_crear")
    private String usuarioCrear;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "gpSolicitudesId", fetch = FetchType.LAZY)
    private List<GpSolicitudHistoricos> gpSolicitudHistoricosList;
    @OneToMany(mappedBy = "gpSolicitudesId", fetch = FetchType.LAZY)
    private List<GpTareas> gpTareasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "gpSolicitudesId", fetch = FetchType.LAZY)
    private List<GpSolicitudAdjuntos> gpSolicitudAdjuntosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "gpSolicitudesId", fetch = FetchType.LAZY)
    private List<GpSolicitudComentartios> gpSolicitudComentartiosList;
    @JoinColumn(name = "gp_sprints_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private GpSprints gpSprintsId;
    @JoinColumn(name = "asignado_personas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntPersonas asignadoPersonasId;
    @JoinColumn(name = "solicitante_personas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntPersonas solicitantePersonasId;
    @JoinColumn(name = "sistema_personas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntPersonas sistemaPersonasId;
    @JoinColumn(name = "directivo_personas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntPersonas directivoPersonasId;
    @JoinColumn(name = "sistema_modulos_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private IntSistemaModulos sistemaModulosId;
    @JoinColumn(name = "sistemas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntSistemas sistemasId;

    public GpSolicitudes() {
    }

    public GpSolicitudes(Integer id) {
        this.id = id;
    }

    public GpSolicitudes(Integer id, String nombre, int tipo, String que, String para, String como, int prioridad, int maeEstado, int orden, String usuarioCrear, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.que = que;
        this.para = para;
        this.como = como;
        this.prioridad = prioridad;
        this.maeEstado = maeEstado;
        this.orden = orden;
        this.usuarioCrear = usuarioCrear;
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

    public String getQue() {
        return que;
    }

    public void setQue(String que) {
        this.que = que;
    }

    public String getPara() {
        return para;
    }

    public void setPara(String para) {
        this.para = para;
    }

    public String getComo() {
        return como;
    }

    public void setComo(String como) {
        this.como = como;
    }

    public String getCriteriosAceptacion() {
        return criteriosAceptacion;
    }

    public void setCriteriosAceptacion(String criteriosAceptacion) {
        this.criteriosAceptacion = criteriosAceptacion;
    }

    public String getProcesosAfectados() {
        return procesosAfectados;
    }

    public void setProcesosAfectados(String procesosAfectados) {
        this.procesosAfectados = procesosAfectados;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    public int getMaeEstado() {
        return maeEstado;
    }

    public void setMaeEstado(int maeEstado) {
        this.maeEstado = maeEstado;
    }

    public int getOrden() {
        return orden;
    }

    public void setOrden(int orden) {
        this.orden = orden;
    }

    public String getUsuarioCrear() {
        return usuarioCrear;
    }

    public void setUsuarioCrear(String usuarioCrear) {
        this.usuarioCrear = usuarioCrear;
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
    public List<GpSolicitudHistoricos> getGpSolicitudHistoricosList() {
        return gpSolicitudHistoricosList;
    }

    public void setGpSolicitudHistoricosList(List<GpSolicitudHistoricos> gpSolicitudHistoricosList) {
        this.gpSolicitudHistoricosList = gpSolicitudHistoricosList;
    }

    @XmlTransient
    public List<GpTareas> getGpTareasList() {
        return gpTareasList;
    }

    public void setGpTareasList(List<GpTareas> gpTareasList) {
        this.gpTareasList = gpTareasList;
    }

    @XmlTransient
    public List<GpSolicitudAdjuntos> getGpSolicitudAdjuntosList() {
        return gpSolicitudAdjuntosList;
    }

    public void setGpSolicitudAdjuntosList(List<GpSolicitudAdjuntos> gpSolicitudAdjuntosList) {
        this.gpSolicitudAdjuntosList = gpSolicitudAdjuntosList;
    }

    @XmlTransient
    public List<GpSolicitudComentartios> getGpSolicitudComentartiosList() {
        return gpSolicitudComentartiosList;
    }

    public void setGpSolicitudComentartiosList(List<GpSolicitudComentartios> gpSolicitudComentartiosList) {
        this.gpSolicitudComentartiosList = gpSolicitudComentartiosList;
    }

    public GpSprints getGpSprintsId() {
        return gpSprintsId;
    }

    public void setGpSprintsId(GpSprints gpSprintsId) {
        this.gpSprintsId = gpSprintsId;
    }

    public IntPersonas getAsignadoPersonasId() {
        return asignadoPersonasId;
    }

    public void setAsignadoPersonasId(IntPersonas asignadoPersonasId) {
        this.asignadoPersonasId = asignadoPersonasId;
    }

    public IntPersonas getSolicitantePersonasId() {
        return solicitantePersonasId;
    }

    public void setSolicitantePersonasId(IntPersonas solicitantePersonasId) {
        this.solicitantePersonasId = solicitantePersonasId;
    }

    public IntPersonas getSistemaPersonasId() {
        return sistemaPersonasId;
    }

    public void setSistemaPersonasId(IntPersonas sistemaPersonasId) {
        this.sistemaPersonasId = sistemaPersonasId;
    }

    public IntPersonas getDirectivoPersonasId() {
        return directivoPersonasId;
    }

    public void setDirectivoPersonasId(IntPersonas directivoPersonasId) {
        this.directivoPersonasId = directivoPersonasId;
    }

    public IntSistemaModulos getSistemaModulosId() {
        return sistemaModulosId;
    }

    public void setSistemaModulosId(IntSistemaModulos sistemaModulosId) {
        this.sistemaModulosId = sistemaModulosId;
    }

    public IntSistemas getSistemasId() {
        return sistemasId;
    }

    public void setSistemasId(IntSistemas sistemasId) {
        this.sistemasId = sistemasId;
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
        if (!(object instanceof GpSolicitudes)) {
            return false;
        }
        GpSolicitudes other = (GpSolicitudes) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.GpSolicitudes[ id=" + id + " ]";
    }
    
}
