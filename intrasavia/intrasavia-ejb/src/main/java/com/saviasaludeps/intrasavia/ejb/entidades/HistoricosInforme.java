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
@Table(name = "historicos_informe")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "HistoricosInforme.findAll", query = "SELECT h FROM HistoricosInforme h"),
    @NamedQuery(name = "HistoricosInforme.findById", query = "SELECT h FROM HistoricosInforme h WHERE h.id = :id"),
    @NamedQuery(name = "HistoricosInforme.findByNombreInforme", query = "SELECT h FROM HistoricosInforme h WHERE h.nombreInforme = :nombreInforme"),
    @NamedQuery(name = "HistoricosInforme.findByEstado", query = "SELECT h FROM HistoricosInforme h WHERE h.estado = :estado"),
    @NamedQuery(name = "HistoricosInforme.findByRegistrosTotal", query = "SELECT h FROM HistoricosInforme h WHERE h.registrosTotal = :registrosTotal"),
    @NamedQuery(name = "HistoricosInforme.findByRegistrosProcesados", query = "SELECT h FROM HistoricosInforme h WHERE h.registrosProcesados = :registrosProcesados"),
    @NamedQuery(name = "HistoricosInforme.findByFechaHoraInicio", query = "SELECT h FROM HistoricosInforme h WHERE h.fechaHoraInicio = :fechaHoraInicio"),
    @NamedQuery(name = "HistoricosInforme.findByFechaHoraFin", query = "SELECT h FROM HistoricosInforme h WHERE h.fechaHoraFin = :fechaHoraFin"),
    @NamedQuery(name = "HistoricosInforme.findByRegistros", query = "SELECT h FROM HistoricosInforme h WHERE h.registros = :registros"),
    @NamedQuery(name = "HistoricosInforme.findByDescripcionProceso", query = "SELECT h FROM HistoricosInforme h WHERE h.descripcionProceso = :descripcionProceso"),
    @NamedQuery(name = "HistoricosInforme.findByUsuarioCrea", query = "SELECT h FROM HistoricosInforme h WHERE h.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "HistoricosInforme.findByTerminalCrea", query = "SELECT h FROM HistoricosInforme h WHERE h.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "HistoricosInforme.findByFechaHoraCrea", query = "SELECT h FROM HistoricosInforme h WHERE h.fechaHoraCrea = :fechaHoraCrea")})
public class HistoricosInforme implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 32)
    @Column(name = "nombre_informe")
    private String nombreInforme;
    @Basic(optional = false)
    @NotNull
    @Column(name = "estado")
    private int estado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "registros_total")
    private int registrosTotal;
    @Basic(optional = false)
    @NotNull
    @Column(name = "registros_procesados")
    private int registrosProcesados;
    @Column(name = "fecha_hora_inicio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraInicio;
    @Column(name = "fecha_hora_fin")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraFin;
    @Basic(optional = false)
    @NotNull
    @Column(name = "registros")
    private int registros;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2048)
    @Column(name = "descripcion_proceso")
    private String descripcionProceso;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "historicosInformeId", fetch = FetchType.LAZY)
    private List<ArchivosInforme> archivosInformeList;
    @JoinColumn(name = "informes_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Informes informesId;

    public HistoricosInforme() {
    }

    public HistoricosInforme(Integer id) {
        this.id = id;
    }

    public HistoricosInforme(Integer id, String nombreInforme, int estado, int registrosTotal, int registrosProcesados, int registros, String descripcionProceso, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombreInforme = nombreInforme;
        this.estado = estado;
        this.registrosTotal = registrosTotal;
        this.registrosProcesados = registrosProcesados;
        this.registros = registros;
        this.descripcionProceso = descripcionProceso;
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

    public String getNombreInforme() {
        return nombreInforme;
    }

    public void setNombreInforme(String nombreInforme) {
        this.nombreInforme = nombreInforme;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public int getRegistrosTotal() {
        return registrosTotal;
    }

    public void setRegistrosTotal(int registrosTotal) {
        this.registrosTotal = registrosTotal;
    }

    public int getRegistrosProcesados() {
        return registrosProcesados;
    }

    public void setRegistrosProcesados(int registrosProcesados) {
        this.registrosProcesados = registrosProcesados;
    }

    public Date getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public void setFechaHoraInicio(Date fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public Date getFechaHoraFin() {
        return fechaHoraFin;
    }

    public void setFechaHoraFin(Date fechaHoraFin) {
        this.fechaHoraFin = fechaHoraFin;
    }

    public int getRegistros() {
        return registros;
    }

    public void setRegistros(int registros) {
        this.registros = registros;
    }

    public String getDescripcionProceso() {
        return descripcionProceso;
    }

    public void setDescripcionProceso(String descripcionProceso) {
        this.descripcionProceso = descripcionProceso;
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

    @XmlTransient
    public List<ArchivosInforme> getArchivosInformeList() {
        return archivosInformeList;
    }

    public void setArchivosInformeList(List<ArchivosInforme> archivosInformeList) {
        this.archivosInformeList = archivosInformeList;
    }

    public Informes getInformesId() {
        return informesId;
    }

    public void setInformesId(Informes informesId) {
        this.informesId = informesId;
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
        if (!(object instanceof HistoricosInforme)) {
            return false;
        }
        HistoricosInforme other = (HistoricosInforme) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.HistoricosInforme[ id=" + id + " ]";
    }
    
}
