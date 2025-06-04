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
@Table(name = "int_sistemas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "IntSistemas.findAll", query = "SELECT i FROM IntSistemas i"),
    @NamedQuery(name = "IntSistemas.findById", query = "SELECT i FROM IntSistemas i WHERE i.id = :id"),
    @NamedQuery(name = "IntSistemas.findByNombre", query = "SELECT i FROM IntSistemas i WHERE i.nombre = :nombre"),
    @NamedQuery(name = "IntSistemas.findByDescripcion", query = "SELECT i FROM IntSistemas i WHERE i.descripcion = :descripcion"),
    @NamedQuery(name = "IntSistemas.findByMaeTipoSistema", query = "SELECT i FROM IntSistemas i WHERE i.maeTipoSistema = :maeTipoSistema"),
    @NamedQuery(name = "IntSistemas.findByUsuarioCrea", query = "SELECT i FROM IntSistemas i WHERE i.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "IntSistemas.findByTerminalCrea", query = "SELECT i FROM IntSistemas i WHERE i.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "IntSistemas.findByFechaHoraCrea", query = "SELECT i FROM IntSistemas i WHERE i.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "IntSistemas.findByUsuarioModifica", query = "SELECT i FROM IntSistemas i WHERE i.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "IntSistemas.findByTerminalModifica", query = "SELECT i FROM IntSistemas i WHERE i.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "IntSistemas.findByFechaHoraModifica", query = "SELECT i FROM IntSistemas i WHERE i.fechaHoraModifica = :fechaHoraModifica")})
public class IntSistemas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "nombre")
    private String nombre;
    @Size(max = 512)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_tipo_sistema")
    private int maeTipoSistema;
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
    @OneToMany(mappedBy = "sistemasId", fetch = FetchType.LAZY)
    private List<GpProyectos> gpProyectosList;
    @JoinColumn(name = "empresas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GnEmpresas empresasId;
    @JoinColumn(name = "personas_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private IntPersonas personasId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "sistemasId", fetch = FetchType.LAZY)
    private List<IntRecursos> intRecursosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "sistemasId", fetch = FetchType.LAZY)
    private List<IntSistemaModulos> intSistemaModulosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "sistemasId", fetch = FetchType.LAZY)
    private List<GpSolicitudes> gpSolicitudesList;

    public IntSistemas() {
    }

    public IntSistemas(Integer id) {
        this.id = id;
    }

    public IntSistemas(Integer id, String nombre, int maeTipoSistema, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombre = nombre;
        this.maeTipoSistema = maeTipoSistema;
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

    public int getMaeTipoSistema() {
        return maeTipoSistema;
    }

    public void setMaeTipoSistema(int maeTipoSistema) {
        this.maeTipoSistema = maeTipoSistema;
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
    public List<GpProyectos> getGpProyectosList() {
        return gpProyectosList;
    }

    public void setGpProyectosList(List<GpProyectos> gpProyectosList) {
        this.gpProyectosList = gpProyectosList;
    }

    public GnEmpresas getEmpresasId() {
        return empresasId;
    }

    public void setEmpresasId(GnEmpresas empresasId) {
        this.empresasId = empresasId;
    }

    public IntPersonas getPersonasId() {
        return personasId;
    }

    public void setPersonasId(IntPersonas personasId) {
        this.personasId = personasId;
    }

    @XmlTransient
    public List<IntRecursos> getIntRecursosList() {
        return intRecursosList;
    }

    public void setIntRecursosList(List<IntRecursos> intRecursosList) {
        this.intRecursosList = intRecursosList;
    }

    @XmlTransient
    public List<IntSistemaModulos> getIntSistemaModulosList() {
        return intSistemaModulosList;
    }

    public void setIntSistemaModulosList(List<IntSistemaModulos> intSistemaModulosList) {
        this.intSistemaModulosList = intSistemaModulosList;
    }

    @XmlTransient
    public List<GpSolicitudes> getGpSolicitudesList() {
        return gpSolicitudesList;
    }

    public void setGpSolicitudesList(List<GpSolicitudes> gpSolicitudesList) {
        this.gpSolicitudesList = gpSolicitudesList;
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
        if (!(object instanceof IntSistemas)) {
            return false;
        }
        IntSistemas other = (IntSistemas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.IntSistemas[ id=" + id + " ]";
    }
    
}
