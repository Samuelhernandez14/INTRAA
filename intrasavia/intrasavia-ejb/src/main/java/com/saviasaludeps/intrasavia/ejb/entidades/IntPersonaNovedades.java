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
@Table(name = "int_persona_novedades")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "IntPersonaNovedades.findAll", query = "SELECT i FROM IntPersonaNovedades i"),
    @NamedQuery(name = "IntPersonaNovedades.findById", query = "SELECT i FROM IntPersonaNovedades i WHERE i.id = :id"),
    @NamedQuery(name = "IntPersonaNovedades.findByMaeEstado", query = "SELECT i FROM IntPersonaNovedades i WHERE i.maeEstado = :maeEstado"),
    @NamedQuery(name = "IntPersonaNovedades.findByFechaDesde", query = "SELECT i FROM IntPersonaNovedades i WHERE i.fechaDesde = :fechaDesde"),
    @NamedQuery(name = "IntPersonaNovedades.findByFechaHasta", query = "SELECT i FROM IntPersonaNovedades i WHERE i.fechaHasta = :fechaHasta"),
    @NamedQuery(name = "IntPersonaNovedades.findByUsuarioCrea", query = "SELECT i FROM IntPersonaNovedades i WHERE i.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "IntPersonaNovedades.findByTerminalCrea", query = "SELECT i FROM IntPersonaNovedades i WHERE i.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "IntPersonaNovedades.findByFechaHoraCrea", query = "SELECT i FROM IntPersonaNovedades i WHERE i.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "IntPersonaNovedades.findByUsuarioModifica", query = "SELECT i FROM IntPersonaNovedades i WHERE i.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "IntPersonaNovedades.findByTerminalModifica", query = "SELECT i FROM IntPersonaNovedades i WHERE i.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "IntPersonaNovedades.findByFechaHoraModifica", query = "SELECT i FROM IntPersonaNovedades i WHERE i.fechaHoraModifica = :fechaHoraModifica")})
public class IntPersonaNovedades implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_estado")
    private int maeEstado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_desde")
    @Temporal(TemporalType.DATE)
    private Date fechaDesde;
    @Column(name = "fecha_hasta")
    @Temporal(TemporalType.DATE)
    private Date fechaHasta;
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
    private IntPersonas personasId;

    public IntPersonaNovedades() {
    }

    public IntPersonaNovedades(Integer id) {
        this.id = id;
    }

    public IntPersonaNovedades(Integer id, int maeEstado, Date fechaDesde, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.maeEstado = maeEstado;
        this.fechaDesde = fechaDesde;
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

    public int getMaeEstado() {
        return maeEstado;
    }

    public void setMaeEstado(int maeEstado) {
        this.maeEstado = maeEstado;
    }

    public Date getFechaDesde() {
        return fechaDesde;
    }

    public void setFechaDesde(Date fechaDesde) {
        this.fechaDesde = fechaDesde;
    }

    public Date getFechaHasta() {
        return fechaHasta;
    }

    public void setFechaHasta(Date fechaHasta) {
        this.fechaHasta = fechaHasta;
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
        if (!(object instanceof IntPersonaNovedades)) {
            return false;
        }
        IntPersonaNovedades other = (IntPersonaNovedades) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.IntPersonaNovedades[ id=" + id + " ]";
    }
    
}
