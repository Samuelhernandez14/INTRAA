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
 * @author drgiraldo
 */
@Entity
@Table(name = "int_autorizacion_impresiones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "IntAutorizacionImpresiones.findAll", query = "SELECT i FROM IntAutorizacionImpresiones i")
    , @NamedQuery(name = "IntAutorizacionImpresiones.findById", query = "SELECT i FROM IntAutorizacionImpresiones i WHERE i.id = :id")
    , @NamedQuery(name = "IntAutorizacionImpresiones.findByTipoDocumento", query = "SELECT i FROM IntAutorizacionImpresiones i WHERE i.tipoDocumento = :tipoDocumento")
    , @NamedQuery(name = "IntAutorizacionImpresiones.findByNumeroDocumento", query = "SELECT i FROM IntAutorizacionImpresiones i WHERE i.numeroDocumento = :numeroDocumento")
    , @NamedQuery(name = "IntAutorizacionImpresiones.findBySolicitud", query = "SELECT i FROM IntAutorizacionImpresiones i WHERE i.solicitud = :solicitud")
    , @NamedQuery(name = "IntAutorizacionImpresiones.findByAutorizacion", query = "SELECT i FROM IntAutorizacionImpresiones i WHERE i.autorizacion = :autorizacion")
    , @NamedQuery(name = "IntAutorizacionImpresiones.findByUsuarioCrea", query = "SELECT i FROM IntAutorizacionImpresiones i WHERE i.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "IntAutorizacionImpresiones.findByTerminalCrea", query = "SELECT i FROM IntAutorizacionImpresiones i WHERE i.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "IntAutorizacionImpresiones.findByFechaHoraCrea", query = "SELECT i FROM IntAutorizacionImpresiones i WHERE i.fechaHoraCrea = :fechaHoraCrea")})
public class IntAutorizacionImpresiones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(max = 8)
    @Column(name = "tipo_documento")
    private String tipoDocumento;
    @Size(max = 16)
    @Column(name = "numero_documento")
    private String numeroDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "solicitud")
    private String solicitud;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "autorizacion")
    private String autorizacion;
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

    public IntAutorizacionImpresiones() {
    }

    public IntAutorizacionImpresiones(Integer id) {
        this.id = id;
    }

    public IntAutorizacionImpresiones(Integer id, String solicitud, String autorizacion, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.solicitud = solicitud;
        this.autorizacion = autorizacion;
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

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(String solicitud) {
        this.solicitud = solicitud;
    }

    public String getAutorizacion() {
        return autorizacion;
    }

    public void setAutorizacion(String autorizacion) {
        this.autorizacion = autorizacion;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof IntAutorizacionImpresiones)) {
            return false;
        }
        IntAutorizacionImpresiones other = (IntAutorizacionImpresiones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.IntAutorizacionImpresiones[ id=" + id + " ]";
    }
    
}
