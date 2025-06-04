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
@Table(name = "informes")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Informes.findAll", query = "SELECT i FROM Informes i"),
    @NamedQuery(name = "Informes.findById", query = "SELECT i FROM Informes i WHERE i.id = :id"),
    @NamedQuery(name = "Informes.findByNombre", query = "SELECT i FROM Informes i WHERE i.nombre = :nombre"),
    @NamedQuery(name = "Informes.findByDescripcion", query = "SELECT i FROM Informes i WHERE i.descripcion = :descripcion"),
    @NamedQuery(name = "Informes.findByActivo", query = "SELECT i FROM Informes i WHERE i.activo = :activo"),
    @NamedQuery(name = "Informes.findByTipo", query = "SELECT i FROM Informes i WHERE i.tipo = :tipo"),
    @NamedQuery(name = "Informes.findByGrafico", query = "SELECT i FROM Informes i WHERE i.grafico = :grafico"),
    @NamedQuery(name = "Informes.findByFechaHoraProgramado", query = "SELECT i FROM Informes i WHERE i.fechaHoraProgramado = :fechaHoraProgramado"),
    @NamedQuery(name = "Informes.findByDiasPeriodicidad", query = "SELECT i FROM Informes i WHERE i.diasPeriodicidad = :diasPeriodicidad"),
    @NamedQuery(name = "Informes.findByHorasPeriodicidad", query = "SELECT i FROM Informes i WHERE i.horasPeriodicidad = :horasPeriodicidad"),
    @NamedQuery(name = "Informes.findByTablas", query = "SELECT i FROM Informes i WHERE i.tablas = :tablas"),
    @NamedQuery(name = "Informes.findByPreguntas", query = "SELECT i FROM Informes i WHERE i.preguntas = :preguntas"),
    @NamedQuery(name = "Informes.findByEstado", query = "SELECT i FROM Informes i WHERE i.estado = :estado"),
    @NamedQuery(name = "Informes.findByFechaHoraGeneracion", query = "SELECT i FROM Informes i WHERE i.fechaHoraGeneracion = :fechaHoraGeneracion"),
    @NamedQuery(name = "Informes.findByUsuarioCrea", query = "SELECT i FROM Informes i WHERE i.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "Informes.findByTerminalCrea", query = "SELECT i FROM Informes i WHERE i.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "Informes.findByFechaHoraCrea", query = "SELECT i FROM Informes i WHERE i.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "Informes.findByUsuarioModifica", query = "SELECT i FROM Informes i WHERE i.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "Informes.findByTerminalModifica", query = "SELECT i FROM Informes i WHERE i.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "Informes.findByFechaHoraModifica", query = "SELECT i FROM Informes i WHERE i.fechaHoraModifica = :fechaHoraModifica")})
public class Informes implements Serializable {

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
    @Size(min = 1, max = 512)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "activo")
    private boolean activo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo")
    private int tipo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "grafico")
    private boolean grafico;
    @Column(name = "fecha_hora_programado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraProgramado;
    @Size(max = 7)
    @Column(name = "dias_periodicidad")
    private String diasPeriodicidad;
    @Column(name = "horas_periodicidad")
    @Temporal(TemporalType.TIME)
    private Date horasPeriodicidad;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2048)
    @Column(name = "tablas")
    private String tablas;
    @Size(max = 2048)
    @Column(name = "preguntas")
    private String preguntas;
    @Basic(optional = false)
    @NotNull
    @Column(name = "estado")
    private int estado;
    @Column(name = "fecha_hora_generacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraGeneracion;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "informesId", fetch = FetchType.LAZY)
    private List<Campos> camposList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "informesId", fetch = FetchType.LAZY)
    private List<InformesZonas> informesZonasList;
    @JoinColumn(name = "bases_datos_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private BasesDatos basesDatosId;
    @JoinColumn(name = "empresas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Empresas empresasId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "informesId", fetch = FetchType.LAZY)
    private List<HistoricosInforme> historicosInformeList;

    public Informes() {
    }

    public Informes(Integer id) {
        this.id = id;
    }

    public Informes(Integer id, String nombre, String descripcion, boolean activo, int tipo, boolean grafico, String tablas, int estado, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.activo = activo;
        this.tipo = tipo;
        this.grafico = grafico;
        this.tablas = tablas;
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

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public boolean getGrafico() {
        return grafico;
    }

    public void setGrafico(boolean grafico) {
        this.grafico = grafico;
    }

    public Date getFechaHoraProgramado() {
        return fechaHoraProgramado;
    }

    public void setFechaHoraProgramado(Date fechaHoraProgramado) {
        this.fechaHoraProgramado = fechaHoraProgramado;
    }

    public String getDiasPeriodicidad() {
        return diasPeriodicidad;
    }

    public void setDiasPeriodicidad(String diasPeriodicidad) {
        this.diasPeriodicidad = diasPeriodicidad;
    }

    public Date getHorasPeriodicidad() {
        return horasPeriodicidad;
    }

    public void setHorasPeriodicidad(Date horasPeriodicidad) {
        this.horasPeriodicidad = horasPeriodicidad;
    }

    public String getTablas() {
        return tablas;
    }

    public void setTablas(String tablas) {
        this.tablas = tablas;
    }

    public String getPreguntas() {
        return preguntas;
    }

    public void setPreguntas(String preguntas) {
        this.preguntas = preguntas;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public Date getFechaHoraGeneracion() {
        return fechaHoraGeneracion;
    }

    public void setFechaHoraGeneracion(Date fechaHoraGeneracion) {
        this.fechaHoraGeneracion = fechaHoraGeneracion;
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
    public List<Campos> getCamposList() {
        return camposList;
    }

    public void setCamposList(List<Campos> camposList) {
        this.camposList = camposList;
    }

    @XmlTransient
    public List<InformesZonas> getInformesZonasList() {
        return informesZonasList;
    }

    public void setInformesZonasList(List<InformesZonas> informesZonasList) {
        this.informesZonasList = informesZonasList;
    }

    public BasesDatos getBasesDatosId() {
        return basesDatosId;
    }

    public void setBasesDatosId(BasesDatos basesDatosId) {
        this.basesDatosId = basesDatosId;
    }

    public Empresas getEmpresasId() {
        return empresasId;
    }

    public void setEmpresasId(Empresas empresasId) {
        this.empresasId = empresasId;
    }

    @XmlTransient
    public List<HistoricosInforme> getHistoricosInformeList() {
        return historicosInformeList;
    }

    public void setHistoricosInformeList(List<HistoricosInforme> historicosInformeList) {
        this.historicosInformeList = historicosInformeList;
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
        if (!(object instanceof Informes)) {
            return false;
        }
        Informes other = (Informes) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.Informes[ id=" + id + " ]";
    }
    
}
