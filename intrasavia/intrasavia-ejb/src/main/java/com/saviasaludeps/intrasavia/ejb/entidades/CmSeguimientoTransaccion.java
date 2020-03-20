/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author rpalacios
 */
@Entity
@Table(name = "cm_seguimiento_transaccion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmSeguimientoTransaccion.findAll", query = "SELECT c FROM CmSeguimientoTransaccion c")
    , @NamedQuery(name = "CmSeguimientoTransaccion.findById", query = "SELECT c FROM CmSeguimientoTransaccion c WHERE c.id = :id")
    , @NamedQuery(name = "CmSeguimientoTransaccion.findByUsuarioCrea", query = "SELECT c FROM CmSeguimientoTransaccion c WHERE c.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "CmSeguimientoTransaccion.findByTerminalCrea", query = "SELECT c FROM CmSeguimientoTransaccion c WHERE c.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "CmSeguimientoTransaccion.findByFechaHoraCrea", query = "SELECT c FROM CmSeguimientoTransaccion c WHERE c.fechaHoraCrea = :fechaHoraCrea")})
public class CmSeguimientoTransaccion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "terminal_crea")
    private String terminalCrea;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @JoinColumn(name = "cm_detalles_conciliacion_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private CmDetallesConciliacion cmDetallesConciliacionId;
    @JoinColumn(name = "cm_glosa_respuesta_detalles_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private CmGlosaRespuestaDetalles cmGlosaRespuestaDetallesId;

    public CmSeguimientoTransaccion() {
    }

    public CmSeguimientoTransaccion(Integer id) {
        this.id = id;
    }

    public CmSeguimientoTransaccion(Integer id, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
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

    public CmDetallesConciliacion getCmDetallesConciliacionId() {
        return cmDetallesConciliacionId;
    }

    public void setCmDetallesConciliacionId(CmDetallesConciliacion cmDetallesConciliacionId) {
        this.cmDetallesConciliacionId = cmDetallesConciliacionId;
    }

    public CmGlosaRespuestaDetalles getCmGlosaRespuestaDetallesId() {
        return cmGlosaRespuestaDetallesId;
    }

    public void setCmGlosaRespuestaDetallesId(CmGlosaRespuestaDetalles cmGlosaRespuestaDetallesId) {
        this.cmGlosaRespuestaDetallesId = cmGlosaRespuestaDetallesId;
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
        if (!(object instanceof CmSeguimientoTransaccion)) {
            return false;
        }
        CmSeguimientoTransaccion other = (CmSeguimientoTransaccion) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.CmSeguimientoTransaccion[ id=" + id + " ]";
    }
    
}
