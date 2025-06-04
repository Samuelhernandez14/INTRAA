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
 * @author sgiraldov
 */
@Entity
@Table(name = "ms_horarios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MsHorarios.findAll", query = "SELECT m FROM MsHorarios m"),
    @NamedQuery(name = "MsHorarios.findById", query = "SELECT m FROM MsHorarios m WHERE m.id = :id"),
    @NamedQuery(name = "MsHorarios.findByNombre", query = "SELECT m FROM MsHorarios m WHERE m.nombre = :nombre"),
    @NamedQuery(name = "MsHorarios.findByDia", query = "SELECT m FROM MsHorarios m WHERE m.dia = :dia"),
    @NamedQuery(name = "MsHorarios.findByHoraDesde", query = "SELECT m FROM MsHorarios m WHERE m.horaDesde = :horaDesde"),
    @NamedQuery(name = "MsHorarios.findByHoraHasta", query = "SELECT m FROM MsHorarios m WHERE m.horaHasta = :horaHasta"),
    @NamedQuery(name = "MsHorarios.findByUsuarioCrea", query = "SELECT m FROM MsHorarios m WHERE m.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "MsHorarios.findByTerminalCrea", query = "SELECT m FROM MsHorarios m WHERE m.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "MsHorarios.findByFechaHoraCrea", query = "SELECT m FROM MsHorarios m WHERE m.fechaHoraCrea = :fechaHoraCrea")})
public class MsHorarios implements Serializable {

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
    @Column(name = "dia")
    private Character dia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "hora_desde")
    @Temporal(TemporalType.TIME)
    private Date horaDesde;
    @Basic(optional = false)
    @NotNull
    @Column(name = "hora_hasta")
    @Temporal(TemporalType.TIME)
    private Date horaHasta;
    @Basic(optional = false)
    @NotNull
    @Column(name = "usuario_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date usuarioCrea;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "terminal_crea")
    private String terminalCrea;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "fecha_hora_crea")
    private String fechaHoraCrea;

    public MsHorarios() {
    }

    public MsHorarios(Integer id) {
        this.id = id;
    }

    public MsHorarios(Integer id, String nombre, Character dia, Date horaDesde, Date horaHasta, Date usuarioCrea, String terminalCrea, String fechaHoraCrea) {
        this.id = id;
        this.nombre = nombre;
        this.dia = dia;
        this.horaDesde = horaDesde;
        this.horaHasta = horaHasta;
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

    public Character getDia() {
        return dia;
    }

    public void setDia(Character dia) {
        this.dia = dia;
    }

    public Date getHoraDesde() {
        return horaDesde;
    }

    public void setHoraDesde(Date horaDesde) {
        this.horaDesde = horaDesde;
    }

    public Date getHoraHasta() {
        return horaHasta;
    }

    public void setHoraHasta(Date horaHasta) {
        this.horaHasta = horaHasta;
    }

    public Date getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(Date usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public String getTerminalCrea() {
        return terminalCrea;
    }

    public void setTerminalCrea(String terminalCrea) {
        this.terminalCrea = terminalCrea;
    }

    public String getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(String fechaHoraCrea) {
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
        if (!(object instanceof MsHorarios)) {
            return false;
        }
        MsHorarios other = (MsHorarios) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MsHorarios[ id=" + id + " ]";
    }
    
}
