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
@Table(name = "int_areas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "IntAreas.findAll", query = "SELECT i FROM IntAreas i"),
    @NamedQuery(name = "IntAreas.findById", query = "SELECT i FROM IntAreas i WHERE i.id = :id"),
    @NamedQuery(name = "IntAreas.findByMaeTipoArea", query = "SELECT i FROM IntAreas i WHERE i.maeTipoArea = :maeTipoArea"),
    @NamedQuery(name = "IntAreas.findByNombre", query = "SELECT i FROM IntAreas i WHERE i.nombre = :nombre"),
    @NamedQuery(name = "IntAreas.findByDescripcion", query = "SELECT i FROM IntAreas i WHERE i.descripcion = :descripcion"),
    @NamedQuery(name = "IntAreas.findByUsuarioCrea", query = "SELECT i FROM IntAreas i WHERE i.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "IntAreas.findByTerminalCrea", query = "SELECT i FROM IntAreas i WHERE i.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "IntAreas.findByFechaHoraCrea", query = "SELECT i FROM IntAreas i WHERE i.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "IntAreas.findByUsuarioModifica", query = "SELECT i FROM IntAreas i WHERE i.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "IntAreas.findByTerminalModifica", query = "SELECT i FROM IntAreas i WHERE i.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "IntAreas.findByFechaHoraModifica", query = "SELECT i FROM IntAreas i WHERE i.fechaHoraModifica = :fechaHoraModifica")})
public class IntAreas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "mae_tipo_area")
    private Integer maeTipoArea;
    @Size(max = 128)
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "areasId", fetch = FetchType.LAZY)
    private List<FiOrdenes> fiOrdenesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "areasId", fetch = FetchType.LAZY)
    private List<GpProyectos> gpProyectosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "intAreasId", fetch = FetchType.LAZY)
    private List<DailyDaily> dailyDailyList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "intAreasId", fetch = FetchType.LAZY)
    private List<DailyDias> dailyDiasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "areasId", fetch = FetchType.LAZY)
    private List<IntPersonas> intPersonasList;
    @OneToMany(mappedBy = "areasId", fetch = FetchType.LAZY)
    private List<IntAreas> intAreasList;
    @JoinColumn(name = "areas_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private IntAreas areasId;
    @JoinColumn(name = "empresas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GnEmpresas empresasId;
    @JoinColumn(name = "personas_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private IntPersonas personasId;

    public IntAreas() {
    }

    public IntAreas(Integer id) {
        this.id = id;
    }

    public IntAreas(Integer id, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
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
    public List<FiOrdenes> getFiOrdenesList() {
        return fiOrdenesList;
    }

    public void setFiOrdenesList(List<FiOrdenes> fiOrdenesList) {
        this.fiOrdenesList = fiOrdenesList;
    }

    @XmlTransient
    public List<GpProyectos> getGpProyectosList() {
        return gpProyectosList;
    }

    public void setGpProyectosList(List<GpProyectos> gpProyectosList) {
        this.gpProyectosList = gpProyectosList;
    }

    @XmlTransient
    public List<DailyDaily> getDailyDailyList() {
        return dailyDailyList;
    }

    public void setDailyDailyList(List<DailyDaily> dailyDailyList) {
        this.dailyDailyList = dailyDailyList;
    }

    @XmlTransient
    public List<DailyDias> getDailyDiasList() {
        return dailyDiasList;
    }

    public void setDailyDiasList(List<DailyDias> dailyDiasList) {
        this.dailyDiasList = dailyDiasList;
    }

    @XmlTransient
    public List<IntPersonas> getIntPersonasList() {
        return intPersonasList;
    }

    public void setIntPersonasList(List<IntPersonas> intPersonasList) {
        this.intPersonasList = intPersonasList;
    }

    @XmlTransient
    public List<IntAreas> getIntAreasList() {
        return intAreasList;
    }

    public void setIntAreasList(List<IntAreas> intAreasList) {
        this.intAreasList = intAreasList;
    }

    public IntAreas getAreasId() {
        return areasId;
    }

    public void setAreasId(IntAreas areasId) {
        this.areasId = areasId;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof IntAreas)) {
            return false;
        }
        IntAreas other = (IntAreas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.IntAreas[ id=" + id + " ]";
    }
    
}
