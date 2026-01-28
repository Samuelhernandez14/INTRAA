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
@Table(name = "tareas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Tareas.findAll", query = "SELECT t FROM Tareas t"),
    @NamedQuery(name = "Tareas.findById", query = "SELECT t FROM Tareas t WHERE t.id = :id"),
    @NamedQuery(name = "Tareas.findByTipoElemento", query = "SELECT t FROM Tareas t WHERE t.tipoElemento = :tipoElemento"),
    @NamedQuery(name = "Tareas.findByEstado", query = "SELECT t FROM Tareas t WHERE t.estado = :estado"),
    @NamedQuery(name = "Tareas.findByNombre", query = "SELECT t FROM Tareas t WHERE t.nombre = :nombre"),
    @NamedQuery(name = "Tareas.findByDescripcion", query = "SELECT t FROM Tareas t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "Tareas.findByRecurrencia", query = "SELECT t FROM Tareas t WHERE t.recurrencia = :recurrencia"),
    @NamedQuery(name = "Tareas.findByFechaInicio", query = "SELECT t FROM Tareas t WHERE t.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "Tareas.findByFechaFin", query = "SELECT t FROM Tareas t WHERE t.fechaFin = :fechaFin"),
    @NamedQuery(name = "Tareas.findByFechaInicioReal", query = "SELECT t FROM Tareas t WHERE t.fechaInicioReal = :fechaInicioReal"),
    @NamedQuery(name = "Tareas.findByFechaFinReal", query = "SELECT t FROM Tareas t WHERE t.fechaFinReal = :fechaFinReal"),
    @NamedQuery(name = "Tareas.findByMaeEstado", query = "SELECT t FROM Tareas t WHERE t.maeEstado = :maeEstado"),
    @NamedQuery(name = "Tareas.findByPriorizacion", query = "SELECT t FROM Tareas t WHERE t.priorizacion = :priorizacion"),
    @NamedQuery(name = "Tareas.findByAvance", query = "SELECT t FROM Tareas t WHERE t.avance = :avance"),
    @NamedQuery(name = "Tareas.findByUsuarioCrea", query = "SELECT t FROM Tareas t WHERE t.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "Tareas.findByTerminalCrea", query = "SELECT t FROM Tareas t WHERE t.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "Tareas.findByFechaHoraCrea", query = "SELECT t FROM Tareas t WHERE t.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "Tareas.findByUsuarioModifica", query = "SELECT t FROM Tareas t WHERE t.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "Tareas.findByTerminalModifica", query = "SELECT t FROM Tareas t WHERE t.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "Tareas.findByFechaHoraModifica", query = "SELECT t FROM Tareas t WHERE t.fechaHoraModifica = :fechaHoraModifica")})
public class Tareas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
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
    @Size(min = 1, max = 64)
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
    @JoinColumn(name = "personas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Personas personasId;
    @JoinColumn(name = "proyectos_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Proyectos proyectosId;
    @OneToMany(mappedBy = "tareasId", fetch = FetchType.LAZY)
    private List<Tareas> tareasList;
    @JoinColumn(name = "tareas_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Tareas tareasId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tareasId", fetch = FetchType.LAZY)
    private List<Actividades> actividadesList;

    public Tareas() {
    }

    public Tareas(Integer id) {
        this.id = id;
    }

    public Tareas(Integer id, int tipoElemento, int estado, String nombre, int recurrencia, Date fechaInicio, int maeEstado, int priorizacion, int avance, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.tipoElemento = tipoElemento;
        this.estado = estado;
        this.nombre = nombre;
        this.recurrencia = recurrencia;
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

    public Personas getPersonasId() {
        return personasId;
    }

    public void setPersonasId(Personas personasId) {
        this.personasId = personasId;
    }

    public Proyectos getProyectosId() {
        return proyectosId;
    }

    public void setProyectosId(Proyectos proyectosId) {
        this.proyectosId = proyectosId;
    }

    @XmlTransient
    public List<Tareas> getTareasList() {
        return tareasList;
    }

    public void setTareasList(List<Tareas> tareasList) {
        this.tareasList = tareasList;
    }

    public Tareas getTareasId() {
        return tareasId;
    }

    public void setTareasId(Tareas tareasId) {
        this.tareasId = tareasId;
    }

    @XmlTransient
    public List<Actividades> getActividadesList() {
        return actividadesList;
    }

    public void setActividadesList(List<Actividades> actividadesList) {
        this.actividadesList = actividadesList;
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
        if (!(object instanceof Tareas)) {
            return false;
        }
        Tareas other = (Tareas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.Tareas[ id=" + id + " ]";
    }
    
}
