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
@Table(name = "ms_servicios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MsServicios.findAll", query = "SELECT m FROM MsServicios m"),
    @NamedQuery(name = "MsServicios.findById", query = "SELECT m FROM MsServicios m WHERE m.id = :id"),
    @NamedQuery(name = "MsServicios.findByNombre", query = "SELECT m FROM MsServicios m WHERE m.nombre = :nombre"),
    @NamedQuery(name = "MsServicios.findByDescripcion", query = "SELECT m FROM MsServicios m WHERE m.descripcion = :descripcion"),
    @NamedQuery(name = "MsServicios.findByActivo", query = "SELECT m FROM MsServicios m WHERE m.activo = :activo"),
    @NamedQuery(name = "MsServicios.findByUsuarioCrea", query = "SELECT m FROM MsServicios m WHERE m.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "MsServicios.findByTerminalCrea", query = "SELECT m FROM MsServicios m WHERE m.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "MsServicios.findByFechaHoraCrea", query = "SELECT m FROM MsServicios m WHERE m.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "MsServicios.findByUsuarioModifica", query = "SELECT m FROM MsServicios m WHERE m.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "MsServicios.findByTerminalModifica", query = "SELECT m FROM MsServicios m WHERE m.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "MsServicios.findByFechaHoraModifica", query = "SELECT m FROM MsServicios m WHERE m.fechaHoraModifica = :fechaHoraModifica")})
public class MsServicios implements Serializable {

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
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1024)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "activo")
    private boolean activo;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "msServiciosId", fetch = FetchType.LAZY)
    private List<MsTikets> msTiketsList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "msServiciosId", fetch = FetchType.LAZY)
    private List<MsCategorias> msCategoriasList;
    @OneToMany(mappedBy = "msServiciosId", fetch = FetchType.LAZY)
    private List<MsSolicitudes> msSolicitudesList;

    public MsServicios() {
    }

    public MsServicios(Integer id) {
        this.id = id;
    }

    public MsServicios(Integer id, String nombre, String descripcion, boolean activo, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.activo = activo;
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

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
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
    public List<MsTikets> getMsTiketsList() {
        return msTiketsList;
    }

    public void setMsTiketsList(List<MsTikets> msTiketsList) {
        this.msTiketsList = msTiketsList;
    }

    @XmlTransient
    public List<MsCategorias> getMsCategoriasList() {
        return msCategoriasList;
    }

    public void setMsCategoriasList(List<MsCategorias> msCategoriasList) {
        this.msCategoriasList = msCategoriasList;
    }

    @XmlTransient
    public List<MsSolicitudes> getMsSolicitudesList() {
        return msSolicitudesList;
    }

    public void setMsSolicitudesList(List<MsSolicitudes> msSolicitudesList) {
        this.msSolicitudesList = msSolicitudesList;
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
        if (!(object instanceof MsServicios)) {
            return false;
        }
        MsServicios other = (MsServicios) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MsServicios[ id=" + id + " ]";
    }
    
}
