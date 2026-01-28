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
@Table(name = "gp_tareas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GpTareas.findAll", query = "SELECT g FROM GpTareas g"),
    @NamedQuery(name = "GpTareas.findById", query = "SELECT g FROM GpTareas g WHERE g.id = :id"),
    @NamedQuery(name = "GpTareas.findByGpTareaPlantillasId", query = "SELECT g FROM GpTareas g WHERE g.gpTareaPlantillasId = :gpTareaPlantillasId"),
    @NamedQuery(name = "GpTareas.findByTipoElemento", query = "SELECT g FROM GpTareas g WHERE g.tipoElemento = :tipoElemento"),
    @NamedQuery(name = "GpTareas.findByEstado", query = "SELECT g FROM GpTareas g WHERE g.estado = :estado"),
    @NamedQuery(name = "GpTareas.findByNombre", query = "SELECT g FROM GpTareas g WHERE g.nombre = :nombre"),
    @NamedQuery(name = "GpTareas.findByDescripcion", query = "SELECT g FROM GpTareas g WHERE g.descripcion = :descripcion"),
    @NamedQuery(name = "GpTareas.findByRecurrencia", query = "SELECT g FROM GpTareas g WHERE g.recurrencia = :recurrencia"),
    @NamedQuery(name = "GpTareas.findByRecurrenciaDuracionTarea", query = "SELECT g FROM GpTareas g WHERE g.recurrenciaDuracionTarea = :recurrenciaDuracionTarea"),
    @NamedQuery(name = "GpTareas.findByFechaInicio", query = "SELECT g FROM GpTareas g WHERE g.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "GpTareas.findByFechaFin", query = "SELECT g FROM GpTareas g WHERE g.fechaFin = :fechaFin"),
    @NamedQuery(name = "GpTareas.findByFechaInicioReal", query = "SELECT g FROM GpTareas g WHERE g.fechaInicioReal = :fechaInicioReal"),
    @NamedQuery(name = "GpTareas.findByFechaFinReal", query = "SELECT g FROM GpTareas g WHERE g.fechaFinReal = :fechaFinReal"),
    @NamedQuery(name = "GpTareas.findByMaeEstado", query = "SELECT g FROM GpTareas g WHERE g.maeEstado = :maeEstado"),
    @NamedQuery(name = "GpTareas.findByPriorizacion", query = "SELECT g FROM GpTareas g WHERE g.priorizacion = :priorizacion"),
    @NamedQuery(name = "GpTareas.findByAvance", query = "SELECT g FROM GpTareas g WHERE g.avance = :avance"),
    @NamedQuery(name = "GpTareas.findByFechaLanzamiento", query = "SELECT g FROM GpTareas g WHERE g.fechaLanzamiento = :fechaLanzamiento"),
    @NamedQuery(name = "GpTareas.findByUsuarioCrea", query = "SELECT g FROM GpTareas g WHERE g.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "GpTareas.findByTerminalCrea", query = "SELECT g FROM GpTareas g WHERE g.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "GpTareas.findByFechaHoraCrea", query = "SELECT g FROM GpTareas g WHERE g.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "GpTareas.findByUsuarioModifica", query = "SELECT g FROM GpTareas g WHERE g.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "GpTareas.findByTerminalModifica", query = "SELECT g FROM GpTareas g WHERE g.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "GpTareas.findByFechaHoraModifica", query = "SELECT g FROM GpTareas g WHERE g.fechaHoraModifica = :fechaHoraModifica")})
public class GpTareas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "gp_tarea_plantillas_id")
    private Integer gpTareaPlantillasId;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo_elemento")
    private int tipoElemento;
    @Basic(optional = false)
    @NotNull
    @Column(name = "estado")
    private int estado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 256)
    @Column(name = "nombre")
    private String nombre;
    @Size(max = 2048)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "recurrencia")
    private int recurrencia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "recurrencia_duracion_tarea")
    private int recurrenciaDuracionTarea;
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
    @Column(name = "mae_estado")
    private int maeEstado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "priorizacion")
    private int priorizacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "avance")
    private int avance;
    @Column(name = "fecha_lanzamiento")
    @Temporal(TemporalType.DATE)
    private Date fechaLanzamiento;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "gpTareasId", fetch = FetchType.LAZY)
    private List<GpItems> gpItemsList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "gpTareasId", fetch = FetchType.LAZY)
    private List<GpAdjuntos> gpAdjuntosList;
    @JoinColumn(name = "gp_solicitudes_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private GpSolicitudes gpSolicitudesId;
    @JoinColumn(name = "gp_agrupadores_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GpAgrupadores gpAgrupadoresId;
    @JoinColumn(name = "personas_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private IntPersonas personasId;
    @JoinColumn(name = "personas_id_crea", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private IntPersonas personasIdCrea;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "gpTareasPadreId", fetch = FetchType.LAZY)
    private List<GpTareaDependencias> gpTareaDependenciasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "gpTareasHijoId", fetch = FetchType.LAZY)
    private List<GpTareaDependencias> gpTareaDependenciasList1;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "gpTareasId", fetch = FetchType.LAZY)
    private List<GpActividades> gpActividadesList;

    public GpTareas() {
    }

    public GpTareas(Integer id) {
        this.id = id;
    }

    public GpTareas(Integer id, int tipoElemento, int estado, String nombre, int recurrencia, int recurrenciaDuracionTarea, Date fechaInicio, int maeEstado, int priorizacion, int avance, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.tipoElemento = tipoElemento;
        this.estado = estado;
        this.nombre = nombre;
        this.recurrencia = recurrencia;
        this.recurrenciaDuracionTarea = recurrenciaDuracionTarea;
        this.fechaInicio = fechaInicio;
        this.maeEstado = maeEstado;
        this.priorizacion = priorizacion;
        this.avance = avance;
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

    public Integer getGpTareaPlantillasId() {
        return gpTareaPlantillasId;
    }

    public void setGpTareaPlantillasId(Integer gpTareaPlantillasId) {
        this.gpTareaPlantillasId = gpTareaPlantillasId;
    }

    public int getTipoElemento() {
        return tipoElemento;
    }

    public void setTipoElemento(int tipoElemento) {
        this.tipoElemento = tipoElemento;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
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

    public int getRecurrencia() {
        return recurrencia;
    }

    public void setRecurrencia(int recurrencia) {
        this.recurrencia = recurrencia;
    }

    public int getRecurrenciaDuracionTarea() {
        return recurrenciaDuracionTarea;
    }

    public void setRecurrenciaDuracionTarea(int recurrenciaDuracionTarea) {
        this.recurrenciaDuracionTarea = recurrenciaDuracionTarea;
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

    public int getMaeEstado() {
        return maeEstado;
    }

    public void setMaeEstado(int maeEstado) {
        this.maeEstado = maeEstado;
    }

    public int getPriorizacion() {
        return priorizacion;
    }

    public void setPriorizacion(int priorizacion) {
        this.priorizacion = priorizacion;
    }

    public int getAvance() {
        return avance;
    }

    public void setAvance(int avance) {
        this.avance = avance;
    }

    public Date getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(Date fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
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
    public List<GpItems> getGpItemsList() {
        return gpItemsList;
    }

    public void setGpItemsList(List<GpItems> gpItemsList) {
        this.gpItemsList = gpItemsList;
    }

    @XmlTransient
    public List<GpAdjuntos> getGpAdjuntosList() {
        return gpAdjuntosList;
    }

    public void setGpAdjuntosList(List<GpAdjuntos> gpAdjuntosList) {
        this.gpAdjuntosList = gpAdjuntosList;
    }

    public GpSolicitudes getGpSolicitudesId() {
        return gpSolicitudesId;
    }

    public void setGpSolicitudesId(GpSolicitudes gpSolicitudesId) {
        this.gpSolicitudesId = gpSolicitudesId;
    }

    public GpAgrupadores getGpAgrupadoresId() {
        return gpAgrupadoresId;
    }

    public void setGpAgrupadoresId(GpAgrupadores gpAgrupadoresId) {
        this.gpAgrupadoresId = gpAgrupadoresId;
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

    @XmlTransient
    public List<GpTareaDependencias> getGpTareaDependenciasList() {
        return gpTareaDependenciasList;
    }

    public void setGpTareaDependenciasList(List<GpTareaDependencias> gpTareaDependenciasList) {
        this.gpTareaDependenciasList = gpTareaDependenciasList;
    }

    @XmlTransient
    public List<GpTareaDependencias> getGpTareaDependenciasList1() {
        return gpTareaDependenciasList1;
    }

    public void setGpTareaDependenciasList1(List<GpTareaDependencias> gpTareaDependenciasList1) {
        this.gpTareaDependenciasList1 = gpTareaDependenciasList1;
    }

    @XmlTransient
    public List<GpActividades> getGpActividadesList() {
        return gpActividadesList;
    }

    public void setGpActividadesList(List<GpActividades> gpActividadesList) {
        this.gpActividadesList = gpActividadesList;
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
        if (!(object instanceof GpTareas)) {
            return false;
        }
        GpTareas other = (GpTareas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.GpTareas[ id=" + id + " ]";
    }
    
}
