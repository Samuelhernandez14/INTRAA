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
@Table(name = "cm_radicados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmRadicados.findAll", query = "SELECT c FROM CmRadicados c"),
    @NamedQuery(name = "CmRadicados.findById", query = "SELECT c FROM CmRadicados c WHERE c.id = :id"),
    @NamedQuery(name = "CmRadicados.findByRadicado", query = "SELECT c FROM CmRadicados c WHERE c.radicado = :radicado"),
    @NamedQuery(name = "CmRadicados.findByEstadoRadicado", query = "SELECT c FROM CmRadicados c WHERE c.estadoRadicado = :estadoRadicado"),
    @NamedQuery(name = "CmRadicados.findByUsuarioCrea", query = "SELECT c FROM CmRadicados c WHERE c.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "CmRadicados.findByTerminalCrea", query = "SELECT c FROM CmRadicados c WHERE c.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "CmRadicados.findByFechaHoraCrea", query = "SELECT c FROM CmRadicados c WHERE c.fechaHoraCrea = :fechaHoraCrea")})
public class CmRadicados implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "radicado")
    private int radicado;
    @Column(name = "estado_radicado")
    private Boolean estadoRadicado;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cmRadicadosId", fetch = FetchType.LAZY)
    private List<CmSincronizaciones> cmSincronizacionesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cmRadicadosId", fetch = FetchType.LAZY)
    private List<CmSincronizacionEncabezados> cmSincronizacionEncabezadosList;
    @JoinColumn(name = "cm_conciliaciones_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CmConciliaciones cmConciliacionesId;
    @JoinColumn(name = "cm_glosa_respuestas_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CmGlosaRespuestas cmGlosaRespuestasId;

    public CmRadicados() {
    }

    public CmRadicados(Integer id) {
        this.id = id;
    }

    public CmRadicados(Integer id, int radicado, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.radicado = radicado;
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

    public int getRadicado() {
        return radicado;
    }

    public void setRadicado(int radicado) {
        this.radicado = radicado;
    }

    public Boolean getEstadoRadicado() {
        return estadoRadicado;
    }

    public void setEstadoRadicado(Boolean estadoRadicado) {
        this.estadoRadicado = estadoRadicado;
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
    public List<CmSincronizaciones> getCmSincronizacionesList() {
        return cmSincronizacionesList;
    }

    public void setCmSincronizacionesList(List<CmSincronizaciones> cmSincronizacionesList) {
        this.cmSincronizacionesList = cmSincronizacionesList;
    }

    @XmlTransient
    public List<CmSincronizacionEncabezados> getCmSincronizacionEncabezadosList() {
        return cmSincronizacionEncabezadosList;
    }

    public void setCmSincronizacionEncabezadosList(List<CmSincronizacionEncabezados> cmSincronizacionEncabezadosList) {
        this.cmSincronizacionEncabezadosList = cmSincronizacionEncabezadosList;
    }

    public CmConciliaciones getCmConciliacionesId() {
        return cmConciliacionesId;
    }

    public void setCmConciliacionesId(CmConciliaciones cmConciliacionesId) {
        this.cmConciliacionesId = cmConciliacionesId;
    }

    public CmGlosaRespuestas getCmGlosaRespuestasId() {
        return cmGlosaRespuestasId;
    }

    public void setCmGlosaRespuestasId(CmGlosaRespuestas cmGlosaRespuestasId) {
        this.cmGlosaRespuestasId = cmGlosaRespuestasId;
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
        if (!(object instanceof CmRadicados)) {
            return false;
        }
        CmRadicados other = (CmRadicados) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.CmRadicados[ id=" + id + " ]";
    }
    
}
