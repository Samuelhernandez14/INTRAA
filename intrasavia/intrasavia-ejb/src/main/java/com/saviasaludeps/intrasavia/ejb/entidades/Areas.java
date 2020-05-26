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
 * @author drgiraldo
 */
@Entity
@Table(name = "areas", catalog = "intra_savia", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Areas.findAll", query = "SELECT a FROM Areas a")
    , @NamedQuery(name = "Areas.findById", query = "SELECT a FROM Areas a WHERE a.id = :id")
    , @NamedQuery(name = "Areas.findByMaeTipoArea", query = "SELECT a FROM Areas a WHERE a.maeTipoArea = :maeTipoArea")
    , @NamedQuery(name = "Areas.findByNombre", query = "SELECT a FROM Areas a WHERE a.nombre = :nombre")
    , @NamedQuery(name = "Areas.findByDescripcion", query = "SELECT a FROM Areas a WHERE a.descripcion = :descripcion")
    , @NamedQuery(name = "Areas.findByUsuarioCrea", query = "SELECT a FROM Areas a WHERE a.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "Areas.findByTerminalCrea", query = "SELECT a FROM Areas a WHERE a.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "Areas.findByFechaHoraCrea", query = "SELECT a FROM Areas a WHERE a.fechaHoraCrea = :fechaHoraCrea")
    , @NamedQuery(name = "Areas.findByUsuarioModifica", query = "SELECT a FROM Areas a WHERE a.usuarioModifica = :usuarioModifica")
    , @NamedQuery(name = "Areas.findByTerminalModifica", query = "SELECT a FROM Areas a WHERE a.terminalModifica = :terminalModifica")
    , @NamedQuery(name = "Areas.findByFechaHoraModifica", query = "SELECT a FROM Areas a WHERE a.fechaHoraModifica = :fechaHoraModifica")})
public class Areas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "mae_tipo_area")
    private Integer maeTipoArea;
    @Size(max = 32)
    @Column(name = "nombre")
    private String nombre;
    @Size(max = 1024)
    @Column(name = "descripcion")
    private String descripcion;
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
    @OneToMany(mappedBy = "areasId")
    private List<Areas> areasList;
    @JoinColumn(name = "areas_id", referencedColumnName = "id")
    @ManyToOne
    private Areas areasId;
    @JoinColumn(name = "empresas_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Empresas empresasId;
    @JoinColumn(name = "personas_id", referencedColumnName = "id")
    @ManyToOne
    private Personas personasId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "areasId")
    private List<FiOrdenes> fiOrdenesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "areasId")
    private List<Personas> personasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "areasId")
    private List<GpProyectos> gpProyectosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "areasId")
    private List<Proyectos> proyectosList;

    public Areas() {
    }

    public Areas(Integer id) {
        this.id = id;
    }

    public Areas(Integer id, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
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

    public Integer getMaeTipoArea() {
        return maeTipoArea;
    }

    public void setMaeTipoArea(Integer maeTipoArea) {
        this.maeTipoArea = maeTipoArea;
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
    public List<Areas> getAreasList() {
        return areasList;
    }

    public void setAreasList(List<Areas> areasList) {
        this.areasList = areasList;
    }

    public Areas getAreasId() {
        return areasId;
    }

    public void setAreasId(Areas areasId) {
        this.areasId = areasId;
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

    @XmlTransient
    public List<FiOrdenes> getFiOrdenesList() {
        return fiOrdenesList;
    }

    public void setFiOrdenesList(List<FiOrdenes> fiOrdenesList) {
        this.fiOrdenesList = fiOrdenesList;
    }

    @XmlTransient
    public List<Personas> getPersonasList() {
        return personasList;
    }

    public void setPersonasList(List<Personas> personasList) {
        this.personasList = personasList;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Areas)) {
            return false;
        }
        Areas other = (Areas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.Areas[ id=" + id + " ]";
    }
    
}
