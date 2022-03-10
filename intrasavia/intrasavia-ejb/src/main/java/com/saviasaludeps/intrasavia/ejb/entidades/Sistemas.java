/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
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
 * @author rcorrea
 */
@Entity
@Table(name = "sistemas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Sistemas.findAll", query = "SELECT s FROM Sistemas s")
    , @NamedQuery(name = "Sistemas.findById", query = "SELECT s FROM Sistemas s WHERE s.id = :id")
    , @NamedQuery(name = "Sistemas.findByNombre", query = "SELECT s FROM Sistemas s WHERE s.nombre = :nombre")
    , @NamedQuery(name = "Sistemas.findByDescripcion", query = "SELECT s FROM Sistemas s WHERE s.descripcion = :descripcion")
    , @NamedQuery(name = "Sistemas.findByMaeTipoSistema", query = "SELECT s FROM Sistemas s WHERE s.maeTipoSistema = :maeTipoSistema")
    , @NamedQuery(name = "Sistemas.findByUsuarioCrea", query = "SELECT s FROM Sistemas s WHERE s.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "Sistemas.findByTerminalCrea", query = "SELECT s FROM Sistemas s WHERE s.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "Sistemas.findByFechaHoraCrea", query = "SELECT s FROM Sistemas s WHERE s.fechaHoraCrea = :fechaHoraCrea")
    , @NamedQuery(name = "Sistemas.findByUsuarioModifica", query = "SELECT s FROM Sistemas s WHERE s.usuarioModifica = :usuarioModifica")
    , @NamedQuery(name = "Sistemas.findByTerminalModifica", query = "SELECT s FROM Sistemas s WHERE s.terminalModifica = :terminalModifica")
    , @NamedQuery(name = "Sistemas.findByFechaHoraModifica", query = "SELECT s FROM Sistemas s WHERE s.fechaHoraModifica = :fechaHoraModifica")})
public class Sistemas implements Serializable {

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
    @OneToMany(mappedBy = "sistemasId")
    private List<GpProyectos> gpProyectosList;
    @OneToMany(mappedBy = "sistemasId")
    private List<Proyectos> proyectosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "sistemasId")
    private List<SistemaModulos> sistemaModulosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "sistemasId")
    private List<GpSolicitudes> gpSolicitudesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "sistemasId")
    private List<IntRecursos> intRecursosList;
    @JoinColumn(name = "empresas_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Empresas empresasId;
    @JoinColumn(name = "personas_id", referencedColumnName = "id")
    @ManyToOne
    private Personas personasId;

    public Sistemas() {
    }

    public Sistemas(Integer id) {
        this.id = id;
    }

    public Sistemas(Integer id, String nombre, int maeTipoSistema, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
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

    @XmlTransient
    public List<Proyectos> getProyectosList() {
        return proyectosList;
    }

    public void setProyectosList(List<Proyectos> proyectosList) {
        this.proyectosList = proyectosList;
    }

    @XmlTransient
    public List<SistemaModulos> getSistemaModulosList() {
        return sistemaModulosList;
    }

    public void setSistemaModulosList(List<SistemaModulos> sistemaModulosList) {
        this.sistemaModulosList = sistemaModulosList;
    }

    @XmlTransient
    public List<GpSolicitudes> getGpSolicitudesList() {
        return gpSolicitudesList;
    }

    public void setGpSolicitudesList(List<GpSolicitudes> gpSolicitudesList) {
        this.gpSolicitudesList = gpSolicitudesList;
    }

    @XmlTransient
    public List<IntRecursos> getIntRecursosList() {
        return intRecursosList;
    }

    public void setIntRecursosList(List<IntRecursos> intRecursosList) {
        this.intRecursosList = intRecursosList;
    }

    public Empresas getEmpresasId() {
        return empresasId;
    }

    public void setEmpresasId(Empresas empresasId) {
        this.empresasId = empresasId;
    }

    public Personas getPersonasId() {
        return personasId;
    }

    public void setPersonasId(Personas personasId) {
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
        if (!(object instanceof Sistemas)) {
            return false;
        }
        Sistemas other = (Sistemas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.Sistemas[ id=" + id + " ]";
    }
    
}
