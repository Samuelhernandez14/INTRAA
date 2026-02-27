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
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "gp_acta_aceptacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GpActaAceptacion.findAll", query = "SELECT g FROM GpActaAceptacion g"),
    @NamedQuery(name = "GpActaAceptacion.findById", query = "SELECT g FROM GpActaAceptacion g WHERE g.id = :id"),
    @NamedQuery(name = "GpActaAceptacion.findByAsunto", query = "SELECT g FROM GpActaAceptacion g WHERE g.asunto = :asunto"),
    @NamedQuery(name = "GpActaAceptacion.findByActaNumero", query = "SELECT g FROM GpActaAceptacion g WHERE g.actaNumero = :actaNumero"),
    @NamedQuery(name = "GpActaAceptacion.findByLugar", query = "SELECT g FROM GpActaAceptacion g WHERE g.lugar = :lugar"),
    @NamedQuery(name = "GpActaAceptacion.findByFechaReunion", query = "SELECT g FROM GpActaAceptacion g WHERE g.fechaReunion = :fechaReunion"),
    @NamedQuery(name = "GpActaAceptacion.findByFechaCumplimiento", query = "SELECT g FROM GpActaAceptacion g WHERE g.fechaCumplimiento = :fechaCumplimiento")})
public class GpActaAceptacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(max = 64)
    @Column(name = "asunto")
    private String asunto;
    @Column(name = "acta_numero")
    private Integer actaNumero;
    @Size(max = 64)
    @Column(name = "lugar")
    private String lugar;
    @Column(name = "fecha_reunion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaReunion;
    @Column(name = "fecha_cumplimiento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCumplimiento;
    @JoinColumn(name = "gn_usuarios_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GnUsuarios gnUsuariosId;
    @JoinColumn(name = "gp_solicitudes_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GpSolicitudes gpSolicitudesId;
    @JoinColumn(name = "gp_sprints_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GpSprints gpSprintsId;
    @JoinColumn(name = "int_personas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private IntPersonas intPersonasId;

    public GpActaAceptacion() {
    }

    public GpActaAceptacion(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public Integer getActaNumero() {
        return actaNumero;
    }

    public void setActaNumero(Integer actaNumero) {
        this.actaNumero = actaNumero;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public Date getFechaReunion() {
        return fechaReunion;
    }

    public void setFechaReunion(Date fechaReunion) {
        this.fechaReunion = fechaReunion;
    }

    public Date getFechaCumplimiento() {
        return fechaCumplimiento;
    }

    public void setFechaCumplimiento(Date fechaCumplimiento) {
        this.fechaCumplimiento = fechaCumplimiento;
    }

    public GnUsuarios getGnUsuariosId() {
        return gnUsuariosId;
    }

    public void setGnUsuariosId(GnUsuarios gnUsuariosId) {
        this.gnUsuariosId = gnUsuariosId;
    }

    public GpSolicitudes getGpSolicitudesId() {
        return gpSolicitudesId;
    }

    public void setGpSolicitudesId(GpSolicitudes gpSolicitudesId) {
        this.gpSolicitudesId = gpSolicitudesId;
    }

    public GpSprints getGpSprintsId() {
        return gpSprintsId;
    }

    public void setGpSprintsId(GpSprints gpSprintsId) {
        this.gpSprintsId = gpSprintsId;
    }

    public IntPersonas getIntPersonasId() {
        return intPersonasId;
    }

    public void setIntPersonasId(IntPersonas intPersonasId) {
        this.intPersonasId = intPersonasId;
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
        if (!(object instanceof GpActaAceptacion)) {
            return false;
        }
        GpActaAceptacion other = (GpActaAceptacion) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.GpActaAceptacion[ id=" + id + " ]";
    }

}
