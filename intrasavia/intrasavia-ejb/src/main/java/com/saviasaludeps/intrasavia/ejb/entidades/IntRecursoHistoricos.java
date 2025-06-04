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
@Table(name = "int_recurso_historicos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "IntRecursoHistoricos.findAll", query = "SELECT i FROM IntRecursoHistoricos i"),
    @NamedQuery(name = "IntRecursoHistoricos.findById", query = "SELECT i FROM IntRecursoHistoricos i WHERE i.id = :id"),
    @NamedQuery(name = "IntRecursoHistoricos.findByUsuario", query = "SELECT i FROM IntRecursoHistoricos i WHERE i.usuario = :usuario"),
    @NamedQuery(name = "IntRecursoHistoricos.findByActivo", query = "SELECT i FROM IntRecursoHistoricos i WHERE i.activo = :activo"),
    @NamedQuery(name = "IntRecursoHistoricos.findByFecha", query = "SELECT i FROM IntRecursoHistoricos i WHERE i.fecha = :fecha"),
    @NamedQuery(name = "IntRecursoHistoricos.findByUsuarioCrea", query = "SELECT i FROM IntRecursoHistoricos i WHERE i.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "IntRecursoHistoricos.findByTerminalCrea", query = "SELECT i FROM IntRecursoHistoricos i WHERE i.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "IntRecursoHistoricos.findByFechaHoaraCrea", query = "SELECT i FROM IntRecursoHistoricos i WHERE i.fechaHoaraCrea = :fechaHoaraCrea")})
public class IntRecursoHistoricos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "usuario")
    private String usuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "activo")
    private String activo;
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
    @Column(name = "fecha_hoara_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoaraCrea;
    @JoinColumn(name = "int_recursos_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntRecursos intRecursosId;
    @JoinColumn(name = "int_tareas_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private IntTareas intTareasId;

    public IntRecursoHistoricos() {
    }

    public IntRecursoHistoricos(Integer id) {
        this.id = id;
    }

    public IntRecursoHistoricos(Integer id, String usuario, String activo, Date fecha, String usuarioCrea, String terminalCrea, Date fechaHoaraCrea) {
        this.id = id;
        this.usuario = usuario;
        this.activo = activo;
        this.fecha = fecha;
        this.usuarioCrea = usuarioCrea;
        this.terminalCrea = terminalCrea;
        this.fechaHoaraCrea = fechaHoaraCrea;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getActivo() {
        return activo;
    }

    public void setActivo(String activo) {
        this.activo = activo;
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

    public Date getFechaHoaraCrea() {
        return fechaHoaraCrea;
    }

    public void setFechaHoaraCrea(Date fechaHoaraCrea) {
        this.fechaHoaraCrea = fechaHoaraCrea;
    }

    public IntRecursos getIntRecursosId() {
        return intRecursosId;
    }

    public void setIntRecursosId(IntRecursos intRecursosId) {
        this.intRecursosId = intRecursosId;
    }

    public IntTareas getIntTareasId() {
        return intTareasId;
    }

    public void setIntTareasId(IntTareas intTareasId) {
        this.intTareasId = intTareasId;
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
        if (!(object instanceof IntRecursoHistoricos)) {
            return false;
        }
        IntRecursoHistoricos other = (IntRecursoHistoricos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.IntRecursoHistoricos[ id=" + id + " ]";
    }
    
}
