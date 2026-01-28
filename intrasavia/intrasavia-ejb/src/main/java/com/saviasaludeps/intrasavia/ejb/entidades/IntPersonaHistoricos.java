/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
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
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "int_persona_historicos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "IntPersonaHistoricos.findAll", query = "SELECT i FROM IntPersonaHistoricos i"),
    @NamedQuery(name = "IntPersonaHistoricos.findById", query = "SELECT i FROM IntPersonaHistoricos i WHERE i.id = :id"),
    @NamedQuery(name = "IntPersonaHistoricos.findByMaeTipoHistorico", query = "SELECT i FROM IntPersonaHistoricos i WHERE i.maeTipoHistorico = :maeTipoHistorico"),
    @NamedQuery(name = "IntPersonaHistoricos.findByDescripcion", query = "SELECT i FROM IntPersonaHistoricos i WHERE i.descripcion = :descripcion"),
    @NamedQuery(name = "IntPersonaHistoricos.findByFecha", query = "SELECT i FROM IntPersonaHistoricos i WHERE i.fecha = :fecha"),
    @NamedQuery(name = "IntPersonaHistoricos.findByUsuarioCrea", query = "SELECT i FROM IntPersonaHistoricos i WHERE i.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "IntPersonaHistoricos.findByTerminalCrea", query = "SELECT i FROM IntPersonaHistoricos i WHERE i.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "IntPersonaHistoricos.findByFechaHoraCrea", query = "SELECT i FROM IntPersonaHistoricos i WHERE i.fechaHoraCrea = :fechaHoraCrea")})
public class IntPersonaHistoricos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_tipo_historico")
    private int maeTipoHistorico;
    @Size(max = 1024)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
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
    @JoinColumn(name = "personas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntPersonas personasId;

    public IntPersonaHistoricos() {
    }

    public IntPersonaHistoricos(Integer id) {
        this.id = id;
    }

    public IntPersonaHistoricos(Integer id, int maeTipoHistorico, Date fecha, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.maeTipoHistorico = maeTipoHistorico;
        this.fecha = fecha;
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

    public int getMaeTipoHistorico() {
        return maeTipoHistorico;
    }

    public void setMaeTipoHistorico(int maeTipoHistorico) {
        this.maeTipoHistorico = maeTipoHistorico;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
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

    public IntPersonas getPersonasId() {
        return personasId;
    }

    public void setPersonasId(IntPersonas personasId) {
        this.personasId = personasId;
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
        if (!(object instanceof IntPersonaHistoricos)) {
            return false;
        }
        IntPersonaHistoricos other = (IntPersonaHistoricos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.IntPersonaHistoricos[ id=" + id + " ]";
    }
    
}
